-- Arranque: modelo de dados de referência (26/11/2026)
-- SQLite. No telemóvel (Room) ficam as tabelas locais e as sincronizadas;
-- as tabelas sociais existem só online (Firestore) e estão aqui como referência.
-- Unidades: metros, segundos, datas em milissegundos. Booleanos: 0 ou 1.

PRAGMA foreign_keys = ON;

-- ---------- Pessoa ----------

CREATE TABLE Utilizador (            -- Perfil da pessoa: dados que quase não mudam
  id               TEXT PRIMARY KEY, -- id da conta Firebase
  nome             TEXT NOT NULL,
  nome_publico     TEXT NOT NULL UNIQUE,
  email            TEXT NOT NULL,
  data_nascimento  TEXT NOT NULL,    -- AAAA-MM-DD
  sexo             TEXT NOT NULL,
  altura_cm        INTEGER NOT NULL CHECK (altura_cm > 0),
  data_criacao     INTEGER NOT NULL,
  atualizado_em    INTEGER NOT NULL,
  apagado          INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE RegistoPeso (           -- Histórico do peso
  id               TEXT PRIMARY KEY,
  utilizador_id    TEXT NOT NULL REFERENCES Utilizador(id),
  data             INTEGER NOT NULL,
  peso_kg          REAL NOT NULL CHECK (peso_kg > 0),
  atualizado_em    INTEGER NOT NULL,
  apagado          INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE AvaliacaoFisica (       -- Respostas do questionário
  id                         TEXT PRIMARY KEY,
  utilizador_id              TEXT NOT NULL REFERENCES Utilizador(id),
  data                       INTEGER NOT NULL,
  nivel_atividade            TEXT NOT NULL CHECK (nivel_atividade IN ('sedentario','leve','moderado','ativo')),
  dias_por_semana            INTEGER NOT NULL CHECK (dias_por_semana BETWEEN 1 AND 7),
  km_semana_atual            REAL NOT NULL,
  maior_distancia_recente_m  REAL NOT NULL,
  minutos_seguidos           INTEGER NOT NULL,
  tempo_5km_s                INTEGER,
  restricoes_saude           INTEGER NOT NULL DEFAULT 0,
  atualizado_em              INTEGER NOT NULL,
  apagado                    INTEGER NOT NULL DEFAULT 0
);

-- ---------- Treino adaptativo ----------

CREATE TABLE PlanoTreino (           -- Catálogo: planos base
  id                  TEXT PRIMARY KEY,
  objetivo            TEXT NOT NULL CHECK (objetivo IN ('comecar','perder_peso','ritmo','maratona')),
  nome                TEXT NOT NULL,
  volume_pico_semana  REAL NOT NULL,
  longa_alvo          REAL NOT NULL,
  semanas_reducao     INTEGER NOT NULL
);

CREATE TABLE TreinoBase (            -- Catálogo: modelos de sessão por fase
  id                  TEXT PRIMARY KEY,
  plano_id            TEXT NOT NULL REFERENCES PlanoTreino(id),
  fase                TEXT NOT NULL CHECK (fase IN ('base','construcao','pico','reducao')),
  ordem               INTEGER NOT NULL,
  tipo                TEXT NOT NULL CHECK (tipo IN ('leve','intervalos','longa')),
  percentagem_volume  REAL NOT NULL CHECK (percentagem_volume BETWEEN 0 AND 1),
  estrutura           TEXT
);

CREATE TABLE PlanoAtivo (            -- Plano que o utilizador segue
  id              TEXT PRIMARY KEY,
  utilizador_id   TEXT NOT NULL REFERENCES Utilizador(id),
  plano_id        TEXT NOT NULL REFERENCES PlanoTreino(id),
  avaliacao_id    TEXT NOT NULL REFERENCES AvaliacaoFisica(id),
  valor_alvo      REAL,
  data_inicio     INTEGER NOT NULL,
  data_pedida     INTEGER,
  data_estimada   INTEGER NOT NULL,
  data_minima     INTEGER NOT NULL,
  data_alvo       INTEGER NOT NULL CHECK (data_alvo >= data_minima),
  semana_atual    INTEGER NOT NULL DEFAULT 1,
  fator_carga     REAL NOT NULL DEFAULT 1.0,
  estado          TEXT NOT NULL CHECK (estado IN ('ativo','concluido','abandonado')),
  atualizado_em   INTEGER NOT NULL,
  apagado         INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE TreinoPlaneado (        -- Sessão do plano, ajustada à pessoa
  id                TEXT PRIMARY KEY,
  plano_ativo_id    TEXT NOT NULL REFERENCES PlanoAtivo(id),
  treino_base_id    TEXT NOT NULL REFERENCES TreinoBase(id),
  data_prevista     INTEGER NOT NULL,
  tipo              TEXT NOT NULL,
  distancia_alvo_m  REAL,
  duracao_alvo_s    INTEGER,
  ritmo_alvo_s_km   INTEGER,
  estrutura         TEXT,
  estado            TEXT NOT NULL CHECK (estado IN ('por_fazer','cumprido','falhado')),
  atualizado_em     INTEGER NOT NULL,
  apagado           INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE AjusteCarga (           -- Decisões do algoritmo adaptativo
  id              TEXT PRIMARY KEY,
  plano_ativo_id  TEXT NOT NULL REFERENCES PlanoAtivo(id),
  data            INTEGER NOT NULL,
  fator_antes     REAL NOT NULL,
  fator_depois    REAL NOT NULL,
  motivo          TEXT NOT NULL,
  atualizado_em   INTEGER NOT NULL,
  apagado         INTEGER NOT NULL DEFAULT 0
);

-- ---------- Corridas ----------

CREATE TABLE Corrida (               -- Uma corrida registada
  id                TEXT PRIMARY KEY,
  utilizador_id     TEXT NOT NULL REFERENCES Utilizador(id),
  treino_id         TEXT REFERENCES TreinoPlaneado(id),  -- vazio se for corrida livre
  inicio            INTEGER NOT NULL,
  fim               INTEGER NOT NULL,
  duracao_s         INTEGER NOT NULL,   -- em movimento
  tempo_total_s     INTEGER NOT NULL,   -- com pausas
  distancia_m       REAL NOT NULL,
  ritmo_medio_s_km  INTEGER,
  ganho_elevacao_m  REAL,
  esforco           INTEGER CHECK (esforco BETWEEN 1 AND 10),
  visibilidade      TEXT NOT NULL DEFAULT 'privada' CHECK (visibilidade IN ('privada','amigos')),
  percurso          TEXT,               -- polyline codificada
  sincronizada      INTEGER NOT NULL DEFAULT 0,
  atualizado_em     INTEGER NOT NULL,
  apagado           INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE PontoGPS (              -- Pontos gravados durante a corrida (só local)
  id          INTEGER PRIMARY KEY AUTOINCREMENT,
  corrida_id  TEXT NOT NULL REFERENCES Corrida(id),
  segmento    INTEGER NOT NULL,
  ordem       INTEGER NOT NULL,
  latitude    REAL NOT NULL,
  longitude   REAL NOT NULL,
  altitude    REAL,
  precisao_m  REAL NOT NULL,
  instante    INTEGER NOT NULL
);

-- ---------- Metas e conquistas ----------

CREATE TABLE Meta (                  -- Objetivo pessoal com prazo
  id             TEXT PRIMARY KEY,
  utilizador_id  TEXT NOT NULL REFERENCES Utilizador(id),
  tipo           TEXT NOT NULL,
  valor_alvo     REAL NOT NULL,
  data_inicio    INTEGER NOT NULL,
  data_fim       INTEGER NOT NULL,
  cumprida       INTEGER NOT NULL DEFAULT 0,
  atualizado_em  INTEGER NOT NULL,
  apagado        INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE Conquista (             -- Catálogo: medalhas
  id              TEXT PRIMARY KEY,
  nome            TEXT NOT NULL,
  descricao       TEXT NOT NULL,
  tipo_condicao   TEXT NOT NULL,
  valor_condicao  REAL NOT NULL
);

CREATE TABLE ConquistaObtida (       -- Medalhas ganhas
  utilizador_id  TEXT NOT NULL REFERENCES Utilizador(id),
  conquista_id   TEXT NOT NULL REFERENCES Conquista(id),
  data           INTEGER NOT NULL,
  atualizado_em  INTEGER NOT NULL,
  apagado        INTEGER NOT NULL DEFAULT 0,
  PRIMARY KEY (utilizador_id, conquista_id)
);

-- ---------- Social (só online, aqui como referência) ----------

CREATE TABLE Amizade (
  utilizador_id  TEXT NOT NULL REFERENCES Utilizador(id),
  amigo_id       TEXT NOT NULL REFERENCES Utilizador(id),
  estado         TEXT NOT NULL CHECK (estado IN ('pendente','aceite')),
  data           INTEGER NOT NULL,
  PRIMARY KEY (utilizador_id, amigo_id),
  CHECK (utilizador_id <> amigo_id)
);

CREATE TABLE Desafio (
  id           TEXT PRIMARY KEY,
  criador_id   TEXT NOT NULL REFERENCES Utilizador(id),
  nome         TEXT NOT NULL,
  tipo         TEXT NOT NULL,
  valor_alvo   REAL NOT NULL,
  data_inicio  INTEGER NOT NULL,
  data_fim     INTEGER NOT NULL CHECK (data_fim > data_inicio)
);

CREATE TABLE ParticipanteDesafio (
  desafio_id     TEXT NOT NULL REFERENCES Desafio(id),
  utilizador_id  TEXT NOT NULL REFERENCES Utilizador(id),
  progresso      REAL NOT NULL DEFAULT 0,  -- calculado mas guardado (desempenho e privacidade)
  estado         TEXT NOT NULL CHECK (estado IN ('convidado','aceite','concluido')),
  PRIMARY KEY (desafio_id, utilizador_id)
);
