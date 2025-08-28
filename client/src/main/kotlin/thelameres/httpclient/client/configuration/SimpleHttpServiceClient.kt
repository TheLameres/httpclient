package thelameres.httpclient.client.configuration

import org.springframework.web.service.registry.HttpServiceClient
import thelameres.httpclient.api.service.SimpleHttpService

@HttpServiceClient("test")
interface SimpleHttpServiceClient: SimpleHttpService