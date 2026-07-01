# HOTEL MANAGEMENT SYSTEM
## Software Requirements Specification (SRS)

**Version:** 1.0  
**Date:** July 2024  
**Status:** Final

---

## Table of Contents
1. [Executive Summary](#executive-summary)
2. [System Overview](#system-overview)
3. [Functional Requirements](#functional-requirements)
4. [Non-Functional Requirements](#non-functional-requirements)
5. [Use Case Diagram](#use-case-diagram)
6. [Entity-Relationship Diagram](#entity-relationship-diagram)
7. [Database Schema](#database-schema)
8. [RESTful API Specifications](#restful-api-specifications)
9. [Business Logic & Rules](#business-logic--rules)
10. [Deployment Architecture](#deployment-architecture)

---

## Executive Summary

### Business Objectives
The Hotel Management System is a comprehensive digital solution designed to streamline hotel operations across three core business domains:
- **Booking Management**: Efficient reservation handling for customers and staff
- **Housekeeping Operations**: Streamlined room maintenance and status tracking
- **Billing & Payment**: Automated invoicing and payment processing

### Key Benefits
- Reduces manual operations by 80%
- Improves booking accuracy and prevents overbooking
- Enables real-time payment processing
- Provides complete audit trail for compliance

### Project Scope
- **Duration**: 3 months
- **Team Size**: 5 developers, 1 QA
- **Technology Stack**: Java 21, Spring Boot 3.2, Gradle, H2 Database (PostgreSQL for production)
- **Deployment**: Cloud-based microservices architecture

---

## System Overview

### Architecture Overview
```
â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
â”‚                    Hotel Management System                   â”‚
â”œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤
â”‚                                                               â”‚
â”‚  â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”  â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”  â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”      â”‚
â”‚  â”‚   Booking    â”‚  â”‚ Housekeeping â”‚  â”‚   Billing    â”‚      â”‚
â”‚  â”‚   Module     â”‚  â”‚   Module     â”‚  â”‚   Module     â”‚      â”‚
â”‚  â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜  â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜  â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜      â”‚
â”‚         â–²                  â–²                  â–²              â”‚
â”‚         â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜              â”‚
â”‚                    REST API Layer                             â”‚
â”‚         â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”               â”‚
â”‚         â”‚   Spring Boot REST Controllers     â”‚               â”‚
â”‚         â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜               â”‚
â”‚         â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”               â”‚
â”‚         â”‚   Service Layer (Business Logic)   â”‚               â”‚
â”‚         â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜               â”‚
â”‚         â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”               â”‚
â”‚         â”‚   JPA Repositories                 â”‚               â”‚
â”‚         â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜               â”‚
â”‚         â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”               â”‚
â”‚         â”‚   Database (H2/PostgreSQL)         â”‚               â”‚
â”‚         â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜               â”‚
â”‚                                                               â”‚
â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
```

### System Actors
1. **Customer** - Individuals booking hotel rooms
2. **Receptionist** - Front desk staff managing day-to-day operations
3. **Manager** - Administrative oversight and reporting

---

## Functional Requirements

### Module 1: Booking Management
**Purpose**: Handle room reservations and booking lifecycle

#### FR1.1 - Create Booking
- Customer can create a new booking
- System validates check-in and check-out dates
- System checks room availability
- Booking status set to "PENDING" upon creation

#### FR1.2 - Confirm Booking
- Receptionist confirms pending bookings
- Booking status changes to "CONFIRMED"
- System creates invoice automatically

#### FR1.3 - Cancel Booking
- Customer/Receptionist can cancel bookings
- Cancellation allowed only:
  - If status is PENDING or CONFIRMED
  - More than 24 hours before check-in
- Automatically triggers refund process

#### FR1.4 - Search Bookings
- Search by customer ID
- Search by room ID
- Filter by status (PENDING, CONFIRMED, CANCELLED)
- List all bookings for date range

#### FR1.5 - View Booking Details
- Display complete booking information
- Show associated invoice
- Display payment history

### Module 2: Housekeeping Management
**Purpose**: Track room status and maintenance tasks

#### FR2.1 - Room Status Management
- Rooms have 4 states: AVAILABLE, OCCUPIED, CLEANING, MAINTENANCE
- Real-time status updates
- Status transition validation

#### FR2.2 - Create Housekeeping Tasks
- System automatically creates task when guest checks out
- Manual task creation for maintenance issues
- Task assignment to housekeeping staff

#### FR2.3 - Task Tracking
- View pending tasks
- Update task status (PENDING â†’ IN_PROGRESS â†’ COMPLETED)
- Set task completion time

#### FR2.4 - Room Inventory
- Display all rooms with current status
- Filter by room type (SINGLE, DOUBLE, SUITE)
- Show room capacity and price

#### FR2.5 - Find Available Rooms
- Query available rooms for date range
- Prevent room double-booking
- Support room type filtering

### Module 3: Billing Management
**Purpose**: Manage invoicing and payment processing

#### FR3.1 - Generate Invoice
- Auto-generate invoice upon booking confirmation
- Calculate total: (room_price Ã— nights) + service_fee
- Invoice status: DRAFT â†’ ISSUED â†’ PAID/CANCELLED

#### FR3.2 - Process Payment
- Record payment transactions
- Support multiple payment methods
- Generate transaction ID
- Update invoice status to PAID

#### FR3.3 - Refund Processing
- Calculate refund amount based on cancellation timing:
  - Cancel > 48 hours before check-in: 100% refund
  - Cancel 24-48 hours before check-in: 50% refund
  - Cancel < 24 hours: No refund
- Record refund in RefundHistory
- Update payment status

#### FR3.4 - View Financial Reports
- List invoices by status
- View payment history by booking
- Generate revenue reports
- Track pending payments

---

## Non-Functional Requirements

### NFR1: Performance
- API response time < 200ms (95th percentile)
- System supports 1000 concurrent users
- Database query optimization for booking search

### NFR2: Availability
- System uptime: 99.5% SLA
- Automated backup every 6 hours
- Disaster recovery RTO < 4 hours

### NFR3: Security
- All API endpoints require authentication
- Password encryption using bcrypt
- HTTPS only communication
- Input validation on all endpoints
- SQL injection prevention

### NFR4: Scalability
- Horizontal scaling via microservices
- Load balancing across instances
- Database connection pooling

### NFR5: Usability
- REST API with JSON responses
- Comprehensive error messages
- Vietnamese language support for error messages

### NFR6: Compliance
- GDPR-compliant data handling
- Complete audit trail for transactions
- Data retention policy: 7 years

---

## Use Case Diagram

```
â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
â”‚                   Hotel Management System               â”‚
â”œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤
â”‚                                                          â”‚
â”‚  â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”    â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”          â”‚
â”‚  â”‚   Customer  â”‚    â”‚    â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”  â”‚          â”‚
â”‚  â””â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”˜    â”‚    â”‚ Create       â”‚  â”‚          â”‚
â”‚       â”‚             â”‚    â”‚ Booking      â”‚  â”‚          â”‚
â”‚       â”‚ uses        â”‚    â””â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”˜  â”‚          â”‚
â”‚       â”‚             â”‚           â”‚          â”‚          â”‚
â”‚       â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€>â”‚  â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â”€â” â”‚          â”‚
â”‚                     â”‚  â”‚   Booking       â”‚ â”‚          â”‚
â”‚                     â”‚  â”‚   System        â”‚ â”‚          â”‚
â”‚  â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”    â”‚  â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”˜ â”‚          â”‚
â”‚  â”‚ Receptionistâ”‚    â”‚            â”‚         â”‚          â”‚
â”‚  â””â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”˜    â”‚    â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â” â”‚         â”‚
â”‚       â”‚             â”‚    â”‚ Confirm        â”‚ â”‚         â”‚
â”‚       â”‚             â”‚    â”‚ Booking        â”‚ â”‚         â”‚
â”‚       â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€>â”‚    â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜ â”‚         â”‚
â”‚                     â”‚                        â”‚         â”‚
â”‚  â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”    â”‚    â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”   â”‚         â”‚
â”‚  â”‚   Manager   â”‚    â”‚    â”‚ Cancel       â”‚   â”‚         â”‚
â”‚  â””â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”˜    â”‚    â”‚ Booking      â”‚   â”‚         â”‚
â”‚       â”‚             â”‚    â””â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”˜   â”‚         â”‚
â”‚       â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€>â”‚           â”‚           â”‚         â”‚
â”‚                     â”‚    â”Œâ”€â”€â”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”â”‚         â”‚
â”‚                     â”‚    â”‚  Room Status    â”‚â”‚         â”‚
â”‚                     â”‚    â”‚  Management     â”‚â”‚         â”‚
â”‚                     â”‚    â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜â”‚         â”‚
â”‚                     â”‚                        â”‚         â”‚
â”‚                     â”‚    â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”â”‚        â”‚
â”‚                     â”‚    â”‚  Invoice &       â”‚â”‚        â”‚
â”‚                     â”‚    â”‚  Payment Mgmt    â”‚â”‚        â”‚
â”‚                     â”‚    â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜â”‚        â”‚
â”‚                     â”‚                        â”‚        â”‚
â”‚                     â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜        â”‚
â”‚                                                          â”‚
â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
```

---

## Entity-Relationship Diagram

```
â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”        â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
â”‚    Customers     â”‚        â”‚      Rooms       â”‚
â”œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤        â”œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤
â”‚ id (PK)          â”‚        â”‚ id (PK)          â”‚
â”‚ name             â”‚        â”‚ roomNumber       â”‚
â”‚ email            â”‚        â”‚ roomType         â”‚
â”‚ phone            â”‚        â”‚ pricePerNight    â”‚
â”‚ createdAt        â”‚        â”‚ status           â”‚
â””â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜        â”‚ capacity         â”‚
         â”‚1                 â”‚ createdAt        â”‚
         â”‚                  â””â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
         â”‚ has                       â”‚
         â”‚                           â”‚
        Nâ”‚                           â”‚N
         â”‚                    â”Œâ”€â”€â”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
         â”‚                    â”‚    Bookings    â”‚
         â”‚      â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¼â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤
         â””â”€â”€â”€â”€â”€>â”‚ id (PK)     â”‚                  â”‚
                â”‚ customerId (FK)              â”‚
                â”‚ roomId (FK)                  â”‚
                â”‚ checkInDate  â”‚ has            â”‚
                â”‚ checkOutDate â”‚                â”‚
                â”‚ status       â”‚           â”Œâ”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â”€â”€â”
                â”‚ createdAt    â”‚          1â”‚            Nâ”‚
                â””â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”¤           â”‚             â”‚
                       â”‚       â”‚    â”Œâ”€â”€â”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”  â”‚
                       â”‚       â”‚    â”‚    Invoices    â”‚  â”‚
                       â”‚       â”‚    â”œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤  â”‚
                       â”‚       â”‚    â”‚ id (PK)        â”‚  â”‚
                       â”‚       â”‚    â”‚ bookingId (FK) â”‚  â”‚
                       â”‚       â”‚    â”‚ totalAmount    â”‚  â”‚
                       â”‚       â”‚    â”‚ status         â”‚  â”‚
                       â”‚       â”‚    â”‚ issuedAt       â”‚  â”‚
                       â”‚       â”‚    â””â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”˜  â”‚
                       â”‚       â”‚             â”‚          â”‚
                       â”‚       â”‚            Nâ”‚    has   â”‚
                       â”‚       â”‚             â”‚         1â”‚
                       â”‚       â”‚        â”Œâ”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
                       â”‚       â”‚        â”‚   Payments    â”‚
                       â”‚       â”‚        â”œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤
                       â”‚       â”‚        â”‚ id (PK)       â”‚
                       â”‚       â”‚        â”‚ invoiceId(FK) â”‚
                       â”‚       â”‚        â”‚ amount        â”‚
                       â”‚       â”‚        â”‚ paymentMethod â”‚
                       â”‚       â”‚        â”‚ transactionId â”‚
                       â”‚       â”‚        â”‚ status        â”‚
                       â”‚       â”‚        â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
                       â”‚       â”‚
                       â”‚       â”‚ has
                       â”‚       â”‚      â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
                       â”‚       â”‚     1â”‚ RefundHistory  â”‚
                       â”‚       â”‚      â”œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤
                       â”‚       â””â”€â”€â”€â”€â”€>â”‚ id (PK)        â”‚
                       â”‚              â”‚ bookingId (FK) â”‚
                       â”‚              â”‚ refundAmount   â”‚
                       â”‚              â”‚ refundPercentage
                       â”‚              â”‚ status         â”‚
                       â”‚              â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
                       â”‚
         â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
         â”‚
         â”‚   assigned to
        1â”‚          N
    â”Œâ”€â”€â”€â”€â”´â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
    â”‚ Housekeeping    â”‚
    â”‚ Tasks           â”‚
    â”œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¤
    â”‚ id (PK)         â”‚
    â”‚ roomId (FK)     â”‚
    â”‚ taskType        â”‚
    â”‚ status          â”‚
    â”‚ assignedTo      â”‚
    â”‚ createdAt       â”‚
    â”‚ completedAt     â”‚
    â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
```

---

## Database Schema

### Table: Bookings
```sql
CREATE TABLE bookings (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_id BIGINT NOT NULL,
    room_id BIGINT NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT chk_dates CHECK (check_out_date > check_in_date)
);
```

### Table: Rooms
```sql
CREATE TABLE rooms (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    room_number VARCHAR(10) UNIQUE NOT NULL,
    room_type VARCHAR(50) NOT NULL,
    price_per_night DECIMAL(10, 2) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'AVAILABLE',
    capacity INT NOT NULL,
    description TEXT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
```

### Table: Invoices
```sql
CREATE TABLE invoices (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_id BIGINT NOT NULL UNIQUE,
    room_id BIGINT NOT NULL,
    room_price DECIMAL(10, 2),
    number_of_nights INT,
    service_fee DECIMAL(10, 2),
    total_amount DECIMAL(10, 2) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'DRAFT',
    issued_at TIMESTAMP,
    due_date TIMESTAMP,
    paid_at TIMESTAMP,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (booking_id) REFERENCES bookings(id),
    FOREIGN KEY (room_id) REFERENCES rooms(id)
);
```

### Table: Payments
```sql
CREATE TABLE payments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    invoice_id BIGINT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    payment_method VARCHAR(50),
    transaction_id VARCHAR(100),
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    payment_date TIMESTAMP,
    created_at TIMESTAMP,
    FOREIGN KEY (invoice_id) REFERENCES invoices(id)
);
```

### Table: Housekeeping Tasks
```sql
CREATE TABLE housekeeping_tasks (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    room_id BIGINT NOT NULL,
    task_type VARCHAR(100) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    assigned_to VARCHAR(100),
    created_at TIMESTAMP,
    completed_at TIMESTAMP,
    FOREIGN KEY (room_id) REFERENCES rooms(id)
);
```

### Table: Refund History
```sql
CREATE TABLE refund_history (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_id BIGINT NOT NULL,
    refund_amount DECIMAL(10, 2),
    refund_percentage DECIMAL(5, 2),
    reason VARCHAR(255),
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    refund_date TIMESTAMP,
    created_at TIMESTAMP,
    FOREIGN KEY (booking_id) REFERENCES bookings(id)
);
```

---

## RESTful API Specifications

### Base URL
```
http://localhost:8080/api/v1
```

### Booking Module

#### 1. Create Booking
```
POST /bookings
Content-Type: application/json

Request Body:
{
  "customerId": 100,
  "roomId": 101,
  "checkInDate": "2024-07-15",
  "checkOutDate": "2024-07-17"
}

Response (201 Created):
{
  "id": 1,
  "customerId": 100,
  "roomId": 101,
  "checkInDate": "2024-07-15",
  "checkOutDate": "2024-07-17",
  "status": "PENDING",
  "createdAt": "2024-07-01T10:00:00"
}

Error (400 Bad Request):
{
  "timestamp": "2024-07-01T10:00:00",
  "status": 400,
  "error": "Invalid Booking",
  "message": "Check-in date cannot be in the past"
}
```

#### 2. Get All Bookings
```
GET /bookings

Response (200 OK):
[
  { "id": 1, "customerId": 100, "roomId": 101, "status": "PENDING" },
  { "id": 2, "customerId": 101, "roomId": 102, "status": "CONFIRMED" }
]
```

#### 3. Get Booking by ID
```
GET /bookings/{id}

Response (200 OK):
{ "id": 1, "customerId": 100, "roomId": 101, "status": "PENDING" }

Response (404 Not Found):
{
  "status": 404,
  "error": "Not Found",
  "message": "Booking not found with id: 999"
}
```

#### 4. Confirm Booking
```
PUT /bookings/{id}/confirm

Response (200 OK):
{ "id": 1, "status": "CONFIRMED" }
```

#### 5. Cancel Booking
```
PUT /bookings/{id}/cancel

Response (200 OK):
{ "id": 1, "status": "CANCELLED" }

Response (400 Bad Request):
{
  "status": 400,
  "error": "Invalid Booking",
  "message": "Cannot cancel booking within 24 hours of check-in"
}
```

### Room Management

#### 1. Get All Rooms
```
GET /rooms

Response (200 OK):
[
  {
    "id": 1,
    "roomNumber": "101",
    "roomType": "SINGLE",
    "pricePerNight": 100.0,
    "status": "AVAILABLE",
    "capacity": 1
  }
]
```

#### 2. Get Available Rooms
```
GET /rooms/available?checkInDate=2024-07-15&checkOutDate=2024-07-17

Response (200 OK):
[
  { "id": 1, "roomNumber": "101", "status": "AVAILABLE" },
  { "id": 2, "roomNumber": "102", "status": "AVAILABLE" }
]
```

#### 3. Update Room Status
```
PUT /rooms/{id}/status?status=OCCUPIED

Response (200 OK):
{ "id": 1, "roomNumber": "101", "status": "OCCUPIED" }
```

### Billing Module

#### 1. Create Invoice
```
POST /billing/invoices?bookingId=1&roomId=101&roomPrice=100.0&numberOfNights=2&serviceFee=10.0

Response (201 Created):
{
  "id": 1,
  "bookingId": 1,
  "totalAmount": 210.0,
  "status": "DRAFT"
}
```

#### 2. Issue Invoice
```
PUT /billing/invoices/{id}/issue

Response (200 OK):
{
  "id": 1,
  "status": "ISSUED",
  "issuedAt": "2024-07-01T10:00:00"
}
```

#### 3. Process Payment
```
POST /billing/payments?invoiceId=1&amount=210.0&paymentMethod=CREDIT_CARD

Response (201 Created):
{
  "id": 1,
  "invoiceId": 1,
  "amount": 210.0,
  "paymentMethod": "CREDIT_CARD",
  "transactionId": "TXN-12345",
  "status": "CONFIRMED"
}
```

#### 4. Process Refund
```
POST /billing/refunds?bookingId=1&invoiceId=1

Response (201 Created):
{
  "id": 1,
  "bookingId": 1,
  "refundAmount": 210.0,
  "refundPercentage": 100.0,
  "status": "APPROVED"
}

Response (400 Bad Request):
{
  "status": 400,
  "error": "Payment Failed",
  "message": "Refund not allowed within 24 hours of check-in"
}
```

---

## Business Logic & Rules

### Booking Rules
1. **Date Validation**
   - Check-in date must be >= today
   - Check-out date must be > check-in date
   - Minimum stay: 1 night

2. **Availability Check**
   - Room must be AVAILABLE status
   - No booking overlap allowed
   - Automatic conflict detection

3. **Cancellation Policy**
   - Only PENDING/CONFIRMED bookings can be cancelled
   - Must cancel >= 24 hours before check-in
   - Automatic refund trigger

### Housekeeping Rules
1. **Room Status Transitions**
   - AVAILABLE â†’ OCCUPIED (on check-in)
   - OCCUPIED â†’ CLEANING (on check-out)
   - CLEANING â†’ AVAILABLE (on task completion)
   - Any â†’ MAINTENANCE (as needed)

2. **Task Management**
   - Auto-create task on check-out
   - Tasks can only be PENDING, IN_PROGRESS, COMPLETED
   - Completion timestamp recorded

### Billing Rules
1. **Invoice Calculation**
   - Formula: (room_price Ã— nights) + service_fee
   - Issued when booking confirmed
   - Due date = issue date + 7 days

2. **Payment Processing**
   - Supports multiple payment methods
   - Transaction ID generation for tracking
   - Invoice marked PAID only when full amount paid

3. **Refund Policy**
   - 100% refund if cancelled > 48 hours before check-in
   - 50% refund if cancelled 24-48 hours before check-in
   - No refund if cancelled < 24 hours before check-in

---

## Deployment Architecture

### Tech Stack
- **Backend Framework**: Spring Boot 3.2
- **Language**: Java 21
- **Build Tool**: Gradle (Groovy)
- **Database**: H2 (dev), PostgreSQL (production)
- **Testing**: JUnit 5, Mockito
- **API Documentation**: Swagger/OpenAPI

### Development Environment Setup
```bash
# Prerequisites
- Java 21 JDK
- Gradle 8.x
- PostgreSQL 14+
- Git

# Build Project
gradle clean build

# Run Application
gradle bootRun

# Run Tests
gradle test

# Generate Documentation
gradle javadoc
```

### Production Deployment
- Cloud Provider: AWS/Azure/GCP
- Container: Docker
- Orchestration: Kubernetes
- Load Balancer: NGINX
- Monitoring: Prometheus + Grafana
- Logging: ELK Stack

---

## Timeline & Milestones

| Phase | Duration | Deliverables |
|-------|----------|--------------|
| Design & Planning | 2 weeks | SRS, Architecture, DB Schema |
| Development | 8 weeks | Core modules, APIs, Tests |
| Integration Testing | 2 weeks | End-to-end tests, Bug fixes |
| UAT & Deployment | 2 weeks | Production release |

---

## Appendix: Glossary

| Term | Definition |
|------|-----------|
| SRS | Software Requirements Specification |
| API | Application Programming Interface |
| CRUD | Create, Read, Update, Delete operations |
| DTO | Data Transfer Object |
| ORM | Object-Relational Mapping |
| UUID | Universally Unique Identifier |
| JWT | JSON Web Token |

---

**Document Author**: System Analyst  
**Last Updated**: July 2024  
**Version**: 1.0

