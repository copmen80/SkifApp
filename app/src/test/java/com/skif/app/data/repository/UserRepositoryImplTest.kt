package com.skif.app.data.repository

import com.skif.app.data.api.service.UserService
import com.skif.app.data.local.dao.UserDao
import com.skif.app.data.local.entity.UserEntity
import com.skif.app.data.models.response.*
import com.skif.app.util.network.AppError
import com.skif.app.util.network.DataResult
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class UserRepositoryImplTest {

    private lateinit var userService: UserService
    private lateinit var userDao: UserDao
    private lateinit var repository: UserRepositoryImpl

    private val testEntity = UserEntity(
        id = "uuid-1",
        name = "Jane",
        surname = "Smith",
        imageUrl = "https://example.com/photo.jpg",
        email = "jane@example.com",
        phone = "+1-555-0101",
        address = "10 Oak Ave, Portland",
        birthday = "1985-03-20",
        country = "Canada"
    )

    private val testApiUser = User(
        name = Name(title = "Ms", first = "Jane", last = "Smith"),
        location = Location(
            street = Street(number = 10, name = "Oak Ave"),
            city = "Portland",
            state = "OR",
            country = "Canada",
            postcode = "97201",
            coordinates = Coordinates(latitude = "45.5", longitude = "-122.6"),
            timezone = Timezone(offset = "-8:00", description = "Pacific Time")
        ),
        email = "jane@example.com",
        login = Login(
            uuid = "uuid-1",
            username = "janesmith",
            password = "pass",
            salt = "s",
            md5 = "m",
            sha1 = "s1",
            sha256 = "s256"
        ),
        dob = Dob(date = "1985-03-20T08:00:00.000Z", age = 41),
        phone = "+1-555-0101",
        picture = Picture(
            large = "https://example.com/photo.jpg",
            medium = "https://example.com/med.jpg",
            thumbnail = "https://example.com/thumb.jpg"
        )
    )

    @Before
    fun setup() {
        userService = mockk()
        userDao = mockk(relaxed = true)
        repository = UserRepositoryImpl(userService, userDao)
    }

    // --- getUsers ---

    @Test
    fun `getUsers returns cached data when local DB is not empty`() = runTest {
        coEvery { userDao.getAllUsers() } returns listOf(testEntity)

        val result = repository.getUsers()

        assertTrue(result is DataResult.Success)
        val users = (result as DataResult.Success).data
        assertEquals(1, users.size)
        assertEquals("Jane", users[0].name)
        assertEquals("Smith", users[0].surname)

        coVerify(exactly = 0) { userService.getUsers(any()) }
    }

    @Test
    fun `getUsers fetches from API and caches when local DB is empty`() = runTest {
        coEvery { userDao.getAllUsers() } returns emptyList()
        coEvery { userService.getUsers(any()) } returns UsersResponse(
            results = listOf(testApiUser),
            info = Info(seed = "s", results = 1, page = 1, version = "1.4")
        )

        val result = repository.getUsers()

        assertTrue(result is DataResult.Success)
        val users = (result as DataResult.Success).data
        assertEquals(1, users.size)
        assertEquals("Jane", users[0].name)

        coVerify(exactly = 1) { userDao.insertUsers(any()) }
    }

    @Test
    fun `getUsers returns Failure when API throws`() = runTest {
        coEvery { userDao.getAllUsers() } returns emptyList()
        coEvery { userService.getUsers(any()) } throws java.net.UnknownHostException()

        val result = repository.getUsers()

        assertTrue(result is DataResult.Failure)
        assertEquals(AppError.Network.NoInternet, (result as DataResult.Failure).error)
    }

    // --- getUserById ---

    @Test
    fun `getUserById returns Success when user exists in DB`() = runTest {
        coEvery { userDao.getUserById("uuid-1") } returns testEntity

        val result = repository.getUserById("uuid-1")

        assertTrue(result is DataResult.Success)
        val user = (result as DataResult.Success).data
        assertEquals("Jane", user.name)
        assertEquals("jane@example.com", user.email)
        assertEquals("Canada", user.country)
    }

    @Test
    fun `getUserById returns Failure when user not found`() = runTest {
        coEvery { userDao.getUserById("unknown") } returns null

        val result = repository.getUserById("unknown")

        assertTrue(result is DataResult.Failure)
        val error = (result as DataResult.Failure).error
        assertTrue(error is AppError.Unexpected)
    }
}
