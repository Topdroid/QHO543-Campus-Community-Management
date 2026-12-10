enum class EventStatus { Upcoming, Completed, Cancelled }
enum class ReservationStatus(val label: String) { Active("Active"), Completed("Completed"), UserCancelled("User Cancelled"), EventCancelled("Event Cancelled") }
data class Student(val id:String,val name:String,val course:String,val email:String,val username:String,val password:String)
data class Administrator(val username:String,val password:String,val role:String="Administrator")
data class Event(val id:String,var title:String,var category:String,var organiser:String,var date:java.time.LocalDate,var time:java.time.LocalTime,var location:String,var capacity:Int,var status:EventStatus)
data class Reservation(val id:String,val studentId:String,val eventId:String,var status:ReservationStatus)
