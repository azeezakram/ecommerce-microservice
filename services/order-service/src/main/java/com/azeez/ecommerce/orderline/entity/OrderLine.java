package com.azeez.ecommerce.orderline.entity;

import com.azeez.ecommerce.order.entity.Order;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@EntityListeners(AuditingEntityListener.class)
@Table(name = "customer_order_line")
public class OrderLine {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customer_order_line_sq_gen")
    @SequenceGenerator(
            name = "customer_order_line_sq_gen",
            sequenceName = "customer_order_line_sq",
            allocationSize = 50
    )
    private Long id;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
    private Long productId;
    private Double quantity;
}