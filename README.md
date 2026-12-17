# Arranque

Aplicação Android para registar corridas por GPS, em desenvolvimento como Prova de Aptidão
Profissional (PAP) do Curso Profissional de Técnico de Gestão e Programação de Sistemas
Informáticos, na Escola Secundária de Palmela (2026/2027).

<img src="docs/imagens/mapa.jpg" alt="Mapa com a localização do utilizador" width="260">

## Objetivo

Registar corridas (distância, tempo, ritmo e percurso no mapa), guardar o histórico e,
mais tarde, sugerir planos de treino que se adaptam aos treinos feitos.

## Estado atual

- [x] Projeto Android criado (Kotlin, Jetpack Compose)
- [x] Ligação à Firebase (Authentication e Firestore configurados)
- [x] Mapa com Google Maps (Maps Compose)
- [x] Pedido da permissão de localização e posição do utilizador no mapa (Fused Location Provider)
- [ ] Gravar o percurso da corrida em tempo real
- [ ] Serviço em primeiro plano (gravar com o ecrã desligado)
- [ ] Distância, tempo e ritmo
- [ ] Guardar as corridas no telemóvel (Room) e listá-las
- [ ] Contas, sincronização com a nuvem e funcionalidades sociais

## Tarefas pendentes

- [ ] (Fazer no desktop, não no notebook) Mover o `CLAUDE.md`, o diário e os documentos da
  PAP para um repositório privado à parte (`Arranque-docs`), numa subpasta `privado/` ignorada
  por este repositório. O `CLAUDE.md` da raiz fica só com `@privado/CLAUDE.md`.

## Tecnologias

- Kotlin e Jetpack Compose
- Google Maps SDK for Android (Maps Compose)
- Fused Location Provider (Google Play Services)
- Firebase Authentication e Cloud Firestore
- Git e GitHub

## Base de dados

O desenho inicial da base de dados está em [`docs/base-de-dados`](docs/base-de-dados)
(diagrama e esquema SQL).

## Como correr

1. Abrir o projeto no Android Studio.
2. Pôr o ficheiro `google-services.json` da Firebase em `app/`.
3. Acrescentar a chave do Google Maps ao `local.properties`:
   ```
   MAPS_API_KEY=a_tua_chave
   ```
4. Correr num telemóvel com Android 8.0 ou superior.

As chaves não estão no repositório.

## Autor

Betuel Rocha de Souza
