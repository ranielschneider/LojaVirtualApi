# Loja Virtual API

Aplicativo Android de catálogo de produtos, consumindo uma API pública e exibindo os itens em uma lista navegável com tela de detalhes.

## ✨ Funcionalidades

- Listagem de produtos com imagem, categoria, preço e desconto
- Tela de detalhes com descrição completa, avaliação e estoque
- Carregamento de imagens remotas
- Indicador de progresso durante o carregamento dos dados

## 🛠️ Tecnologias

- **Kotlin**
- **View System** (XML) com **ViewBinding**
- **RecyclerView** para a listagem de produtos
- **Retrofit + Gson** — consumo da API REST
- **Glide** — carregamento de imagens
- **Coroutines** (`lifecycleScope`) para chamadas assíncronas
- API consumida: [DummyJSON](https://dummyjson.com/) (endpoint `/products`)

## 🚀 Como rodar o projeto

1. Clone o repositório:
   ```bash
   git clone https://github.com/ranielschneider/LojaVirtualApi.git
   ```
2. Abra no Android Studio e deixe o Gradle sincronizar.
3. Rode em um emulador ou dispositivo físico com **minSdk 24** ou superior.

Ao abrir o app, a lista de produtos é carregada automaticamente. Tocar em um produto abre a tela de detalhes com as informações completas.

## 📖 Sobre o projeto

Projeto desenvolvido para praticar o consumo de APIs REST em Android usando **Retrofit**, navegação entre telas com `Intent`, e o **View system tradicional** (XML + ViewBinding), como base antes de migrar para arquiteturas mais robustas (MVVM) e Jetpack Compose.

## 👤 Autor

**Raniel Schneider**
[GitHub](https://github.com/ranielschneider) · [LinkedIn](https://linkedin.com/in/raniel-schneider-79006b50)
