# Chat em Tempo Real com Spring Boot e WebSocket
Este projeto é uma implementação de um chat em tempo real utilizando Spring Boot, que permite a troca de mensagens instantâneas entre clientes através de uma conexão persistente (WebSocket).

## 🚀 Tecnologias Utilizadas
- Java 17+
- Spring Boot 3.5.8
- WebSocket: Para comunicação bidirecional de baixa latência.
- STOMP: Protocolo de mensageria para organizar o fluxo de dados.
- SockJS: Biblioteca fallback para garantir a conexão em navegadores.
- Maven: Gerenciamento de dependências.
## 🛠 Como Funciona
O sistema utiliza o conceito de Message Broker interno do Spring.

- Os clientes realizam um handshake inicial via /ws.
- As mensagens enviadas para /app são roteadas para métodos @MessageMapping no backend.
- O servidor publica as respostas em tópicos (ex: /topic/chat/{room}) onde os clientes interessados estão inscritos.
