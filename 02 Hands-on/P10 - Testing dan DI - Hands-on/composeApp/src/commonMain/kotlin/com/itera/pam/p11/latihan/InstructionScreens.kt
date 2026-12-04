
package com.itera.pam.p11.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Hands-on Pertemuan 11 berfokus pada unit testing.
// Pengujian sebenarnya dilakukan pada file di folder commonTest.
// Layar berikut hanya memberikan petunjuk pengerjaan.

@Composable
fun Handson1Screen() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Hands-on 1: Unit Test Dasar — Counter")
        Text(
            "Buka: composeApp/src/commonTest/kotlin/.../p11/latihan/CounterTest.kt"
        )
        Text(
            "Lengkapi 3 TODO menggunakan pola Arrange-Act-Assert, " +
                    "kemudian jalankan test melalui IDE atau perintah " +
                    "./gradlew :composeApp:desktopTest."
        )
    }
}

@Composable
fun Handson2Screen() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Hands-on 2: Test Double — Fake ClockProvider")
        Text(
            "Buka: composeApp/src/commonTest/kotlin/.../p11/latihan/SessionLoggerTest.kt"
        )
        Text(
            "Lengkapi class FakeClockProvider dengan mendelegasikan " +
                    "pengaturan waktu ke TestTimeSource. Setelah itu, " +
                    "lengkapi test dan jalankan pengujiannya."
        )
    }
}

@Composable
fun Handson3Screen() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Hands-on 3: Koin DI Module")
        Text(
            "Buka: composeApp/src/commonTest/kotlin/.../p11/latihan/KoinModuleTest.kt"
        )
        Text(
            "Lengkapi property menggunakan by inject<T>() dan " +
                    "panggil startKoin(...) di dalam setup(). " +
                    "Kemudian jalankan test."
        )
    }
}
