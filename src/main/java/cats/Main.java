package cats;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpHeaders;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.entity.ContentType;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;


import java.util.List;

public class Main {

    public static final ObjectMapper mapper = new ObjectMapper();
    public static final String API_CAT = "https://raw.githubusercontent.com/netology-code/jd-homeworks/master/http/task1/cats";

    public static void main(String[] args) {

        try {
            CloseableHttpClient httpClient = HttpClientBuilder.create()
                    .setUserAgent("HTTPCat")
                    .setDefaultRequestConfig(RequestConfig.custom()
                            .setConnectTimeout(5000) // максимальное время ожидание подключения к серверу
                            .setSocketTimeout(30000) // максимальное время ожидания получения данных
                            .setRedirectsEnabled(false) // возможность следовать редиректу в ответе
                            .build())
                    .build();
            HttpGet request = new HttpGet(API_CAT);
            request.setHeader(HttpHeaders.ACCEPT, ContentType.APPLICATION_JSON.getMimeType());
            CloseableHttpResponse response = httpClient.execute(request);

            try {
                String jsonResponse = EntityUtils.toString(response.getEntity());
                List<Cat> cats = mapper.readValue(
                        jsonResponse, new
                                TypeReference<List<Cat>>() {
                                });
                cats.stream().filter(x -> x.getUpvotes() != null && Integer.parseInt(x.getUpvotes()) > 0).forEach(System.out::println);
            } finally {
                response.close();
                httpClient.close();
            }

        } catch (Exception e) {
            System.out.println("-- " + e.getMessage());
        }

    }



}
