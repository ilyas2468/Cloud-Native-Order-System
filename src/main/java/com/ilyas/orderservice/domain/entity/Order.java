package com.ilyas.orderservice.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name= "orders")
public class Order extends BaseEntity{
}
