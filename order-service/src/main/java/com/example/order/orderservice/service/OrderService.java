package com.example.order.orderservice.service;

import com.example.order.orderservice.dto.InventoryResposne;
import com.example.order.orderservice.dto.OrderLineItemsDto;
import com.example.order.orderservice.dto.OrderRequest;
import com.example.order.orderservice.model.Order;
import com.example.order.orderservice.model.OrderLineItems;
import com.example.order.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final WebClient.Builder webClientBuilder;

    public List<String> placeOrder(OrderRequest orderRequest){

        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());
        List<OrderLineItems> orderLIneItems = orderRequest.getOrderLineItemsDtoList().stream().map(orderLineItemsDto -> mapToDto(orderLineItemsDto)).toList();

        order.setOrderLIneItemsList(orderLIneItems);
        List<String> skuCodes = order.getOrderLIneItemsList().stream().map(OrderLineItems::getSkuCode).toList();
        InventoryResposne[] inventoryResposnes =  webClientBuilder.build().get().uri("http://inventory-service/api/inventory",uriBuilder -> uriBuilder.queryParam("skuCode",skuCodes).build())
                .retrieve()
                .bodyToMono(InventoryResposne[].class).block();

        assert inventoryResposnes != null;
        boolean result =    Arrays.stream(inventoryResposnes).allMatch(InventoryResposne::isInStock);

        if (result){
            orderRepository.save(order);
            return Arrays.stream(inventoryResposnes).map(inventoryResposne -> inventoryResposne.getPort()).toList();
        }
        else {
            throw new IllegalArgumentException("product is not in stock, please try again later");
        }


    }

    private OrderLineItems mapToDto(OrderLineItemsDto orderLineItemsDto) {

        OrderLineItems orderLIneItems = new OrderLineItems();
        orderLIneItems.setQuantity(orderLineItemsDto.getQuantity());
        orderLIneItems.setSkuCode(orderLineItemsDto.getSkuCode());
        orderLIneItems.setPrice(orderLineItemsDto.getPrice());
        return orderLIneItems;

    }
}
