
// Hands-on 2: Custom Exception & Exception Hierarchy

// TODO 1: Membuat custom exception
class InsufficientBalanceException(message: String) : Exception(message)

class BankAccount(private val owner: String, startBalance: Double) {
    var balance: Double = startBalance
        private set

    fun deposit(amount: Double) {
        require(amount > 0) { "Jumlah deposit harus lebih besar dari 0" }
        balance += amount
    }

    fun withdraw(amount: Double) {
        require(amount > 0) { "Jumlah penarikan harus lebih besar dari 0" }

        // TODO 2: Memeriksa saldo
        if (amount > balance) {
            throw InsufficientBalanceException(
                "Penarikan gagal untuk $owner: saldo Rp$balance tidak mencukupi untuk menarik Rp$amount"
            )
        }

        // TODO 3: Mengurangi saldo
        balance -= amount
    }
}

fun main() {
    val account = BankAccount("Andi", 100_000.0)

    account.deposit(50_000.0)
    println("Saldo setelah deposit: ${account.balance}")

    // TODO 4: Menangani custom exception
    try {
        account.withdraw(500_000.0)
    } catch (e: InsufficientBalanceException) {
        println("Error: ${e.message}")
    }

    account.withdraw(30_000.0)
    println("Saldo akhir: ${account.balance}")

    // Tambahan: Contoh pembagian dengan nol
    println("\n--- Contoh ArithmeticException ---")

    try {
        val hasil = 10 / 0
        println("Hasil pembagian: $hasil")
    } catch (e: ArithmeticException) {
        println("Error: Tidak bisa membagi angka dengan nol!")
    }
}
