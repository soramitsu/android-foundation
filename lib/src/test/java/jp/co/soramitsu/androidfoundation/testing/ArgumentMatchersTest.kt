package jp.co.soramitsu.androidfoundation.testing

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify

class ArgumentMatchersTest {
    interface Listener {
        fun onEvent(topic: String, value: String)
    }

    @Test
    fun nonNullMatchersRegisterOnlyOneArgumentEach() {
        val listener = mock(Listener::class.java)
        listener.onEvent("status", "ready")
        listener.onEvent("other", "ignored")

        verify(listener).onEvent(eqNonNull("status"), anyNonNull())
    }
}
