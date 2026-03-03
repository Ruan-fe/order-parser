# Order Parser

Aplicação Java responsável por ler um arquivo de pedidos e gerar uma saída formatada em JSON.

------------------------------------------------------------------------

## Requisitos

Antes de executar o projeto, é necessário ter instalado:

-   Java 21+
-   Maven 3.9+

Para verificar as versões instaladas:

    java -version
    mvn -version

------------------------------------------------------------------------

## Build

Para gerar o JAR da aplicação, execute:

    mvn clean package

Após o build, o arquivo será gerado em:

    .\target\order-parser-1.0-SNAPSHOT.jar

------------------------------------------------------------------------

## Execução

Execute passando o caminho do arquivo de entrada como argumento:

Exemplo:

    java -jar .\target\order-parser-1.0-SNAPSHOT.jar .\src\main\resources\input_order_to_process

------------------------------------------------------------------------

## Testes

Para executar os testes automatizados:

    mvn test
