package com.ebac.modulo60MongoDB;

import com.ebac.modulo60MongoDB.model.TelefonoModel;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Optional;

public class Contexto {
    public static void main(String[] args) {
        String connectionString = "mongodb://root:toor@localhost:27017";
        MongoClient mongoClient = MongoClients.create(connectionString);
        MongoDatabase database = mongoClient.getDatabase("modulo36");

        TelefonoModel telefonoModel = new TelefonoModel(database);

        // Crear un teléfono
        /*Document document = new Document("idUsuario", 120)
                .append("numero", "55-3414-4837")
                .append("tipo", "Casa");
        telefonoModel.guardar(document);

        // Listar telefonos
         telefonoModel.obtener();*/

        // Listar teléfono por id
        /*ObjectId objectId = new ObjectId("6986c9824a2e63786f129ede");
        Document documentoABuscar = new Document("_id", objectId);
        //telefonoModel.obtenerPorId(documentoABuscar);
        Optional<Document> telefonoEncontrado = telefonoModel.obtenerPorId(documentoABuscar);

        // Actualizar teléfono
        telefonoEncontrado.ifPresent(telefonoActual -> {
            Document document = new Document("idUsuario", 12).append("tipo", "Oficina");
            Document telefonoActualizado = new Document("$set", document);

            telefonoModel.actualizar(telefonoActual, telefonoActualizado);
        });
        telefonoModel.obtener();*/

        // Eliminar usuario
        /*telefonoModel.obtener();
        telefonoEncontrado.ifPresent(telefonoModel::eliminar);
        telefonoModel.obtener();*/
    }
}
