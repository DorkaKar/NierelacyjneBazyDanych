package org.example.zadanie1.validation;

import com.mongodb.client.model.ValidationAction;
import com.mongodb.client.model.ValidationOptions;
import org.bson.Document;

public class OrderValidation {
    public static ValidationOptions options = new ValidationOptions().validator(
            Document.parse(
                    """
                            {
                                $jsonSchema: {
                                    bsonType: "object",
                                    required: ["id", "date", "address", "client"],
                                    properties: {
                                        id: {
                                            bsonType: "long"
                                        },
                                        date: {
                                            bsonType: "date"
                                        },
                                        address: {
                                            bsonType: "string"
                                        },
                                        client: {
                                            bsonType: "object"
                                        },
                                        products: {
                                            bsonType: "array",
                                            items: {
                                                bsonType: "object"
                                            }
                                        }
                                    }
                                }
                            }
                            """)
    ).validationAction(ValidationAction.ERROR);
}
