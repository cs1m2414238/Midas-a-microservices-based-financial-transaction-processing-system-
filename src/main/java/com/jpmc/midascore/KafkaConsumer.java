package com.jpmc.midascore;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.services.Incentive;
import com.jpmc.midascore.services.IncentiveService;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.TransactionRepository;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final IncentiveService incentiveService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public KafkaConsumer(TransactionRepository transactionRepository,
                         UserRepository userRepository,
                         IncentiveService incentiveService) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.incentiveService = incentiveService;
    }

    @KafkaListener(topics = "${general.kafka-topic}", groupId = "midas-group")
    public void consume(String message) {
        try {
            Transaction transaction = objectMapper.readValue(message, Transaction.class);

            // Call Incentive API
            Incentive incentive = incentiveService.getIncentive(transaction);
            float incentiveAmount = incentive != null ? incentive.getAmount() : 0f;

            transactionRepository.save(transaction);

            // Update sender & recipient
            UserRecord sender = userRepository.findById(transaction.getSenderId());
            UserRecord recipient = userRepository.findById(transaction.getRecipientId());

            if (sender != null && recipient != null) {
                sender.setBalance(sender.getBalance() - transaction.getAmount());
                recipient.setBalance(recipient.getBalance() + transaction.getAmount() + incentiveAmount);

                userRepository.save(sender);
                userRepository.save(recipient);
            }

            System.out.println("Processed transaction: " + transaction + " | Incentive: " + incentiveAmount);

        } catch (Exception e) {
            System.err.println("Failed to process message: " + message);
            e.printStackTrace();
        }
    }
}
