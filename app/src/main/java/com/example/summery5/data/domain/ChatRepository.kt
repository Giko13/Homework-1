package com.example.summery5.domain
import com.example.summery5.data.ChatItem
import com.example.summery5.data.MessageType
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import javax.inject.Inject

class ChatRepository @Inject constructor(
    private val moshi: Moshi
) {

    private val jsonString = """
[
  {
    "id": 1,
    "image": "https://i.ibb.co/X8d6H0x/placeholder-avatar-1.png",
    "owner": "გრიშა ონიანი",
    "last_message": ""თავის ტერიტორიას ბომბავდა",
    "last_active": "4:20 PM",
    "unread_messages": 3,
    "is_typing": false,
    "last_message_type": "text"
  },
  {
    "id": 2,
    "image": null,
    "owner": "ხეები ცალსარბზე",
    "last_message": "შემოვაჯამე",
    "last_active": "3:00 AM",
    "unread_messages": 0,
    "is_typing": true,
    "last_message_type": "voice"
  },
  {
    "id": 3,
    "image": "https://i.ibb.co/3sS0qN6/placeholder-avatar-2.png",
    "owner": "ჯემალ კაკაურიძე",
    "last_message": "შემოგევლე",
    "last_active": "1:00 PM",
    "unread_messages": 0,
    "is_typing": false,
    "last_message_type": "file"
  },
  {
    "id": 4,
    "image": "",
    "owner": "გურამ ჯინორია",
    "last_message": "ცოცხალი ვარ მა რა ვარ შე.. როდის იყო კვტარი ტელეფონზე ლაპარაკობდა",
    "last_active": "1:00 PM",
    "unread_messages": 1,
    "is_typing": false,
    "last_message_type": "text"
  }
]
    """.trimIndent()

    fun getChatItems(): List<ChatItem> {
        return try {
            val listType = Types.newParameterizedType(List::class.java, ChatItem::class.java)
            val adapter = moshi.adapter<List<ChatItem>>(listType)
            adapter.fromJson(jsonString) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
}