<div align="center">

# 🛠️ RepairDesk
### End-to-End Electronics Repair Lifecycle Management System

![Java](https://shields.io)
![Spring Boot](https://shields.io)
![MySQL](https://shields.io)
![Status](https://shields.io)


*Streamlining electronics repair shops from device intake and granular item approvals to spare part tracking and final handover.*

</div>

---

## 📖 Overview

**RepairDesk** is a backend-driven device repair management platform built for single-shop electronics repair operations. When a customer drops off a device, technicians inspect it, log discovered faults, and generate itemized repair estimates.

Instead of forcing an all-or-nothing quote, **RepairDesk empowers customers to approve or reject individual repair items**. Only approved repairs move forward, while the system maintains a complete audit trail of status changes, technician assignments, spare part consumption, and partial or full payments.

---

## ✨ Core Capabilities

| Module | What It Does |
| :--- | :--- |
| **👤 Customer & Device Registry** | Tracks customer profiles (`customer`) and links multiple owned devices (`devices`) with serial numbers, brands, and models. |
| **📥 Intake & Issue Logging** | Captures incoming repair tickets (`repair_request`), physical condition, received accessories, and customer-reported symptoms (`reported_issues`). |
| **🔍 Technician Diagnostics** | Assigns technicians (`employees`) to log inspection notes (`repair_diagnoses`) and break down faults into actionable line items (`repair_items`). |
| **✅ Item-Level Approvals** | Records individual customer decisions (`customer_decision` & `decision_at`) per repair item, including mid-repair discoveries (`issue_source`). |
| **📦 Spare Parts & Inventory** | Manages stock levels (`spare_part`) and snapshots historical part pricing at the time of consumption (`repair_part_usage`). |
| **💳 Flexible Payments** | Supports split, partial, and multi-method transactions (`payment`) tied directly to each repair ticket. |
| **📜 Lifecycle Audit Trail** | Logs every status transition (`repair_status_history`) with timestamps and remarks for full operational transparency. |

---

## 🔄 Repair Lifecycle Workflow

```mermaid
flowchart LR
    A[1. Device Intake] --> B[2. Technician Diagnosis]
    B --> C[3. Itemized Estimation]
    C --> D{4. Customer Approval}
    D -- Approved Items --> E[5. Repair Execution]
    D -- Rejected Items --> X[Skipped]
    E --> F{New Faults Found?}
    F -- Yes --> C
    F -- No --> G[6. Parts & Payments]
    G --> H[7. Completion & Delivery]
```

1. **Device Intake:** Register the customer, device details, physical condition, accessories received, and reported issues.
2. **Diagnosis:** Assign a technician to inspect the device and document technical findings.
3. **Repair Estimation:** Create granular `repair_items` with recommended actions and estimated costs.
4. **Customer Approval:** Customer approves or rejects each repair item individually.
5. **Repair Process:** Technicians work exclusively on approved items while tracking work status.
6. **Additional Diagnosis:** Newly uncovered issues are logged and routed back for item-level customer approval.
7. **Parts & Payments:** Deduct used spare parts from inventory and record single or partial payments.
8. **Completion & Delivery:** Finalize costs, settle remaining balances, log completion history, and hand over the device.

---

## 🗄️ Database Architecture (ER Diagram)

![RepairDesk Database Schema](./docs/er-diagram.png)

> **💡 Tip:** Save your ER diagram image inside your repository (for example, at `docs/er-diagram.png`) so GitHub renders it automatically in the README.

### Schema Highlights
* **`customer` ➔ `devices` ➔ `repair_request`**: One-to-many hierarchy connecting customers to their devices and service tickets.
* **`employees` ➔ `repair_request`**: Tracks the technician assigned to each repair job.
* **`repair_request` ➔ `repair_diagnoses` ➔ `repair_items`**: Separates initial diagnosis sessions from individual billable/approvable repair tasks.
* **`spare_part` ➔ `repair_part_usage` ➔ `repair_items`**: Preserves `unit_price_at_use` so future inventory price updates never alter past repair invoices.
* **`repair_request` ➔ `payment` & `repair_status_history`**: Supports multiple partial payments and chronological status logs per ticket.

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot (REST API, Spring Data JPA)
* **Database:** MySQL
* **Frontend:** *Planned / To be implemented*

---

## 🎯 Project Scope & Status

* **Scope:** Medium-complexity operational management system tailored for a single electronics repair shop.
* **Status:** 🚧 **Currently under active development** (Database schema designed; backend services & APIs in progress).

---

## 👨‍💻 Authors

* **Manjunatha**
* **Vignesh A**
* **Madan**
