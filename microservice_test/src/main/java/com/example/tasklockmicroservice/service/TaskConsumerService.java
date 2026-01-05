package com.example.tasklockmicroservice.service;

import com.example.tasklockmicroservice.model.Task;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskConsumerService {

    private final MongoTemplate mongoTemplate;
    private final String instanceId = UUID.randomUUID().toString();

    @Scheduled(fixedDelay = 5000)
    public void consume() {
        Task task = claimTask();

        if (task == null) {
            return;
        }

        System.out.println("[" + instanceId + "] Processing task " + task.getId());

        try {
            Thread.sleep(3000); // simulate work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        markDone(task);
    }

    private Task claimTask() {
        Query query = new Query(Criteria.where("status").is("NEW"));
        Update update = new Update()
                .set("status", "PROCESSING")
                .set("consumerId", instanceId)
                .set("lockedAt", Instant.now());

        return mongoTemplate.findAndModify(
                query,
                update,
                FindAndModifyOptions.options().returnNew(true),
                Task.class
        );
    }

    private void markDone(Task task) {
        mongoTemplate.updateFirst(
                Query.query(Criteria.where("_id").is(task.getId())),
                new Update().set("status", "DONE"),
                Task.class
        );
        System.out.println("[" + instanceId + "] Finished task " + task.getId());
    }
}
