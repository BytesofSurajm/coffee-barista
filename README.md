☕ Coffee Barista — Your AI-Powered Coffee Assistant

Your mood. Your coffee. Your AI barista.

Ever wondered what coffee matches your mood? Let’s build an AI-powered coffee assistant using Java, Spring Boot, Spring AI and Google Gemini!

This is a beginner-friendly, hands-on project where you will learn how to connect a Java application with Generative AI and build a simple interactive website.

🚀 What Are We Building?

Coffee Barista is an AI-powered web application that recommends creative coffee recipes based on your mood and temperature preference.

Choose your mood, select your coffee preference, and let Gemini become your personal barista!

☕ Features

* 😊 Mood-based coffee recommendations.
* 🌡️ Hot and cold coffee preferences.
* 🤖 AI-generated recipes using Google Gemini.
* 🌐 Interactive web interface.
* 🧠 Bengaluru-inspired coffee personality.

👀 How It Works

        Choose Your Mood
               |
               v
    Select Coffee Preference
               |
               v
       Click Brew My Coffee
               |
               v
        Spring Boot API
               |
               v
           Spring AI
               |
               v
        Google Gemini
               |
               v
     Your Personalised Coffee

🛠️ Technology Stack

Technology	What We Use It For
Java 24	Backend programming
Spring Boot 4.2.0	Building the application
Spring AI 2.0.0	Integrating Generative AI
Google Gemini	Generating coffee recommendations
Maven	Managing dependencies
HTML, CSS, JavaScript	Building the user interface
REST API	Connecting frontend and backend

💻 Before You Start

Make sure you have:

* A laptop running macOS or Windows.
* Java JDK 24.
* Git.
* VS Code or IntelliJ IDEA.
* Internet connection.
* A Google Gemini API key.

No need to install Node.js, Python, Docker or a database!

🎯 Let’s Build It!

Step 1 — Clone the Repository

Open Terminal (macOS) or PowerShell (Windows).

git clone https://github.com/BytesofSurajm/coffee-barista.git

Move into the project folder:

cd coffee-barista

Step 2 — Get Your Gemini API Key

1. Visit Google AI Studio.
2. Sign in with your Google account.
3. Create your own API key.
4. Copy and keep it safe.

⚠️ Important: Never share your API key or upload it to GitHub. Every student should use their own API key.

Step 3 — Configure Your API Key

macOS — Terminal

export GOOGLE_API_KEY="YOUR_GEMINI_API_KEY"

Windows — PowerShell

$env:GOOGLE_API_KEY="YOUR_GEMINI_API_KEY"

Replace the placeholder with your actual key.

Step 4 — Run the Application

macOS

chmod +x mvnw
./mvnw spring-boot:run

Windows

.\mvnw.cmd spring-boot:run

Wait until Spring Boot starts successfully.

Step 5 — Open Your AI Coffee Barista

Open your browser:

http://localhost:8080/

Select your mood, choose your coffee preference, and click Brew My Coffee.

That’s it! Your AI barista is ready. ☕

🧪 Want to Experiment?

Once your application is working, try these challenges:

Challenge	What to Build
Level 1	Add more moods such as Romantic, Lazy and Adventurous.
Level 2	Add coffee strength: Mild, Medium and Strong.
Level 3	Add sugar-free and dairy-free preferences.
Level 4	Give your AI barista a unique personality.
Level 5	Design your own coffee recommendation cards.

Don’t just run the project. Experiment, break things, learn and build something of your own!

🧠 What Will You Learn?

By completing this project, you will understand:

* How a Spring Boot application works.
* How to create and test REST APIs.
* How to integrate Google Gemini using Spring AI.
* How frontend and backend communicate.
* How to use environment variables securely.
* How to build an application powered by Generative AI.

📁 Project Structure

coffee-barista/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/demo/coffee/
│       │       ├── CoffeeApplication.java
│       │       └── CoffeeController.java
│       │
│       └── resources/
│           ├── application.properties
│           └── static/
│               └── index.html
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md

🐛 Need Help?

Issue	Try This
Java not recognised	Check your Java 24 installation.
API key error	Verify your GOOGLE_API_KEY.
Port 8080 occupied	Stop the application using that port.
Application not opening	Check whether Spring Boot started successfully.
Gemini request failing	Check your API key, model access and quota.

For detailed setup instructions and troubleshooting, follow the project guide in this repository’s learning materials.

🌟 A Small Project. A Big Learning Experience.

You don’t need to be an AI expert to build your first AI-powered application.

Start with curiosity. Follow the steps. Experiment with the code.

Built for learning. Powered by AI. Served with coffee. ☕

Happy Building! 🚀

⸻

Project: Coffee Barista
Category: Generative AI | Java | Full-Stack Development
Repository: BytesofSurajm/coffee-barista
