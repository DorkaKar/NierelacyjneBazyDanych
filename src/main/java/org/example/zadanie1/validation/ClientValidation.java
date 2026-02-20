package org.example.zadanie1.validation;

import com.mongodb.client.model.ValidationAction;
import com.mongodb.client.model.ValidationOptions;
import org.bson.Document;

public class ClientValidation {
    public static ValidationOptions options = new ValidationOptions().validator(
            Document.parse("""
                                {
                                    $jsonSchema: {
                                        bsonType: "object",
                                        required: ["id", "name", "surname"],
                                        properties: {
                                            id: {
                                                bsonType: "long"
                                            },
                                            name: {
                                                bsonType: "string"
                                            },
                                            surname: {
                                                bsonType: "string"
                                            }
                                        }
                                    }
                                }
                               """)
    ).validationAction(ValidationAction.ERROR);
}
