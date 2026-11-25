package upca.example.mynews.helpers

import androidx.room3.ColumnTypeConverter
import java.net.URLDecoder
import java.net.URLEncoder
import java.text.SimpleDateFormat
import java.util.Date

fun String.dateFromServer() : Date? {
    //2026-10-19T16:32:47Z
    val formatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'")
    return formatter.parse(this)
}

fun String.encodeURL() : String{
    return URLEncoder.encode(this, "utf-8")
}

fun String.decodeURL() : String{
    return URLDecoder.decode(this, "utf-8")
}

fun Date.toShortDateTime() : String {
    val formatter = SimpleDateFormat("dd/MM/yyyy HH:mm")
    return formatter.format(this)
}


object Converters {
    @ColumnTypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @ColumnTypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }
}