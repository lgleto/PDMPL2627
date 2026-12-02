# Sumários — Programação de Dispositivos Móveis

Ano letivo 2026/2027. Período de 15 de setembro a 1 de dezembro de 2026.

## Horário
**terça-feira**: 18h-20h
**terça-feira**: 20h-22h

---

## 15/09/2026 — terça-feira (18h-20h)

**Título:** Apresentação da unidade curricular

**Descrição:** Apresentação dos objetivos, dos conteúdos programáticos, da metodologia e da avaliação. Enquadramento do desenvolvimento de aplicações para plataformas móveis.

## 15/09/2026 — terça-feira (20h-22h)

**Título:** Fundamentos da linguagem Kotlin

**Descrição:** Sintaxe de Kotlin: variáveis imutáveis e mutáveis, tipos e inferência de tipos, funções e parâmetros com valor por omissão. Estruturas de controlo de fluxo. Nulidade e chamadas seguras. Funções de ordem superior e lambdas.

## 22/09/2026 — terça-feira (18h-20h)

**Título:** Estrutura de uma aplicação com Jetpack Compose

**Descrição:** Projeto Android com Jetpack Compose. `Activity`, `setContent` e tema da aplicação. Primeiro ecrã composto dentro de um `Scaffold`.

## 22/09/2026 — terça-feira (20h-22h)

**Título:** Funções composable, estado e eventos

**Descrição:** Funções composable, previsualização e disposição de texto e botões em `Column`. Estado com `remember` e `mutableStateOf`. Evento de clique que atualiza o texto apresentado.

## 29/09/2026 — terça-feira (18h-20h)

**Título:** Layout em grelha e componente reutilizável

**Descrição:** Grelha com `Column` e `Row`. Distribuição do espaço com pesos e espaçamento. Componente reutilizável, com cor do tema Material distinta para ações diferentes.

## 29/09/2026 — terça-feira (20h-22h)

**Título:** Estado do ecrã e introdução de valores

**Descrição:** Vários estados no mesmo ecrã: valor apresentado, valor em espera e operação pendente. Introdução de dígitos e do separador decimal. Primeira operação binária ainda tratada na interface, e reposição do modo de introdução após cada operador.

## 06/10/2026 — terça-feira (18h-20h)

**Título:** Separação entre interface e lógica

**Descrição:** Extração da lógica para uma classe independente da interface. Enumerado para um conjunto fechado de operações, com propriedades e `when`. A interface delega o cálculo e limita-se ao estado que apresenta.

## 06/10/2026 — terça-feira (20h-22h)

**Título:** Operações binárias, unárias e reposição do estado

**Descrição:** Operações binárias e unárias: soma, subtração, multiplicação, divisão, raiz quadrada, percentagem e troca de sinal. Igualdade, limpeza do acumulador e reposição do estado apresentado.

## 13/10/2026 — terça-feira (18h-20h)

**Título:** Listas lazy e modelo de dados

**Descrição:** Modelo de dados com `data class`. Apresentação de uma coleção com `LazyColumn`, compondo cada elemento a partir dos campos do modelo.

## 13/10/2026 — terça-feira (20h-22h)

**Título:** Pedidos HTTP, ViewModel e estado da interface

**Descrição:** Pedidos HTTP e interpretação de respostas JSON. Arquitetura com `ViewModel`, `StateFlow` e atualização do ecrã a partir do estado. Exposição da coleção, do estado de carregamento e dos erros.

## 20/10/2026 — terça-feira (18h-20h)

**Título:** Imagens remotas e formatação de datas

**Descrição:** Carregamento de uma imagem a partir de um endereço, com imagem de recurso quando o endereço não existe. Formatação de uma data recebida do servidor, com funções de extensão.

## 20/10/2026 — terça-feira (20h-22h)

**Título:** WebView e navegação com argumentos

**Descrição:** Apresentação de um endereço numa `WebView`. Navegação entre lista e detalhe, com valores passados como argumentos da rota.

## 27/10/2026 — terça-feira (18h-20h)

**Título:** Tema Material 3, barra superior e partilha

**Descrição:** Tema Material 3 com paletas para modo claro e modo escuro. Barra superior e regresso na pilha de ecrãs. `Intent` implícito para partilhar texto.

## 27/10/2026 — terça-feira (20h-22h)

**Título:** Navegação inferior e autenticação

**Descrição:** Organização do código em pacotes por responsabilidade. Barra de navegação inferior e destinos que filtram uma coleção. Ecrã de autenticação com `ViewModel`, validação de email e palavra-passe, e início de sessão com Firebase Authentication.

## 10/11/2026 — terça-feira (18h-20h)

**Título:** Modelos no Cloud Firestore e escuta em tempo real

**Descrição:** Modelos com `data class` mapeados para documentos. Gravação de um documento depois do início de sessão. Escuta de uma coleção com `addSnapshotListener`, consulta com `whereArrayContains` e exposição do carregamento e da lista vazia num `StateFlow`.

## 10/11/2026 — terça-feira (20h-22h)

**Título:** Subcoleções, atualização de campos e navegação

**Descrição:** Rotas com `sealed class` e argumentos. Criação de documentos numa coleção e numa subcoleção. Atualização de um campo de um documento. Barra superior com regresso na pilha e término de sessão.

## 24/11/2026 — terça-feira (18h-20h)

**Título:** Repositório, Flow e injeção de dependências

**Descrição:** O `ViewModel` deixa de aceder à fonte de dados e depende de um repositório. O repositório devolve um `Flow`, emite um `ResultWrapper` (`sealed class` com Loading, Success e Error) e corre em `Dispatchers.IO`. Tarefas do Firebase suspensas com `await()`. Ouvintes convertidos em `Flow` com `callbackFlow`. Hilt com `@HiltAndroidApp`, `@Module`, `@Provides`, `@Singleton`, `@HiltViewModel` e `@Inject`. O `ViewModel` recolhe o fluxo com `onEach` e `launchIn(viewModelScope)`.

## 24/11/2026 — terça-feira (20h-22h)

**Título:** Persistência local com Room

**Descrição:** Entidade com `@Entity` e `@PrimaryKey`, e conversores de colunas para tipos que o SQLite não guarda. `@Dao` com `@Query`, `@Insert` e funções `suspend`. Base criada com `Room.databaseBuilder` e o DAO fornecido pelo módulo do Hilt. O repositório grava o resultado remoto na base e lê-a de volta.

## 01/12/2026 — terça-feira (18h-20h)

**Título:** ViewModel injetado na composição

**Descrição:** A função composable obtém o `ViewModel` com `hiltViewModel`, para receber o repositório já injetado. Os ecrãs que ainda chamavam a fonte de dados passam a depender só do repositório.

## 01/12/2026 — terça-feira (20h-22h)

**Título:** Escrita assíncrona através do repositório

**Descrição:** A escrita devolve um `Flow` de `ResultWrapper` e só emite Success depois de `await()` sobre a tarefa. O `ViewModel` recolhe esse fluxo em `viewModelScope` e atualiza o carregamento e o erro do ecrã.
