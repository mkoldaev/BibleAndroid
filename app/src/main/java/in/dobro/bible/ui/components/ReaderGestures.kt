package `in`.dobro.bible.ui.components

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import `in`.dobro.bible.data.ReaderSettings
import kotlin.math.abs
import kotlin.math.hypot
import kotlin.math.roundToInt

private enum class TwoFingerKind {
    NONE,
    ZOOM,
    BOOK_SWIPE,
}

/**
 * Единый обработчик жестов полотна чтения:
 * - 1 палец горизонтально влево   -> следующая глава
 * - 1 палец горизонтально вправо  -> предыдущая глава
 * - 2 пальца горизонтально влево  -> следующая книга
 * - 2 пальца горизонтально вправо -> предыдущая книга
 * - 2 пальца свести/развести      -> плавное изменение размера шрифта (pinch-to-zoom)
 *
 * Вертикальный скролл и обычные тапы по стихам не затрагиваются и передаются в LazyColumn.
 */
@Composable
fun Modifier.readerGestures(
    currentFontSizeSp: Float,
    onNextChapter: () -> Unit,
    onPreviousChapter: () -> Unit,
    onNextBook: () -> Unit,
    onPreviousBook: () -> Unit,
    onFontSizeChange: (Float) -> Unit,
): Modifier {
    val density = LocalDensity.current
    val chapterSwipeThresholdPx = with(density) { 52.dp.toPx() }
    val bookSwipeThresholdPx = with(density) { 44.dp.toPx() }
    val zoomThresholdPx = with(density) { 18.dp.toPx() }

    val fontSizeState by rememberUpdatedState(currentFontSizeSp)
    val nextChapterState by rememberUpdatedState(onNextChapter)
    val prevChapterState by rememberUpdatedState(onPreviousChapter)
    val nextBookState by rememberUpdatedState(onNextBook)
    val prevBookState by rememberUpdatedState(onPreviousBook)
    val fontSizeChangeState by rememberUpdatedState(onFontSizeChange)

    return this.pointerInput(Unit) {
        val touchSlop = viewConfiguration.touchSlop

        awaitEachGesture {
            val firstDown = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
            val startPos = firstDown.position

            var lockedVertical = false
            var lockedOneFingerHorizontal = false
            var oneFingerSwiped = false
            var lastDx = 0f

            var wasTwoFinger = false
            var twoFingerInitialized = false
            var twoFingerKind = TwoFingerKind.NONE
            var startDist = 0f
            var startCentroid = Offset.Zero
            var startFontSize = fontSizeState
            var lastEmittedFont = fontSizeState.roundToInt()
            var bookSwiped = false

            while (true) {
                val event = awaitPointerEvent(pass = PointerEventPass.Initial)
                val pressed = event.changes.filter { it.pressed }

                if (pressed.isEmpty()) {
                    // Завершение 1-пальцевого свайпа по отпусканию, если порог пройден
                    if (lockedOneFingerHorizontal && !wasTwoFinger && !oneFingerSwiped &&
                        abs(lastDx) >= chapterSwipeThresholdPx
                    ) {
                        if (lastDx < 0f) nextChapterState() else prevChapterState()
                    }
                    break
                }

                if (pressed.size >= 2) {
                    wasTwoFinger = true
                    lockedVertical = false
                    lockedOneFingerHorizontal = false

                    // Перехватываем оба пальца, чтобы LazyColumn не скроллился во время зума/свайпа книги
                    event.changes.forEach { it.consume() }

                    val p1 = pressed[0].position
                    val p2 = pressed[1].position
                    val dist = hypot(p1.x - p2.x, p1.y - p2.y)
                    val centroid = Offset((p1.x + p2.x) / 2f, (p1.y + p2.y) / 2f)

                    if (!twoFingerInitialized) {
                        twoFingerInitialized = true
                        startDist = dist.coerceAtLeast(1f)
                        startCentroid = centroid
                        startFontSize = fontSizeState
                        lastEmittedFont = fontSizeState.roundToInt()
                    } else {
                        val distDelta = abs(dist - startDist)
                        val zoomRatio = if (startDist > 20f) dist / startDist else 1f
                        val panX = centroid.x - startCentroid.x
                        val panY = centroid.y - startCentroid.y

                        if (twoFingerKind == TwoFingerKind.NONE) {
                            if (startDist > 20f && (abs(zoomRatio - 1f) > 0.08f || distDelta > zoomThresholdPx)) {
                                twoFingerKind = TwoFingerKind.ZOOM
                            } else if (abs(panX) > bookSwipeThresholdPx && abs(panX) > abs(panY) * 1.2f) {
                                twoFingerKind = TwoFingerKind.BOOK_SWIPE
                            }
                        }

                        when (twoFingerKind) {
                            TwoFingerKind.ZOOM -> {
                                val targetSp = (startFontSize * zoomRatio)
                                    .coerceIn(ReaderSettings.MIN_FONT_SIZE_SP, ReaderSettings.MAX_FONT_SIZE_SP)
                                val rounded = targetSp.roundToInt()
                                if (rounded != lastEmittedFont) {
                                    lastEmittedFont = rounded
                                    fontSizeChangeState(rounded.toFloat())
                                }
                            }
                            TwoFingerKind.BOOK_SWIPE -> {
                                if (!bookSwiped) {
                                    bookSwiped = true
                                    if (panX < 0f) nextBookState() else prevBookState()
                                }
                            }
                            TwoFingerKind.NONE -> Unit
                        }
                    }
                } else {
                    // 1 палец на экране
                    if (wasTwoFinger) {
                        // Один палец остался после 2-пальцевого жеста — просто гасим до отпускания
                        event.changes.forEach { it.consume() }
                        continue
                    }

                    val p = pressed[0]
                    val dx = p.position.x - startPos.x
                    val dy = p.position.y - startPos.y
                    lastDx = dx

                    if (!lockedVertical && !lockedOneFingerHorizontal) {
                        if (abs(dy) > touchSlop && abs(dy) >= abs(dx)) {
                            lockedVertical = true
                        } else if (abs(dx) > touchSlop && abs(dx) > abs(dy) * 1.3f) {
                            lockedOneFingerHorizontal = true
                        }
                    }

                    if (lockedOneFingerHorizontal) {
                        p.consume()
                        if (!oneFingerSwiped && abs(dx) >= chapterSwipeThresholdPx * 1.6f) {
                            oneFingerSwiped = true
                            if (dx < 0f) nextChapterState() else prevChapterState()
                        }
                    }
                }
            }
        }
    }
}
