package dev.joao.chat;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    // Define o ponto de entrada como /ws
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }

    // Separa mensagem de entrada (cliente->servidor) de mensagem de saida (servidor->cliente)
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Ativa um broker simples que cuida de todos destinos comecados com /topic e /queue
        // Ex: se um broker assinou o topic, ele vai receber a mensagem encaminhada ao /topic
        registry.enableSimpleBroker("/topic", "/queue");
        // Todos mensagens com destino /app, deve ser encaminhado ao MessageMapping
        registry.setApplicationDestinationPrefixes("/app");
    }
}
