package com.example;

import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tx.Transfer;
import org.web3j.utils.Convert;

import java.math.BigDecimal;

public class TransactionService {

    private final Web3j web3j;

    public TransactionService(Web3j web3j) {
        this.web3j = web3j;
    }

    public TransactionReceipt sendEth(
            Credentials from,
            String toAddress,
            BigDecimal amount) throws Exception {

        System.out.println("\n Sending ETH ");
        System.out.println("From   : " + from.getAddress());
        System.out.println("To     : " + toAddress);
        System.out.println("Amount : " + amount + " ETH");

        TransactionReceipt receipt = Transfer.sendFunds(
                web3j,
                from,
                toAddress,
                amount,
                Convert.Unit.ETHER
        ).send();

        System.out.println(" Tx Hash  : " + receipt.getTransactionHash());
        System.out.println(" Block No : " + receipt.getBlockNumber());
        System.out.println(" Gas Used : " + receipt.getGasUsed());
        return receipt;
    }
}
