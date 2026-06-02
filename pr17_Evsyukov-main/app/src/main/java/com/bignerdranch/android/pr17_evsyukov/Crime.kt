package com.bignerdranch.android.pr17_evsyukov

import java.util.UUID
import java.util.Date

class Crime {
    val id: UUID = UUID.randomUUID()
    var title: String = ""
    var date: Date = Date()
    var isSolved: Boolean = false
}