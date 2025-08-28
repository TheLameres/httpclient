package thelameres.httpclient.client

import org.springframework.stereotype.Service
import thelameres.httpclient.api.dto.SimpleDto
import thelameres.httpclient.api.service.SimpleHttpService

interface SimpleService {
    fun get(): SimpleDto
}

@Service
class SimpleServiceImpl(private val service: SimpleHttpService): SimpleService {
    override fun get(): SimpleDto = service.get()
}