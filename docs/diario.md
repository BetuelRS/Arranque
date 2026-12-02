# Diário do projeto: Arranque

Uma entrada por sessão de trabalho. Registar o que foi feito, as dificuldades,
como foram resolvidas, as decisões e o próximo passo. Serve de base ao relatório final.

## Modelo de entrada

### AAAA-MM-DD (PC: notebook ou desktop)

- **O que fiz:**
- **Dificuldades:**
- **Como resolvi:**
- **Decisões:**
- **Próximo passo:**

---

### 2026-10-15 (notebook)

- **O que fiz:** escrevi o plano de trabalho da PAP (versão 1) e o cronograma
  em diagrama de Gantt. Defini o tema: aplicação Android de corrida com registo
  por GPS e treino adaptativo. Estudei o guião da PAP para respeitar as secções
  e os prazos. Escolhi o nome da aplicação: Arranque.
- **Dificuldades:** decidir o âmbito. Tinha muitas ideias (dashboard modular,
  aquecimento, partilha, saúde) e o tempo até fevereiro é limitado.
- **Como resolvi:** separei o essencial (GPS, histórico, estatísticas, metas,
  treino adaptativo) do opcional (funcionalidade social) e deixei as sugestões
  novas para decidir com o orientador.
- **Decisões:** Kotlin com Jetpack Compose; Room com dados só no telemóvel;
  mapa por decidir até novembro (Google Maps ou MapLibre); funcionalidade
  social só como extra.
- **Próximo passo:** entregar o plano ao orientador; instalar o Android Studio e
  criar o projeto base.
- **Organização do projeto:** criei a pasta `Arranque` com repositório Git
  local, o `CLAUDE.md` (contexto do projeto para o Claude Code), este diário e o
  `.gitignore`. Copiei para `docs/pap/` o guião da PAP, o plano de trabalho (V1)
  e o cronograma. Vou trabalhar em dois PCs (notebook e desktop), por isso o
  Git e o GitHub são a forma de manter tudo sincronizado.
- **Decisão sobre o plano:** depois de receber sugestões de outros dois
  professores, decidi manter a V1 do plano e discutir o que mudar com o
  orientador, em vez de reescrever o plano antes de ele o ver.
- **GitHub:** criei o repositório `Arranque` (github.com/BetuelRS/Arranque) e
  liguei-o ao repositório local como `origin`.
- **A seguir:** enviar o primeiro commit para o GitHub; instalar o Android Studio.

---

### 2026-10-16 (notebook)

- **O que fiz:** corrigi o plano de trabalho (ano letivo no cabeçalho e secção de
  recursos humanos) e confirmei que o `push` do repositório `Arranque` para o GitHub
  correu bem. Decidi não escolher já a biblioteca de mapas e testá-la na prática.
- **Decisões:** vou fazer duas apps pequenas só para mostrar a localização num mapa,
  uma com Google Maps e outra com MapLibre/OpenFreeMap, e comparar. Servem também de
  primeiro contacto com Kotlin e de relatório de aprendizagem (como funciona a chamada
  do mapa, o GPS, as permissões). Cada uma terá o seu repositório:
  `arranque-teste-googlemaps` e `arranque-teste-maplibre`.
- **Observação:** o notebook tem cerca de 8 GB de RAM e um processador i3, o que é o
  mínimo para o Android Studio. Os testes de GPS serão feitos num telemóvel real.
- **Próximo passo:** instalar o Android Studio (a registar aqui quando estiver feito) e
  criar os dois repositórios no GitHub.
- **Android Studio:** instalei o Android Studio no notebook. Parei no ecrã de
  boas-vindas, sem criar ainda nenhum projeto. O projeto base será criado com
  explicação de cada passo, numa sessão seguinte.
- **GitHub:** criei os repositórios `arranque-teste-googlemaps` e
  `arranque-teste-maplibre` (github.com/BetuelRS) e liguei cada pasta local ao seu
  como `origin`. Falta o primeiro `push` de cada um.
- **Próximo passo:** criar o projeto base do `arranque-teste-googlemaps` e do
  `arranque-teste-maplibre` com Jetpack Compose, ir escrevendo o relatório de cada um.
- **Push dos três repositórios:** enviei `Arranque`, `arranque-teste-googlemaps` e
  `arranque-teste-maplibre` para o GitHub. Aprendi o ciclo `git add`, `git commit`,
  `git push` e como verificar com `git status`. O primeiro envio de cada repositório
  usa `git push -u origin main`.


### 2026-11-26 (notebook)

- **O que fiz:** retomei o projeto e revi o estado das duas apps de teste. Entre 20/10 e
  4/11 fiz o teste com MapLibre/OpenFreeMap: mapa com o estilo Liberty, pedido de
  permissão em tempo de execução, localização com o Fused Location Provider (e uma
  comparação com o `LocationManager` do Android), marcador e ciclo de vida do `MapView`.
  Testei no emulador e no telemóvel (Redmi Note 13 Pro). O teste com Google Maps não
  chegou ao mapa: ficou no pedido de permissão, ainda por testar (21/11).
- **Decisões:**
  - Mapas: Google Maps (Maps Compose), pela integração com o ecossistema Android e
    Google, apesar de não ter acabado o teste com Google Maps.
  - Depois de falar com o orientador: a app tem de ter dados online, como o Strava.
    Fica Room no telemóvel e Firebase (Authentication e Firestore) na nuvem, com
    sincronização quando houver rede.
  - A funcionalidade social (amigos e desafios) passa de opcional a obrigatória.
  - Não vou refazer o cronograma.
- **Também decidido:** gráficos com a Vico; pacote `pt.betuel.arranque`; WorkManager,
  KSP, ViewModel e Navigation Compose, sem Hilt; minSdk 26; versões do modelo do Android
  Studio, congeladas depois; chaves (Maps e Firebase) fora do Git.
- **Próximo passo:** criar o projeto Android da Arranque.

---

### 2026-11-27 (notebook)

- **O que fiz:** preparei, a pedido do orientador, um desenho da base de dados (tabelas,
  campos, ligações e uma frase sobre cada tabela). Ficou em `docs/base-de-dados/`: diagrama
  em PDF e PNG, o esquema SQL e um ficheiro `.db` com as tabelas. Experimentei o dbdiagram.io,
  mas acabei por preferir um diagrama ER clássico, a preto e branco.
- **Decisões:**
  - O desenho é só um exemplo para mostrar ao professor. Não é regra nem base para a app;
    a base de dados vai mudar durante o desenvolvimento.
  - Nova funcionalidade: o utilizador pode escolher até quando quer atingir o objetivo. A
    app estima a duração pelas respostas do questionário e calcula uma data mínima segura;
    nunca aceita uma data antes dessa.
  - Peso, altura, idade e rotina passam a ser obrigatórios e usados nos cálculos.
- **Próximo passo:** no desktop, criar o projeto Android da Arranque e começar pelo Google
  Maps e pela Firebase.

---

### 2026-12-01 (desktop)

- **Apps de teste:** dei por concluídos os testes com MapLibre e Google Maps. Não vou voltar a
  eles; o que aprendi lá fica para o projeto principal.
- **Metodologia de trabalho com o Claude:** ele diz-me o que fazer passo a passo e explica em
  detalhe. Quando é código, primeiro pesquiso eu; se não souber, ele explica melhor e mostra o
  código; se ainda não souber, escreve-o com comentários e faz-me perguntas para ver se percebi.
- **Projeto Android criado:** atualizei o Android Studio e criei o projeto na raiz do
  repositório, com o modelo *Empty Activity* (Compose). Nome `Arranque`, pacote
  `pt.betuel.arranque`, minSdk 26 (Android 8.0), configuração em Kotlin DSL. Versões que o
  modelo trouxe: AGP 9.5.3, Kotlin 2.2.10, Compose BoM 2026.02.01, targetSdk 37.
  Corri a app no Redmi ("Hello Android!").
- **O que aprendi:** o Gradle descarrega bibliotecas, compila e empacota a app; é preciso fazer
  *Sync* sempre que mudo um ficheiro `.gradle.kts` ou o `libs.versions.toml` (catálogo de
  versões). `setContent` define o que a Activity desenha; `@Composable` marca funções de
  interface, que só se chamam dentro de outras `@Composable`; `@Preview` só serve para a
  pré-visualização no Android Studio. Errei a pergunta sobre o `innerPadding`: sem ele, a app
  não fecha, o texto fica por baixo da barra de estado (por causa do `enableEdgeToEdge()`).
- **Git:** primeiro commit do projeto Android. O `local.properties`, a `.idea/` e as pastas de
  build ficam fora do Git; o Gradle Wrapper (`gradlew`) vai para o Git, para os dois PCs usarem
  a mesma versão do Gradle.
- **Firebase, consola (feito):** criei o projeto `arranque-pap` (sem Google Analytics, plano
  gratuito Spark). Registei a app Android `pt.betuel.arranque` com o SHA-1 de debug do desktop
  (obtido com `.\gradlew signingReport`) e pus o `google-services.json` na pasta `app/` (o Git
  ignora-o). Ativei o Authentication com email e palavra-passe. Criei a base de dados
  Firestore (edição Standard, `(default)`, localização `europe-southwest1`, Madrid, que é
  permanente) em modo de produção: começa tudo bloqueado e as regras vão sendo abertas
  conforme a app precisar.
- **Firebase, Gradle:** comecei por copiar as linhas da consola e encontrei os erros com
  pistas (plugin Android pedido duas vezes; na app o plugin `google-services` deve ser
  aplicado, sem `apply false` nem versão). A passagem para o catálogo de versões
  (`libs.versions.toml`) não consegui acabar sozinho: o Claude escreveu-a com comentários e
  fez-me perguntas. Versões: plugin `google-services` 4.6.0, Firebase BoM 35.2.0 (que escolhe
  Auth 25.0.0 e Firestore 27.2.0).
- **O que aprendi:** a raiz declara os plugins (`apply false`) e a app aplica-os. A BoM é uma
  lista de versões testadas juntas: as bibliotecas Firebase não levam versão e mudam todas
  quando mudo a da BoM (errei esta). Sem o `google-services.json` na pasta `app/` a compilação
  falha, porque o plugin o lê ao compilar (também errei esta).
- **Parei aqui:** falta fazer o Sync, correr no Redmi e confirmar no Logcat a mensagem
  "FirebaseApp initialization successful". Depois disso, commit e passar ao Google Maps.

---

### 2026-12-02 (desktop)

- **Revisão:** o Claude explicou-me ficheiro a ficheiro o que mudou na configuração da
  Firebase: o que eu tinha feito certo (versões no catálogo, bibliotecas certas, tirar o
  plugin repetido), o erro que ele corrigiu (versão do plugin repetida no `app/build.gradle.kts`)
  e o que ele arrumou no catálogo (`[libraries]` e `[plugins]`).
- **A rever (BoM):** voltei a errar a pergunta da BoM. O `35.2.0` é a versão da *lista*, não
  das bibliotecas (Auth 25.0.0, Firestore 27.2.0). Uma biblioteca Firebase nova entra no
  catálogo **sem versão**; a versão só aparece uma vez, na BoM.
- **Mais 3 perguntas (2 certas):** percebi que a BoM serve para as bibliotecas serem
  compatíveis e que, sem o plugin aplicado na app, compila mas a Firebase não arranca. Errei:
  no notebook, o que impede a compilação é faltar o `google-services.json`; o SHA-1 só conta
  com a app a correr (mapa e "Entrar com Google").
- **Erro ao correr a app:** o Sync correu bem, mas a compilação falhou com "Module was
  compiled with an incompatible version of Kotlin. The binary version of its metadata is
  2.4.0, expected version is 2.2.0". O Firebase Auth 25.0.0 foi feito com Kotlin 2.4 e o
  projeto usava o Kotlin 2.2.10 do modelo (um compilador só lê bibliotecas da sua versão ou da
  seguinte). **Decisão:** subi o Kotlin para 2.4.21 no catálogo, de acordo com a regra de só
  atualizar versões quando uma biblioteca o exige. O plugin `kotlin-compose` subiu sozinho,
  porque usa `version.ref = "kotlin"`.
- **Firebase ligada:** a app corre no Redmi e o Logcat mostra "FirebaseApp initialization
  successful". A Fase 2 (Firebase) está concluída.
- **A lembrar:** cada PC tem a sua chave de debug, logo um SHA-1 diferente. No notebook tenho de
  correr `.\gradlew signingReport` e juntar esse SHA-1 na Firebase (e depois na chave do Maps).
  O `google-services.json` não vai para o Git: no notebook descarrego-o outra vez da consola.

---
