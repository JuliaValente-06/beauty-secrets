# 🗝️ Beauty Secrets

**Uma comunidade de maquiagem diversa, onde você encontra resenhas, tutoriais e novidades de influenciadoras verificadas pelas próprias marcas.**

---

## 💄 Sobre o projeto

O Beauty Secrets é um site de comunidade de maquiagem. Nele você pode consultar **resenhas, blogs e novidades** feitas por influenciadoras **verificadas pelas marcas**.

A verificação transforma a pessoa em **recomendadora oficial da marca**. Ela produz conteúdos como:

- 🎥 Vídeos divulgando os produtos
- 🌅 Makes para cada momento do dia
- 🧴 O que é cada produto e para que serve
- ✨ Como usar e qual a melhor forma de aplicar

## 🌍 Como a comunidade é organizada

A navegação segue um caminho do geral para o específico:

```
🌎 Nacionalidade (ex.: Coreia, EUA, Brasil)
 └── 🏷️ Marcas daquela região
      └── 👩 Influenciadoras por tom e tipo de pele
```

Assim, cada pessoa encontra recomendações de quem tem a pele parecida com a sua.

## 🔎 Filtros

Alguns exemplos dos filtros disponíveis:

- **Nacionalidade da marca:** Coreia, EUA, Brasil, Japão, França, China...
- **Marca** e **cor do produto**
- **Tom e subtom de pele** de quem fez a resenha (quente, frio ou neutro)
- **Tipo de pele:** oleosa, acneica, seca, mista, sensível, madura, desidratada...
- **Tipo de maquiagem:** pele, olhos, boca, sobrancelha
- **Estilo:** natural, dia a dia, glam, festa, noiva...

> As opções de cada filtro ficam guardadas no banco de dados, então novas categorias podem ser adicionadas sem alterar o código.

## 🤖 Assistente com IA

Para quem não quer procurar sozinha, o site terá um assistente que faz algumas perguntas:

- Qual o seu tom e subtom de pele?
- Qual o seu tipo de pele?
- Que tipo de maquiagem você quer ver?

Com as respostas, ele busca no banco de dados do site e recomenda **influenciadoras** e **marcas** que combinam com o seu perfil.

## 🗺️ Planejamento

- [ ] **Versão 1:** marcas, produtos, resenhas e filtros
- [ ] **Versão 2:** login, perfis e selo de verificado pela marca
- [ ] **Versão 3:** vídeos e blog
- [ ] **Versão 4:** assistente com IA que recomenda influenciadoras e marcas


## 📁 Estrutura do repositório

```
beauty-secrets/
├── frontend/   → interface do site (React)
└── backend/    → API e regras de negócio (Spring Boot)
```

## 🎨 Identidade visual

| Cor | Código |
|---|---|
| Cherry Cola | `#47131C` |
| Cotton Candy | `#FFD7E7` |
| Lemon Soda | `#FFFDE9` |

Símbolo: chave com coração e laço, desenhada pela Julia. Estilo rococó e aesthetic.

## 🚧 Status

Projeto em desenvolvimento.

## 👩‍💻 Autora

Feito por **Julia Valente D'Alessandro**, estudante de Engenharia da Computação no IBMEC.