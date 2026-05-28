package com.skif.app.data.mapper

import com.skif.app.data.local.entity.UserEntity
import com.skif.app.data.models.response.*
import org.junit.Assert.assertEquals
import org.junit.Test

class UserMapperTest {

    private val testUser = User(
        name = Name(title = "Mr", first = "John", last = "Doe"),
        location = Location(
            street = Street(number = 42, name = "Main St"),
            city = "Springfield",
            state = "IL",
            country = "USA",
            postcode = "62704",
            coordinates = Coordinates(latitude = "39.7817", longitude = "-89.6501"),
            timezone = Timezone(offset = "-6:00", description = "Central Time")
        ),
        email = "john.doe@example.com",
        login = Login(
            uuid = "abc-123",
            username = "johndoe",
            password = "secret",
            salt = "salt",
            md5 = "md5",
            sha1 = "sha1",
            sha256 = "sha256"
        ),
        dob = Dob(date = "1990-05-15T10:30:00.000Z", age = 36),
        phone = "+1-555-0100",
        picture = Picture(
            large = "https://example.com/large.jpg",
            medium = "https://example.com/medium.jpg",
            thumbnail = "https://example.com/thumb.jpg"
        )
    )

    private val testEntity = UserEntity(
        id = "abc-123",
        name = "John",
        surname = "Doe",
        imageUrl = "https://example.com/large.jpg",
        email = "john.doe@example.com",
        phone = "+1-555-0100",
        address = "42 Main St, Springfield",
        birthday = "1990-05-15",
        country = "USA"
    )

    @Test
    fun `User toEntity maps all fields correctly`() {
        val entity = testUser.toEntity()

        assertEquals("abc-123", entity.id)
        assertEquals("John", entity.name)
        assertEquals("Doe", entity.surname)
        assertEquals("https://example.com/large.jpg", entity.imageUrl)
        assertEquals("john.doe@example.com", entity.email)
        assertEquals("+1-555-0100", entity.phone)
        assertEquals("42 Main St, Springfield", entity.address)
        assertEquals("1990-05-15", entity.birthday)
        assertEquals("USA", entity.country)
    }

    @Test
    fun `User toEntity formats address as number street city`() {
        val entity = testUser.toEntity()
        assertEquals("42 Main St, Springfield", entity.address)
    }

    @Test
    fun `User toEntity strips time from birthday`() {
        val entity = testUser.toEntity()
        assertEquals("1990-05-15", entity.birthday)
    }

    @Test
    fun `UserEntity toHomeModel maps id name surname imageUrl`() {
        val homeModel = testEntity.toHomeModel()

        assertEquals("abc-123", homeModel.id)
        assertEquals("John", homeModel.name)
        assertEquals("Doe", homeModel.surname)
        assertEquals("https://example.com/large.jpg", homeModel.imageUrl)
    }

    @Test
    fun `UserEntity toDetailModel maps all detail fields`() {
        val detailModel = testEntity.toDetailModel()

        assertEquals("John", detailModel.name)
        assertEquals("Doe", detailModel.surname)
        assertEquals("https://example.com/large.jpg", detailModel.imageUrl)
        assertEquals("john.doe@example.com", detailModel.email)
        assertEquals("+1-555-0100", detailModel.phone)
        assertEquals("42 Main St, Springfield", detailModel.address)
        assertEquals("1990-05-15", detailModel.birthday)
        assertEquals("USA", detailModel.country)
    }
}
