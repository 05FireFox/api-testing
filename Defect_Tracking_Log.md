# Defect Tracking Log

## Issue #1: Missing Validation for Empty Payload on User Creation

**Title**: Unexpected 201 Created status when creating user with missing required fields (Empty JSON payload)

**Environment**: Production (`https://reqres.in`)

**Repro Steps**:
1. Send a `POST` request to `/api/users`.
2. Include an empty JSON payload `{}` in the request body.
3. Observe the response status code and body.

**Expected Result**: API should return a `400 Bad Request` with an error message indicating missing required fields (e.g., `name`, `job`).

**Actual Result**: API returns `201 Created` with a generated ID and timestamp, even though no data was provided.
```json
{
    "id": "123",
    "createdAt": "2023-10-27T10:00:00.000Z"
}
```

**Severity**: High
**Priority**: High

---

## Issue #2: Empty Response Body for Single User Not Found

**Title**: Response body for Single User Not Found is an empty JSON object instead of a standardized error response

**Environment**: Production (`https://reqres.in`)

**Repro Steps**:
1. Send a `GET` request to `/api/users/999` (non-existent user ID).
2. Observe the response.

**Expected Result**: API returns `404 Not Found` with an error schema like `{"error": "User not found"}`.

**Actual Result**: API returns `404 Not Found` but the response body is just an empty JSON object `{}`.

**Severity**: Low
**Priority**: Medium

---

## Issue #3: Data Persistence Failure on User Update

**Title**: PUT request updates user data but GET request doesn't reflect changes

**Environment**: Production (`https://reqres.in`)

**Repro Steps**:
1. Send a `PUT` request to `/api/users/2` with body `{"name": "test user", "job": "tester"}`.
2. Verify `200 OK` response with the updated data.
3. Send a `GET` request to `/api/users/2` to fetch the updated user.
4. Observe the response body.

**Expected Result**: The `GET` response should show the updated name "test user" and job "tester".

**Actual Result**: The `GET` response shows the original mock data (e.g., name: "Janet", job: "Weaver"). 
*(Note: As this is a mock API, data isn't persisted across requests, but this represents a critical defect in a real application).*

**Severity**: Critical
**Priority**: High

---

## Issue #4: Response Time Degradation for Full User List

**Title**: Response time for fetching user list without pagination parameters occasionally exceeds SLA

**Environment**: Staging (`https://reqres.in`)

**Repro Steps**:
1. Send a `GET` request to `/api/users` without `page` or `per_page` query parameters.
2. Record the response time using a tool like Postman or REST Assured.
3. Repeat 5 times in quick succession.

**Expected Result**: Response time is consistently under 500ms as per SLA.

**Actual Result**: Response time occasionally spikes over 1500ms when fetching all default records under mild load.

**Severity**: Medium
**Priority**: Medium
