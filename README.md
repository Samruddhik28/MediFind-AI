# MediFind AI — Real-Time Medicine Availability & Pharmacy Portal

A full-stack healthcare inventory and medicine availability platform built with **Java 21**, **Spring Boot 3**, **Spring Security**, **Spring Data JPA**, and **MySQL**. MediFind AI connects patients, pharmacies, and platform administrators through role-specific workspaces for real-time stock lookup, reservation workflows, inventory tracking, and demand visualization.

## Screenshots

### 1. Landing Page & Role-Based Portals
<img width="1452" height="903" alt="Screenshot 2026-12-08 132104" src="https://github.com/user-attachments/assets/dba291f9-1647-4b3f-92c3-3adc4c754a6a" />


### 2. Patient Space — Medicine Search & Availability Lookup
<img width="1557" height="913" alt="Screenshot 2026-12-08 132029" src="https://github.com/user-attachments/assets/dddf31be-f0dd-44d5-bbac-d0c4691ac893" />


### 3. Pharmacy Workspace — Inventory Management & Demand Forecast
<img width="1371" height="810" alt="Screenshot 2026-12-08 132202" src="https://github.com/user-attachments/assets/7dccbf97-113b-4836-965e-82e7c6cd5784" />


### 4. Demand Forecast Preview
<img width="1371" height="810" alt="Screenshot 2026-12-08 132202" src="https://github.com/user-attachments/assets/c30a2503-1d97-4a08-9925-6a00debfc4dc" />


### 5. System Administration — Pharmacy Verification & Overview
<img width="1371" height="810" alt="Screenshot 2026-12-08 132202" src="https://github.com/user-attachments/assets/f3cf9147-cfb0-43b6-8c69-f902b8ee89dd" />


## Key Features

- **Role-Separated Portals:** Dedicated workflows for **Patients**, **Pharmacies**, and **System Administrators** secured with Spring Security.
- **Patient Medicine Search & Reservations:** Search medicines by name, compare real-time stock status (`In stock` / `Out of stock`) and pricing across local pharmacies, and generate reservation PINs.
- **Pharmacy Inventory & Analytics:** Add and manage medicine listings (strength, active ingredient, price, quantity) and visualize weekly demand trends.
- **Admin Governance:** Monitor platform-wide pharmacy, inventory, and reservation metrics and verify registered pharmacies.

## Tech Stack

- **Backend:** Java 21, Spring Boot 3, Spring MVC, Spring Security, Spring Data JPA / Hibernate
- **Database:** MySQL (Local) / TiDB Cloud Serverless (Production)
- **Frontend:** Thymeleaf, HTML5, CSS3, JavaScript (Chart.js)
- **DevOps & Hosting:** Maven, Docker (Multi-stage build), Render

## Local Setup & Run

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Samruddhik28/MediFind-AI.git](https://github.com/Samruddhik28/MediFind-AI.git)
   cd MediFind-AI
