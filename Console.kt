fun ask(prompt:String):String { print("$prompt: "); return readlnOrNull()?.trim() ?: throw EndOfInput() }
class EndOfInput:RuntimeException()
fun attempt(action:()->Unit){try{action()}catch(e:EndOfInput){throw e}catch(e:Exception){println("Error: ${e.message}")}}
fun showEvent(store:Store,e:Event){println("${e.id} | ${e.title} | ${e.category} | ${e.organiser} | ${e.date} ${e.time} | ${e.location} | Maximum: ${e.capacity} | Reservations: ${store.occupied(e)} | Remaining: ${store.remaining(e)} | Status: ${store.displayStatus(e)}")}
fun showEvents(store:Store,events:List<Event>){if(events.isEmpty())println("No matching events.") else events.forEach{showEvent(store,it)}}
