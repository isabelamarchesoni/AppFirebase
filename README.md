# 🔥 App Android - AppFirebase

Aplicativo Android desenvolvido em **Kotlin** para gerenciamento completo de usuários utilizando **Firebase Authentication** e a interface padrão do **FirebaseUI**.

---

## 📋 Funcionalidades

### 1. 🏠 Tela de Boas-Vindas (`WelcomeActivity`)
Tela inicial do aplicativo com logo, título e botão de acesso ao login.

**Comportamento:**
- Se o usuário já estiver logado → redireciona automaticamente para `UserActivity`
- Botão **"Entrar"** → navega para a tela de login via FirebaseUI

---

### 2. 🔐 Tela de Login (`MainActivity` + FirebaseUI)
Interface padrão do **FirebaseUI** com suporte a múltiplos provedores de autenticação.

**Provedores disponíveis:**
- 📧 **E-mail e Senha** — cadastro, login e redefinição de senha integrados
- 🔵 **Google** — login com conta Google em um clique

**Comportamento:**
- E-mail novo → FirebaseUI oferece tela de **cadastro** automaticamente
- E-mail existente → FirebaseUI solicita **senha** para login
- Link **"Esqueceu a senha?"** → envia e-mail de redefinição via Firebase

---

### 3. 👤 Tela de Perfil (`UserActivity`)
Exibe as informações do usuário autenticado em um card estilizado.

**Dados exibidos:**
- Foto de perfil (quando disponível, ex: login com Google)
- Nome do usuário
- E-mail
- Provedor de login utilizado (`google.com` ou `password`)
- Botão **"Sair"** para logout

---

## 📸 Screenshots

<table>
  <tr>
    <th align="center">🏠 Tela de Boas-Vindas</th>
    <th align="center">🔐 Tela de Login (FirebaseUI)</th>
    <th align="center">👤 Tela de Perfil</th>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/TelaWelcome.jpeg" width="220" alt="Tela de Boas-Vindas"/></td>
    <td align="center"><img src="screenshots/TelaFireBase.jpeg" width="220" alt="Tela de Login FirebaseUI"/></td>
    <td align="center"><img src="screenshots/TelaPerfil.jpeg" width="220" alt="Tela de Perfil"/></td>
  </tr>
</table>

---

## 🗂️ Estrutura do Projeto

```
app/src/main/
├── java/br/edu/fatecpg/appfirebase/
│   ├── MainActivity.kt
│   ├── WelcomeActivity.kt
│   └── UserActivity.kt
└── res/
    ├── layout/
    │   ├── activity_main.xml
    │   ├── activity_welcome.xml
    │   └── activity_user.xml
    └── values/
        ├── colors.xml
        ├── strings.xml
        └── themes.xml
```

---

## 🛠️ Tecnologias

- **Linguagem:** Kotlin
- **SDK mínimo:** Android 21+ (Lollipop)
- **Autenticação:** Firebase Authentication
- **Interface de Login:** FirebaseUI Auth 8.0.2
- **Carregamento de imagem:** Glide 4.16.0
- **Provedores:** E-mail/Senha e Google Sign-In
- **View Binding:** Ativado

---

## ⚙️ Configuração do Firebase

1. Acesse o [Firebase Console](https://console.firebase.google.com/)
2. Crie um projeto e adicione um app Android
3. Baixe o `google-services.json` e coloque em `app/`
4. Ative em **Authentication → Método de login:**
   - ✅ E-mail/Senha
   - ✅ Google
5. Adicione o **SHA-1** do projeto em **Configurações → Seus apps**

---

## ▶️ Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/appfirebase.git
   ```
2. Abra o projeto no **Android Studio**
3. Adicione o arquivo `google-services.json` em `app/`
4. Conecte um dispositivo ou inicie um emulador
5. Certifique-se que a **Depuração USB** está ativada no dispositivo
6. Clique em **Run ▶️** (ou `Shift + F10`)

---

## 🧩 Dependências principais

```kotlin
// Firebase
implementation(platform("com.google.firebase:firebase-bom:33.0.0"))
implementation("com.google.firebase:firebase-auth-ktx")

// FirebaseUI
implementation("com.firebaseui:firebase-ui-auth:8.0.2")

// Google Sign-In
implementation("com.google.android.gms:play-services-auth:20.7.0")

// Glide
implementation("com.github.bumptech.glide:glide:4.16.0")
```
