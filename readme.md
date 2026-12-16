Library Fine Management System : 

A simple, lightweight desktop application built with Java Swing to manage library book circulation and automatically calculate overdue fines. Transaction records are persistently stored in a local flat text file (library.txt).


Features : 

Issue & Return Tracking: Log book issues and returns with Book ID, Member Name, Issue Date, and Return Date.

Automated Fine Calculation: Grants a 7-day grace period from the issue date (Rs. 0.0 fine if returned within 7 days) and automatically calculates overdue fines at Rs. 5/day thereafter.

Record Viewer: View the complete transaction history directly inside the application's scrollable display area.

Local Persistence: Appends all transactions to library.txt using standard Java file I/O (BufferedWriter / BufferedReader).

Input & Date Validation: Includes custom exception handling (InvalidDateException, RecordNotFoundException) to ensure dates follow YYYY-MM-DD formatting and return dates do not precede issue dates.


Tech Stack : 

Language: Java (JDK 8+)

GUI Framework: Java Swing (javax.swing) & AWT (java.awt)

Date/Time API: java.time.LocalDate & ChronoUnit

Storage: Plain text file (library.txt)

Getting Started

Prerequisites

Java Development Kit (JDK) 8 or higher installed on your machine.