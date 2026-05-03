package com.example;

import org.web3j.crypto.Credentials;
import org.web3j.crypto.ECKeyPair;
import org.web3j.crypto.Keys;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.utils.Convert;

import java.math.BigDecimal;
import java.math.BigInteger;

public class WalletManager {

    private final Web3j web3j;

    public WalletManager(Web3j web3j) {
        this.web3j = web3j;
    }

    public Credentials createNewWallet() throws Exception {
        ECKeyPair keyPair = Keys.createEcKeyPair();
        Credentials credentials = Credentials.create(keyPair);
        System.out.println("\n New Wallet Created ");
        System.out.println("Address    : " + credentials.getAddress());
        System.out.println("Public Key : " + keyPair.getPublicKey().toString(16));
        System.out.println("Private Key: " + keyPair.getPrivateKey().toString(16));
        return credentials;
    }

    public Credentials loadWallet(String privateKey) {
        Credentials credentials = Credentials.create(privateKey);
        System.out.println("\n Wallet Loaded ");
        System.out.println("Address: " + credentials.getAddress());
        return credentials;
    }

    public BigDecimal getBalance(String address) throws Exception {
        BigInteger balanceWei = web3j
                .ethGetBalance(address, DefaultBlockParameterName.LATEST)
                .send()
                .getBalance();

        BigDecimal balanceEth = Convert.fromWei(
                new BigDecimal(balanceWei), Convert.Unit.ETHER);

        System.out.println("\n=== Balance Check ===");
        System.out.println("Address : " + address);
        System.out.println("Balance : " + balanceEth + " ETH");
        return balanceEth;
    }
}

