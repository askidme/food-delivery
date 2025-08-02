package com.codergm.order.service


import com.codergm.order.model.entity.Sequence
import com.netflix.discovery.util.SpectatorUtil
import org.springframework.data.mongodb.core.FindAndModifyOptions.*
import org.springframework.data.mongodb.core.MongoOperations
import org.springframework.data.mongodb.core.query.Criteria.where
import org.springframework.data.mongodb.core.query.Query.query
import org.springframework.data.mongodb.core.query.Update
import org.springframework.stereotype.Service

@Service
class SequenceGenerator(private val mongoOperations: MongoOperations) {

    fun generateNextOrderId(): Long =
        mongoOperations.findAndModify(
            query(where("_id").`is`(1L)),
            Update().inc("sequence", 1),
            options().returnNew(true).upsert(true),
            Sequence::class.java
        )?.sequence ?: throw RuntimeException("server ex")

}