import java.text.SimpleDateFormat
import java.util.*

actual fun platformDate(): String {
    val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    return formatter.format(Date())
}