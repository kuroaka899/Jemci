package dev.jelan.jemci.ui.onboarding

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.jelan.jemci.R
import dev.jelan.jemci.backend.BackendId
import dev.jelan.jemci.ui.glass.pressable
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.pow
import kotlin.math.sin

// Tema api: hitam pekat dengan merah-oranye membara. Tidak ada ungu.
private val Night = Color(0xFF050303)
private val Soft = Color(0xFFCFC6C2)
private val Ink = Color.White

/**
 * Warna layar ini berganti pelan-pelan: dari merah lewat oranye, kuning, hijau
 * dan cyan sampai biru, lalu kembali lagi. Ungu sengaja dilewati.
 *
 * Satu angka (derajat rona) digerakkan per frame; semua warna di bawah dihitung
 * darinya, jadi kartu, cakram lubang hitam, garis dan gelombang berubah bersama.
 */
private val hueState = mutableFloatStateOf(0f)
private const val HUE_MAX = 245f          // sampai biru, tidak masuk ungu
private const val HUE_PERIOD_S = 26f      // satu bolak-balik

private val Ember: Color get() = Color.hsv(hueState.floatValue, 0.80f, 1f)                                  // warna utama
private val Flame: Color get() = Color.hsv((hueState.floatValue + 24f).coerceAtMost(HUE_MAX), 0.72f, 1f)    // warna kedua
private val Hot: Color get() = Color.hsv((hueState.floatValue + 24f).coerceAtMost(HUE_MAX), 0.13f, 1f)      // putih panas
private val EmberDeep: Color get() = Color.hsv(hueState.floatValue, 0.85f, 0.36f)
private val EmberDark: Color get() = Color.hsv(hueState.floatValue, 0.80f, 0.17f)
private val Cinder: Color get() = Color.hsv((hueState.floatValue + 24f).coerceAtMost(HUE_MAX), 0.80f, 0.16f)

/**
 * Pertanyaan pertama di instalasi baru: musik diambil dari mana.
 *
 * Hitam dengan nuansa merah-oranye. Di kanan atas ada lubang hitam yang hidup: cincin
 * akresi berputar (sisi yang mendekat lebih terang), cahaya di belakang lubang
 * dibengkokkan melengkung di atas dan di bawahnya, dan bintang-bintang tersedot
 * masuk secara spiral. Isi layar muncul bertahap dari bawah.
 *
 * "Login Tanpa Akun" memakai YouTube Music, yang memang bisa dipakai tanpa akun.
 */
@Composable
fun BackendChoiceScreen(onChoose: (BackendId) -> Unit, onSignIn: () -> Unit = {}) {
    LaunchedEffect(Unit) {
        val start = withFrameNanos { it }
        while (true) {
            withFrameNanos { now ->
                val t = (now - start) / 1_000_000_000f
                // Bolak-balik halus: lambat di ujung, jadi tiap warna sempat terlihat.
                hueState.floatValue = HUE_MAX * (0.5f - 0.5f * cos(2f * PI.toFloat() * t / HUE_PERIOD_S))
            }
        }
    }
    Box(Modifier.fillMaxSize().background(Night)) {
        BlackHoleBackdrop(Modifier.align(Alignment.TopEnd).fillMaxWidth().height(400.dp))

        Waves(Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(120.dp))

        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(start = 22.dp, end = 22.dp, top = 56.dp, bottom = 96.dp),
        ) {
            Column(Modifier.reveal(0)) {
                Box(
                    Modifier
                        .size(96.dp)
                        .clip(RoundedCornerShape(26.dp))
                        .background(Brush.linearGradient(listOf(EmberDeep, EmberDark)))
                        .border(1.dp, Ember.copy(alpha = 0.55f), RoundedCornerShape(26.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(painterResource(R.drawable.jemci_logo), contentDescription = "Jemci", modifier = Modifier.size(82.dp))
                }
                Spacer(Modifier.height(16.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Jemci", color = Ink, fontSize = 40.sp, fontWeight = FontWeight.Bold)
                    Icon(Icons.Filled.Verified, null, tint = Ember, modifier = Modifier.padding(start = 10.dp).size(26.dp))
                }
                Text("Music • Stream • Discover", color = Soft, fontSize = 16.sp)
                Box(
                    Modifier
                        .padding(top = 16.dp)
                        .width(58.dp)
                        .height(3.dp)
                        .clip(CircleShape)
                        .background(Brush.horizontalGradient(listOf(Ember, Flame.copy(alpha = 0.1f)))),
                )
            }
            Spacer(Modifier.height(34.dp))
            Column(Modifier.reveal(1)) {
                Text(
                    buildAnnotatedString {
                        append("Siap dengar\n")
                        withStyle(SpanStyle(color = Flame, fontStyle = FontStyle.Italic)) { append("musik") }
                        append(" favoritmu?")
                    },
                    color = Color(0xFFE6E6E6),
                    fontSize = 31.sp,
                    lineHeight = 38.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    "Gratis, tanpa Premium, tanpa ribet. Kapan saja, di mana saja.",
                    color = Soft,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(top = 10.dp),
                )
            }
            Spacer(Modifier.height(26.dp))

            Box(Modifier.reveal(2)) {
                SourceCard(
                    title = "YouTube Music",
                    description = "Masuk dengan akun Google untuk musik dan playlist-mu.",
                    logo = { YouTubeMusicMark() },
                    onClick = {
                        // Memilih YouTube Music langsung membuka halaman masuk Google,
                        // tidak langsung ke dalam aplikasi.
                        onChoose(BackendId.YOUTUBE_MUSIC)
                        onSignIn()
                    },
                )
            }
            Spacer(Modifier.height(10.dp))
            Box(Modifier.reveal(3)) { GuestRow { onChoose(BackendId.YOUTUBE_MUSIC) } }

            Spacer(Modifier.height(26.dp))
            Text(
                "—  Enjoy Your Music  —",
                modifier = Modifier.fillMaxWidth().reveal(4),
                color = Flame.copy(alpha = 0.75f),
                fontSize = 14.sp,
                fontStyle = FontStyle.Italic,
                letterSpacing = 3.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            )
        }

        Icon(
            Icons.Filled.MusicNote,
            contentDescription = null,
            tint = Ember.copy(alpha = 0.6f),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 26.dp, bottom = 30.dp)
                .size(34.dp),
        )
    }
}

/** Muncul pelan dari bawah, satu per satu menurut [index]. */
@Composable
private fun Modifier.reveal(index: Int): Modifier {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(140L + index * 95L)
        progress.animateTo(1f, tween(650, easing = FastOutSlowInEasing))
    }
    return this.graphicsLayer {
        alpha = progress.value
        translationY = (1f - progress.value) * 38.dp.toPx()
    }
}

// ---------------------------------------------------------------------------
// Lubang hitam
// ---------------------------------------------------------------------------

/** Satu butir debu di cakram akresi; [u] 0 di tepi dalam, 1 di tepi luar. */
private class DiskDot(val u: Float, val phase: Float, val size: Float, val bright: Float)

/** Satu bintang yang jatuh ke lubang; [f] posisi awal pada jalurnya. */
private class Star(
    val f: Float,
    val angle: Float,
    val drift: Float,
    val size: Float,
    val twinkle: Float,
    val phase: Float,
)

private fun buildDisk(): List<DiskDot> {
    val random = kotlin.random.Random(7)
    return List(430) {
        DiskDot(
            u = random.nextFloat().pow(1.5f),
            phase = random.nextFloat() * (2f * PI.toFloat()),
            size = 0.5f + random.nextFloat() * 1.15f,
            bright = 0.55f + random.nextFloat() * 0.45f,
        )
    }
}

private fun buildStars(): List<Star> {
    val random = kotlin.random.Random(41)
    return List(210) {
        Star(
            f = random.nextFloat(),
            angle = random.nextFloat() * (2f * PI.toFloat()),
            drift = 0.010f + random.nextFloat() * 0.022f,
            size = 0.4f + random.nextFloat() * 1.3f,
            twinkle = 0.8f + random.nextFloat() * 2.2f,
            phase = random.nextFloat() * 6.28f,
        )
    }
}

@Composable
private fun BlackHoleBackdrop(modifier: Modifier = Modifier) {
    // Waktu dibaca hanya saat menggambar, jadi yang diulang tiap frame hanya
    // gambarnya, bukan komposisi.
    val time = remember { mutableFloatStateOf(0f) }
    LaunchedEffect(Unit) {
        val start = withFrameNanos { it }
        while (true) {
            withFrameNanos { now -> time.floatValue = (now - start) / 1_000_000_000f }
        }
    }
    val disk = remember { buildDisk() }
    val stars = remember { buildStars() }

    Box(modifier) {
        Canvas(Modifier.fillMaxSize()) { drawBlackHole(time.floatValue, disk, stars) }
        // Memudar ke hitam di bawah, tempat isi layar mulai.
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(0f to Color.Transparent, 0.55f to Night.copy(alpha = 0.3f), 1f to Night),
            ),
        )
    }
}

private fun DrawScope.drawBlackHole(t: Float, disk: List<DiskDot>, stars: List<Star>) {
    val w = size.width
    val h = size.height
    val c = Offset(w * 0.72f, 168.dp.toPx())
    val rs = 40.dp.toPx()          // jari-jari bayangan lubang
    val rIn = rs * 1.3f            // tepi dalam cakram
    val rOut = rs * 3.5f           // tepi luar cakram
    val tilt = 0.26f               // cakram dilihat miring
    val white = Flame
    val hot = Hot

    // 1. Bintang yang jatuh spiral ke arah lubang.
    val maxD = hypot(w, h) * 0.95f
    for (s in stars) {
        val q = (s.f + t * s.drift) % 1f
        val d = maxD * (1f - q)
        val near = ((d - rs * 1.25f) / (rs * 1.6f)).coerceIn(0f, 1f)
        val far = (q / 0.08f).coerceIn(0f, 1f)
        val a = near * far * (0.35f + 0.65f * (0.5f + 0.5f * sin(t * s.twinkle + s.phase)))
        if (a <= 0.02f) continue
        val swirl = 3.1f * (1f - d / maxD).pow(2.2f)
        val ang = s.angle + swirl
        val p = Offset(c.x + d * cos(ang), c.y + d * sin(ang))
        if (p.x < -4f || p.x > w + 4f || p.y < -4f || p.y > h + 4f) continue
        drawCircle(white.copy(alpha = a * 0.9f), s.size.dp.toPx() * (0.8f + 0.7f * (1f - d / maxD)), p)
    }

    // 2. Cahaya lembut di sekitar cakram.
    drawCircle(
        brush = Brush.radialGradient(
            listOf(Ember.copy(alpha = 0.30f), Ember.copy(alpha = 0.08f), Color.Transparent),
            center = c,
            radius = rOut * 1.3f,
        ),
        radius = rOut * 1.3f,
        center = c,
    )

    // 3. Cincin cakram yang rapat, terang di sisi kanan (yang mendekat), dan
    //    busur cahaya yang dibengkokkan lubang di atas dan di bawahnya.
    val ringCount = 26
    fun rings(back: Boolean) {
        for (i in 0 until ringCount) {
            val u = i / (ringCount - 1f)
            val rad = rIn + (rOut - rIn) * u
            val a = 0.62f * (1f - u).pow(1.15f) * (0.65f + 0.35f * sin(i * 1.9f))
            drawArc(
                brush = Brush.horizontalGradient(
                    listOf(white.copy(alpha = a * 0.18f), white.copy(alpha = a)),
                    startX = c.x - rad,
                    endX = c.x + rad,
                ),
                startAngle = if (back) 180f else 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(c.x - rad, c.y - rad * tilt),
                size = Size(rad * 2f, rad * 2f * tilt),
                style = Stroke(width = 1.3.dp.toPx()),
            )
        }
    }
    fun lens(top: Boolean) {
        val n = if (top) 7 else 3
        for (j in 0 until n) {
            val r = rs * (1.04f + (if (top) 0.075f else 0.06f) * j)
            val a = (if (top) 0.85f else 0.4f) * (1f - j / n.toFloat())
            drawArc(
                brush = Brush.horizontalGradient(
                    listOf(white.copy(alpha = a * 0.25f), white.copy(alpha = a)),
                    startX = c.x - r,
                    endX = c.x + r,
                ),
                startAngle = if (top) 180f else 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(c.x - r, c.y - r),
                size = Size(r * 2f, r * 2f),
                style = Stroke(width = 1.6.dp.toPx()),
            )
        }
    }
    rings(back = true)
    lens(top = true)

    // 4. Sisi cakram di belakang lubang, dan bayangannya yang dibengkokkan ke atas.
    for (d in disk) {
        val rad = rIn + (rOut - rIn) * d.u
        val th = d.phase + t * 1.5f * (rIn / rad).pow(1.5f)
        val s = sin(th)
        if (s >= 0f) continue
        val co = cos(th)
        val fade = (1f - d.u).pow(0.8f) * (1f - d.u * d.u * d.u)
        val a = (fade * (0.5f + 0.5f * co) * d.bright + 0.04f).coerceIn(0f, 1f)
        val px = d.size.dp.toPx()
        drawCircle(white.copy(alpha = (a * 1.2f).coerceAtMost(1f)), px, Offset(c.x + rad * co, c.y + rad * s * tilt))
        val rl = rs * (1.07f + 0.5f * d.u)
        drawCircle(white.copy(alpha = (a * 1.1f).coerceAtMost(1f)), px * 0.95f, Offset(c.x + rl * co, c.y + rl * s))
    }

    // 5. Cincin foton, dan lubangnya sendiri.
    val pulse = 0.85f + 0.15f * sin(t * 1.7f)
    drawCircle(
        brush = Brush.radialGradient(
            0.60f to Color.Transparent,
            0.66f to hot.copy(alpha = 0.6f * pulse),
            1f to Color.Transparent,
            center = c,
            radius = rs * 1.65f,
        ),
        radius = rs * 1.65f,
        center = c,
    )
    drawCircle(Color.Black, radius = rs, center = c)
    drawCircle(hot.copy(alpha = 0.95f * pulse), radius = rs * 1.015f, center = c, style = Stroke(1.6.dp.toPx()))

    // 6. Sisi cakram di depan lubang, dan bayangan kedua di bawah.
    rings(back = false)
    lens(top = false)
    for (d in disk) {
        val rad = rIn + (rOut - rIn) * d.u
        val th = d.phase + t * 1.5f * (rIn / rad).pow(1.5f)
        val s = sin(th)
        if (s < 0f) continue
        val co = cos(th)
        val fade = (1f - d.u).pow(0.8f) * (1f - d.u * d.u * d.u)
        val a = (fade * (0.5f + 0.5f * co) * d.bright + 0.04f).coerceIn(0f, 1f)
        val px = d.size.dp.toPx()
        drawCircle(white.copy(alpha = (a * 1.3f).coerceAtMost(1f)), px * 1.1f, Offset(c.x + rad * co, c.y + rad * s * tilt))
        val rl = rs * (1.05f + 0.22f * d.u)
        drawCircle(white.copy(alpha = a * 0.35f), px * 0.8f, Offset(c.x + rl * co, c.y + rl * s))
    }
}

// ---------------------------------------------------------------------------
// Kartu pilihan
// ---------------------------------------------------------------------------

@Composable
private fun SourceCard(
    title: String,
    description: String,
    logo: @Composable () -> Unit,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(26.dp)
    Row(
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.linearGradient(listOf(Ember.copy(alpha = 0.22f), EmberDark.copy(alpha = 0.5f))))
            .border(1.2.dp, Brush.linearGradient(listOf(Ember.copy(alpha = 0.9f), Flame.copy(alpha = 0.25f))), shape)
            .pressable(onClick, pressedScale = 0.98f)
            .padding(horizontal = 18.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(70.dp), contentAlignment = Alignment.Center) { logo() }
        Column(Modifier.weight(1f).padding(start = 22.dp)) {
            Text(title, color = Ink, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text(description, color = Soft, fontSize = 14.sp, lineHeight = 19.sp, modifier = Modifier.padding(top = 4.dp))
        }
        Icon(Icons.Filled.ChevronRight, null, tint = Flame, modifier = Modifier.padding(start = 6.dp).size(26.dp))
    }
}

/** Tautan kecil, tanpa kotak: masuk ke aplikasi tanpa akun. */
@Composable
private fun GuestRow(onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .pressable(onClick, pressedScale = 0.97f)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        Icon(Icons.Filled.Person, null, tint = Flame, modifier = Modifier.size(16.dp))
        Text(
            "Login Tanpa Akun",
            color = Soft,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(start = 6.dp),
        )
    }
}

/** Lingkaran merah dengan tombol putar berbingkai putih: tanda YouTube Music. */
@Composable
private fun YouTubeMusicMark() {
    Canvas(Modifier.size(70.dp)) {
        val c = Offset(size.width / 2f, size.height / 2f)
        drawCircle(Color(0xFFFF0033), radius = size.minDimension / 2f, center = c)
        drawCircle(
            Color.White,
            radius = size.minDimension * 0.31f,
            center = c,
            style = Stroke(width = size.minDimension * 0.045f),
        )
        val r = size.minDimension * 0.15f
        val tri = Path().apply {
            moveTo(c.x - r * 0.7f, c.y - r)
            lineTo(c.x + r * 1.05f, c.y)
            lineTo(c.x - r * 0.7f, c.y + r)
            close()
        }
        drawPath(tri, Color.White)
    }
}

/** Dua gelombang abu-abu di dasar layar. */
@Composable
private fun Waves(modifier: Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val back = Path().apply {
            moveTo(0f, h * 0.55f)
            cubicTo(w * 0.25f, h * 0.05f, w * 0.6f, h * 0.95f, w, h * 0.2f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(
            back,
            Brush.horizontalGradient(listOf(Ember.copy(alpha = 0.22f), Flame.copy(alpha = 0.03f))),
        )
        val front = Path().apply {
            moveTo(0f, h * 0.8f)
            cubicTo(w * 0.3f, h * 0.35f, w * 0.65f, h * 1.0f, w, h * 0.5f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(
            front,
            Brush.verticalGradient(listOf(EmberDeep.copy(alpha = 0.7f), Night)),
        )
        drawPath(
            Path().apply {
                moveTo(0f, h * 0.8f)
                cubicTo(w * 0.3f, h * 0.35f, w * 0.65f, h * 1.0f, w, h * 0.5f)
            },
            Brush.horizontalGradient(listOf(Ember.copy(alpha = 0.1f), Flame.copy(alpha = 0.9f))),
            style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round),
        )
    }
}
