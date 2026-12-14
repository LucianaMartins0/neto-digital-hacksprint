# 📱 Neto Digital — Assistente de Suporte Simplificado com IA

**Projeto 4 — Inteligência Artificial | HackSprint (Equipe 8)**  
*O seu companheiro para descomplicar o celular.*

---

## 💡 Sobre o Projeto
O **Neto Digital** é um aplicativo Android nativo desenvolvido durante a maratona **HackSprint** (Escola Nova Era) com o objetivo de promover a inclusão digital e a segurança de pessoas idosas ou com pouca familiaridade com tecnologia.

## 🎯 O Problema Real
No dia a dia de atendimentos de suporte ao cliente, é muito comum receber dúvidas básicas sobre o próprio aparelho celular, como dados móveis desativados sem querer, modo avião ligado, notificações bloqueadas, dificuldade para ajustar o tamanho da letra ou dúvidas sobre mensagens suspeitas (SMS e links de phishing). Como essas questões são configurações pessoais do dispositivo e não fazem parte do escopo das operadoras, muitos usuários acabam ficando sem orientação clara e acessível.

## ✨ A Solução
Um aplicativo com interface extremamente limpa, letras grandes, alto contraste e zero "tecniquês", integrado à Inteligência Artificial do Google configurada para agir como um assistente paciente e didático:

* **Tira-Dúvidas Passo a Passo:** Traduz problemas técnicos do aparelho em instruções curtas, numeradas e sem termos em inglês ou jargões de informática.
* **Detector de Golpes ("É Golpe?"):** Permite digitar ou colar mensagens suspeitas de SMS ou WhatsApp para receber uma análise clara e imediata sobre riscos de fraude.

## 🛠️ Tecnologias e Arquitetura (MVP)
Para garantir uma entrega ágil, funcional e acessível dentro do prazo da maratona, o projeto foi estruturado como um **MVP (Produto Mínimo Viável)** enxuto:

* **Linguagem & Plataforma:** Kotlin (Android Nativo) com ViewBinding e Material Design.
* **Inteligência Artificial:** Integração com a **Google Gemini API** (`GeminiService.kt`) utilizando *System Prompt* customizado para linguagem inclusiva, empática e acessível.
* **Interface Acessível:** Tela principal direta ao ponto, sem barreiras de login complexo, com foco total em legibilidade.

---

## 🚀 Como Executar o Projeto Localmente

Por motivos de segurança, a chave da API do Google Gemini não está incluída neste repositório público. Para rodar o aplicativo no seu computador ou celular:

1. **Gere uma chave gratuita:** Acesse o [Google AI Studio](https://aistudio.google.com/), faça login com sua conta Google e clique em **Get API key** → **Create API key**.
2. **Clone este repositório:**
   ```bash
   git clone https://github.com/LucianaMartins0/neto-digital-hacksprint.git
   ```
3. **Abra no Android Studio:** Abra a pasta do projeto no Android Studio e aguarde a sincronização do Gradle terminar.
4. **Configure a chave da API:**
   * Navegue até `app/src/main/java/br/com/netodigital/MainActivity.kt`.
   * Localize a variável `apiKey` (na linha 23) e substitua o texto pelo valor da sua chave:
     ```kotlin
     private val apiKey = "SUA_CHAVE_API_AQUI"
     ```
5. **Execute o app:** Conecte um dispositivo Android (ou inicie um emulador) e clique no botão **Run (`▶`)**.

---

## 👥 Desenvolvimento
* **Luciana Martins**
* **Vinicius Ulian**

## 📸 Telas do Aplicativo
<img width="369" height="800" alt="image" src="https://github.com/user-attachments/assets/53433c87-1610-45b5-a42f-f37b2c65407a" />


---
*Desenvolvido com empatia para tornar a tecnologia mais humana e acessível. 🚀*
