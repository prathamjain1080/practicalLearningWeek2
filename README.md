# Employee API

A Spring Boot API for creating, listing, reading and updating employee records with JPA and H2.

<!-- Create a record and fetch it by ID. Save as docs/demo.gif and uncomment the next line. -->
<!-- ![Create a record and fetch it by ID.](docs/demo.gif) -->

## Get the code

```sh
git clone https://github.com/prathamjain1080/practicalLearningWeek2.git
cd practicalLearningWeek2
```

## Key features

- GET /employees lists records and GET /employees/{id} reads one.
- POST /employees creates a record and PUT /employees/{id} updates it.
- EmployeeController delegates requests to EmployeeService.

## Stack

Java 21, Spring Boot, Spring Data JPA, H2, ModelMapper and Maven.

## Setup

Install JDK 21 and run the following in the repository root.

```sh
sh mvnw spring-boot:run
```

In another terminal, run `curl -i http://localhost:8080/employees`. Check the port in the startup log if you override the default.

## Proposed roadmap

- [ ] Test missing IDs and malformed requests.
