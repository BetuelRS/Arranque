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
- Extra opcional, só se houver tempo: funcionalidade social (amigos e desafios).

## Decisões tomadas

- Linguagem: Kotlin, Android nativo.
- Interface: Jetpack Compose.
- Base de dados: Room (SQLite), dados guardados só no telemóvel.
- Localização: Fused Location Provider, com serviço em primeiro plano.
- Controlo de versões: Git e GitHub.

## Decisões em aberto

- Biblioteca de mapas: Google Maps (Maps Compose) ou MapLibre com OpenFreeMap.
  Decidir antes de começar o registo por GPS (novembro).
- Biblioteca de gráficos.
- Nome do pacote Android (ex.: pt.<algo>.arranque).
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
- Registar no diário tudo o que o Betuel fizer ou decidir (criar o repositório
  no GitHub, instalar ferramentas, etc.), e não só o que se faz com o Claude.
- No fim de cada sessão, acrescentar uma entrada a `docs/diario.md` e
  atualizar "Estado atual" neste ficheiro.
- Documentos da PAP (guião, plano, cronograma) estão em `docs/pap/`.
- O Betuel está a aprender Kotlin e Android enquanto faz o projeto: explicar o
  que se faz e porquê, e rever o código com ele em vez de entregar código por entender.
- A PAP avalia o trabalho do aluno. Não escrever o relatório por ele.
- Texto para o projeto em português de Portugal.

## Estado atual

- Plano de trabalho V1 escrito e pronto a entregar.
- Repositório Git local criado; repositório no GitHub criado (github.com/BetuelRS/Arranque) e ligado como `origin`, falta o primeiro `push`. Ainda não há projeto Android.
- Próximo passo: instalar o Android Studio, criar o projeto base com Compose e
  fazer a primeira app de teste.
