## Setup Note
Before running, set your local MySQL credentials in the `application.properties` files or via environment variables.

## Commands to Compile and Run

```bash
./mvnw.cmd -DskipTests compile
./mvnw.cmd spring-boot:run
```

If you want to use the H2 dev profile instead of MySQL:

```bash
./mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev
```

# Student Attendance & Leave Management System 
Student Attendance & Leave Management System is designed to simplify and automate how 
students, faculty members, and administrators manage attendance records and leave requests 
within an educational institution. The primary goal of the system is to ensure accurate 
attendance tracking, efficient leave approval workflows, and reduced manual effort, while 
maintaining reliable and transparent academic records. 

Each user interacts with the system through secure authentication mechanisms such as 
registration and login, and access to functionalities is strictly based on the assigned role. 

The system supports different user types: 

- Students, who primarily view attendance and apply for leave 
- Faculty, who are responsible for marking attendance and approving or rejecting leave requests
- Administrators, who oversee user management and generate institutional reports. Students can view their subject-wise and overall attendance history at any time. 

When a student is unable to attend classes, they can apply for leave by specifying the leave duration and reason. Every leave request submitted by a student is forwarded to the respective faculty member for review. Students can also track the status of their leave requests and receive notifications when the request is approved or rejected. 

Faculty members are responsible for marking daily attendance for their assigned classes. The 
system allows faculty to view student attendance records and review pending leave 
applications. For each leave request, faculty members can either approve or reject the request based on validity and academic policies. Once a leave request is approved, the attendance record is updated accordingly to reflect the approved leave. 

Administrators have higher-level control over the system. They can manage student and faculty 
accounts, including adding, updating, or removing users. Administrators can also generate 
attendance and leave reports on a daily or monthly basis, monitor system usage, and ensure 
smooth operation of all attendance and leave-related activities across the institution.

# MVC Architecture (Reference)

## What acts as Model

The Model layer contains domain entities, repositories, and business services:

- **Entities (Domain Models)**
    - `src/main/java/com/attendance/system/model/User.java`
    - `src/main/java/com/attendance/system/model/Student.java`
    - `src/main/java/com/attendance/system/model/Faculty.java`
    - `src/main/java/com/attendance/system/model/Administrator.java`
    - `src/main/java/com/attendance/system/model/Attendance.java`
    - `src/main/java/com/attendance/system/model/LeaveRequest.java`
    - `src/main/java/com/attendance/system/model/Notification.java`

- **Data Access (Repositories)**
    - `src/main/java/com/attendance/system/repository/StudentRepository.java`
    - `src/main/java/com/attendance/system/repository/FacultyRepository.java`
    - `src/main/java/com/attendance/system/repository/AttendanceRepository.java`
    - `src/main/java/com/attendance/system/repository/LeaveRepository.java`
    - `src/main/java/com/attendance/system/repository/NotificationRepository.java`
    - `src/main/java/com/attendance/system/repository/UserRepository.java`

- **Business Logic (Services)**
    - `src/main/java/com/attendance/system/service/AuthService.java`
    - `src/main/java/com/attendance/system/service/StudentService.java`
    - `src/main/java/com/attendance/system/service/FacultyService.java`
    - `src/main/java/com/attendance/system/service/AttendanceService.java`
    - `src/main/java/com/attendance/system/service/LeaveService.java`
    - `src/main/java/com/attendance/system/service/NotificationService.java`

This confirms domain state + persistence + business rules are separated from UI concerns.

## What acts as Controller

Controllers handle requests, call services, and pass prepared data to views:

- `src/main/java/com/attendance/system/controller/AuthController.java`
- `src/main/java/com/attendance/system/controller/HomeController.java`
- `src/main/java/com/attendance/system/controller/DashboardController.java`
- `src/main/java/com/attendance/system/controller/StudentController.java`
- `src/main/java/com/attendance/system/controller/AttendanceController.java`
- `src/main/java/com/attendance/system/controller/LeaveController.java`
- `src/main/java/com/attendance/system/controller/NotificationController.java`
- `src/main/java/com/attendance/system/controller/AdminController.java`

Typical controller responsibilities in this project:
- Read authenticated user context and role.
- Delegate operations to services.
- Add attributes to `Model`.
- Return a Thymeleaf template name.

## What acts as View

Thymeleaf templates are the View layer:

- `src/main/resources/templates/index.html`
- `src/main/resources/templates/login.html`
- `src/main/resources/templates/register.html`
- `src/main/resources/templates/student-home.html`
- `src/main/resources/templates/student-attendance.html`
- `src/main/resources/templates/student-leave.html`
- `src/main/resources/templates/student-notifications.html`
- `src/main/resources/templates/faculty-home.html`
- `src/main/resources/templates/faculty-attendance.html`
- `src/main/resources/templates/faculty-leave.html`
- `src/main/resources/templates/admin-home.html`
- `src/main/resources/templates/admin-faculty.html`
- `src/main/resources/templates/admin-reports.html`
- `src/main/resources/templates/students.html`

These templates render server-side model attributes and submit user input back to controller endpoints.

## End-to-End MVC Flow Example

**Student attendance history flow**
1. Browser requests `/student/attendance`.
2. `AttendanceController` receives the request (Controller).
3. `AttendanceController` calls `AttendanceService` + repositories (Model logic).
4. Controller stores computed values (`history`, `percentage`, `presentCount`, `totalMarked`) into `Model`.
5. Controller returns `student-attendance` view.
6. `student-attendance.html` renders the values (View).

## Why this confirms MVC is implemented correctly

- Controllers are not directly writing SQL.
- Views are not executing business logic.
- Services/repositories do not render UI.
- Request handling, domain logic, and presentation are cleanly separated.

So the project follows MVC architecture in a proper Spring MVC structure.

# Design Patterns Implemented (Reference)

This implementation uses four explicit design patterns across creational, structural, and behavioral categories.

## 1) Factory Method Pattern (Creational)

### Purpose in this project
The system needs to create different user subtypes (`Student`, `Faculty`, `Administrator`) from a single registration flow. Instead of scattering `new Student()` / `new Faculty()` / `new Administrator()` across controllers/services, creation is centralized.

### Where it is implemented
- `src/main/java/com/attendance/system/factory/UserFactory.java`
- Consumed in `src/main/java/com/attendance/system/service/AuthService.java`

### How it works
- `AuthService.register(...)` receives the requested role.
- It delegates object creation to `UserFactory.createUser(role)`.
- The returned concrete subtype is then filled with shared and role-specific fields.

### Why this is useful
- Reduces duplication.
- Keeps user-creation logic in one place.
- Makes future extension easy (add a new role by updating factory logic instead of many call sites).

## 2) Facade Pattern (Structural)

### Purpose in this project
Admin workflows combine multiple subsystems (faculty service, student service, attendance service). A facade provides one simplified entry point for admin use cases.

### Where it is implemented
- `src/main/java/com/attendance/system/facade/AdminManagementFacade.java`
- Used by `src/main/java/com/attendance/system/controller/AdminController.java`

### How it works
- `AdminController` does not coordinate several services directly.
- It calls facade methods like:
    - `getAllFaculty()`
    - `addFaculty(...)`
    - `buildAttendanceReport()`
- The facade internally orchestrates required services and composes report DTOs.

### Why this is useful
- Keeps controllers thin and readable.
- Hides subsystem complexity behind a stable API.
- Improves maintainability when admin workflows grow.

## 3) Observer Pattern (Behavioral)

### Purpose in this project
When leave status changes (approved/rejected), side effects (student notifications) should happen without tightly coupling leave-processing logic to notification internals.

### Where it is implemented
- Event: `src/main/java/com/attendance/system/events/LeaveStatusChangedEvent.java`
- Listener (observer): `src/main/java/com/attendance/system/events/LeaveStatusChangedListener.java`
- Publisher: `src/main/java/com/attendance/system/service/LeaveService.java`

### How it works
- `LeaveService` updates leave status and publishes `LeaveStatusChangedEvent`.
- `LeaveStatusChangedListener` subscribes via `@EventListener` and reacts when the event is fired.
- Listener delegates persistence to `NotificationService`.

### Why this is useful
- Decouples leave decision logic from notification delivery.
- Supports adding new reactions later (audit logs, emails, analytics) without changing `LeaveService`.

## 4) Strategy Pattern (Behavioral)

### Purpose in this project
Notification message generation changes based on leave decision status (e.g., APPROVED vs REJECTED). Strategy encapsulates each variation as interchangeable behavior.

### Where it is implemented
- Strategy interface:
    - `src/main/java/com/attendance/system/notifications/strategy/LeaveDecisionMessageStrategy.java`
- Concrete strategies:
    - `src/main/java/com/attendance/system/notifications/strategy/ApprovedLeaveMessageStrategy.java`
    - `src/main/java/com/attendance/system/notifications/strategy/RejectedLeaveMessageStrategy.java`
- Strategy selection usage:
    - `src/main/java/com/attendance/system/events/LeaveStatusChangedListener.java`

### How it works
- Listener receives leave status change event.
- It finds the first strategy where `supports(status)` is true.
- It calls `buildMessage(leaveRequest)` to generate status-specific text.

### Why this is useful
- Avoids large `if/else` blocks for message creation.
- Open for extension (new statuses/messages) with minimal code changes.
- Keeps each message-generation rule isolated and testable.

## Summary of Pattern Coverage

- Creational: Factory Method
- Structural: Facade
- Behavioral: Observer, Strategy


