# Spring HTTP Interface
###### _Le Roi est mort, vive le Roi! (фр. Король умер, да здравствует король!)_

##### Пример приложения с Spring Http Interface, где можно конфигурировать клиент декларативно.

## Как это работает

В Spring 6 появилась возможность создания клиентов с аннотациями 
[HttpExchange](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/service/annotation/HttpExchange.html), как альтернатива проекту Spring Cloud OpenFeign. В Spring 7 и Spring Boot 4 появилась логическое продолжение для создания и использование клиентов декларативно.


В начале импортируем наш интерфейс через ImportHttpServices и указываем группу
````kotlin HttpConfiguration
@Configuration
@ImportHttpServices(value = [SimpleHttpService::class], group = "test")
class HttpConfiguration
````

Также можем создавать клиенты через HttpServiceClient

````kotlin
@HttpServiceClient("test")
interface SimpleHttpServiceClient: SimpleHttpService
````

И указать URL для группы

````yaml application.yml
  http.client.service.group.test:
      base-url: "http://localhost:8080/"
````

