fun main() {
    val store = Store()
    try {
        AdminMenu(store).run()
    } catch (e: EndOfInput) {
        println("\nInput closed. Goodbye.")
    }
}
