// Banking System Frontend JavaScript

// Simulate the banking system (in a real app, this would be API calls)
class BankingSystemFrontend {
    constructor() {
        this.accounts = new Map();
        this.transactions = [];
        this.accountCounter = 0;
        this.initializeEventListeners();
        this.updateSystemStatus();
    }

    generateUniqueId() {
        this.accountCounter++;
        return `ACC${this.accountCounter}`;
    }

    getCurrentTimestamp() {
        return Math.floor(Date.now() / 1000);
    }

    initializeEventListeners() {
        // Account creation
        document.getElementById('createAccountForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.createAccount();
        });

        // Deposit
        document.getElementById('depositForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.deposit();
        });

        // Withdraw
        document.getElementById('withdrawForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.withdraw();
        });

        // Transfer
        document.getElementById('transferForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.transfer();
        });

        // Balance
        document.getElementById('balanceForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.getBalance();
        });
    }

    createAccount() {
        const initialDeposit = parseInt(document.getElementById('initialDeposit').value);

        if (initialDeposit < 0) {
            this.showResult('createAccountResult', 'Initial deposit cannot be negative', 'error');
            return;
        }

        const accountId = this.generateUniqueId();
        const account = {
            accountId: accountId,
            balance: initialDeposit,
            createdAt: new Date()
        };

        this.accounts.set(accountId, account);

        // Add transaction record
        this.addTransaction({
            timestamp: this.getCurrentTimestamp(),
            from: '',
            to: accountId,
            type: 'create',
            amount: initialDeposit
        });

        this.showResult('createAccountResult', `Account created successfully! Account ID: ${accountId}`, 'success');
        document.getElementById('createAccountForm').reset();
        this.updateSystemStatus();
    }

    deposit() {
        const accountId = document.getElementById('depositAccountId').value;
        const amount = parseInt(document.getElementById('depositAmount').value);

        if (!accountId || amount <= 0) {
            this.showResult('depositResult', 'Please provide valid account ID and amount', 'error');
            return;
        }

        const account = this.accounts.get(accountId);
        if (!account) {
            this.showResult('depositResult', 'Account not found', 'error');
            return;
        }

        account.balance += amount;
        this.accounts.set(accountId, account);

        this.addTransaction({
            timestamp: this.getCurrentTimestamp(),
            from: '',
            to: accountId,
            type: 'deposit',
            amount: amount
        });

        this.showResult('depositResult', `Deposit successful! New balance: $${account.balance}`, 'success');
        document.getElementById('depositForm').reset();
        this.updateSystemStatus();
    }

    withdraw() {
        const accountId = document.getElementById('withdrawAccountId').value;
        const amount = parseInt(document.getElementById('withdrawAmount').value);

        if (!accountId || amount <= 0) {
            this.showResult('withdrawResult', 'Please provide valid account ID and amount', 'error');
            return;
        }

        const account = this.accounts.get(accountId);
        if (!account) {
            this.showResult('withdrawResult', 'Account not found', 'error');
            return;
        }

        if (account.balance < amount) {
            this.showResult('withdrawResult', 'Insufficient funds', 'error');
            return;
        }

        account.balance -= amount;
        this.accounts.set(accountId, account);

        this.addTransaction({
            timestamp: this.getCurrentTimestamp(),
            from: accountId,
            to: '',
            type: 'withdraw',
            amount: amount
        });

        this.showResult('withdrawResult', `Withdrawal successful! New balance: $${account.balance}`, 'success');
        document.getElementById('withdrawForm').reset();
        this.updateSystemStatus();
    }

    transfer() {
        const fromAccountId = document.getElementById('fromAccountId').value;
        const toAccountId = document.getElementById('toAccountId').value;
        const amount = parseInt(document.getElementById('transferAmount').value);

        if (!fromAccountId || !toAccountId || amount <= 0) {
            this.showResult('transferResult', 'Please provide valid account IDs and amount', 'error');
            return;
        }

        if (fromAccountId === toAccountId) {
            this.showResult('transferResult', 'Cannot transfer to the same account', 'error');
            return;
        }

        const fromAccount = this.accounts.get(fromAccountId);
        const toAccount = this.accounts.get(toAccountId);

        if (!fromAccount || !toAccount) {
            this.showResult('transferResult', 'One or both accounts not found', 'error');
            return;
        }

        if (fromAccount.balance < amount) {
            this.showResult('transferResult', 'Insufficient funds in source account', 'error');
            return;
        }

        fromAccount.balance -= amount;
        toAccount.balance += amount;

        this.accounts.set(fromAccountId, fromAccount);
        this.accounts.set(toAccountId, toAccount);

        this.addTransaction({
            timestamp: this.getCurrentTimestamp(),
            from: fromAccountId,
            to: toAccountId,
            type: 'transfer',
            amount: amount
        });

        this.showResult('transferResult',
            `Transfer successful! From: $${fromAccount.balance}, To: $${toAccount.balance}`, 'success');
        document.getElementById('transferForm').reset();
        this.updateSystemStatus();
    }

    getBalance() {
        const accountId = document.getElementById('balanceAccountId').value;

        if (!accountId) {
            this.showResult('balanceResult', 'Please provide account ID', 'error');
            return;
        }

        const account = this.accounts.get(accountId);
        if (!account) {
            this.showResult('balanceResult', 'Account not found', 'error');
            return;
        }

        this.addTransaction({
            timestamp: this.getCurrentTimestamp(),
            from: accountId,
            to: '',
            type: 'getbalance',
            amount: account.balance
        });

        this.showResult('balanceResult', `Account Balance: $${account.balance}`, 'info');
        document.getElementById('balanceForm').reset();
        this.updateSystemStatus();
    }

    addTransaction(transaction) {
        this.transactions.push(transaction);
    }

    showResult(elementId, message, type) {
        const element = document.getElementById(elementId);
        element.textContent = message;
        element.className = `result ${type}`;
    }

    updateSystemStatus() {
        document.getElementById('totalAccounts').textContent = this.accounts.size;
        document.getElementById('totalTransactions').textContent = this.transactions.length;
    }
}

// Tab functionality
function showTab(tabName) {
    // Hide all tab contents
    const tabContents = document.querySelectorAll('.tab-content');
    tabContents.forEach(content => content.classList.remove('active'));

    // Remove active class from all tab buttons
    const tabButtons = document.querySelectorAll('.tab-button');
    tabButtons.forEach(button => button.classList.remove('active'));

    // Show selected tab content
    document.getElementById(tabName).classList.add('active');

    // Add active class to clicked button
    event.target.classList.add('active');
}

// Analytics functions - CORRECTED TOP SPENDERS LOGIC
function getTopSpenders() {
    const n = parseInt(document.getElementById('topSpendersCount').value);

    if (!bankingSystem.accounts.size) {
        bankingSystem.showResult('topSpendersResult', 'No accounts found', 'info');
        return;
    }

    // Calculate spending for each account
    const accountSpending = new Map();

    // Initialize all accounts with 0 spending
    bankingSystem.accounts.forEach((account, accountId) => {
        accountSpending.set(accountId, 0);
    });

    // Calculate total spending from transactions (withdrawals + transfers out)
    bankingSystem.transactions.forEach(transaction => {
        if (transaction.from && (transaction.type === 'withdraw' || transaction.type === 'transfer')) {
            const currentSpending = accountSpending.get(transaction.from) || 0;
            accountSpending.set(transaction.from, currentSpending + transaction.amount);
        }
    });

    // Convert to array and sort by spending (highest first)
    const spendersArray = Array.from(accountSpending.entries())
        .filter(([accountId, spending]) => spending > 0) // Only accounts that have spent money
        .sort((a, b) => b[1] - a[1]) // Sort by spending amount descending
        .slice(0, n);

    if (spendersArray.length === 0) {
        bankingSystem.showResult('topSpendersResult', 'No accounts have made any spending transactions', 'info');
        return;
    }

    let html = '<h3>Top Spenders (by total spending):</h3>';
    spendersArray.forEach(([accountId, spending], index) => {
        const account = bankingSystem.accounts.get(accountId);
        html += `
            <div class="spender-item">
                <span><strong>${accountId}</strong></span>
                <span>Spent: $${spending} | Balance: $${account.balance}</span>
                <span class="spender-rank">${index + 1}</span>
            </div>
        `;
    });

    document.getElementById('topSpendersResult').innerHTML = html;
    document.getElementById('topSpendersResult').className = 'result info';
}

function getTransactions() {
    const sourceAccount = document.getElementById('sourceAccountFilter').value;
    const targetAccount = document.getElementById('targetAccountFilter').value;
    const minAmount = document.getElementById('minAmountFilter').value;
    const maxAmount = document.getElementById('maxAmountFilter').value;

    let filteredTransactions = bankingSystem.transactions;

    // Apply filters
    if (sourceAccount) {
        filteredTransactions = filteredTransactions.filter(t => t.from === sourceAccount);
    }
    if (targetAccount) {
        filteredTransactions = filteredTransactions.filter(t => t.to === targetAccount);
    }
    if (minAmount) {
        filteredTransactions = filteredTransactions.filter(t => t.amount >= parseInt(minAmount));
    }
    if (maxAmount) {
        filteredTransactions = filteredTransactions.filter(t => t.amount <= parseInt(maxAmount));
    }

    if (filteredTransactions.length === 0) {
        bankingSystem.showResult('transactionsResult', 'No transactions found matching the criteria', 'info');
        return;
    }

    let html = `<h3>Transactions (${filteredTransactions.length} found):</h3>`;
    filteredTransactions.slice(-10).reverse().forEach(transaction => {
        const date = new Date(transaction.timestamp * 1000).toLocaleString();
        html += `
            <div class="transaction-item">
                <strong>${transaction.type.toUpperCase()}</strong> - $${transaction.amount}<br>
                From: ${transaction.from || 'System'} → To: ${transaction.to || 'System'}<br>
                <small>Time: ${date}</small>
            </div>
        `;
    });

    document.getElementById('transactionsResult').innerHTML = html;
    document.getElementById('transactionsResult').className = 'result info';
}

// Initialize the banking system when page loads
let bankingSystem;
document.addEventListener('DOMContentLoaded', () => {
    bankingSystem = new BankingSystemFrontend();
});