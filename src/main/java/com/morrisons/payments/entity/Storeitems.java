package com.morrisons.payments.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.ToString;

@Entity
@ToString
@Data
public class Storeitems {
    @Id
    private int item_id;
    private String item_name;
    private int item_price;
    private int item_discount;
}
