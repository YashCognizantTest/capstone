BASE_URL = "https://parabank.parasoft.com/parabank"
BANK_API_BASE = f"{BASE_URL}/services/bank"

# Test credentials are created through UI registration or updated manually after creating a ParaBank test user.
TEST_USERNAME = "[INSERT_VALID_PARABANK_USERNAME]"
TEST_PASSWORD = "[INSERT_VALID_PARABANK_PASSWORD]"

# ParaBank account type values should be verified from the current service documentation.
# Common demo assumption: 0 = checking, 1 = savings. Verify before final run.
CHECKING = 0
SAVINGS = 1

REQUEST_TIMEOUT = 15
