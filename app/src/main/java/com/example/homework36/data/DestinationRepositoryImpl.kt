package com.example.homework36.data
import com.example.homework36.domain.model.Destination
import com.example.homework36.domain.repository.DestinationRepository

class DestinationRepositoryImpl : DestinationRepository {
    override suspend fun getDestinations(): List<Destination> {
        return listOf(
            Destination(1, "Natural walk to the top", "Barcelona", 120, 5, "https://picsum.photos/seed/tour1/800/1200", "2500"),
            Destination(2, "Old city exploration", "Tbilisi", 90, 4, "https://picsum.photos/seed/tour2/800/1200", "1800"),
            Destination(3, "Romantic city walk", "Paris", 200, 5, "https://picsum.photos/seed/tour3/800/1200", "3200"),
            Destination(4, "Historic streets tour", "Rome", 150, 4, "https://picsum.photos/seed/tour4/800/1200", "2100"),
            Destination(5, "Urban lifestyle journey", "London", 230, 5, "https://picsum.photos/seed/tour5/800/1200", "4100"),
            Destination(6, "Modern culture walk", "Berlin", 110, 4, "https://picsum.photos/seed/tour6/800/1200", "1700"),
            Destination(7, "Canals & bikes tour", "Amsterdam", 160, 5, "https://picsum.photos/seed/tour7/800/1200", "2600"),
            Destination(8, "Medieval city escape", "Prague", 80, 4, "https://picsum.photos/seed/tour8/800/1200", "1400"),
            Destination(9, "Classic architecture walk", "Vienna", 130, 4, "https://picsum.photos/seed/tour9/800/1200", "1550"),
            Destination(10, "Sunny capital tour", "Madrid", 140, 5, "https://picsum.photos/seed/tour10/800/1200", "2400"),
            Destination(11, "Coastal city vibes", "Lisbon", 115, 4, "https://picsum.photos/seed/tour11/800/1200", "1950"),
            Destination(12, "Ancient history walk", "Athens", 125, 4, "https://picsum.photos/seed/tour12/800/1200", "2050"),
            Destination(13, "East meets West tour", "Istanbul", 150, 5, "https://picsum.photos/seed/tour13/800/1200", "3700"),
            Destination(14, "Seaside nature walk", "Batumi", 60, 4, "https://picsum.photos/seed/tour14/800/1200", "980"),
            Destination(15, "Green city discovery", "Kutaisi", 55, 3, "https://picsum.photos/seed/tour15/800/1200", "760")
        )
    }
}