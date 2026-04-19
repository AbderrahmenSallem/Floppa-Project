package ca.ulaval.glo2003.infrastructure.repositories.contracts.mongodb;

import org.opentest4j.TestAbortedException;
import org.testcontainers.DockerClientFactory;
import org.testcontainers.containers.MongoDBContainer;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import dev.morphia.Datastore;
import dev.morphia.Morphia;

public final class MongoRepositoryContractTestSupport {

  private static final MongoDBContainer MONGO = new MongoDBContainer("mongo:7.0");

  private static final String DATABASE_NAME = "floppa_test";

  private static MongoClient mongoClient;
  private static Datastore datastore;

  private MongoRepositoryContractTestSupport() {}

  public static Datastore datastore() {
    if (datastore == null) {
      if (!DockerClientFactory.instance().isDockerAvailable()) {
        throw new TestAbortedException("Docker is required for Mongo Testcontainers tests");
      }
      MONGO.start();
      mongoClient = MongoClients.create(MONGO.getReplicaSetUrl());
      datastore = Morphia.createDatastore(mongoClient, DATABASE_NAME);
      datastore
          .getMapper()
          .mapPackage("ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities");
      datastore.ensureIndexes();
    }
    return datastore;
  }

  public static void resetDatabase() {
    datastore().getDatabase().drop();
  }
}
