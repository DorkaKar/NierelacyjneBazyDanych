package org.example.zadanie1;

import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.mongoDB.OrderMGD;
import org.example.zadanie1.mongoDB.ProductMGD;
import org.example.zadanie1.repository.OrderRepositoryDecorator;
import org.example.zadanie1.repository.mongoRepository.ClientMgdRepository;
import org.example.zadanie1.repository.mongoRepository.OrderMgdRepository;
import org.example.zadanie1.repository.mongoRepository.ProductMgdRepository;
import org.example.zadanie1.repository.redisRepository.OrderRedisRepository;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Warmup(iterations = 5)
@Measurement(iterations = 10)
@Fork(1)
public class OrderBenchmarkTest{

    private OrderRepositoryDecorator decoratorRepo;
    private OrderMgdRepository mongoRepo;
    private OrderRedisRepository redisRepo;

    private ClientMgdRepository clientRepo;
    private ProductMgdRepository productRepo;

    private static final long orderId = 1L;
    private static final long missingOrderId = 30L;


    @Setup(Level.Trial)
    public void setup() throws Exception{
//        clientRepo = new ClientMgdRepository();
//        productRepo = new ProductMgdRepository();
        mongoRepo= new OrderMgdRepository();
        redisRepo = new OrderRedisRepository();
        decoratorRepo = new OrderRepositoryDecorator(redisRepo, mongoRepo);

        ClientMGD client = new ClientMGD(1L, "Anna", "Nowak");
        ProductMGD product = new ProductMGD(1L, 799.99f, 10, 1, "Salomon", "Speedcross", 43, 0f, 0f);

        try(ClientMgdRepository clientRepo = new ClientMgdRepository()) {
            clientRepo.create(client);
        }
        try(ProductMgdRepository  productRepo = new ProductMgdRepository()) {
            productRepo.create(product);
        }
//        clientRepo.create(client);
//        productRepo.create(product);

        List<ProductMGD> products = new ArrayList<>();
        products.add(product);

        OrderMGD order = new OrderMGD(
                orderId,
                new Date(),
                "Gdańsk, ul. Morska 15",
                client,
                products
        );

        OrderMGD orderMissing = new OrderMGD(
                missingOrderId ,
                new Date(),
                "Gdańsk, ul. Morska 15",
                client,
                products
        );
        decoratorRepo.create(order);
        decoratorRepo.create(orderMissing);

        redisRepo.delete(missingOrderId);
    }

    @TearDown(Level.Trial)
    public void tearDown()throws Exception{
        try(ClientMgdRepository repo = new ClientMgdRepository()){
            repo.delete(1L);
        }
        try(ProductMgdRepository repo = new ProductMgdRepository()){
            repo.delete(1L);
        }
        redisRepo.delete(missingOrderId);
        decoratorRepo.close();
        redisRepo.close();
    }
    @Benchmark
    public void cacheHits(Blackhole bh) {
        bh.consume(decoratorRepo.read(orderId));    }

    @Benchmark
    public void cacheMiss(Blackhole bh) {
        bh.consume(decoratorRepo.read(missingOrderId));
    }

    public static void main(String[] args) throws Exception {
        org.openjdk.jmh.Main.main(args);
    }
}