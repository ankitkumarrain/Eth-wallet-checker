# Eth Wallet Checker

A Java project using web3j to interact with the Ethereum blockchain.

## Features
- Generate new Ethereum wallets (keypair + address)
- Load existing wallets from private key
- Check ETH balance of any address
- Send ETH transactions between accounts
- Secure config using `.env` file

## Tech Stack
- Java 11
- web3j 4.12.3
- Maven
- Ganache (local Ethereum testnet)
- dotenv-java (for secure key management)

## Setup or Run This Project

### 1. Install Ganache
```bash
npm install -g ganache
ganache --port 8545
```

### 2. Create `.env` file
```bash
cp .env.example .env
```
Fill in your Ganache private key and address:
### 3. Run
```bash
mvn compile
mvn exec:java
```

## Output
## What it demonstrates
- Connecting to Ethereum node via web3j `HttpService`
- Generating EC keypairs for new wallets
- Reading on-chain balance using `ethGetBalance`
- Sending signed ETH transfers using `Transfer.sendFunds`
- Reading transaction receipts (hash, block number, gas used)
- Secure private key management using `.env`
