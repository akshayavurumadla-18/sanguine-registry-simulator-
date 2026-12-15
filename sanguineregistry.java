import java.util.Scanner;
import java.util.Random;
class BloodlineLedger {
 int[] page_table = new int[256];
 int page_count;
 int process_id;
}
public class Main {
 static final int MAX_PAGES = 256;
 static final int MAX_PROCESSES = 10;
 static BloodlineLedger[] covens =
 new BloodlineLedger[MAX_PROCESSES];
9
 static int total_covens = 0;
 static int[] territory_registry = new int[MAX_PAGES];
 static Random rand = new Random();
 // Initialize registry
 public static void initRegistry() {
 for (int i = 0; i < MAX_PAGES; i++) {
 territory_registry[i] = 0;
 }
 }
 // Allocate territory
 public static int allocateTerritory() {
 for (int i = 0; i < MAX_PAGES; i++) {
 if (territory_registry[i] == 0) {
 territory_registry[i] = -1;
 return i;
 }
 }
 return -1;
 }
 // Create coven
 public static void createVampire(int pid) {
 if (total_covens >= MAX_PROCESSES) {
 System.out.println("ERROR: Maximum covens reached!");
 return;
 }
 // Prevent duplicate IDs
 for (int i = 0; i < total_covens; i++) {
 if (covens[i].process_id == pid) {
 System.out.println("ERROR: Coven ID already exists!");
 return;
 }
 }
 BloodlineLedger newCoven = new BloodlineLedger();
 newCoven.process_id = pid;
 newCoven.page_count = rand.nextInt(20) + 5;
 for (int i = 0; i < MAX_PAGES; i++) {
 newCoven.page_table[i] = -1;
 }
 int allocated = 0;
 for (int i = 0; i < newCoven.page_count; i++) {
 int frame = allocateTerritory();
 if (frame != -1) {
 newCoven.page_table[i] = frame;
10
 territory_registry[frame] = pid;
 allocated++;
 } else {
 break;
 }
 }
 // Store only after allocation
 covens[total_covens] = newCoven;
 total_covens++;
 System.out.println(
 "SUCCESS: Coven " + pid + " registered: "
 + allocated + "/" + newCoven.page_count
 + " lineages allocated."
 );
 }
 // Display territory registry
 public static void displayRegistry() {
 int used = 0;
 System.out.println("\nTERRITORY REGISTRY (256 slots)");
 System.out.println("+------+--------+---------+");
 System.out.println("| Slot | Status | Coven |");
 System.out.println("+------+--------+---------+");
 for (int i = 0; i < MAX_PAGES; i++) {
 System.out.printf("| %4d |", i);
 if (territory_registry[i] == 0) {
 System.out.println(" FREE | - |");
 } else {
 System.out.printf(" USED | %5d |%n",
 territory_registry[i]);
 used++;
 }
 }
 System.out.println("+------+--------+---------+");
 System.out.printf(
 "Usage: %d/%d slots used (%.2f%%)%n",
 used, MAX_PAGES,
 (float) used / MAX_PAGES * 100
 );
 }
 // Display bloodline ledger
 public static void displayBloodlineLedger(int pid) {
 for (int p = 0; p < total_covens; p++) {
 if (covens[p].process_id == pid) {
 System.out.println(
11
 "\nBLOODLINE LEDGER FOR COVEN " + pid
 );
 System.out.println("+----------+----------+");
 System.out.println("| Lineage | Territory|");
 System.out.println("+----------+----------+");
 for (int i = 0; i < covens[p].page_count; i++) {
 System.out.printf(
 "| %8d | %8d |%n",
 i, covens[p].page_table[i]
 );
 }
 System.out.println("+----------+----------+");
 return;
 }
 }
 System.out.println("ERROR: Coven not found!");
 }
 // Main method
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 initRegistry();
 System.out.println(
 "THE SANGUINE REGISTRY (JAVA EDITION)"
 );
 System.out.println("====================================");
 while (true) {
 System.out.println("\nMAIN MENU");
 System.out.println("1. Register Coven / Vampire");
 System.out.println("2. Show Bloodline Ledger");
 System.out.println("3. Show Territory Registry");
 System.out.println("4. Exit");
 System.out.print("Choice: ");
 if (!scanner.hasNextInt()) {
 System.out.println("Invalid input! Enter a number.");
 scanner.next();
 continue;
 }
 int choice = scanner.nextInt();
 switch (choice) {
 case 1:
 System.out.print("Enter Coven ID: ");
12
 if (scanner.hasNextInt()) {
 int pid = scanner.nextInt();
 createVampire(pid);
 } else {
 System.out.println("Invalid Coven ID!");
 scanner.next();
 }
 break;
 case 2:
 System.out.print("Enter Coven ID: ");
 if (scanner.hasNextInt()) {
 int pid = scanner.nextInt();
 displayBloodlineLedger(pid);
 } else {
 System.out.println("Invalid Coven ID!");
 scanner.next();
 }
 break;
 case 3:
 displayRegistry();
 break;
 case 4:
 System.out.println("Exiting...");
 scanner.close();
 return;
 default:
 System.out.println("Invalid choice!");
 }
 }
 }
}
