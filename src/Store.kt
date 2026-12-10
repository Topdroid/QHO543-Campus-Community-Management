import java.time.LocalDate
import java.time.LocalTime
class Store {
    val students = listOf(
        Student("S001","Aisha Khan","Computing","aisha.khan@student.ac.uk","aisha","Student123"),
        Student("S002","Daniel Green","Business Management","daniel.green@student.ac.uk","daniel","Student123"),
        Student("S003","Maya Patel","Cyber Security","maya.patel@student.ac.uk","maya","Student123"),
        Student("S004","Omar Hassan","Software Engineering","omar.hassan@student.ac.uk","omar","Student123"),
        Student("S005","Emily Carter","Psychology","emily.carter@student.ac.uk","emily","Student123"),
        Student("S006","Lucas Martin","Digital Marketing","lucas.martin@student.ac.uk","lucas","Student123"))
    val administrator = Administrator("admin","Admin123")
    private fun event(id:String,title:String,category:String,organiser:String,day:Int,time:String,location:String,capacity:Int,status:EventStatus) = Event(id,title,category,organiser,LocalDate.of(2026,10,day),LocalTime.parse(time),location,capacity,status)
    private val eventList = mutableListOf(
        event("E001","Python Coding Workshop","Academic","Helen Moore",14,"14:00","Computing Lab B12",6,EventStatus.Upcoming),
        event("E002","Five-a-Side Football","Sports","Alex Turner",16,"17:00","Sports Hall",4,EventStatus.Upcoming),
        event("E003","Careers in Technology","Careers","Rachel Adams",20,"13:00","Lecture Hall 2",6,EventStatus.Upcoming),
        event("E004","Student Wellbeing Workshop","Wellbeing","Sarah Lewis",5,"11:00","Room C05",5,EventStatus.Completed),
        event("E005","Community Volunteering Day","Volunteering","James Wilson",2,"09:00","Community Hub",6,EventStatus.Completed),
        event("E006","International Students Social","Social","Maria Costa",18,"18:00","Student Union",5,EventStatus.Cancelled))
    private val reservationList = mutableListOf(
        Reservation("R001","S001","E001",ReservationStatus.Active),Reservation("R002","S002","E001",ReservationStatus.Active),Reservation("R003","S003","E001",ReservationStatus.UserCancelled),
        Reservation("R004","S001","E002",ReservationStatus.Active),Reservation("R005","S002","E002",ReservationStatus.Active),Reservation("R006","S004","E002",ReservationStatus.Active),Reservation("R007","S005","E002",ReservationStatus.Active),
        Reservation("R008","S006","E003",ReservationStatus.Active),Reservation("R009","S001","E004",ReservationStatus.Completed),Reservation("R010","S003","E004",ReservationStatus.Completed),Reservation("R011","S004","E005",ReservationStatus.Completed),Reservation("R012","S005","E005",ReservationStatus.UserCancelled),Reservation("R013","S002","E006",ReservationStatus.EventCancelled),Reservation("R014","S006","E006",ReservationStatus.EventCancelled))
    val events:List<Event> get() = eventList.toList()
    val reservations:List<Reservation> get() = reservationList.toList()
    fun student(id:String)=students.find{it.id.equals(id,true)}
    fun event(id:String)=events.find{it.id.equals(id,true)}
    fun occupied(e:Event)=reservations.count{it.eventId==e.id && it.status in listOf(ReservationStatus.Active,ReservationStatus.Completed)}
    fun remaining(e:Event)=e.capacity-occupied(e)
    fun displayStatus(e:Event)=if(e.status==EventStatus.Upcoming && remaining(e)==0) "Full" else e.status.name
    fun nextEventId()="E%03d".format((events.maxOfOrNull{it.id.drop(1).toInt()}?:0)+1)
    fun add(e:Event){eventList.add(e)}
    fun reserve(s:Student,e:Event):Reservation {
        require(e.status==EventStatus.Upcoming){"Event is not upcoming."}
        require(reservations.none{it.studentId==s.id && it.eventId==e.id && it.status==ReservationStatus.Active}){"Duplicate reservation."}
        require(remaining(e)>0){"Event is full."}
        val r=Reservation("R%03d".format((reservations.maxOfOrNull{it.id.drop(1).toInt()}?:0)+1),s.id,e.id,ReservationStatus.Active)
        reservationList.add(r); return r
    }
    fun cancelReservation(s:Student,id:String){
        val r=reservations.find{it.id.equals(id,true)&&it.studentId==s.id} ?: error("Reservation not found.")
        require(r.status==ReservationStatus.Active && event(r.eventId)?.status==EventStatus.Upcoming){"Reservation cannot be cancelled."}
        r.status=ReservationStatus.UserCancelled
    }
    fun cancelEvent(e:Event){
        require(e.status==EventStatus.Upcoming){"Only upcoming events can be cancelled."}
        e.status=EventStatus.Cancelled
        reservations.filter{it.eventId==e.id&&it.status==ReservationStatus.Active}.forEach{it.status=ReservationStatus.EventCancelled}
    }
}
