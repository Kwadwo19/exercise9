package com.example

import io.ktor.server.application.*
import io.ktor.server.http.content.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*


data class Stock(val symbol: String, val price: Double)

fun Application.configureRouting() {

    routing {


        get("/") {
            call.respondText("Server is online at Lehman College.")
        }


        get("/greet/{name}") {
            val name = call.parameters["name"] ?: "Guest"
            call.respondText("Hello, Kwadwo! Welcome to CMP 269.")
        }


        get("/grade/{studentId}") {

            val grades = mapOf(
                "123" to 95,
                "456" to 82
            )

            val studentId = call.parameters["studentId"]
            val grade = studentId?.let { grades[it] }

            if (grade != null) {
                call.respondText("Student ID: 123, Grade: 95")
            } else {
                call.respond(HttpStatusCode.NotFound, "Student not found")
            }
        }


        staticResources("/static", "static")


        get("/api/stock/{symbol}") {
            val symbol = call.parameters["symbol"] ?: "UNKNOWN"
            val stock = Stock(symbol, 150.25)
            call.respond(stock)
        }
    }
}
