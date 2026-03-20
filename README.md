# Extensible Document Editor (Java)

## 📌 Overview

This project is a modular and extensible document editor system built using Java. It demonstrates core object-oriented programming concepts by allowing different types of document elements (such as text, images, and videos) and multiple storage mechanisms.

The system is designed to be easily extendable without modifying existing code.

---

## 🚀 Features

### 🧩 Document Elements

* Text
* Image
* Video
* Can be extended to support more element types (Audio, Tables, etc.)

### 🖨️ Rendering

* Centralized renderer processes all document elements
* Each element defines its own rendering behavior using polymorphism

### 💾 Storage Options

* File Storage
* Database Storage
* Cloud Storage
* New storage types can be added easily

---

## 🧠 Design Concepts Used

* **Interface-Based Design**
  → Common interfaces for elements and storage

* **Open/Closed Principle (OCP)**
  → System is open for extension but closed for modification

* **Polymorphism**
  → Different element types implement the same interface with different behavior

---

## 📂 Project Structure

```
extensible-document-editor-java/
│
├── src/
│   └── DocumentEditorClient.java
│
├── README.md
└── .gitignore
```

---

## ▶️ How to Run

### Option 1: Run from root folder

1. Compile:

```bash
javac src/DocumentEditorClient.java
```

2. Run:

```bash
java -cp src DocumentEditorClient
```

---

### Option 2: Run from src folder

```bash
cd src
javac DocumentEditorClient.java
java DocumentEditorClient
```

---

## 📦 Sample Output

```
Hello,manvitha![Image:picture.jpg][Video: video.mp4]
Saving to the filestorage
Saving to the db
Saving to the cloud
```

---

## 🔧 Extending the System

### ➤ Add a New Document Element

1. Create a class implementing `DocumentElement`
2. Implement the `render()` method

Example:

```java
class AudioElement implements DocumentElement {
    public String render() {
        return "[Audio]";
    }
}
```

---

### ➤ Add a New Storage Type

1. Create a class implementing `Persistence`
2. Implement the `save()` method

Example:

```java
class APIStorage implements Persistence {
    public void save(String data) {
        System.out.println("Saving via API");
    }
}
```

---

## ✨ Future Improvements

* Split code into multiple files/packages for better structure
* Add support for HTML or PDF rendering
* Implement real file and database storage
* Add a graphical user interface (GUI)
* Introduce factory pattern for element creation

---