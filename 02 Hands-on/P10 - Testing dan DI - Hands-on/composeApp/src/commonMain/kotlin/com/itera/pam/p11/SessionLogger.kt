
package com.itera.pam.p11

import kotlin.time.Duration
import kotlin.time.TimeMark

// Mencatat berapa lama satu sesi berlangsung menggunakan ClockProvider.
// ClockProvider diberikan melalui constructor agar waktu dapat diuji
// menggunakan waktu palsu (FakeClockProvider).

class SessionLogger(
    private val clock: ClockProvider
) {

    private var startMark: TimeMark? = null

    // Memulai sesi dan mencatat waktu awal
    fun startSession() {
        startMark = clock.markNow()
    }

    // Mengakhiri sesi dan menghitung durasinya
    fun endSession(): Duration {
        val start = startMark
            ?: error("Sesi belum dimulai — panggil startSession() dulu")

        return start.elapsedNow()
    }
}
