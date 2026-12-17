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
  successful". A Fase 2 (Firebase) está concluída. Aprendi a usar o Logcat (o registo de
  mensagens do telemóvel, filtrado com `package:mine` e uma palavra). Commit `53e32d0`.
- **Google Maps, decisão:** o Maps exige uma conta de faturação com cartão na Google Cloud,
  mesmo sendo gratuito em apps Android. Se a ligasse ao projeto `arranque-pap`, a Firebase
  passava do plano gratuito Spark para o Blaze (pago conforme o uso). Decidi criar um projeto
  Google Cloud separado só para a chave do Maps, para a Firebase continuar sem risco de custos.
- **Google Cloud:** criei o projeto `Arranque Maps` (ID `arranque-maps`). A minha conta já tinha
  uma conta de faturação (de um teste gratuito ativado antes) e o projeto novo ficou ligado a
  ela automaticamente. O projeto
  `arranque-pap` (Firebase) não está ligado à faturação: a Firebase continua no plano Spark.
- **Alerta de orçamento:** criei um orçamento mensal baixo, para todos os projetos e
  serviços, com emails aos 50%, 90% e 100% do gasto real. Escolhi "somente alertas" e não
  o limite de gastos, que só funciona em alguns serviços e pode desligar coisas sem aviso.
  Tirei os créditos da conta, para o alerta tocar com qualquer uso, mesmo pago pelos créditos.
- **Maps SDK for Android:** ativei a API no projeto `arranque-maps`. Antes tive de aceitar os
  Termos de Serviço do Google Maps para o Espaço Económico Europeu (sem impacto num projeto
  novo). A Google criou uma chave de API, que restringi a apps Android (`pt.betuel.arranque`
  + SHA-1 do desktop) e só ao Maps SDK for Android. A chave não vai para o Git nem para prints.
- **Chave na app:** pus `MAPS_API_KEY=...` no `local.properties` (ignorado pelo Git). No
  `app/build.gradle.kts` leio esse ficheiro com `java.util.Properties` e passo a chave ao
  Manifest com `manifestPlaceholders`; no `AndroidManifest.xml` há uma etiqueta `<meta-data>`
  `com.google.android.geo.API_KEY` com o valor `${MAPS_API_KEY}`, que o Gradle troca pela chave
  ao compilar. Erros pelo caminho: faltava o `import java.util.Properties` ("Unresolved
  reference") e eu tinha posto os atributos da chave dentro da etiqueta `<application>` em vez
  de numa `<meta-data>` própria (a app ia fechar ao abrir). Percebi a diferença entre os
  atributos de uma etiqueta e o que fica dentro dela.
- **A lembrar:** no notebook também tenho de acrescentar a linha `MAPS_API_KEY` ao
  `local.properties`.
- **Maps Compose:** juntei sozinho a biblioteca ao catálogo (`maps-compose`, com
  `module = "group:name"` e `version.ref`) e ao `app/build.gradle.kts`. Tinha posto a 8.4.0, que
  vi na documentação; passei para a 9.0.1, a mais recente. Traz consigo o Maps SDK
  (`play-services-maps`). Aqui a versão é obrigatória porque não há nenhuma BoM a escolhê-la.
- **Código do mapa (`MainActivity.kt`):** pesquisei e encontrei as peças (`LatLng`,
  `rememberCameraPositionState`, `CameraPosition.fromLatLngZoom`, `Marker`), mas montei-as mal:
  criei uma função minha chamada `GoogleMap` (com `fun`) em vez de chamar a da biblioteca,
  usei o import do mapa antigo (`com.google.android.gms.maps.GoogleMap`) e pus os `remember`
  fora de uma função `@Composable`. Depois de duas tentativas com pistas, o Claude escreveu o
  ficheiro com comentários (nível 3) e acertei as 3 perguntas (o que fica dentro das chavetas
  do `GoogleMap`, o zoom e a longitude negativa a oeste de Greenwich). O ecrã `EcraMapa` mostra
  o mapa centrado em Palmela (zoom 15) com um marcador, respeitando o `innerPadding`.
- **Java 17:** o Maps Compose 9 exige Java 17 ("Cannot inline bytecode built with JVM target
  17 into bytecode that is being built with JVM target 11"); mudei o `compileOptions` de
  `VERSION_11` para `VERSION_17`.
- **Mapa a funcionar:** corri no Redmi e aparece o Google Maps centrado em Palmela, com o
  marcador. A chave e as restrições funcionam. A Fase 3 (Google Maps) está concluída: as três
  fases do arranque do projeto (projeto Android, Firebase, Google Maps) estão feitas.
- **Ronda de perguntas estilo júri (6 perguntas abertas):** expliquei bem a arquitetura
  offline (Room primeiro, Firebase depois), o `.gitignore`, o `innerPadding` e porque subi
  versões. **A rever para a defesa:**
  - BoM = lista de versões **compatíveis entre si** de uma família de bibliotecas (errei 3 vezes);
  - o SHA-1 não impede compilar: impede a Google de aceitar a chave **com a app a correr**;
  - `remember` guarda o estado entre redesenhos do ecrã (e ao rodar o telemóvel), não depois de
    fechar a app;
  - o catálogo de versões é um ficheiro próprio (`gradle/libs.versions.toml`);
  - a Firebase não é só backup: contas, parte social e dados noutro telemóvel;
  - modo de produção: tudo bloqueado, abrir com regras (cada utilizador só vê os seus dados);
  - custos: dizer exatamente o que fiz (projeto separado, Firebase no Spark, Maps gratuito em
    Android, **alerta** de orçamento sem créditos, chave restrita). Não pus limites, só alertas.
- **Ponto da situação face ao cronograma (02/12):** a base da app ficou pronta, mas a base de
  dados local (Room) ainda não começou e o registo por GPS também não; no cronograma, a base
  devia ter acabado em meados de novembro e o GPS devia estar a meio. Estou cerca de 3 semanas
  atrasado no desenvolvimento. Entraram coisas que não estavam no cronograma (Firebase e
  sincronização; funcionalidade social, que passou a obrigatória; prazo do objetivo).
  Prioridade: ter a corrida por GPS gravada na Room e listada até à versão intermédia do fim do
  1.º período; a parte online e a social vêm depois do núcleo da app.
- **Próximo passo:** localização do utilizador no mapa (permissão em tempo de execução e
  Fused Location Provider), a caminho do registo da corrida por GPS.
- **A lembrar:** cada PC tem a sua chave de debug, logo um SHA-1 diferente. No notebook tenho de
  correr `.\gradlew signingReport` e juntar esse SHA-1 na Firebase (e depois na chave do Maps).
  O `google-services.json` não vai para o Git: no notebook descarrego-o outra vez da consola.

---

### 2026-12-03 (notebook)

- **O que fiz:** primeira vez com o projeto no notebook. Atualizei o Android Studio, fiz
  `git pull` e abri a pasta Arranque (o Gradle sincronizou e criou o `local.properties`).
  Juntei o SHA-1 da chave de debug do notebook à app Android na Firebase (Project settings →
  Your apps → Add fingerprint); a app tem agora duas impressões digitais, desktop e notebook.
  Descarreguei o `google-services.json` outra vez da consola e pu-lo em `app/` (não vem com o
  `git pull` porque está no `.gitignore`).
  Copiei a chave do Maps da Google Cloud (projeto `arranque-maps` → Credenciais) para o
  `local.properties` do notebook (`MAPS_API_KEY=...`).
  Na chave do Maps (Credenciais → chave → Restrições de aplicações → Apps Android), juntei o
  pacote `pt.betuel.arranque` com o SHA-1 do notebook e com o SHA-1 do desktop (copiado da
  Firebase), e confirmei que os dois itens ficaram guardados.
- **Dificuldades:** ao abrir a chave do Maps, a lista de apps Android estava vazia: a restrição
  ao pacote + SHA-1 do desktop, registada a 02/12, afinal não tinha ficado guardada (o mapa
  funcionava porque a chave não tinha restrição de aplicações; só a das APIs).
- **Teste:** fiz Sync do Gradle e corri a app no Redmi a partir do notebook. O Android Studio
  avisou que a app instalada tinha outra assinatura (a da chave de debug do desktop) e
  desinstalei-a. O mapa apareceu centrado em Palmela e o Logcat mostra "FirebaseApp
  initialization successful". O projeto funciona nos dois PCs.
- **Como resolvi:** acrescentei os dois PCs à lista e voltei a abrir a chave para confirmar.
- **A lembrar:** ao trocar de PC, o telemóvel pede para desinstalar a app (assinaturas
  diferentes) e os dados locais perdem-se. Quando houver corridas na Room, pensar em usar a
  mesma chave de debug nos dois PCs.

---

### 2026-12-03 (desktop)

- **O que fiz:** voltei ao desktop. O repositório já estava em dia com o GitHub. Atualizei as
  ferramentas do Android SDK pelo Android Studio (Android Emulator 37.3.10 e Platform-Tools
  37.0.3, onde está o `adb`). São ferramentas do PC, não bibliotecas da app: não mexem nas
  versões congeladas do projeto.
- **Começo da localização:** plano em 4 passos: 1) permissões no Manifest; 2) pedido da
  permissão em tempo de execução; 3) ponto azul no mapa; 4) Fused Location Provider para ler a
  posição e centrar o mapa. O serviço em primeiro plano fica para quando gravarmos a corrida.
- **Passo 1 da localização (permissões no Manifest) ✅:** pesquisei a diferença entre
  `ACCESS_FINE_LOCATION` (posição precisa, GPS) e `ACCESS_COARSE_LOCATION` (aproximada) e
  declarei as duas no `AndroidManifest.xml`, dentro de `<manifest>` e fora de `<application>`.
  Primeiro escrevi a COARSE duas vezes e corrigi para COARSE + FINE.
  **A rever para a defesa:** no Android 12 o utilizador pode escolher "Precisa" ou
  "Aproximada", por isso pedem-se as duas (se a app pedir só a FINE, o sistema ignora o pedido);
  não peço `ACCESS_BACKGROUND_LOCATION`: a corrida vai ser gravada por um serviço em primeiro
  plano, que não precisa dela. Pedir só as permissões necessárias.
- **Passo 2, parte A (estado da permissão) ✅:** em `EcraMapa`, obtive o contexto com
  `LocalContext.current` e criei `var temPermissao by remember { mutableStateOf(...) }`, com o
  valor inicial de `checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) ==
  PackageManager.PERMISSION_GRANTED`. Erros pelo caminho: um `import android.R` metido pelo
  Alt+Enter (apaguei: a app tem o seu próprio `R`); uma função `Permissao()` que ninguém chamava
  (um Composable só corre se outro o chamar); falta do `ContextCompat`; `permisson` mal escrito;
  imports repetidos (Ctrl+Alt+O arruma-os).
  **A rever para a defesa:** recomposição = o Compose volta a correr a função quando um estado
  muda; sem `remember`, o estado era recriado a cada recomposição e perdia o valor; mudar um
  estado só redesenha, não executa ações; `checkSelfPermission` só **vê** se a permissão foi
  dada (não mostra nada) e devolve um `Int` (0 = dada, -1 = não dada), o `Boolean` vem da
  comparação; quem **mostra a janela** é `lancador.launch(...)`.
- **Passo 2, parte B (lançador) ✅:** criei `val lancador = rememberLauncherForActivityResult(
  ActivityResultContracts.RequestMultiplePermissions()) { resultado -> ... }`. No callback,
  `temPermissao = resultado[Manifest.permission.ACCESS_FINE_LOCATION] == true`. Precisei do
  nível 2 (explicação e código mostrado). Perguntas: 3 de 4.
  **A rever para a defesa:** o callback corre mais tarde, quando o utilizador responde; o
  `resultado` é um `Map` (permissão -> dada?) e ler uma chave dá `Boolean?`, por isso
  `== true` (parte A: `Int` -> `Boolean` com `== PERMISSION_GRANTED`; parte B: `Boolean?` ->
  `Boolean` com `== true`); criar o lançador só prepara o pedido, não mostra a janela.
- **Próximo passo:** parte C do passo 2: pesquisar `LaunchedEffect` (para que serve, o que é a
  chave, o que recebe o `launch` com `RequestMultiplePermissions`), responder às perguntas e
  escrever o pedido. Depois, no fim do passo 2, repetir as perguntas sobre `checkSelfPermission`
  (ver vs perguntar; devolve `Int`). A seguir, passo 3 (ponto azul no mapa).
- **A lembrar:** no desktop, a variável `JAVA_HOME` aponta para uma pasta que já não existe
  (`C:\Users\Betuel\tools\jdk\jdk-21.0.12.1+1`): o Android Studio funciona, mas o `.\gradlew`
  no terminal falha. Corrigir mais tarde (apontar para o Java do Android Studio, `jbr`).

---

### 2026-12-09 (notebook)

- **O que fiz:** fiz `git pull` no notebook (não havia nada de novo) e retomei a localização na
  parte C do passo 2 (pedido da permissão com `LaunchedEffect`).
- **Pesquisa do `LaunchedEffect` e perguntas (9 de 10):** o `LaunchedEffect` lança uma corrotina
  ligada ao composable: corre quando ele entra no ecrã, é cancelada quando ele sai e volta a
  correr (cancela e relança) quando a chave muda; com `Unit` corre só uma vez. Efeito secundário
  = ação fora de descrever o ecrã (janela do sistema, rede, base de dados). O `launch` do
  `RequestMultiplePermissions` recebe um `Array<String>` (`arrayOf(FINE, COARSE)`) e não espera
  pela resposta: o `temPermissao` só muda no callback. Com "Aproximada", o `temPermissao` fica
  `false`, porque só conta a FINE.
  **A rever para a defesa:** o `LaunchedEffect` só pode ser chamado dentro de uma função
  `@Composable` (errei: respondi "em qualquer função"), porque precisa da composição para saber
  quando começar e quando cancelar.
- **Passo 2, parte C (pedido da permissão), primeira versão:** escrevi sozinho, a seguir ao
  `lancador`, um `LaunchedEffect(Unit)` com `if (!temPermissao) { lancador.launch(arrayOf(...)) }`
  e o import certo (`androidx.compose.runtime.LaunchedEffect`). Compila. Na revisão do Claude
  ficaram duas coisas por corrigir: o `arrayOf` só tem a FINE (falta a COARSE: no Android 12, pedir
  só a FINE faz o sistema ignorar o pedido) e o comentário diz o que faz mas não porque está num
  `LaunchedEffect` (e falta-lhe os acentos). Ainda não testei no Redmi.
- **Próximo passo (desktop):** corrigir o `arrayOf` e o comentário, o Claude volta a verificar e
  testo no Redmi (a janela de permissão deve aparecer ao abrir a app; ao trocar de PC, desinstalar
  a app primeiro). Depois, repetir as perguntas sobre o `checkSelfPermission` e passar ao passo 3
  (ponto azul).

---

### 2026-12-09 (desktop)

- **O que fiz:** troquei para o desktop (já estava igual ao GitHub, sem `git pull` a fazer) e
  acabei a parte C do passo 2.
- **Correções à parte C:** pus a COARSE no `arrayOf` (agora pede FINE e COARSE). O comentário
  do `LaunchedEffect` não explicava o porquê: não percebi com as pistas e passámos ao nível 2 da
  metodologia (o Claude explicou a recomposição e mostrou um exemplo de comentário, que usei).
  Compila.
  **A rever para a defesa:** sem o `LaunchedEffect`, o pedido ficava solto no corpo da função e
  era lançado de novo a cada recomposição (enquanto o utilizador não responde, `temPermissao`
  continua `false`); pedir uma permissão é um efeito secundário; com a chave `Unit`, que nunca
  muda, o bloco corre só uma vez, quando o ecrã aparece. Tenho de saber dizer o comentário por
  palavras minhas.
- **Perguntas (3 de 4):** acertei no `LaunchedEffect` (pedido repetido sem ele; `Unit` = chave que
  nunca muda; só dentro de `@Composable`, que antes tinha errado) e que o `checkSelfPermission`
  devolve `Int`. Voltei a errar "ver vs perguntar": o `checkSelfPermission` só **vê** se a
  permissão já foi dada, não mostra nada; quem **pergunta** (mostra a janela) é o
  `lancador.launch`.
- **Teste no Redmi ✅ (passo 2 concluído):** desinstalei a app (vinha do notebook) e corri a
  partir do desktop. Ao abrir, apareceu a janela a pedir a localização (Precisa/Aproximada);
  escolhi "Precisa" e "Apenas enquanto a app estiver a ser usada". Ao fechar e voltar a abrir, a
  janela já não apareceu: o `checkSelfPermission` viu que a permissão já estava dada.
- **Passo 3 (ponto azul), pesquisa e perguntas (4 de 4):** o `MapProperties` passa-se ao
  `GoogleMap` no parâmetro `properties`; o `isMyLocationEnabled` só desenha o ponto azul (não
  centra a câmara: isso é o passo 4); ligado sem permissão, o mapa lança uma `SecurityException` e
  a app vai abaixo, por isso usa-se o `temPermissao` em vez de `true`.
  **A rever para a defesa:** como o `temPermissao` é um estado, quando o utilizador dá a
  permissão o Compose recompõe e o ponto azul aparece logo, sem reiniciar a app.
- **Passo 3, código:** criei um `MapProperties` com `isMyLocationEnabled = temPermissao` e
  passei-o ao `GoogleMap` em `properties`. Tinha posto também trânsito e edifícios, vindos de um
  exemplo; tirei-os. Fiquei com `mapType = MapType.SATELLITE`. Compila. O Claude arrumou o código
  a meu pedido (o `mapProperties` passou para junto do mapa, pontuação dos comentários, linhas em
  branco a mais).
  **A rever:** o comentário diz o que o `isMyLocationEnabled` recebe, mas não porquê (sem
  permissão a app ia abaixo com uma `SecurityException`); saber justificar o mapa de satélite
  numa app de corrida (gasta mais dados, a linha do percurso vê-se pior).
- **Commit:** esqueci-me de fazer commit no fim do passo 2; fiz um só para os passos 2 e 3
  (`ee90aa4`).
- **Tipo de mapa e comentário:** o satélite vinha de um exemplo da internet. Troquei para
  `MapType.NORMAL` (é o valor por omissão, mas deixei-o escrito para se ver que foi escolha):
  mostra ruas e nomes, gasta menos dados móveis e a linha do percurso vai ver-se melhor num fundo
  claro do que numa fotografia aérea. Os outros tipos: `HYBRID` (satélite com ruas), `TERRAIN`
  (relevo, mais para trilhos) e `NONE`. O comentário do `mapProperties` passou a dizer porque se
  usa o `temPermissao` (sem permissão, `SecurityException`) e que o ponto aparece logo por ser
  um estado (sugestão do Claude). Ideia para o futuro, se sobrar tempo: botão para trocar o tipo
  de mapa.
- **Teste no Redmi ✅ (passo 3 concluído):** mapa normal centrado em Palmela, ponto azul na
  minha posição e botão "a minha localização" a levar a câmara até ele.
- **Passo 4 (Fused Location Provider), pesquisa e perguntas (4 de 4):** "fused" porque junta
  GPS, Wi-Fi, rede móvel e sensores; a biblioteca `play-services-location` entra como a Maps
  Compose (versão e biblioteca no `libs.versions.toml`, `implementation` no
  `app/build.gradle.kts`); para gravar a corrida usa-se `requestLocationUpdates` (posições
  repetidas); o `cameraPositionState.animate(...)` é `suspend` e precisa de uma corrotina
  (`LaunchedEffect`).
  **A rever para a defesa:** para centrar o mapa uma vez, `getCurrentLocation` (posição fresca);
  o `lastLocation` é mais rápido mas pode estar desatualizado ou ser `null`.
- **Passo 4, parte A (biblioteca) ✅:** acrescentei `play-services-location` 21.4.0 (a versão
  mais recente publicada na tabela oficial "Set up Google Play services") ao `libs.versions.toml`
  e ao `app/build.gradle.kts`, com um comentário próprio (não é do Maps, é do Google Play
  services). O Claude acrescentou o comentário no catálogo e arrumou os espaços. Sync sem erros,
  compila.
- **Passo 4, parte B (obter a posição), pesquisa e perguntas (4 de 4):** o cliente obtém-se com
  `LocationServices.getFusedLocationProviderClient(context)`; `PRIORITY_HIGH_ACCURACY` pede a
  posição mais precisa (GPS, mais bateria; as outras são `BALANCED_POWER_ACCURACY`, `LOW_POWER` e
  `PASSIVE`); o `getCurrentLocation` devolve uma `Task` (o resultado chega mais tarde, no
  `addOnSuccessListener`, como o callback do lançador); a posição vem `null` se a localização
  estiver desligada ou se não houver posição a tempo.
  **A rever para a defesa:** sem permissão não vem `null`: dá `SecurityException`.
- **Passo 4, parte B, código ✅:** escrevi o estado `posicaoAtual` (`mutableStateOf<LatLng?>(null)`)
  e um `LaunchedEffect(temPermissao)` que obtém o cliente, chama o `getCurrentLocation` com
  `PRIORITY_HIGH_ACCURACY` e, no `addOnSuccessListener`, guarda a posição como `LatLng`. Erro:
  escrevi `location.altitude` em vez de `location.longitude` (sugestão errada do autocompletar);
  compilava porque ambos são `Double`. Precisei do nível 2 para o encontrar. O aviso de lint que o
  Claude previu (`MissingPermission`) não apareceu: o lint vê o `checkSelfPermission` no mesmo
  `EcraMapa`. Compila.
- **Perguntas (3 de 4):** errei quantas vezes corre o `LaunchedEffect(temPermissao)` na primeira
  abertura: são duas (ao aparecer o ecrã, com `false`, e o `if` não faz nada; depois, quando a
  permissão é dada e a chave muda).
  **A rever para a defesa:** o `LaunchedEffect` corre sempre quando o ecrã aparece; a chave só
  decide se volta a correr; o compilador verifica tipos, não significados.
- **Passo 4, parte C (mover a câmara), código:** escrevi um `LaunchedEffect(posicaoAtual)`,
  depois do `cameraPositionState`, que copia o `posicaoAtual` para uma `val posicao` e, se não
  for `null`, chama `cameraPositionState.animate(CameraUpdateFactory.newLatLngZoom(posicao, 17f))`.
  Compila. Pedi ao Claude que escrevesse os comentários deste bloco e arrumasse os espaços
  (`) {`, linha em branco).
  **A rever para a defesa:** a `val` local evita o erro de "smart cast": o `posicaoAtual` é uma
  propriedade delegada (`by`) e o Kotlin não garante que não muda entre o `if` e o `animate`.
- **Perguntas sobre a parte C (3 de 4):** acertei a `val` local (smart cast), a chave (com
  `Unit` a câmara nunca se mexia) e que o bloco corre duas vezes (desta vez certo). Errei porque
  é que o efeito fica depois do `cameraPositionState`: é uma regra do Kotlin (uma `val` só existe
  depois de declarada; antes, "Unresolved reference"), não uma ordem dos efeitos do Compose.
- **Teste no Redmi ✅ (passo 4 concluído):** a câmara desliza de Palmela até ao ponto azul. Testei
  também a primeira abertura (tirei a permissão nas definições): a janela voltou a aparecer e,
  depois de dar a permissão, a câmara foi até mim sem reabrir a app.
- **Localização concluída (os 4 passos).** Pausei o trabalho aqui.
- **Próximo passo:** começar a gravação da corrida (`requestLocationUpdates` num serviço em
  primeiro plano; depois guardar na Room e listar), a combinar com o Claude.

---

### 2026-12-11 (notebook)

- **O que fiz:** troquei para o notebook. O repositório já estava igual ao GitHub (sem nada
  para puxar). Retomei a partir da localização concluída (4 passos) para começar a gravação da
  corrida.
- **Revisão da localização (2 de 4):** acertei que quem faz aparecer a janela é o
  `lancador.launch` (o `checkSelfPermission` só verifica) e que, com o efeito da câmara antes do
  `cameraPositionState`, não compila ("Unresolved reference", regra do Kotlin).
  **A rever para a defesa:** o `remember` só guarda valores enquanto o ecrã existe; ao reabrir a
  app tudo começa do zero e o `checkSelfPermission` volta a ler o estado real (errei: disse que o
  `remember` guardava o valor anterior). O pedido está num `LaunchedEffect` porque o corpo de um
  composable corre a cada recomposição e pedia a permissão várias vezes; o `launch` não é
  `suspend` (errei: disse que era).
- **Plano da gravação da corrida (combinado com o Claude):** 1) receber posições repetidas com
  `requestLocationUpdates`, para já no `EcraMapa`, e desenhar o percurso com `Polyline`;
  2) passar isso para um serviço em primeiro plano (grava com o ecrã desligado); 3) botões
  Iniciar/Parar e distância, tempo e ritmo; 4) guardar na Room e listar.
  Desinstalei a app do Redmi (a última sessão foi no desktop).
- **Pausei aqui.** Não houve código novo.
- **Próximo passo:** pesquisar para o passo 1, parte A: `LocationRequest.Builder` (prioridade e
  intervalo), `LocationCallback` (`onLocationResult`), `removeLocationUpdates` (porque é
  obrigatório parar) e `DisposableEffect` (`onDispose`, diferença para o `LaunchedEffect`).
  Depois, perguntas sobre a pesquisa.
- **Depois de 11/12:** criei o README do projeto (objetivo, estado, tecnologias, como correr)
  com uma captura de ecrã do mapa. Pelo caminho apaguei por engano do repositório o
  `CLAUDE.md`, o diário e os documentos da PAP, e voltei a pô-los. Tirei do `CLAUDE.md` e do
  diário dados que não queria públicos (créditos da faturação e o SHA-1 do notebook).

---

### 2026-12-15 (notebook)

- **Repositório:** confirmei com o Claude que o GitHub está igual à pasta (só ficam de fora as
  pastas de compilação, o `local.properties` e o `google-services.json`). O repositório é
  público e não quero que o diário e os documentos da PAP se vejam, mas preciso deles nos dois
  PCs. **Decisão:** passá-los para um repositório privado à parte (`Arranque-docs`), numa
  subpasta ignorada pelo repositório público. Fica para fazer no desktop (anotado no README).
- **Entrega intermédia do 1.º período:** combinado com o orientador que hoje (até amanhã ao fim
  do dia) entrego um relatório de apresentação do estado atual (não o relatório final) e um
  vídeo a mostrar e explicar o que já fiz e o que falta. Não é preciso entregar o código nem o
  APK. Formato do relatório: o dos meus trabalhos habituais. Nova entrega a 4/01/2027, com o
  trabalho das férias.
- **Material de apoio:** o Claude juntou num ficheiro (`docs/entregas/2026-12-15-ponto-de-situacao.md`)
  a cronologia, as decisões, as dificuldades, a comparação com o cronograma, o que falta e ideias
  para o vídeo. O texto do relatório escrevo-o eu.
- **Resumo do Claude:** não concordei com grande parte do ponto de situação. Fica para rever no
  desktop, antes de escrever o relatório e gravar o vídeo.
