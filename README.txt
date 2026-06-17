# 🚀 Multithreaded File Processing System

## 📌 Project Overview

The **Multithreaded File Processing System** is a Java console-based application developed using Java Multithreading and Concurrency concepts.

The system processes multiple files simultaneously using a thread pool, demonstrates the Producer-Consumer pattern, monitors active threads, and measures performance using benchmarking.

This project demonstrates practical implementation of:

- Multithreading
- ExecutorService
- Thread Pool Management
- Callable & Future
- Producer-Consumer Pattern
- Thread Monitoring
- Concurrent Processing
- Performance Benchmarking

---

# 🛠 Technologies Used

- Java JDK 21
- IntelliJ IDEA
- ExecutorService
- Callable & Future
- BlockingQueue
- Thread API
- Concurrent Collections

---

# 📂 Project Structure

```text
MultithreadedFileProcessingSystem
│
├── src
│   └── main
│       └── java
│           └── com.multithreading
│               ├── benchmark
│               │   └── PerformanceBenchmark.java
│               ├── manager
│               │   └── FileProcessingManager.java
│               ├── monitor
│               │   └── ThreadMonitor.java
│               ├── patterns
│               │   └── ProducerConsumerExample.java
│               ├── tasks
│               │   └── FileProcessorTask.java
│               ├── util
│               │   └── FileUtil.java
│               └── Main.java
│
├── test_files
│   ├── sample1.txt
│   ├── sample2.txt
│   └── sample3.txt
│
├── pom.xml
├── .gitignore
└── README.md
```

---

# 🎯 Features

- Process files using multiple threads
- Thread Pool Management with ExecutorService
- Producer Consumer Pattern
- Thread Monitoring Dashboard
- Performance Benchmarking
- Concurrent File Processing
- Thread Safe Operations

---

# ▶️ How To Run

### 1. Clone Repository

```bash
git clone https://github.com/yourusername/multithreaded-file-processing-system.git
```

### 2. Open Project

Open the project in IntelliJ IDEA.

### 3. Configure JDK

Use:

```text
JDK 21
```

### 4. Run Application

Run:

```text
Main.java
```

---

# 📊 Sample Output

## 1️⃣ File Processing

```text
=== MULTITHREADED FILE PROCESSING SYSTEM ===
1. Process Directory
2. Producer Consumer
3. Thread Monitor
4. Benchmark
5. Exit

Choice : 1

Directory Path : test_files

File : sample1.txt
Lines : 3
Words : 8
Thread : pool-1-thread-1

File : sample2.txt
Lines : 3
Words : 8
Thread : pool-1-thread-2

File : sample3.txt
Lines : 3
Words : 8
Thread : pool-1-thread-3

Total Processed : 3
```

---

## 2️⃣ Benchmark

```text
=== MULTITHREADED FILE PROCESSING SYSTEM ===
1. Process Directory
2. Producer Consumer
3. Thread Monitor
4. Benchmark
5. Exit

Choice : 4

===== BENCHMARK =====
Execution Time : 2 ms
```

---

## 3️⃣ Thread Monitoring

```text
=== MULTITHREADED FILE PROCESSING SYSTEM ===
1. Process Directory
2. Producer Consumer
3. Thread Monitor
4. Benchmark
5. Exit

Choice : 3

===== ACTIVE THREADS =====

main : RUNNABLE
Monitor Ctrl-Break : RUNNABLE
```

---

## 4️⃣ Producer Consumer Pattern

```text
=== MULTITHREADED FILE PROCESSING SYSTEM ===
1. Process Directory
2. Producer Consumer
3. Thread Monitor
4. Benchmark
5. Exit

Choice : 2

Produced : file1.txt
Consumed : file1.txt

Produced : file2.txt
Consumed : file2.txt

Produced : file3.txt
Produced : file4.txt

Consumed : file3.txt

Produced : file5.txt

Consumed : file4.txt
Consumed : file5.txt
```

---

# 🧠 Concepts Demonstrated

### Multithreading

- Creating Threads
- Runnable Interface
- Callable Interface

### Concurrency

- ExecutorService
- Thread Pool
- Future Objects

### Synchronization

- Shared Resource Handling
- BlockingQueue

### Producer Consumer Pattern

- Producer Thread
- Consumer Thread
- Thread Communication

### Monitoring

- Active Thread Detection
- Thread State Tracking

### Performance Analysis

- Execution Time Measurement
- Benchmark Testing

---

# 📈 Project Workflow

```text
User
  │
  ▼
Main Menu
  │
  ▼
ExecutorService
  │
  ├── Thread 1 → File Processing
  ├── Thread 2 → File Processing
  ├── Thread 3 → File Processing
  └── Thread N → File Processing
  │
  ▼
Results Collection
  │
  ▼
Benchmark & Monitoring
```

---

# ✅ Learning Outcomes

After completing this project, the following concepts were implemented successfully:

- Java Multithreading
- Thread Lifecycle
- ExecutorService
- Thread Pools
- Callable & Future
- Producer Consumer Pattern
- BlockingQueue
- Concurrent Programming
- Thread Monitoring
- Performance Benchmarking

---

# ⚠️ Limitations

- Console-based application
- Processes text files only
- Basic thread monitoring
- No graphical user interface

---

# 🚀 Future Enhancements

- GUI using JavaFX or Swing
- Real-time dashboard
- Dynamic thread pool resizing
- Advanced file analytics
- Support for PDF and CSV files
- Logging Framework Integration

---

