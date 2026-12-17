# Arranque

Aplicação móvel Android de corrida com registo por GPS e treino adaptativo.
Projeto da Prova de Aptidão Profissional (PAP) de Betuel Rocha de Souza,
12.º TGPSI, Escola Secundária de Palmela, ano letivo 2026/2027.
Orientador: Thiago Gonçalvez.

## O que a app faz

- Regista corridas por GPS: distância, tempo, ritmo, percurso no mapa.
- Mostra histórico e estatísticas de evolução, e recordes pessoais.
- Tem metas e conquistas.
- Treino adaptativo: planos por objetivo (começar a correr, perder peso,
  melhorar o ritmo, maratona) que aumentam, mantêm ou reduzem a carga
  consoante os treinos cumpridos e o ritmo alcançado.
- Prazo do objetivo (27/11): a app estima a duração a partir do questionário; o utilizador
  pode escolher outra data, mas nunca antes de uma data mínima segura calculada para ele.
  Peso, altura, idade e rotina passam a obrigatórios e entram nos cálculos.
- Contas e dados online (como o Strava): as corridas ficam no telemóvel e são
  sincronizadas com a nuvem.
- Funcionalidade social (amigos e desafios): obrigatória desde 26/11/2026.

## Decisões tomadas

- Linguagem: Kotlin, Android nativo.
- Interface: Jetpack Compose.
- Base de dados local: Room (SQLite). A corrida é guardada sempre primeiro no telemóvel
  e funciona sem rede.
- Base de dados online (26/11, pedido do orientador): Firebase, com Authentication
  (contas) e Firestore (cópia das corridas, perfis, amigos, desafios). Sincronização
  quando houver rede. Guardar o percurso num só documento por corrida (polyline
  codificada), não um documento por ponto. Regras de segurança do Firestore desde o início.
- Mapas (26/11): Google Maps com Maps Compose, pela integração com o ecossistema
  Android/Google. O teste com MapLibre foi feito; o teste com Google Maps ficou por fazer.
- Localização: Fused Location Provider, com serviço em primeiro plano.
- Controlo de versões: Git e GitHub.
- O cronograma do plano não vai ser refeito.
- Gráficos (26/11): Vico.
- Nome do pacote (26/11): `pt.betuel.arranque`.
- Outras bibliotecas: WorkManager (sincronização), KSP (para a Room), ViewModel e
  Navigation Compose. Sem Hilt: as dependências ligam-se à mão, para se perceber o código.
- minSdk 26 (Android 8), para servir telemóveis mais antigos dos utilizadores de teste.
- Versões: criar o projeto com o Android Studio atualizado e aceitar as do modelo; usar as
  BoM da Firebase e do Compose; depois congelar e só atualizar se uma biblioteca o exigir.
- Chaves fora do Git: a do Maps em `local.properties`; `google-services.json` no `.gitignore`.
- Chave do Maps (02/12): num projeto Google Cloud separado, só para o Maps, com conta de
  faturação (obrigatória para o Maps, gratuito em Android). Assim a Firebase (`arranque-pap`)
  fica no plano Spark, sem risco de custos. Chave restrita ao pacote + SHA-1 e ao Maps SDK
  for Android.

## Decisões em aberto
- Que sugestões dos professores entram (aquecimento e alongamentos, partilha de
  resumo da corrida, relatórios e notificações, calorias, dashboard modular).
  Aguardar a opinião do orientador.

## Prazos (guião da PAP 26/27)

- 16 de outubro: entrega do plano de trabalho ao orientador.
- Fim do 1.º período, 26 de fevereiro e última semana de abril: versões
  intermédias do relatório e do produto.
- 14 de maio: versão para revisão final.
- 11 de junho (23:59): entrega final.
- 6 e 7 de julho: apresentação e defesa.
- Objetivo pessoal: funcionalidades principais prontas antes do estágio, em fevereiro.

## Forma de trabalhar

- Há dois PCs (notebook e desktop). Fazer `git pull` ao começar e
  `git commit` + `git push` ao acabar.
- Nunca fazer `git push` sem o Betuel pedir.
- Commits: é o Betuel que os faz. O Claude diz os comandos e sugere a mensagem, mas não corre
  `git add`/`git commit` (03/12: o Claude fez um commit sozinho e foi desfeito).
- Registar no diário tudo o que o Betuel fizer ou decidir (criar o repositório
  no GitHub, instalar ferramentas, etc.), e não só o que se faz com o Claude.
- Ir atualizando `docs/diario.md` e "Estado atual" ao longo da sessão, a cada passo
  concluído, e não só no fim (pedido do Betuel, 01/12).
- No fim de cada sessão, acrescentar uma entrada a `docs/diario.md` e
  atualizar "Estado atual" neste ficheiro.
- Documentos da PAP (guião, plano, cronograma) estão em `docs/pap/`.
- O Betuel está a aprender Kotlin e Android enquanto faz o projeto: explicar o
  que se faz e porquê, e rever o código com ele em vez de entregar código por entender.
- Metodologia (01/12): o Claude diz o que fazer passo a passo e explica em detalhe
  (Android Studio, consolas da Firebase e da Google Cloud, Gradle). Para código:
  1) dizer o que é preciso e mandar o Betuel pesquisar; 2) se ele não souber, explicar
  mais e mostrar o código; 3) se ainda não souber, escrever o código com comentários e
  fazer perguntas para confirmar que percebeu.
- Ritmo: um passo de cada vez, com calma; esperar que o Betuel confirme antes do passo
  seguinte. Nas consolas (Firebase, Google Cloud), dizer exatamente onde clicar e pedir-lhe
  que confirme que a alteração ficou guardada (a 02/12 uma restrição da chave não ficou).
- Perguntas para verificar o que aprendeu: depois de cada parte, escolha múltipla com
  respostas plausíveis, sem respostas óbvias e sem explicar a resposta na legenda das opções;
  sempre com a ferramenta de perguntas (AskUserQuestion), nunca em texto no chat (03/12: a
  resposta aparecia como sugestão na caixa de escrita). Também as perguntas de pesquisa.
  Depois de cada ronda, mostrar pergunta a pergunta: a resposta dele, se acertou, a certa e
  porquê, antes de passar ao passo seguinte (pedido de 03/12);
  explicar depois os erros. De vez em quando, uma ronda de perguntas abertas estilo júri da
  PAP, avaliada como um júri (o que esteve bem, o que faltou, onde o júri o apanhava).
- Revisão de código: ler e compilar do lado do Claude antes de o Betuel correr a app; apontar
  os erros com pistas, sem os corrigir logo (salvo no nível 3 da metodologia).
- Prints: o Betuel guarda-os em `print/` (ignorada pelo Git). A chave do Maps nunca vai para o
  chat nem para prints.
- A PAP avalia o trabalho do aluno. Não escrever o relatório por ele.
- Texto para o projeto em português de Portugal.

## Estado atual

- Plano de trabalho V1 entregue. Repositório no GitHub (github.com/BetuelRS/Arranque)
  ligado como `origin`. Android Studio instalado nos dois PCs.
- Apps de teste (`arranque-teste-maplibre` e `arranque-teste-googlemaps`): dadas como
  concluídas a 01/12. Não voltar a elas.
- 26/11: decididos Google Maps, Firebase (online) e funcionalidade social obrigatória.
- 27/11: diagrama da base de dados feito para mostrar ao orientador
  (`docs/base-de-dados/`). É só um exemplo: não é regra nem base para a app.
- 01/12 (desktop): projeto Android criado na raiz do repositório (Empty Activity/Compose,
  AGP 9.5.3, Compose BoM 2026.02.01, targetSdk 37), a correr no Redmi. Commit `2c6d11d`.
- 02/12: Kotlin subido de 2.2.10 para 2.4.21 (o Firebase Auth 25 exige-o).
- Ordem: 1) criar o projeto ✅; 2) ligar a Firebase ✅ (projeto `arranque-pap`, app registada
  com SHA-1 do desktop, Auth email/palavra-passe, Firestore em Madrid em modo de produção;
  catálogo: plugin google-services 4.6.0, BoM 35.2.0, auth e firestore; Logcat confirma
  "FirebaseApp initialization successful"; commit `53e32d0`); 3) Google Maps ✅ (projeto
  Google Cloud `arranque-maps`, ligado a uma conta de faturação, com orçamento só com alertas;
  Maps SDK for Android ativado;
  chave restrita; Maps Compose 9.0.1; Java 17; `EcraMapa` em `MainActivity.kt` mostra Palmela
  com marcador, testado no Redmi).
- Localização ✅ (03/12 a 09/12), em `EcraMapa` (`MainActivity.kt`): 1) permissões FINE + COARSE
  no Manifest, sem BACKGROUND; 2) pedido em tempo de execução (`temPermissao` com
  `checkSelfPermission`, `lancador` com `RequestMultiplePermissions`, `LaunchedEffect(Unit)` que
  pede as duas); 3) ponto azul (`MapProperties(mapType = NORMAL, isMyLocationEnabled =
  temPermissao)`); 4) Fused Location Provider (`play-services-location` 21.4.0; estado
  `posicaoAtual`; `LaunchedEffect(temPermissao)` com `getCurrentLocation(PRIORITY_HIGH_ACCURACY)`;
  `LaunchedEffect(posicaoAtual)` com `cameraPositionState.animate(newLatLngZoom(..., 17f))`).
  Tudo testado no Redmi, incluindo a 1.ª abertura (a câmara vai até ele logo depois de dar a
  permissão). Commit `ee90aa4` (passos 2 e 3); o passo 4 fica no commit do fim de 09/12.
- Revisão de 11/12 (2 de 4): já acerta `checkSelfPermission` vs `lancador.launch` e a ordem das
  declarações (regra do Kotlin). A rever: o `remember` não sobrevive ao fecho da app; o `launch`
  está num `LaunchedEffect` por causa das recomposições (não é `suspend`; quem é `suspend` é o
  `animate`). Ainda por fazer: explicar por palavras dele os comentários dos `LaunchedEffect`.
- Gravação da corrida (plano combinado a 11/12): 1) `requestLocationUpdates` no `EcraMapa` e
  percurso com `Polyline`; 2) passar para um serviço em primeiro plano; 3) Iniciar/Parar,
  distância, tempo e ritmo; 4) Room e lista. Próximo passo: ele pesquisa para o passo 1, parte A
  (`LocationRequest.Builder`, `LocationCallback`/`onLocationResult`, `removeLocationUpdates`,
  `DisposableEffect`/`onDispose`); depois, perguntas sobre a pesquisa (AskUserQuestion).
- Pendente (decidido a 15/12, fazer no **desktop**, não no notebook; está no README): mover
  `CLAUDE.md`, `docs/diario.md` e `docs/pap/` para um repositório privado `Arranque-docs`,
  clonado em `privado/` (ignorado pelo repositório público); o `CLAUDE.md` da raiz fica com
  `@privado/CLAUDE.md`. O histórico antigo continua público (reescrever fica para depois, se ele
  quiser).
- 15/12: entrega da versão intermédia do 1.º período ao orientador (produto + relatório/feedback);
  combinada outra entrega a 4/01/2027 com o trabalho das férias.
- 11/12 (notebook): app desinstalada do Redmi; a próxima sessão no desktop volta a exigir isso.
- Desktop: `JAVA_HOME` aponta para uma pasta inexistente; para correr o `gradlew` do lado do
  Claude, usar `JAVA_HOME="C:/Program Files/Android/Android Studio/jbr"`.
- Cronograma (análise de 02/12): ~3 semanas de atraso no desenvolvimento (Room e GPS por
  começar). Prioridade até à versão intermédia do fim do 1.º período: corrida por GPS gravada
  na Room e listada. Online (sincronização) e social depois do núcleo.
- Chave do Maps: `MAPS_API_KEY` no `local.properties`, lida no `app/build.gradle.kts`
  (`java.util.Properties` + `manifestPlaceholders`) e posta no Manifest (`<meta-data>`).
- Notebook (03/12): Android Studio atualizado, `git pull` feito e pasta Arranque aberta ✅.
  SHA-1 do notebook na Firebase ✅; `google-services.json` em `app/` ✅; `MAPS_API_KEY` no
  `local.properties` ✅. Chave do Maps: a restrição Apps Android estava vazia (a de 02/12 não
  ficou guardada); agora tem o pacote com os SHA-1 do desktop e do notebook ✅.
  Testado no Redmi a partir do notebook: mapa e Firebase a funcionar ✅. O projeto funciona
  nos dois PCs. Ao trocar de PC é preciso desinstalar a app (assinaturas de debug diferentes).
