# 🔢 Jakarta EE Sequence Analyzer

A web-based application written in **Java (Jakarta EE)** that analyzes sequences of integers to determine their mathematical properties. It identifies whether a given sequence is **Arithmetic**, **Geometric**, or neither.

The project demonstrates a multi-tier architecture using **EJB (Enterprise JavaBeans)** for business logic, **JPA (Java Persistence API)** for database storage, and **Servlets** for request handling. It maintains a calculation history using both a persistent database connection and client-side **Cookies**.

## 🚀 Features

* 🧠 **Sequence Logic:** Automatically detects Arithmetic and Geometric progressions.
* 💾 **Dual Persistence:**
    * **Database:** Stores every checked sequence and its type using JPA entities (`SequenceRecord`, `SequenceTypeEntity`).
    * **Cookies:** Maintains a local history of calculations valid for 7 days.
* ⚙️ **EJB Components:** Utilizes **Stateless** beans for services and **Singleton** beans for logic.
* 📜 **History Management:** Dedicated view to list database records and manage/clear cookie history.
* 🧪 **Unit Testing:** Includes JUnit 5 tests to verify the sequence recognition algorithms.

## 📦 Installation & Usage

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/canonee/JakartaEE-Sequence-Analyzer
    cd JakartaEE-Sequence-Analyzer
    ```

2.  **Build the Project:**
    Ensure you have Maven installed.
    ```bash
    mvn clean install
    ```

3.  **Deployment:**
    * Deploy the generated `.war` file (from the `target/` directory) to a Jakarta EE compatible application server (e.g., Payara, GlassFish, or WildFly).
    * Ensure a database resource (Persistence Unit `Zadanie8PU`) is configured on the server.

4.  **Run the Application:**
    * Navigate to the deployed URL (e.g., `http://localhost:8080/Zadanie8web/SequenceController`).
    * Enter a sequence of numbers (e.g., `2 4 8 16`).
    * Click **Check** to see the result.
    * Click **View full history** to see database records or clear cookies.

## 📂 Project Structure

    JakartaEE-Sequence-Analyzer
    ├── src
    │   ├── main
    │   │   ├── java
    │   │   │   ├── entity          # JPA Entities (DB Models)
    │   │   │   ├── model           # Business Logic (Singleton EJB)
    │   │   │   ├── service         # Data Access Layer (Stateless EJB)
    │   │   │   └── servlets        # HTTP Request Controllers
    │   │   ├── resources
    │   │   └── webapp              # Web Content
    │   └── test
    │       └── java
    │           └── test/model      # JUnit Tests
    └── target                      # Build Output

## ℹ️ Information

* **Version:** v1.0
* **Technologies:** Java, Jakarta EE (Servlets, EJB, JPA), Maven, JUnit 5.
* **Logic:** The application validates that input contains at least two numbers before processing.
