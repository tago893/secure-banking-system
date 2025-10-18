// Banking System Web Application
class BankingApp {
    constructor() {
        this.baseUrl = '/api/banking';
        this.credentials = null;
        this.userRole = null;
        this.initializeEventListeners();
    }

    initializeEventListeners() {
        // Login form
        document.getElementById('loginForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.login();
        });

        // Banking operations
        document.getElementById('createAccountForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.createAccount();
        });

        document.getElementById('depositForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.deposit();
        });

        document.getElementById('withdrawForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.withdraw();
        });

        document.getElementById('transferForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.transfer();
        });

        document.getElementById('balanceForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.getBalance();
        });
    }

    // Authentication
    async login() {
        const username = document.getElementById('username').value;
        const password = document.getElementById('password').value;

        this.credentials = btoa(`${username}:${password}`);

        try {
            // Test authentication with dashboard stats
            const response = await this.makeRequest('/dashboard/stats');

            if (response.success) {
                this.userRole = username === 'admin' ? 'admin' : 'user';
                document.getElementById('authStatus').textContent = `Logged in as ${username}`;
                document.getElementById('loginBtn').style.display = 'none';
                document.getElementById('logoutBtn').style.display = 'inline-block';
                document.getElementById('mainContent').style.display = 'block';

                if (this.userRole === 'admin') {
                    document.body.classList.add('admin');
                }

                this.hideLogin();
                this.loadDashboard();
                this.showResult('loginResult', 'Login successful!', 'success');
            }
        } catch (error) {
            this.showResult('loginResult', 'Invalid credentials', 'error');
        }
    }

    logout() {
        this.credentials = null;
        this.userRole = null;
        document.getElementById('authStatus').textContent = 'Not authenticated';
        document.getElementById('loginBtn').style.display = 'inline-block';
        document.getElementById('logoutBtn').style.display = 'none';
        document.getElementById('mainContent').style.display = 'none';
        document.body.classList.remove('admin');
    }

    showLogin() {
        document.getElementById('loginModal').style.display = 'block';
    }

    hideLogin() {
        document.getElementById('loginModal').style.display = 'none';
    }

    // API Helper
    async makeRequest(endpoint, options = {}) {
        const url = this.baseUrl + endpoint;
        const headers = {
            'Content-Type': 'application/json',
            ...options.headers
        };

        if (this.credentials) {
            headers['Authorization'] = `Basic ${this.credentials}`;
        }

        const response = await fetch(url, {
            ...options,
            headers
        });

        if (!response.ok) {
            throw new Error(`HTTP ${response.status}`);
        }

        return await response.json();
    }

    // Dashboard
    async loadDashboard() {
        try {
            const response = await this.makeRequest('/dashboard/stats');
            const stats = response.data;

            document.getElementById('totalAccounts').textContent = stats.totalAccounts;
            document.getElementById('activeAccounts').textContent = stats.activeAccounts;
            document.getElementById('totalTransactions').textContent = stats.totalTransactions;
            document.getElementById('totalVolume').textContent = `$${(stats.totalVolume / 100).toFixed(2)}`;

        } catch (error) {
            console.error('Failed to load dashboard:', error);
        }
    }

    // Banking Operations
    async createAccount() {
        const initialDeposit = Math.round(parseFloat(document.getElementById('initialDeposit').value) * 100);

        try {
            const response = await this.makeRequest('/accounts', {
                method: 'POST',
                body: JSON.stringify({
                    timestamp: Math.floor(Date.now() / 1000),
                    initialDeposit: initialDeposit
                })
            });

            if (response.success) {
                this.showResult('createAccountResult', `Account created: ${response.data}`, 'success');
                document.getElementById('createAccountForm').reset();
                this.loadDashboard();
            } else {
                this.showResult('createAccountResult', response.message, 'error');
            }
        } catch (error) {
            this.showResult('createAccountResult', 'Failed to create account', 'error');
        }
    }

    async deposit() {
        const accountId = document.getElementById('depositAccountId').value;
        const amount = Math.round(parseFloat(document.getElementById('depositAmount').value) * 100);

        try {
            const response = await this.makeRequest(`/accounts/${accountId}/deposit`, {
                method: 'POST',
                body: JSON.stringify({
                    timestamp: Math.floor(Date.now() / 1000),
                    accountId: accountId,
                    amount: amount
                })
            });

            if (response.success) {
                this.showResult('depositResult', 'Deposit successful!', 'success');
                document.getElementById('depositForm').reset();
                this.loadDashboard();
            } else {
                this.showResult('depositResult', response.message, 'error');
            }
        } catch (error) {
            this.showResult('depositResult', 'Failed to process deposit', 'error');
        }
    }

    async withdraw() {
        const accountId = document.getElementById('withdrawAccountId').value;
        const amount = Math.round(parseFloat(document.getElementById('withdrawAmount').value) * 100);

        try {
            const response = await this.makeRequest(`/accounts/${accountId}/withdraw`, {
                method: 'POST',
                body: JSON.stringify({
                    timestamp: Math.floor(Date.now() / 1000),
                    accountId: accountId,
                    amount: amount
                })
            });

            if (response.success) {
                this.showResult('withdrawResult', 'Withdrawal successful!', 'success');
                document.getElementById('withdrawForm').reset();
                this.loadDashboard();
            } else {
                this.showResult('withdrawResult', response.message, 'error');
            }
        } catch (error) {
            this.showResult('withdrawResult', 'Failed to process withdrawal', 'error');
        }
    }

    async transfer() {
        const fromAccountId = document.getElementById('fromAccountId').value;
        const toAccountId = document.getElementById('toAccountId').value;
        const amount = Math.round(parseFloat(document.getElementById('transferAmount').value) * 100);

        try {
            const response = await this.makeRequest('/transfer', {
                method: 'POST',
                body: JSON.stringify({
                    timestamp: Math.floor(Date.now() / 1000),
                    accountId: fromAccountId,
                    toAccountId: toAccountId,
                    amount: amount
                })
            });

            if (response.success) {
                this.showResult('transferResult', 'Transfer successful!', 'success');
                document.getElementById('transferForm').reset();
                this.loadDashboard();
            } else {
                this.showResult('transferResult', response.message, 'error');
            }
        } catch (error) {
            this.showResult('transferResult', 'Failed to process transfer', 'error');
        }
    }

    async getBalance() {
        const accountId = document.getElementById('balanceAccountId').value;

        try {
            const response = await this.makeRequest(`/accounts/${accountId}/balance?timestamp=${Math.floor(Date.now() / 1000)}`);

            if (response.success) {
                const balance = (response.data / 100).toFixed(2);
                this.showResult('balanceResult', `Account Balance: $${balance}`, 'info');
            } else {
                this.showResult('balanceResult', response.message, 'error');
            }
        } catch (error) {
            this.showResult('balanceResult', 'Failed to get balance', 'error');
        }
    }

    // Account Management
    async loadAccounts() {
        try {
            const response = await this.makeRequest('/accounts');
            const accounts = response.data;

            const accountsList = document.getElementById('accountsList');
            accountsList.innerHTML = '';

            if (accounts.length === 0) {
                accountsList.innerHTML = '<p>No accounts found.</p>';
                return;
            }

            accounts.forEach(account => {
                const accountDiv = document.createElement('div');
                accountDiv.className = 'account-item';
                accountDiv.innerHTML = `
                    <div class="account-info">
                        <strong>${account.accountId}</strong>
                        <small>Balance: $${(account.balance / 100).toFixed(2)} | 
                               Spent: $${(account.totalSpending / 100).toFixed(2)} | 
                               Transactions: ${account.transactionCount} | 
                               Status: ${account.isActive ? 'Active' : 'Inactive'}</small>
                    </div>
                    <div class="account-actions">
                        ${this.userRole === 'admin' ? `
                            <button onclick="app.toggleAccountStatus('${account.accountId}', ${account.isActive})">
                                ${account.isActive ? 'Deactivate' : 'Activate'}
                            </button>
                        ` : ''}
                    </div>
                `;
                accountsList.appendChild(accountDiv);
            });
        } catch (error) {
            console.error('Failed to load accounts:', error);
        }
    }

    async toggleAccountStatus(accountId, isActive) {
        const action = isActive ? 'deactivate' : 'reactivate';

        try {
            const response = await this.makeRequest(`/accounts/${accountId}/${action}`, {
                method: 'PUT'
            });

            if (response.success) {
                this.loadAccounts();
            }
        } catch (error) {
            console.error(`Failed to ${action} account:`, error);
        }
    }

    // Analytics
    async getTopSpenders() {
        const n = parseInt(document.getElementById('topSpendersCount').value);

        try {
            const response = await this.makeRequest(`/analytics/top-spenders?timestamp=${Math.floor(Date.now() / 1000)}&n=${n}`);

            if (response.success && response.data.length > 0) {
                let html = '<h4>Top Spenders:</h4>';
                response.data.forEach((accountId, index) => {
                    html += `
                        <div class="spender-item">
                            <span><strong>${accountId}</strong></span>
                            <span class="spender-rank">${index + 1}</span>
                        </div>
                    `;
                });
                document.getElementById('topSpendersResult').innerHTML = html;
                document.getElementById('topSpendersResult').className = 'result info';
            } else {
                this.showResult('topSpendersResult', 'No spending data available', 'info');
            }
        } catch (error) {
            this.showResult('topSpendersResult', 'Failed to get top spenders', 'error');
        }
    }

    async getTransactions() {
        const params = new URLSearchParams();

        const sourceAccount = document.getElementById('sourceAccountFilter').value;
        const targetAccount = document.getElementById('targetAccountFilter').value;
        const minAmount = document.getElementById('minAmountFilter').value;
        const maxAmount = document.getElementById('maxAmountFilter').value;

        if (sourceAccount) params.append('sourceAccountId', sourceAccount);
        if (targetAccount) params.append('targetAccountId', targetAccount);
        if (minAmount) params.append('minAmount', Math.round(parseFloat(minAmount) * 100));
        if (maxAmount) params.append('maxAmount', Math.round(parseFloat(maxAmount) * 100));

        try {
            const response = await this.makeRequest(`/transactions?${params.toString()}`);

            if (response.success && response.data.length > 0) {
                let html = `<h4>Transactions (${response.data.length} found):</h4>`;
                response.data.slice(0, 10).forEach(transaction => {
                    const date = new Date(transaction.timestamp).toLocaleString();
                    html += `
                        <div class="transaction-item">
                            <strong>${transaction.type}</strong> - $${(transaction.amount / 100).toFixed(2)}<br>
                            From: ${transaction.fromAccount?.accountId || 'System'} → 
                            To: ${transaction.toAccount?.accountId || 'System'}<br>
                            <small>Time: ${date} | Status: ${transaction.status}</small>
                        </div>
                    `;
                });
                document.getElementById('transactionsResult').innerHTML = html;
                document.getElementById('transactionsResult').className = 'result info';
            } else {
                this.showResult('transactionsResult', 'No transactions found', 'info');
            }
        } catch (error) {
            this.showResult('transactionsResult', 'Failed to get transactions', 'error');
        }
    }

    async exportTransactions() {
        if (this.userRole !== 'admin') return;

        const params = new URLSearchParams();

        const sourceAccount = document.getElementById('sourceAccountFilter').value;
        const targetAccount = document.getElementById('targetAccountFilter').value;
        const minAmount = document.getElementById('minAmountFilter').value;
        const maxAmount = document.getElementById('maxAmountFilter').value;

        if (sourceAccount) params.append('sourceAccountId', sourceAccount);
        if (targetAccount) params.append('targetAccountId', targetAccount);
        if (minAmount) params.append('minAmount', Math.round(parseFloat(minAmount) * 100));
        if (maxAmount) params.append('maxAmount', Math.round(parseFloat(maxAmount) * 100));

        try {
            const response = await this.makeRequest(`/transactions/export?${params.toString()}`);

            if (response.success) {
                // Create and download CSV file
                const blob = new Blob([response.data], { type: 'text/csv' });
                const url = window.URL.createObjectURL(blob);
                const a = document.createElement('a');
                a.href = url;
                a.download = `transactions_${new Date().toISOString().split('T')[0]}.csv`;
                document.body.appendChild(a);
                a.click();
                document.body.removeChild(a);
                window.URL.revokeObjectURL(url);
            }
        } catch (error) {
            console.error('Failed to export transactions:', error);
        }
    }

    // Utility
    showResult(elementId, message, type) {
        const element = document.getElementById(elementId);
        element.textContent = message;
        element.className = `result ${type}`;
    }

    searchAccounts() {
        const searchTerm = document.getElementById('searchAccounts').value.toLowerCase();
        const accountItems = document.querySelectorAll('.account-item');

        accountItems.forEach(item => {
            const accountId = item.querySelector('strong').textContent.toLowerCase();
            if (accountId.includes(searchTerm)) {
                item.style.display = 'flex';
            } else {
                item.style.display = 'none';
            }
        });
    }
}

// Tab Management
function showTab(tabName) {
    const tabContents = document.querySelectorAll('.tab-content');
    tabContents.forEach(content => content.classList.remove('active'));

    const tabButtons = document.querySelectorAll('.tab-button');
    tabButtons.forEach(button => button.classList.remove('active'));

    document.getElementById(tabName).classList.add('active');
    event.target.classList.add('active');

    // Load accounts when switching to account list tab
    if (tabName === 'account-list') {
        app.loadAccounts();
    }
}

function showOpTab(tabName) {
    const tabContents = document.querySelectorAll('.op-tab-content');
    tabContents.forEach(content => content.classList.remove('active'));

    const tabButtons = document.querySelectorAll('.op-tab-button');
    tabButtons.forEach(button => button.classList.remove('active'));

    document.getElementById(tabName).classList.add('active');
    event.target.classList.add('active');
}

// Global functions for HTML onclick handlers
function showLogin() { app.showLogin(); }
function hideLogin() { app.hideLogin(); }
function logout() { app.logout(); }
function loadAccounts() { app.loadAccounts(); }
function searchAccounts() { app.searchAccounts(); }
function getTopSpenders() { app.getTopSpenders(); }
function getTransactions() { app.getTransactions(); }
function exportTransactions() { app.exportTransactions(); }

// Initialize app
let app;
document.addEventListener('DOMContentLoaded', () => {
    app = new BankingApp();
});