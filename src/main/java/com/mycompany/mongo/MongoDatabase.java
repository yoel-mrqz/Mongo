package com.mycompany.mongo;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoException;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import static com.mongodb.client.model.Filters.and;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.or;
import org.bson.Document;



public class MongoDatabase {
    public static void main(String[] args) {
        String connectionString = "mongodb://localhost:27017/";

        ServerApi serverApi = ServerApi.builder().version(ServerApiVersion.V1).build();

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(connectionString))
                .serverApi(serverApi)
                .build();

        // Create a new client and connect to the server
        try (MongoClient mongoClient = MongoClients.create(settings)) {
            try {
                String databaseName = "PrimeraBBDD"; // Reemplaza con el nombre de tu base de datos
                // Nombre de la colección
                String collectionName = "Tabla1";
                // Send a ping to confirm a successful connection
                // Accede a la base de datos y a la colección
                com.mongodb.client.MongoDatabase database = mongoClient.getDatabase(databaseName);
                MongoCollection<Document> collection = database.getCollection(collectionName);

                // Recuperar todos los documentos de la colección
                System.out.println("Documentos en la colección '" + collectionName + "':");
                for (Document doc : collection.find()) {
                    System.out.println(doc.toJson());
                }

                // Consulta específica: Buscar por "marca"
                String marcaBuscada = "toyota";
                FindIterable<Document> resultadoConsulta = collection.find(new Document("marca", marcaBuscada));
                System.out.println("\nDocumentos con marca '" + marcaBuscada + "':");
                for (Document doc : resultadoConsulta) {
                    System.out.println(doc.toJson());
                }



                FindIterable<Document> resultadoConsultaCompuesta = collection.find(and(eq("marca", marcaBuscada), eq("año", 2024)));

                System.out.println("\nDocumentos con marca '" + marcaBuscada + "' y año '" + 2024 + "':");
                for (Document doc : resultadoConsultaCompuesta) {
                    System.out.println(doc.toJson());
                }

                resultadoConsultaCompuesta = collection.find(or(eq("marca", marcaBuscada), eq("año", 1998)));

                System.out.println("\nDocumentos con marca '" + marcaBuscada + "' o año '" + 1998 + "':");
                for (Document doc : resultadoConsultaCompuesta) {
                    System.out.println(doc.toJson());
                }
            } catch (MongoException e) {
                e.printStackTrace();
            }
        }
    }
}
