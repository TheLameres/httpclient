package thelameres.httpclient.client

import org.slf4j.LoggerFactory
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ClientApplication(private val simpleService: SimpleService): ApplicationRunner {

    private val log = LoggerFactory.getLogger(ClientApplication::class.java)

    override fun run(args: ApplicationArguments) {
        try {
            log.info("Starting client application")

            val simpleDto = simpleService.get()

            log.info(simpleDto.toString())

        } catch (e: Exception) {
            log.error("Error during client application", e)
        }
    }

}

fun main(args: Array<String>) {
    runApplication<ClientApplication>(*args)
}