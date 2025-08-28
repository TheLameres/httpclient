package thelameres.httpclient.client.configuration

import org.springframework.context.annotation.Configuration
import org.springframework.web.service.registry.ImportHttpServices
import thelameres.httpclient.api.service.SimpleHttpService


@Configuration
@ImportHttpServices(value = [SimpleHttpService::class], group = "test")
class HttpConfiguration