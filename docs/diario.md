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
