fun main() {
    val store = Store()
    try {
        StudentMenu(store).run()
    } catch (e: EndOfInput) {
        println("\nInput closed. Goodbye.")
    }
}
