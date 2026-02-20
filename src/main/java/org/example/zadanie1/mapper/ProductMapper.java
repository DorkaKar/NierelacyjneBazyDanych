package org.example.zadanie1.mapper;

import org.example.zadanie1.data.Boots;
import org.example.zadanie1.data.Product;
import org.example.zadanie1.data.Ski;
import org.example.zadanie1.data.SkiHelmet;
import org.example.zadanie1.mongoDB.ProductMGD;
import org.example.zadanie1.redis.ProductJson;

public class ProductMapper {

    public static ProductMGD productToMongo(Product product){
        ProductMGD productMGD = new ProductMGD();

        //mapowanie współnych pól
        productMGD.setId(product.getId());
        productMGD.setPrice(product.getPrice());
        productMGD.setAvailable(product.isAvailable());
        productMGD.setQuantity(product.getQuantity());
        productMGD.setBrand(product.getBrand());

        //mapowanie pól w zależności od typu produktu
        if( product instanceof Boots){
            productMGD.setProductType("Boots");
            productMGD.setSize(((Boots)product).getSize());
            productMGD.setWeight(0F);
            productMGD.setLength(0F);
        }else if (product instanceof Ski){
            productMGD.setProductType("Ski");
            productMGD.setLength(((Ski)product).getLength());
            productMGD.setWeight(0F);
            productMGD.setSize(0);
        } else if (product instanceof SkiHelmet){
            productMGD.setProductType("SkiHelmet");
            productMGD.setWeight(((SkiHelmet)product).getWeight());
            productMGD.setLength(0F);
            productMGD.setSize(0);
        }
    return productMGD;
    }

    public static Product mongoToProduct(ProductMGD productMGD){
        Product product = null;
        switch(productMGD.getProductType()){
            case "Boots":
                Boots boots = new Boots();
                if(productMGD.getSize() != null){
                    boots.setSize(productMGD.getSize());
                }
                product = boots;
                break;
            case "Ski":
                Ski ski = new Ski();
                if(productMGD.getLength() != null){
                    ski.setLength(productMGD.getLength());
                }
                product = ski;
                break;
            case "SkiHelmet":
                SkiHelmet skiHelmet = new SkiHelmet();
                if(productMGD.getWeight() != null){
                    skiHelmet.setWeight(productMGD.getWeight());
                }
                product = skiHelmet;
                break;
            default:
                throw new RuntimeException("Unknown product type" +productMGD.getProductType());
        }
            if (product != null) {
                product.setId(productMGD.getId());
                product.setBrand(productMGD.getBrand());
                product.setPrice(productMGD.getPrice());
                product.setQuantity(productMGD.getQuantity());
                product.setAvailable(productMGD.getAvailable());
                product.setBrand(productMGD.getBrand());
            }
            return product;
    }

    public static ProductJson mongoToRedis(ProductMGD productMGD){
        if (productMGD != null) {
            return new ProductJson(productMGD.getId(),
                    productMGD.getPrice(),
                    productMGD.getAvailable(),
                    productMGD.getQuantity(),
                    productMGD.getBrand(),
                    productMGD.getProductType(),
                    productMGD.getLength(),
                    productMGD.getWeight(),
                    productMGD.getSize());
        }
        return null;
    }
    public static ProductMGD redisToMongo(ProductJson productJson){
        ProductMGD productMGD = new ProductMGD(productJson.getId(),
                productJson.getPrice(),
                productJson.getQuantity(),
                productJson.getAvailable(),
                productJson.getBrand(),
                productJson.getType(),
                productJson.getSize(),
                productJson.getLength(),
                productJson.getWeight());
//        productMGD.setId(productJson.getId());
//        productMGD.setPrice(productJson.getPrice());
//        productMGD.setAvailable(productJson.getAvailable());
//        productMGD.setQuantity(productJson.getQuantity());
//        productMGD.setBrand(productJson.getBrand());
//        productMGD.setProductType(productJson.getType());
//        productMGD.setLength(productJson.getLength());
//        productMGD.setWeight(productJson.getWeight());
//        productMGD.setSize(productJson.getSize());
        return productMGD;
    }
}
