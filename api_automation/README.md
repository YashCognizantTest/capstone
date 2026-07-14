# ParaBank API Automation

## Purpose
This folder contains the Postman API automation suite for the capstone. ParaBank provides GET, POST, negative, and chained banking-workflow coverage. JSONPlaceholder `/posts` provides the required PUT and DELETE coverage because the selected ParaBank service API does not expose suitable PUT or DELETE operations. ParaBank returns XML for most successful service responses, so those tests parse responses with `xml2Json(...)`; JSONPlaceholder responses are JSON.

## Files
- `ParaBank_Postman_Collection.json` - importable Postman collection containing the API requests and test scripts.
- `ParaBank_Postman_Environment.json` - importable Postman environment template.
- `config.py`, `test_parabank_api.py`, and `requirements.txt` - legacy/reference implementation files. The current execution plan uses Postman.

## Base URL
The ParaBank REST API base URL is:

```text
https://parabank.parasoft.com/parabank/services/bank
```

The Postman environment stores this as:

```text
bankApiBase = https://parabank.parasoft.com/parabank/services/bank
jsonPlaceholderBase = https://jsonplaceholder.typicode.com
```

## Postman Setup
1. Open Postman.
2. Import `ParaBank_Postman_Collection.json`.
3. Import `ParaBank_Postman_Environment.json`.
4. Select the `ParaBank API Environment`.
5. Replace these environment values:
   - `username`
   - `password`

Use a valid ParaBank user created through the UI registration flow.

## Requests Covered
Run the collection in this order:

```text
TC-API-001 Login - Valid Credentials
TC-API-002 Login - Invalid Credentials
TC-API-003 Get Customer Details
TC-API-004 Get Customer Accounts
TC-API-007 Chained Request - Get Account Transactions
TC-API-005 Create Savings Account
TC-API-006 Transfer Funds
TC-API-008 Get Invalid Customer ID
TC-API-009 Transfer Funds - Invalid Amount
TC-API-010 Update JSONPlaceholder Post (PUT)
TC-API-011 Delete JSONPlaceholder Post (DELETE)
```

## Chained Request Flow
The collection includes a chained request test:

```text
01 Login - Valid Credentials
  saves customerId

04 Get Customer Accounts
  uses customerId
  saves accountId and fromAccountId

TC-API-007 Chained Request - Get Account Transactions
  uses accountId
```

This proves that one API response is used as input for a later API request.

## Test Coverage Notes
The collection covers:
- Valid login
- Invalid login
- Customer details lookup
- Customer account lookup
- Chained account transaction lookup
- Savings account creation
- Funds transfer
- Invalid customer ID negative test
- Invalid transfer amount negative test. ParaBank returns `404` for a non-numeric transfer amount such as `abc`.
- JSONPlaceholder full-replacement update using `PUT /posts/1`.
- JSONPlaceholder simulated deletion using `DELETE /posts/1`.

The complete collection contains eleven request-level automated scenarios and covers GET, POST, PUT, and DELETE. JSONPlaceholder simulates successful writes; the PUT and DELETE tests verify the response contract but do not claim the server data was permanently changed.

## Evidence
After running the collection, capture a screenshot showing the Postman collection run results with all API tests passing.

Save the evidence screenshot as:

```text
../screenshots/api_postman_hybrid_collection_pass.png
```

## Notes
Do not fake results. Replace placeholders only after real execution.
