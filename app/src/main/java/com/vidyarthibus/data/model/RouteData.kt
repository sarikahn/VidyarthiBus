package com.vidyarthibus.data.model

object RouteData {
    val routes = listOf(
        BusRoute("R01","101","Shimoga Bus Stand to PES College",
            listOf("Shimoga Bus Stand","Court Road","Vinobanagar","PES College Gate")),
        BusRoute("R02","102","Bhadravati to SSIT College",
            listOf("Bhadravati Town","NH-13 Junction","Thirthahalli Road","SSIT Main Gate")),
        BusRoute("R03","103","Sagar to KUVEMPU University",
            listOf("Sagar Town Center","Anandapuram","Shankarghatta","KUVEMPU University")),
        BusRoute("R04","104","Thirthahalli to Govt College",
            listOf("Thirthahalli Stand","RTO Office","Agumbe Road","Govt College")),
    )

    val sharedAutoContacts = listOf(
        SharedAutoContact("A01","Raju Auto","9876543210","Shimoga Bus Stand","Shimoga to PES College"),
        SharedAutoContact("A02","Suresh Travels","9845001234","Bhadravati Town","Bhadravati to SSIT"),
        SharedAutoContact("A03","Mahesh Auto","9632587410","Court Road","Shimoga to Vinobanagar"),
        SharedAutoContact("A04","Gopi Shared Auto","8877665544","Sagar Town","Sagar to KUVEMPU"),
    )
}
