package com.example.productapi.repository;

import com.example.productapi.config.DynamoDbProperties;
import com.example.productapi.model.Product;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Repository
public class ProductRepository {

    private final DynamoDbEnhancedClient enhancedClient;
    private final DynamoDbProperties properties;

    public ProductRepository(DynamoDbEnhancedClient enhancedClient, DynamoDbProperties properties) {
        this.enhancedClient = enhancedClient;
        this.properties = properties;
    }

    private DynamoDbTable<Product> table() {
        return enhancedClient.table(properties.getTableName(), TableSchema.fromBean(Product.class));
    }

    public Product save(Product product) {
        table().putItem(product);
        return product;
    }

    public Optional<Product> findById(String id) {
        Product product = table().getItem(Key.builder().partitionValue(id).build());
        return Optional.ofNullable(product);
    }

    public List<Product> findAll() {
        return table().scan().items().stream().toList();
    }

    public void deleteById(String id) {
        table().deleteItem(Key.builder().partitionValue(id).build());
    }

    public boolean existsById(String id) {
        return findById(id).isPresent();
    }
}
