# 📟 Memory Container Simulator - Java

A technical simulation designed to model a hardware sensor data stream, analyzing structural behaviors and limitations between static and dynamic memory spaces using core Java structures.

## 🧠 Architectural Overview
* **Static Container:** Simulates a fixed architectural buffer (`capacity: 4`). Demonstrates control boundaries by triggering an explicit buffer overflow exception log when input limits are violated.
* **Dynamic Container:** Models auto-scaling capabilities. When current capacity bounds are met, it triggers a manual structural array growth mechanism that doubles the storage layer size (`length * 2`) and shifts data references through direct iteration blocks.

## 🛠️ File Layout
* `Main.java`: Runs the sequential iteration testing loops for both memory environments.
* `StaticContainer.java`: Encapsulates bounded storage and boundary violation logs.
* `DynamicContainer.java`: Manages data preservation routines and real-time resizing mechanisms.

---
**Developed by Axel Castañeda**