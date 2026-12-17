# Ponto de situação: entrega intermédia do 1.º período (15/12/2026)

Material de apoio para o vídeo e para o relatório de apresentação, tirado do diário e do
plano de trabalho. São notas, não é o texto do relatório: o texto é escrito pelo Betuel.

## 1. Cronologia do que foi feito

| Data | O que foi feito |
|---|---|
| 15/10 | Plano de trabalho (V1) e cronograma. Pasta do projeto, Git, diário. Repositório no GitHub. |
| 16/10 | Correções ao plano. Android Studio instalado no notebook. Decisão de testar duas bibliotecas de mapas antes de escolher. Repositórios das duas apps de teste. |
| 20/10 a 4/11 | App de teste com MapLibre/OpenFreeMap: mapa, permissão em tempo de execução, Fused Location Provider (comparado com o `LocationManager`), marcador. Testado no emulador e no Redmi Note 13 Pro. A app de teste com Google Maps ficou no pedido de permissão. |
| 26/11 | Reunião com o orientador: dados online (Firebase), funcionalidade social obrigatória. Escolha do Google Maps. Outras escolhas técnicas (Vico, Room, WorkManager, sem Hilt, minSdk 26). |
| 27/11 | Desenho da base de dados (diagrama ER, esquema SQL) a pedido do orientador. Nova funcionalidade: prazo do objetivo com data mínima segura. |
| 01/12 | Projeto Android criado (Kotlin, Jetpack Compose). Projeto Firebase `arranque-pap` (Authentication e Firestore em modo de produção). |
| 02/12 | Firebase a funcionar na app (Logcat: "FirebaseApp initialization successful"). Projeto Google Cloud à parte para a chave do Maps. Chave guardada fora do Git. Mapa centrado em Palmela com marcador. |
| 03/12 | Projeto a funcionar também no notebook (SHA-1, `google-services.json`, chave). Localização, passos 1 e 2: permissões no Manifest e estado da permissão. |
| 09/12 | Localização, passos 2 a 4: pedido da permissão, ponto azul no mapa, posição real com o Fused Location Provider e câmara a ir até ao utilizador. Testado no Redmi. |
| 11/12 | Revisão do que foi aprendido. Plano para a gravação da corrida. README do projeto. |

## 2. O que a app faz hoje (para mostrar no vídeo)

- Abre um mapa Google Maps centrado em Palmela, com um marcador.
- Na primeira abertura pede a permissão de localização (precisa ou aproximada).
- Com a permissão dada, mostra o ponto azul na posição do utilizador e o botão "a minha
  localização".
- Obtém a posição real (Fused Location Provider, alta precisão) e a câmara desliza até lá.
- Está ligada à Firebase (contas e base de dados online prontas, ainda sem uso no ecrã).
- Funciona nos dois PCs de desenvolvimento, com o código no GitHub.

## 3. Decisões e porquê

- **Kotlin e Jetpack Compose:** é a forma atual e recomendada de fazer apps Android nativas.
- **Google Maps em vez de MapLibre:** integração com o ecossistema Android/Google. Testei o
  MapLibre na prática antes de decidir.
- **Firebase (pedido do orientador):** contas, cópia das corridas na nuvem e a parte social.
  As corridas são guardadas primeiro no telemóvel (Room), para funcionar sem rede.
- **Projeto Google Cloud separado para o Maps:** o Maps exige faturação. Assim a Firebase
  fica no plano gratuito (Spark), sem risco de custos. Há um alerta de orçamento e a chave só
  aceita esta app e o Maps SDK.
- **Chaves fora do Git:** `local.properties` e `google-services.json` no `.gitignore`.
- **Só permissões de localização em primeiro plano (sem BACKGROUND):** a gravação da corrida
  vai ser feita por um serviço em primeiro plano, que não precisa dela. Pedir só o necessário.
- **minSdk 26 (Android 8):** para servir telemóveis mais antigos dos utilizadores de teste.

## 4. Dificuldades e como foram resolvidas

- **Versão do Kotlin incompatível com o Firebase Auth:** erro "incompatible version of
  Kotlin". Subi o Kotlin de 2.2.10 para 2.4.21, porque a biblioteca o exigia.
- **Maps Compose 9 exige Java 17:** mudei a configuração de Java 11 para 17.
- **Chave do Maps:** a restrição à app não tinha ficado guardada. Descobri-o no notebook e
  voltei a configurá-la com os dois PCs, confirmando que ficou guardada.
- **Dois PCs:** cada um tem a sua chave de debug (SHA-1 diferente). Registei os dois na
  Firebase e na chave do Maps. Ao trocar de PC é preciso desinstalar a app do telemóvel.
- **Montar o código do mapa:** a primeira tentativa misturava a biblioteca antiga com a nova e
  usava o `remember` fora de um Composable. Resolvi com pistas e com uma explicação comentada.
- **Erro que compilava:** escrevi `location.altitude` em vez de `location.longitude`. Compilava
  porque são do mesmo tipo. Aprendi que o compilador verifica tipos, não significados.
- **Aprender Kotlin e Android ao mesmo tempo:** diário com o que errei e o que tenho de rever,
  e perguntas de verificação depois de cada parte.

## 5. Comparação com o cronograma

| Atividade (cronograma) | Previsto | Estado a 15/12 |
|---|---|---|
| Plano, requisitos e protótipos | outubro | Plano feito. Protótipos dos ecrãs ainda não. |
| Estudo de Kotlin e Android | outubro a janeiro | Em curso (apps de teste e projeto). |
| Base da app e base de dados local | novembro | Base da app feita. Room por começar. |
| Registo de corridas por GPS | novembro e dezembro | Localização feita. Gravação da corrida por começar. |
| Mapa do percurso e histórico | dezembro | Mapa feito. Percurso e histórico por começar. |
| Treino adaptativo (desenho) | dezembro | Por começar. |

- Cerca de 3 semanas de atraso no desenvolvimento.
- Entrou trabalho que não estava no plano: Firebase e sincronização, a funcionalidade social
  passou a obrigatória, prazo do objetivo, apps de teste dos mapas.
- Decisão: não refazer o cronograma. Prioridade: o núcleo (corrida gravada e listada) antes da
  parte online e da social.

## 6. O que falta fazer

1. Gravar a corrida: posições repetidas (`requestLocationUpdates`) e percurso desenhado no mapa.
2. Serviço em primeiro plano, para gravar com o ecrã desligado.
3. Botões Iniciar/Parar, distância, tempo e ritmo.
4. Guardar as corridas no telemóvel (Room) e listá-las.
5. Histórico, estatísticas e gráficos (Vico), recordes pessoais.
6. Metas e conquistas.
7. Questionário inicial (peso, altura, idade, rotina) e treino adaptativo com prazo do objetivo.
8. Contas, sincronização com a Firebase, amigos e desafios.
9. Testes com utilizadores reais (a partir de fevereiro) e relatório.

## 7. Proposta para as férias (entrega de 4/01/2027)

A confirmar pelo Betuel:

- Pontos 1 e 2 do "O que falta": percurso no mapa em tempo real e serviço em primeiro plano.
- Se houver tempo: ponto 3 (Iniciar/Parar, distância, tempo e ritmo).
- Room e lista das corridas logo a seguir, a tempo da versão de 26 de fevereiro.

## 8. Ideias para o vídeo

1. Apresentação: nome, curso, tema e objetivo da app (1 frase sobre o problema: falta de
   orientação a quem corre).
2. Demonstração no Redmi: abrir a app, janela da permissão, ponto azul, câmara a ir até mim.
3. Código no Android Studio: `EcraMapa` em `MainActivity.kt` (estado da permissão, lançador,
   `LaunchedEffect`, Fused Location Provider, câmara).
   **Não abrir `local.properties` nem `google-services.json`.**
4. Bastidores: GitHub (commits e README), consola da Firebase, diário.
5. Cronograma: o que está feito, o atraso e porquê.
6. Próximos passos e plano para as férias.
