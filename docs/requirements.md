# PetClinic business requirements (v2.3, approved by the clinic owner)

## Owners
- REQ-O1: An owner's first name and last name are required, at most 30 characters each.
- REQ-O2: An owner's telephone number is required and must be exactly 10 digits.
- REQ-O3: An owner must be at least 18 years old to register (date of birth is captured at registration).
- REQ-O4: Owner contact details (address, telephone) are personal data and must never be exposed outside the clinic staff screens.

## Pets
- REQ-P1: A pet's name is required and must be at most 30 characters.
- REQ-P2: A pet's birth date is required and cannot be in the future.
- REQ-P3: Two pets of the same owner cannot share a name.

## Visits
- REQ-V1: A visit must be booked for a future date (tomorrow or later).
- REQ-V2: A visit description is required, at most 255 characters.
- REQ-V3: A visit can be cancelled by the owner up to 24 hours before it starts.

## Vets
- REQ-T1: The vet list is shown with each vet's specialties.
