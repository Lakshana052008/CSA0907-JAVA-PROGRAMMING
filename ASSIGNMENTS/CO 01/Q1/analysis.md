# Q1 - Analysis
Design question: no source code or input data.

**Inputs:** patient ID, name, age, category, subsidy flag; doctor details; chosen doctor, slot and mode; payment.
**Outputs:** token, slot, next patient, bill, daily summary, rejection messages.
**Classes:** Person, Patient and subclasses, Doctor, Appointment, Bill, Branch, TokenGenerator, FeePolicy.
**Rules:** emergency (1), age 60+ (2), appointment (3), walk-in (4); ties go to the lower token; one slot holds one appointment; a bill is paid once.

Full analysis and justification are in the report PDF.
