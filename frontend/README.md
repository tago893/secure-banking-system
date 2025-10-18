# Banking System Frontend

A simple, responsive web interface for the core banking system operations.

## Features

### 🏦 Account Management
- **Create Account**: Set up new accounts with initial deposits
- **Account Operations**: Deposit, withdraw, transfer funds
- **Balance Inquiry**: Check current account balances

### 📊 Analytics Dashboard
- **Top Spenders**: View accounts with highest balances
- **Transaction History**: Filter and view transaction records
- **System Status**: Real-time system statistics

### 🎨 User Interface
- **Responsive Design**: Works on desktop, tablet, and mobile
- **Modern UI**: Clean, professional banking interface
- **Real-time Updates**: Instant feedback on all operations
- **Tab Navigation**: Organized operation categories

## How to Use

### Option 1: Python Server (Recommended)
```bash
cd frontend
python server.py
```
This will start a local server and open your browser automatically.

### Option 2: Direct File Access
Simply open `index.html` in your web browser.

## Interface Guide

### 1. Create Account
- Enter initial deposit amount (minimum $0)
- Click "Create Account" to generate new account ID
- Account ID will be displayed (format: ACC1, ACC2, etc.)

### 2. Account Operations

**Deposit**
- Enter account ID and deposit amount
- Funds are added to account balance

**Withdraw**
- Enter account ID and withdrawal amount
- System checks for sufficient funds

**Transfer**
- Enter source and destination account IDs
- Enter transfer amount
- System validates both accounts and sufficient funds

**Balance Inquiry**
- Enter account ID to check current balance

### 3. Analytics

**Top Spenders**
- Select number of top accounts to display
- Shows accounts ranked by balance (highest first)

**Transaction History**
- Filter by source account, target account, or amount range
- Shows recent transactions with timestamps
- All filters are optional

### 4. System Status
- Real-time count of total accounts
- Real-time count of total transactions
- System health indicator

## Technical Details

### Frontend Stack
- **HTML5**: Semantic structure
- **CSS3**: Modern styling with gradients and animations
- **Vanilla JavaScript**: No external dependencies
- **Responsive Grid**: CSS Grid and Flexbox layout

### Data Storage
- **In-Memory**: All data stored in browser memory
- **Session-Based**: Data resets on page refresh
- **No Backend**: Pure frontend simulation

### Browser Compatibility
- Chrome 60+
- Firefox 55+
- Safari 12+
- Edge 79+

## Development

### File Structure
```
frontend/
├── index.html      # Main HTML structure
├── styles.css      # CSS styling
├── script.js       # JavaScript functionality
├── server.py       # Python development server
└── README.md       # This file
```

### Customization
- **Colors**: Modify CSS variables in `styles.css`
- **Layout**: Adjust grid settings for different screen sizes
- **Features**: Add new operations in `script.js`

## Testing Scenarios

### Basic Operations
1. Create multiple accounts with different initial deposits
2. Perform deposits and withdrawals
3. Transfer funds between accounts
4. Check balances after operations

### Edge Cases
1. Try negative deposits (should be rejected)
2. Withdraw more than balance (should fail)
3. Transfer to same account (should fail)
4. Use invalid account IDs

### Analytics
1. Create accounts with varying balances
2. Test top spenders with different N values
3. Filter transactions by various criteria

## Future Enhancements

### Planned Features
- **Data Persistence**: Local storage or backend integration
- **User Authentication**: Login system
- **Transaction Categories**: Categorize different transaction types
- **Charts & Graphs**: Visual analytics dashboard
- **Export Features**: Download transaction reports
- **Multi-Currency**: Support for different currencies

### Integration Ready
This frontend is designed to easily integrate with:
- REST API backends
- Database systems
- Authentication services
- Real-time notifications

## Security Notes

⚠️ **Development Only**: This is a frontend simulation for testing
⚠️ **No Real Money**: All transactions are simulated
⚠️ **No Data Persistence**: Data is lost on page refresh
⚠️ **No Authentication**: No user login required

For production use, integrate with secure backend services.