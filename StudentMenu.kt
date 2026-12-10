class StudentMenu(private val store:Store){
    private fun student()=store.student(ask("Student ID")) ?: error("Student not found.")
    private fun search(){
        println("1. All events  2. Title  3. Category  4. Organiser  5. Date (YYYY-MM-DD)")
        val choice=ask("Search option")
        val matches=if(choice=="1")store.events else {
            require(choice in listOf("2","3","4","5")){"Invalid option."}
            val q=ask("Search value"); require(q.isNotBlank()){ "Enter a search value." }
            store.events.filter{when(choice){"2"->it.title.contains(q,true);"3"->it.category.contains(q,true);"4"->it.organiser.contains(q,true);else->it.date.toString()==q}}
        }
        showEvents(store,matches)
        val id=ask("Select event ID for details (blank to return)")
        if(id.isNotBlank()) showEvent(store,matches.find{it.id.equals(id,true)}?:error("Event not in results."))
    }
    private fun reserve(){
        val s=student(); showEvents(store,store.events)
        val e=store.event(ask("Event ID"))?:error("Event not found.")
        val r=store.reserve(s,e)
        println("""******************************
CAMPUS COMMUNITY
EVENT RESERVATION
Student: ${s.name}
Student ID: ${s.id}
Event: ${e.title}
Category: ${e.category}
Date: ${e.date}
Time: ${e.time}
Location: ${e.location}
Reservation ID: ${r.id}
******************************""")
    }
    private fun history(){
        val s=student(); val records=store.reservations.filter{it.studentId==s.id}
        if(records.isEmpty())println("No reservations.")
        records.forEach{println("${it.id} | ${store.event(it.eventId)?.title} | ${it.status.label}")}
        val id=ask("Reservation ID to cancel (blank to return)")
        if(id.isNotBlank()){store.cancelReservation(s,id);println("Reservation cancelled.")}
    }
    fun run(){while(true){println("\nSTUDENT MENU\n1. View and search events\n2. Make reservation\n3. View and cancel reservations\n0. Back");when(ask("Choice")){"1"->attempt{search()};"2"->attempt{reserve()};"3"->attempt{history()};"0"->return;else->println("Invalid choice.")}}}
}
