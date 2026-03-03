package IntegrationTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.picpay.application.OrderProcessor;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class OrderProcessorIntegrationTest {

    @Test
    void should_return_ok_when_process_order_file() throws Exception {

        Path path = Path.of(
                getClass()
                        .getClassLoader()
                        .getResource("should_return_ok_when_process_order_file")
                        .toURI()
        );

        OrderProcessor orderProcessor = new OrderProcessor();

        String resultJson = orderProcessor.process(path);

        String expectedJson = """
                [
                   {
                      "user_id":1,
                      "name":"Zarelli",
                      "orders":[
                         {
                            "order_id":123,
                            "total":"1024.48",
                            "date":"2021-12-01",
                            "products":[
                               {
                                  "product_id":111,
                                  "value":"512.24"
                               },
                               {
                                  "product_id":122,
                                  "value":"512.24"
                               }
                            ]
                         }
                      ]
                   },
                   {
                      "user_id":2,
                      "name":"Medeiros",
                      "orders":[
                         {
                            "order_id":12345,
                            "total":"512.48",
                            "date":"2020-12-01",
                            "products":[
                               {
                                  "product_id":111,
                                  "value":"256.24"
                               },
                               {
                                  "product_id":122,
                                  "value":"256.24"
                               }
                            ]
                         }
                      ]
                   }
                ]
                """;

        ObjectMapper mapper = new ObjectMapper();

        assertEquals(
                mapper.readTree(expectedJson),
                mapper.readTree(resultJson)
        );
    }

    @Test
    void should_return_a_exception_with_invalid_order_file_body() throws Exception {

        Path path = Path.of(
                getClass()
                        .getClassLoader()
                        .getResource("should_return_a_exception_with_invalid_order_file_body")
                        .toURI()
        );

        OrderProcessor orderProcessor = new OrderProcessor();

        RuntimeException exception = assertThrows(RuntimeException.class, () -> orderProcessor.process(path));

        assertTrue(exception.getMessage().contains("Error processing file"));
    }
}
