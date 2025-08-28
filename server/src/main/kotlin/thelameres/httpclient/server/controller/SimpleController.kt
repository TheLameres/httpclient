package thelameres.httpclient.server.controller

import org.springframework.web.bind.annotation.RestController
import thelameres.httpclient.api.dto.SimpleDto
import thelameres.httpclient.api.service.SimpleHttpService

@RestController
class SimpleController: SimpleHttpService {
    override fun get(): SimpleDto =  SimpleDto("Hello World")

}