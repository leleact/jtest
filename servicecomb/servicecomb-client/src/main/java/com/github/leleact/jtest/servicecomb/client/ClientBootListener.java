package com.github.leleact.jtest.servicecomb.client;

import com.github.leleact.jtest.servicecomb.client.model.GreetingRequest;
import com.github.leleact.jtest.servicecomb.client.model.GreetingResponse;
import org.apache.servicecomb.core.BootListener;
import org.apache.servicecomb.provider.springmvc.reference.CseRestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * boot listener
 *
 * @author leleact
 * @since 2024-03-16
 */
@Component
public class ClientBootListener implements BootListener {
    private static final Logger log = LoggerFactory.getLogger(ClientBootListener.class);

    private final CseRestTemplate template = new CseRestTemplate();

    @Override
    public void onAfterRegistry(BootEvent event) {
        // Allow zero-config discovery to find the server before the first request.
        CompletableFuture.delayedExecutor(5, TimeUnit.SECONDS, Thread::startVirtualThread)
            .execute(this::sendRequest);
    }

    private void sendRequest() {
        GreetingRequest request = new GreetingRequest();
        request.setName("abc");
        request.setAge(1);
        request.setEmail("a@b.com");
        try {
            GreetingResponse response = template.postForObject(
                "servicecomb://server/greet/hello", request, GreetingResponse.class);
            if (response == null) {
                log.warn("Greeting server returned an empty response");
                return;
            }
            log.info("response: {}", response.getWord());
        } catch (RuntimeException e) {
            log.error("Greeting request failed", e);
        }
    }
}
