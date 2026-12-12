# Vehicle Verification and Traffic Support System (VVTS)

A full-stack web-based application developed to facilitate vehicle verification and traffic-related services through digital technologies.

The system provides vehicle ownership, bluebook, driving licence, KYC, and tax clearance verification functionalities. It also incorporates image processing and Optical Character Recognition (OCR) techniques for automated vehicle number plate recognition.

## Project Demonstration

▶️ **YouTube Demo:** [https://youtu.be/M_1osFKPRYg](https://youtu.be/M_1osFKPRYg)

## Project Overview

The Vehicle Verification and Traffic Support System (VVTS) is designed to simplify vehicle-related verification processes by providing a centralized web-based platform.

The application aims to reduce manual verification efforts and improve accessibility to vehicle-related information through an integrated digital system.

It follows a full-stack architecture, with Angular 15 powering the frontend, Java Spring Boot handling backend operations, and PostgreSQL managing application data.

The system also incorporates OpenCV-based image processing and OCR techniques to recognize vehicle registration numbers from number plate images and retrieve corresponding vehicle information.

## Key Features

- **Vehicle Ownership Verification:** Supports verification of vehicle ownership information.
- **Bluebook Verification:** Provides vehicle registration document verification functionality.
- **Driving Licence Verification:** Supports driving licence information verification.
- **KYC Verification:** Facilitates customer identity information verification.
- **Tax Clearance Verification:** Supports vehicle-related tax clearance checks.
- **Number Plate Recognition:** Uses OpenCV and OCR techniques to extract vehicle registration numbers from images.
- **Database Integration:** Retrieves relevant vehicle information from stored records.
- **RESTful API Integration:** Connects frontend and backend through REST APIs.
- **Web-Based Interface:** Provides an accessible interface for vehicle-related verification services.

## Technology Stack

| Category                 | Technologies                      |
| ------------------------ | --------------------------------- |
| Frontend                 | Angular 15                        |
| Programming Language     | TypeScript                        |
| Backend                  | Java                              |
| Backend Framework        | Spring Boot                       |
| API Communication        | RESTful APIs                      |
| Database                 | PostgreSQL                        |
| Image Processing         | OpenCV                            |
| Character Recognition    | OCR                               |
| Frontend Package Manager | npm                               |
| Backend Build Tool       | Maven                             |
| Development Tools        | Visual Studio Code, IntelliJ IDEA |

## Repository Structure

```text
VVS/
│
├── VVTSS_Fontend-development/
│   └── Angular Frontend Application
│
├── VVTS_Backend-development/
│   └── Java Spring Boot Backend Application
│
├── VVS Report.pdf
│
└── README.md
```

## Prerequisites

Before running the application, ensure the following software is installed.

### Frontend Requirements

- Node.js compatible with Angular 15.
- npm package manager.
- Angular CLI 15.

Check Node.js and npm versions:

```bash
node -v
npm -v
```

Install Angular CLI:

```bash
npm install -g @angular/cli@15
```

Download Node.js: [https://nodejs.org/](https://nodejs.org/)

### Backend Requirements

- Java Development Kit (JDK).
- Apache Maven.
- PostgreSQL database.

Check Java:

```bash
java -version
```

Check Maven:

```bash
mvn -version
```

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/hari-poudel/VVS.git
```

Navigate to the project directory:

```bash
cd VVS
```

### 2. Backend Setup (Spring Boot)

Navigate to the backend directory:

```bash
cd VVTS_Backend-development
```

Configure your PostgreSQL database connection in the Spring Boot configuration file:

`src/main/resources/application.properties`

Example database configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vehicle_verification
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.datasource.driver-class-name=org.postgresql.Driver
```

Create the required database in PostgreSQL and configure the credentials according to your environment.

Build the backend:

```bash
mvn clean install
```

Run the backend application:

```bash
mvn spring-boot:run
```

### 3. Frontend Setup (Angular)

Open another terminal and navigate to the project root directory.

```bash
cd VVTSS_Fontend-development
```

Install project dependencies:

```bash
npm install
```

Start the Angular development server:

```bash
npm start
```

Alternatively:

```bash
ng serve
```

Open your browser and navigate to:

[http://localhost:4200/](http://localhost:4200/)

The Angular development server automatically reloads when source files are modified.

## Building the Application

### Frontend Production Build

From the frontend directory:

```bash
npm run build
```

Alternatively:

```bash
ng build
```

The production build files will be generated inside the `dist/` directory.

### Backend Build

From the backend directory:

```bash
mvn clean package
```

The generated JAR file will be available in the Maven `target/` directory.

## Number Plate Recognition

The system incorporates image processing and OCR techniques to recognize vehicle registration numbers.

The general processing workflow includes:

1. Uploading or providing a vehicle number plate image.
2. Converting the image into grayscale.
3. Applying image preprocessing techniques.
4. Detecting relevant number plate regions.
5. Extracting registration number characters using OCR.
6. Using the recognized registration number to search vehicle records.
7. Retrieving corresponding vehicle information when a matching record exists.

This functionality demonstrates the integration of computer vision techniques with a full-stack web application.

## Project Documentation

The complete project report is included in this repository.

📄 [**View VVS Project Report (PDF)**](VVS%20Report.pdf)

The report provides additional information about the project, including its objectives, system analysis, design, implementation, and development.

## Project Demo Video

Watch the project demonstration:

[▶ Watch Vehicle Verification and Traffic Support System on YouTube](https://youtu.be/M_1osFKPRYg)

## Future Enhancements

- Integration with official vehicle registration databases.
- Improved number plate recognition accuracy.
- Enhanced document verification mechanisms.
- Additional security and authentication features.
- Improved reporting and administrative functionality.
- Cloud deployment and scalability improvements.

## Author

**Hari Prasad Poudel**

- GitHub: [https://github.com/hari-poudel](https://github.com/hari-poudel)
- Repository: [https://github.com/hari-poudel/VVS](https://github.com/hari-poudel/VVS)
- Project Demo: [https://youtu.be/M_1osFKPRYg](https://youtu.be/M_1osFKPRYg)

## License

This project was developed for academic and educational purposes.

---

**Vehicle Verification System (VVS)**

*Using technology to simplify vehicle verification and support digital traffic services.*

*project photos**
License add page
<img width="1046" height="424" alt="image" src="https://github.com/user-attachments/assets/971a6e10-9b6a-476b-81c3-f88b2781d7a3" />

Blue Book Add page
<img width="1050" height="462" alt="image" src="https://github.com/user-attachments/assets/f84985e8-cb3c-45b6-b191-1502f1ea51fc" />

User view page
<img width="975" height="478" alt="image" src="https://github.com/user-attachments/assets/b206daa3-6d3e-4bf6-b4e6-5be7ab73de3e" />

Number plate Scanning Pages and with success  response
<img width="549" height="253" alt="image" src="https://github.com/user-attachments/assets/56c6af7a-a17e-4fc8-9cac-09f2fd659c34" />
<img width="620" height="382" alt="image" src="https://github.com/user-attachments/assets/eb53aea0-9ef6-410d-9ca1-75fab70a9bbc" />

Number plate Scanning Pages and with success and failure response
<img width="677" height="419" alt="image" src="https://github.com/user-attachments/assets/1a39e945-a0b7-47b2-be23-8eae7f2f6287" />
