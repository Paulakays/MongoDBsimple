package com.studiosus.trainee;

import java.util.Arrays;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

public class HotelApp {

	public static void main(String[] args) {

		String uri = "mongodb://localhost:27017";

		try (MongoClient mongoClient = MongoClients.create(uri)) {
			System.out.println("Created Mongo connection succesfully");

			// get database & collection
			MongoDatabase db = mongoClient.getDatabase("hotelDB");
			 System.out.println("Get DB succesfull");
			MongoCollection<Document> hotels = db.getCollection("hotels");

			// clear collection
			hotels.drop();

			// INSERT: create sample hotel documents
			Document d1 = new Document("_id", new ObjectId()).append("name", "The Silver Palm resort")
					.append("address", "123 OceanView Drive").append("phone", "+1-55-5814567")
					.append("email", "info@silverpalmresort.com");
			Document d2 = new Document("_id", new ObjectId()).append("name", "Mountain crest Lodge")
					.append("address", "88 Summit Road").append("phone", "+1-55-308989")
					.append("email", "stay@mountaincrestlodge");
			Document d3 = new Document("_id", new ObjectId()).append("name", "Golden Lantern Hotel")
					.append("address", "45 Main Street").append("phone", "+1-55-821901")
					.append("email", "reservations@goldenlanternhotel.com");
			Document d4 = new Document("_id", new ObjectId()).append("name", "Lakeshore Grans")
					.append("address", "10 Marina Blvd").append("phone", "+1-55-569087")
					.append("email", "hello@lakeshoregrand.com");

			hotels.insertMany(Arrays.asList(d1, d2, d3, d4));
			System.out.println("Inserted hotels");

			// SELECT: print all hotels
			System.out.println("All hotels: ");
			hotels.find().forEach(doc -> System.out.println(doc.toJson()));

			// UPDATE: change address for a hotel
			hotels.updateOne(new Document("name","Golden Lantern Hotel"),new Document ("$set", new Document("address","99 Maple Lane")));
			System.out.println("Updated address for hotel");
			
			//find the updated hotel and print it out 
			Document hotel =  hotels.find(new Document("name","Golden Lantern Hotel")).first();
			System.out.println(hotel.toJson());
			
			// DELETE: remove one hotel
			hotels.deleteOne(d4);
			System.out.println("Hotel successfully deleted");
			System.out.println("List of remaining hotels");
			//display all hotels
			hotels.find().forEach(doc -> System.out.println(doc.toJson()));
		}

	}

}
