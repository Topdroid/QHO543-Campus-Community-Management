fun main(args:Array<String>){
    val store=Store();val student=StudentMenu(store);val admin=AdminMenu(store)
    try{
        when(args.firstOrNull()){ "memberA"->{student.run();return};"memberB"->{admin.run();return} }
        while(true){println("\nCAMPUS COMMUNITY MANAGEMENT SYSTEM\n1. Student\n2. Administrator\n0. Exit");when(ask("Choice")){"1"->student.run();"2"->admin.run();"0"->return;else->println("Invalid choice.")}}
    }catch(e:EndOfInput){println("\nInput closed. Goodbye.")}
}
