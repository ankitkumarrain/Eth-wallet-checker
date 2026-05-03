package com.example;

import io.github.cdimascio.dotenv.Dotenv;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) throws Exception {

        Dotenv dotenv = Dotenv.load();
        String ganacheUrl     = dotenv.get("GANACHE_URL");
        String privateKeyAcc0 = dotenv.get("PRIVATE_KEY_ACC0");
        String addressAcc1    = dotenv.get("ADDRESS_ACC1");

        Web3j web3j = Web3j.build(new HttpService(ganacheUrl));
        System.out.println("Connected to Ganache!");
        System.out.println("Client: " +
                web3j.web3ClientVersion().send().getWeb3ClientVersion());

        WalletManager walletManager  = new WalletManager(web3j);
        TransactionService txService = new TransactionService(web3j);

        walletManager.createNewWallet();

        Credentials account0 = walletManager.loadWallet(privateKeyAcc0);

        walletManager.getBalance(account0.getAddress());
        walletManager.getBalance(addressAcc1);

        txService.sendEth(account0, addressAcc1, new BigDecimal("2.0"));

        System.out.println("\n=== After Transaction ===");
        walletManager.getBalance(account0.getAddress());
        walletManager.getBalance(addressAcc1);

        web3j.shutdown();
        System.out.println("\n Transaction Successful!");
    }
}
