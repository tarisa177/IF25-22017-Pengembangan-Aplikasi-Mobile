
package com.itera.pam.p11

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Kelas produksi kecil yang digunakan sebagai unit
// untuk pengujian pada Hands-on Pertemuan 11.

class Counter {

    private val _value = MutableStateFlow(0)

    val value: StateFlow<Int> = _value.asStateFlow()

    // Menambah nilai counter
    fun increment() {
        _value.value += 1
    }

    // Mengurangi nilai counter, tetapi tidak boleh kurang dari 0
    fun decrement() {
        if (_value.value > 0) {
            _value.value -= 1
        }
    }

    // Mengembalikan nilai counter menjadi 0
    fun reset() {
        _value.value = 0
    }
}
