package org.example.zadanie1.validation;

import com.mongodb.client.model.ValidationAction;
import com.mongodb.client.model.ValidationOptions;
import org.bson.Document;

public class ProductValidation {
    public static ValidationOptions options = new ValidationOptions().validator(
            Document.parse("""
                                {
                                    $jsonSchema: {
                                        bsonType: "object",
                                        required: ["id", "price", "available", "quantity", "brand", "productType"],
                                        properties: {
                                            id: {
                                                bsonType: "long"
                                            },
                                            price: {
                                                bsonType: "double"
                                            },
                                            available: {
                                                bsonType: "int",
                                                "minimum": 0,
                                                "maximum": 1,
                                                "description": "must be 1 for available and 0 for not available"
                                            },
                                            quantity: {
                                                bsonType: "int",
                                                "minimum": 0
                                            },
                                            brand: {
                                                bsonType: "string"
                                            },
                                            productType: {
                                                bsonType: "string"
                                            },
                                            size: {
                                                bsonType: ["int", "null"]
                                            },
                                            length: {
                                                bsonType: ["double", "null"]
                                            },
                                            weight: {
                                                bsonType: ["double", "null"]
                                            }
                                        }
                                    }
                                }
                               """)
    ).validationAction(ValidationAction.ERROR);
}
