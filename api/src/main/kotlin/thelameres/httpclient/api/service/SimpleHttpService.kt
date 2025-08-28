package thelameres.httpclient.api.service

import org.springframework.web.service.annotation.GetExchange
import org.springframework.web.service.annotation.HttpExchange
import thelameres.httpclient.api.dto.SimpleDto

@HttpExchange("/api/")
interface SimpleHttpService {
    @GetExchange
    fun get(): SimpleDto
}