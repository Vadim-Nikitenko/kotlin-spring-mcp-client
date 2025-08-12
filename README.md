# mcp-client-example

Пример MCP (**model context protocol**) клиента на **Spring AI**. Требует наличия MCP-сервера,
запущенного на
`localhost:8081`, но это можно переопределить в `application.yml`.

## Переменные окружения

Для запуска приложения требуется локально поднятая LLM с помощью Ollama. Название модели необходимо определить в allication.yml вместо llama3.1:8b