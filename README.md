🦠 Coronavirus Tracker Application (Spring Boot)
📌 Overview

This project is a Spring Boot web application that tracks and displays real-time COVID-19 data across different countries and regions. It fetches live data from an external data source, processes it, and presents it in a user-friendly format.

🚀 Features
🌍 Track COVID-19 cases globally
📊 Displays total confirmed cases
📈 Shows daily increase in cases
🗺️ Country/region-wise statistics
⚡ Real-time data fetching from external API/CSV
🖥️ Simple and responsive web interface
🛠️ Tech Stack
Backend: Java, Spring Boot
Frontend: Thymeleaf, HTML, CSS
Build Tool: Maven
API/Data Source: Public COVID-19 dataset (CSV/API)
📂 Project Structure
Coronavirus-Tracker-Application
│── src/main/java
│   ├── controller        # Handles HTTP requests
│   ├── service           # Fetches & processes data
│   ├── model             # Data models
│
│── src/main/resources
│   ├── templates         # Thymeleaf HTML pages
│   ├── application.properties
│
│── pom.xml               # Maven dependencies
⚙️ How It Works
The application fetches COVID-19 data from an external source.
Data is parsed and stored in model objects.
The controller sends data to the frontend.
The UI displays statistics in a structured format.
▶️ Getting Started
1️⃣ Clone the Repository
git clone https://github.com/vazhmuni17/Coronavirus-Tracker-Application-Spring-Boot.git
cd Coronavirus-Tracker-Application-Spring-Boot
2️⃣ Run the Application
mvn spring-boot:run
3️⃣ Open in Browser
http://localhost:8080
📸 Screenshots

(Add your project screenshots here)

🔥 Future Enhancements
📊 Add charts using Chart.js
🔍 Search/filter by country
📱 Improve UI responsiveness
🔐 Add authentication (Spring Security)
⚡ Use WebClient instead of RestTemplate
🎯 Learning Outcomes
Built REST-based Spring Boot application
Worked with real-time data integration
Implemented MVC architecture
Improved backend & frontend integration
👨‍💻 Author

Vazhmuni P

Java Full Stack Developer (Fresher)
MCA Student
⭐ Contributing

Contributions are welcome! Feel free to fork and improve the project.

📄 License

This project is open-source and available under the MIT License.
