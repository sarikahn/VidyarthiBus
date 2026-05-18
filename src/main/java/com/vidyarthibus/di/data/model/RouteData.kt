package com.vidyarthibus.data.model

object RouteData {
    val routes = listOf(
        BusRoute("R01","101","Shimoga Bus Stand → PES College",
            listOf("Shimoga Bus Stand","Court Road","Vinobanagar","PES College Gate")),
        BusRoute("R02","102","Bhadravati → SSIT College",
            listOf("Bhadravati Town","NH-13 Junction","Thirthahalli Road","SSIT Main Gate")),
        BusRoute("R03","103","Sagar → KUVEMPU University",
            listOf("Sagar Town Center","Anandapuram","Shankarghatta","KUVEMPU University")),
        BusRoute("R04","104","Thirthahalli → Govt First Grade College",
            listOf("Thirthahalli Stand","RTO Office","Agumbe Road","Govt College")),
    )

    val sharedAutoContacts = listOf(
        SharedAutoContact("A01","Raju Auto","9876543210","Shimoga Bus Stand","Shimoga → PES College"),
        SharedAutoContact("A02","Suresh Travels","9845001234","Bhadravati Town","Bhadravati → SSIT"),
        SharedAutoContact("A03","Mahesh Auto","9632587410","Court Road","Shimoga → Vinobanagar"),
        SharedAutoContact("A04","Gopi Shared Auto","8877665544","Sagar Town","Sagar → KUVEMPU"),
    )
}