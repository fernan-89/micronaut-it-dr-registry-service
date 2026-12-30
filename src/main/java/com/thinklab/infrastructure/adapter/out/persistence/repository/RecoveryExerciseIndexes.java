package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;

import java.util.List;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). The same exercise sent twice is one exercise, and the
 * newest ones of a plan are what the list asks for.
 */
@Singleton
public class RecoveryExerciseIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return RecoveryExerciseMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "planId", "kind", "startedAt"),
                        new IndexOptions().name("organisationId_1_planId_1_kind_1_startedAt_1").unique(true)),
                new IndexModel(Indexes.compoundIndex(Indexes.ascending("organisationId", "planId"), Indexes.descending("startedAt")),
                        new IndexOptions().name("organisationId_1_planId_1_startedAt_-1")));
    }
}
