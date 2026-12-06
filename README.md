# BlackBattleship — Testes de Caixa-Preta (Ficha 5)

## Elementos do Grupo
* **Dinis** — LEI-129820
* **Duarte** — LEI-129851
* **Daniel** — LEI-129853

🎥 **[Ver Vídeo de Demonstração no YouTube](https://youtu.be/p-sBY5tEJL4)**

## Product Backlog

**Jogo analisado:** Battleship Online – [papergames.io](https://papergames.io/en/battleship)

### Páginas consultadas
- **Página principal do jogo:** https://papergames.io/en/battleship
- **Jogo contra o robot:** `https://papergames.io/en/r/<id-do-jogo>`
- **Criar torneio:** https://papergames.io/en/t/create-tournament?game=Battleships
- **Os meus torneios:** https://papergames.io/en/t/my-tournaments
- **Ranking diário:** https://papergames.io/en/t/eDO19IOGo
- **Remover anúncios:** https://papergames.io/en/pricing/plus

### Divisão das user stories

| Membro | Número | User stories |
| :--- | :---: | :--- |
| Duarte | 129851 | US1 – US4 (página principal e navegação) |
| Dinis | 129820 | US5 – US8 (jogo contra o robot) |
| Daniel | 129853 | US9 – US12 (amigos, torneios e planos) |

---

### Página principal e navegação

#### US1 – Consultar as regras do jogo
> **Como** jogador novo, **quero** ler as regras na página principal **para** perceber como se joga antes de começar.

- **Critérios de aceitação:**
    - A página principal mostra a secção `"Rules of Battleship game online"`.
    - As regras indicam a grelha de `10x10` e a frota de cinco navios.
    - A página mostra as armas disponíveis (míssil simples, grande, chuva de mísseis e nuclear).

#### US2 – Navegar para outros jogos
> **Como** jogador, **quero** aceder a outros jogos a partir do menu **para** experimentar jogos semelhantes.

- **Critérios de aceitação:**
    - O botão de menu (`☰`) abre a lista de jogos.
    - Ao clicar em `"Tic Tac Toe"`, o URL passa a conter `/en/tic-tac-toe`.
    - Ao clicar em `"Battleship"`, volto à página da batalha naval.

#### US3 – Consultar o ranking diário
> **Como** jogador competitivo, **quero** ver o ranking diário **para** comparar a minha pontuação com a de outros jogadores.

- **Critérios de aceitação:**
    - A página principal mostra a lista do ranking diário com nome e pontuação.
    - É visível o tempo que falta para o ranking terminar.
    - O link `"See all"` abre a página completa do torneio diário (`/en/t/...`).

#### US4 – Consultar as perguntas frequentes
> **Como** jogador, **quero** ler as perguntas frequentes **para** esclarecer dúvidas sem ter de contactar o suporte.

- **Critérios de aceitação:**
    - A secção `"Frequently asked questions"` está visível na página principal.
    - Existe a pergunta `"How many ships are in Battleship?"` com a respetiva resposta.

---

### Jogo contra o robot

#### US5 – Escolher um nickname
> **Como** jogador sem conta, **quero** escolher um nickname **para** ser identificado durante o jogo.

- **Critérios de aceitação:**
    - Ao clicar em `"Play vs robot"` sem nickname, aparece a janela `"Who are you?"`.
    - Depois de escrever o nickname e clicar em `"Continue"`, a janela fecha.
    - O nickname aparece no topo do ecrã de jogo.

#### US6 – Iniciar um jogo contra o robot
> **Como** jogador, **quero** jogar contra o computador **para** poder jogar a qualquer hora sem precisar de adversário.

- **Critérios de aceitação:**
    - Ao clicar em `"Play vs robot"`, o URL passa a conter `/en/r/`.
    - Aparece a mensagem `"Game started!"`.
    - O adversário apresentado é o robot (`"Paper Man"`).

#### US7 – Ver a minha frota e as minhas armas
> **Como** jogador, **quero** ver os meus navios e as armas disponíveis **para** planear o ataque.

- **Critérios de aceitação:**
    - O tabuleiro `"Your boats"` é mostrado com os navios já colocados.
    - O contador de armas mostra 2 mísseis grandes no início do jogo.
    - Aparece a indicação `"Attack your opponent!"` quando é a minha vez.

#### US8 – Abandonar um jogo
> **Como** jogador, **quero** poder abandonar um jogo em curso **para** sair quando não quiser continuar.

- **Critérios de aceitação:**
    - O botão `"Abort game"` está visível durante o jogo.
    - Ao clicar e confirmar, o jogo termina e deixo de estar no tabuleiro.

---

### Amigos, torneios e planos

#### US9 – Convidar um amigo para jogar
> **Como** jogador, **quero** criar um jogo privado e partilhar um link **para** jogar com um amigo.

- **Critérios de aceitação:**
    - Ao clicar em `"Play with a friend"`, é criada uma sala de jogo.
    - É mostrado um link de convite que pode ser copiado.

#### US10 – Criar um torneio
> **Como** organizador, **quero** criar um torneio privado **para** jogar com o meu grupo.

- **Critérios de aceitação:**
    - Ao clicar em `"Create tournament"`, o URL passa a conter `/en/t/create-tournament?game=Battleships`.
    - O formulário de criação de torneio é apresentado com o jogo Battleship selecionado.

#### US11 – Consultar os meus torneios
> **Como** jogador, **quero** ver a lista dos meus torneios **para** acompanhar aqueles em que participo.

- **Pré-condição:** o jogador já escolheu um nickname (sem isso o site mostra *"You are not authenticated"*).
- **Critérios de aceitação:**
    - O menu tem a opção `"My tournaments"`.
    - Ao clicar, o URL passa a conter `/en/t/my-tournaments` e o título da página é `"My tournaments"`.

#### US12 – Consultar as opções para remover anúncios
> **Como** jogador, **quero** conhecer o plano que remove os anúncios **para** decidir se vale a pena subscrever.

- **Critérios de aceitação:**
    - O link `"Remove ads"` no rodapé abre a página `/en/pricing/plus`.
    - A página mostra o preço e as vantagens do plano.
