 The Sanguine Registry (Enterprise Java Edition)
### Non-Contiguous Memory Management Simulator

An interactive simulation of *non-contiguous memory allocation* modeled through vampire coven bloodlines, immortality records, and territory governance. Built in pure Java (Console Edition) alongside an interactive HTML/JS Web Visualizer, the simulator demonstrates how logical-to-physical mapping eliminates external fragmentation.

- *Live Web App:* [https://akshayavurumadla-18.github.io/sanguine-registry-simulator-/](https://akshayavurumadla-18.github.io/sanguine-registry-simulator-/)
- *Repository:* [https://github.com/akshayavurumadla-18/sanguine-registry-simulator-](https://github.com/akshayavurumadla-18/sanguine-registry-simulator-)

---

## Overview
 How to Run
1. Live Web Visualizer (No Setup Required)
Open https://akshayavurumadla-18.github.io/sanguine-registry-simulator-/ in any browser, enter a numeric Coven ID (e.g., 101), and click Register Coven.
2. Java Console Simulator
Ensure JDK 8 or higher is installed, then compile and run from your terminal:
[3:11 pm, 15/12/2026] Ak: javac sanguineregistry.java
java Main
[3:11 pm, 15/12/2026] Ak: Sample Console Output
[3:12 pm, 15/12/2026] Ak: THE SANGUINE REGISTRY (ENTERPRISE JAVA EDITION)
==============================================
MAIN MENU
1. Register Coven / Vampire
2. Show Bloodline Ledger
3. Show Territory Registry
4. Exit
Choice: 1
Enter Coven ID: 101
SUCCESS: Coven 101 registered: 12/12 lineages allocated.
 Future Scope
Coven Dissolution in CLI: Add deallocateCoven(id) to the Java console edition for dynamic slot reclamation.
Page Replacement Policies: Integrate FIFO, LRU, and Optimal replacement algorithms when the 256-slot registry reaches full capacity.
TLB Caching Simulation: Simulate a Translation Lookaside Buffer to measure address-translation hit/miss ratios.

