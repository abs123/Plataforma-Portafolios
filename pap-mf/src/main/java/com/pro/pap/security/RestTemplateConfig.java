package com.pro.pap.security;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.ssl.TrustStrategy;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

public class RestTemplateConfig {
	
	public static RestTemplate createUnsafeRestTemplate() {
        try {
            // Estrategia que confía en todos los certificados
            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;

            // Construir el contexto SSL que confía en todos
            SSLContext sslContext = SSLContextBuilder
                    .create()
                    .loadTrustMaterial(null, acceptingTrustStrategy)
                    .build();

            // Cliente HTTP con verificador de hostname desactivado
            CloseableHttpClient httpClient = HttpClients.custom()
                    .setSSLContext(sslContext)
                    .setSSLHostnameVerifier(NoopHostnameVerifier.INSTANCE)
                    .build();

            // Factory con cliente personalizado
            HttpComponentsClientHttpRequestFactory factory =
                    new HttpComponentsClientHttpRequestFactory(httpClient);

            return new RestTemplate(factory);

        } catch (Exception e) {
            throw new RuntimeException("Error al crear RestTemplate inseguro", e);
        }
    }

}
