import pytest
import requests

from config import (
    BANK_API_BASE,
    TEST_USERNAME,
    TEST_PASSWORD,
    SAVINGS,
    REQUEST_TIMEOUT,
)


def get_text(response):
    return response.text.strip()


@pytest.fixture(scope="session")
def customer_id():
    """Logs in and returns customer id.

    TODO: Verify the exact REST login endpoint and response format from ParaBank API docs.
    Common ParaBank endpoint: /services/bank/login/{username}/{password}
    """
    assert not TEST_USERNAME.startswith("[INSERT"), "Update TEST_USERNAME in config.py before running."
    assert not TEST_PASSWORD.startswith("[INSERT"), "Update TEST_PASSWORD in config.py before running."

    url = f"{BANK_API_BASE}/login/{TEST_USERNAME}/{TEST_PASSWORD}"
    response = requests.get(url, timeout=REQUEST_TIMEOUT)
    assert response.status_code == 200
    cid = get_text(response)
    assert cid.isdigit(), f"Expected numeric customer id, got: {cid}"
    return cid


@pytest.fixture(scope="session")
def accounts(customer_id):
    url = f"{BANK_API_BASE}/customers/{customer_id}/accounts"
    response = requests.get(url, timeout=REQUEST_TIMEOUT)
    assert response.status_code == 200
    data = response.json()
    assert isinstance(data, list)
    assert len(data) >= 1
    return data


def test_valid_login_returns_customer_id(customer_id):
    assert customer_id.isdigit()


def test_invalid_login_does_not_return_valid_customer_id():
    url = f"{BANK_API_BASE}/login/bad_user_for_capstone/bad_password"
    response = requests.get(url, timeout=REQUEST_TIMEOUT)

    # Some demo APIs return 400/401/404, others return 200 with an error message.
    assert response.status_code in [200, 400, 401, 404]
    assert not get_text(response).isdigit(), "Invalid credentials should not return numeric customer id."


def test_get_customer_details(customer_id):
    url = f"{BANK_API_BASE}/customers/{customer_id}"
    response = requests.get(url, timeout=REQUEST_TIMEOUT)
    assert response.status_code == 200
    customer = response.json()
    assert str(customer.get("id")) == str(customer_id)
    assert "firstName" in customer
    assert "lastName" in customer


def test_get_customer_accounts(accounts):
    first = accounts[0]
    assert "id" in first
    assert "balance" in first


def test_create_savings_account(customer_id, accounts):
    from_account_id = accounts[0]["id"]
    url = f"{BANK_API_BASE}/createAccount"
    params = {
        "customerId": customer_id,
        "newAccountType": SAVINGS,
        "fromAccountId": from_account_id,
    }
    response = requests.post(url, params=params, timeout=REQUEST_TIMEOUT)

    # TODO: If ParaBank expects GET instead of POST for this endpoint, update after verifying OpenAPI.
    if response.status_code == 405:
        response = requests.get(url, params=params, timeout=REQUEST_TIMEOUT)

    assert response.status_code == 200
    new_account = response.json()
    assert "id" in new_account
    assert str(new_account.get("customerId", customer_id)) == str(customer_id)


def test_transfer_funds_between_accounts(customer_id, accounts):
    if len(accounts) < 2:
        pytest.skip("Customer needs at least two accounts for transfer test.")

    from_account_id = accounts[0]["id"]
    to_account_id = accounts[1]["id"]
    url = f"{BANK_API_BASE}/transfer"
    params = {
        "fromAccountId": from_account_id,
        "toAccountId": to_account_id,
        "amount": "1.00",
    }
    response = requests.post(url, params=params, timeout=REQUEST_TIMEOUT)

    # TODO: If ParaBank expects GET instead of POST for this endpoint, update after verifying OpenAPI.
    if response.status_code == 405:
        response = requests.get(url, params=params, timeout=REQUEST_TIMEOUT)

    assert response.status_code == 200
    assert "error" not in response.text.lower()


def test_get_transactions_for_account(accounts):
    account_id = accounts[0]["id"]
    url = f"{BANK_API_BASE}/accounts/{account_id}/transactions"
    response = requests.get(url, timeout=REQUEST_TIMEOUT)
    assert response.status_code == 200
    data = response.json()
    assert isinstance(data, list)


def test_invalid_customer_id_returns_error_response():
    url = f"{BANK_API_BASE}/customers/999999999"
    response = requests.get(url, timeout=REQUEST_TIMEOUT)
    assert response.status_code in [400, 404, 500]
    assert response.text.strip() != ""


def test_chained_login_accounts_transactions(customer_id):
    accounts_url = f"{BANK_API_BASE}/customers/{customer_id}/accounts"
    accounts_response = requests.get(accounts_url, timeout=REQUEST_TIMEOUT)
    assert accounts_response.status_code == 200
    account_list = accounts_response.json()
    assert len(account_list) >= 1

    account_id = account_list[0]["id"]
    transactions_url = f"{BANK_API_BASE}/accounts/{account_id}/transactions"
    transactions_response = requests.get(transactions_url, timeout=REQUEST_TIMEOUT)
    assert transactions_response.status_code == 200
    assert isinstance(transactions_response.json(), list)
