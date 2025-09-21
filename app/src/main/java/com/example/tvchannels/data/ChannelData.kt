package com.example.tvchannels.data

data class Channel(
    val number: Int,
    val name: String,
    val youtubeVideoId: String,
    val description: String = ""
)

object ChannelRepository {
    private val channels = mapOf(
        101 to Channel(101, "Aaj Tak Live 1", "Nq2wYlWFucg", "Hindi News Channel"),
        102 to Channel(102, "Aaj Tak Live 2", "iHFzNXrztSM", "Hindi News Channel"),
        103 to Channel(103, "Aaj Tak Live 3", "TFF0OJVWUKY", "Hindi News Channel"),
        104 to Channel(104, "CNBC", "hTxd7sjzBOY", "Hindi News Channel"),
        105 to Channel(105, "Zee Business", "2h8zr9nlDd8", "Hindi News Channel"),
        106 to Channel(106, "GNT TV", "48XByVquIy4", "Hindi News Channel"),
        107 to Channel(107, "DD News Live", "ft_IQxMBshs", "Hindi News Channel"),
        108 to Channel(108, "CNN News18 Live", "wwN_3PuW7_E", "English News Channel"),
        109 to Channel(109, "India TV", "e1FIApIafWE", "English News Channel"),
        110 to Channel(110, "First Post", "psDhMQ-AQLE", "English News Channel")
    )

    fun getChannel(number: Int): Channel? = channels[number]
    
    fun getAllChannels(): List<Channel> = channels.values.sortedBy { it.number }
    
    fun getChannelRange(start: Int, end: Int): List<Channel> {
        return (start..end).mapNotNull { getChannel(it) }
    }
    
    fun searchChannels(query: String): List<Channel> {
        return channels.values.filter { 
            it.name.contains(query, ignoreCase = true) || 
            it.description.contains(query, ignoreCase = true)
        }
    }
}
