# ☁️ Cloud Dreams — Guia de Turismo

Aplicativo Android em **Kotlin** que apresenta destinos de viagem e permite que o usuário entre em contato com a agência em um toque, por telefone, mapa ou e-mail.

---

## ✨ Funcionalidades

- Lista de destinos com imagens, montada com `ListView` e adapter customizado.
- Tela de detalhes com pacote, hotel e telefone, com os dados passados entre telas via `Intent` extras.
- Ações rápidas usando **Intents implícitas**:
  - 📞 **Ligar:** `ACTION_DIAL`
  - 🗺️ **Abrir no mapa:** `ACTION_VIEW` com URI `geo:`
  - ✉️ **Enviar e-mail:** `ACTION_SENDTO` com assunto preenchido

## 🗂️ Estrutura

```
GuiaTurismo/app/src/main/
├── java/com/example/guiaturismo/
│   ├── MainActivity.kt      # lista de destinos
│   └── DetalhesActivity.kt  # detalhes + ações (ligar, mapa, e-mail)
└── res/                     # layouts, imagens e strings
```

## 🛠️ Tecnologias

- Kotlin
- Android SDK: Activities, Intents explícitas e implícitas, `ListView`
- Recursos de strings e layouts em XML
- Android Studio + Gradle

## ▶️ Como executar

1. Clone o repositório.
2. Abra a pasta `GuiaTurismo` no **Android Studio**.
3. Aguarde o **Gradle Sync** e rode o app em um emulador ou celular.

## 📚 Contexto

Projeto da disciplina de Desenvolvimento para Dispositivos Móveis, do curso de **ADS no IFSP Campus Araraquara**.

## 👩‍💻 Desenvolvido por

**Lauane Alves Santana** · [GitHub](https://github.com/lauanesantana)
