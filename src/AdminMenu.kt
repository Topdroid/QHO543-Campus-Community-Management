import java.time.LocalDate
import java.time.LocalTime
class AdminMenu(private val store:Store){
    private fun view(){println("1. All  2. Upcoming  3. Completed  4. Cancelled");val choice=ask("Filter");val events=when(choice){"1"->store.events;"2"->store.events.filter{it.status==EventStatus.Upcoming};"3"->store.events.filter{it.status==EventStatus.Completed};"4"->store.events.filter{it.status==EventStatus.Cancelled};else->error("Invalid filter.")};showEvents(store,events)}
    private fun edit(){
        println("1. Add event  2. Modify event");val choice=ask("Choice")
        require(choice=="1"||choice=="2"){"Invalid option."}
        val old=if(choice=="2"){showEvents(store,store.events);store.event(ask("Event ID"))?:error("Event not found.")}else null
        fun field(label:String,previous:String?=null):String {val value=ask(if(previous!=null)"$label [$previous]" else label).ifBlank{previous?:""};require(value.isNotBlank()){ "$label is required." };return value}
        val title=field("Title",old?.title);val category=field("Category",old?.category);val organiser=field("Organiser",old?.organiser)
        val date=LocalDate.parse(field("Date (YYYY-MM-DD)",old?.date?.toString()));val time=LocalTime.parse(field("Time (HH:MM)",old?.time?.toString()));val location=field("Location",old?.location)
        val capacity=field("Maximum capacity",old?.capacity?.toString()).toInt();require(capacity>0 && (old==null||capacity>=store.occupied(old))){"Capacity must be positive and not below existing occupied places."}
        if(old==null){val e=Event(store.nextEventId(),title,category,organiser,date,time,location,capacity,EventStatus.Upcoming);store.add(e);println("Created ${e.id}.")}
        else{old.title=title;old.category=category;old.organiser=organiser;old.date=date;old.time=time;old.location=location;old.capacity=capacity;println("Updated ${old.id}.")}
    }
    private fun cancel(){showEvents(store,store.events.filter{it.status==EventStatus.Upcoming});val e=store.event(ask("Event ID"))?:error("Event not found.");if(ask("Confirm cancellation (yes/no)").equals("yes",true)){store.cancelEvent(e);println("Event cancelled; affected active reservations updated.")}else println("No changes made.")}
    fun run(){while(true){println("\nADMINISTRATOR MENU\n1. View events\n2. Add or modify events\n3. Cancel event\n0. Back");when(ask("Choice")){"1"->attempt{view()};"2"->attempt{edit()};"3"->attempt{cancel()};"0"->return;else->println("Invalid choice.")}}}
}
