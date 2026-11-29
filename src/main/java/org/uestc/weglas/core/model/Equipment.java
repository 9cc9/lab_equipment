package org.uestc.weglas.core.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Builder
public class Equipment {
    private String id;
    private String assetCode;
    private String name;
    private String brand;
    private String model;
    private String serialNo;
    private String spec;
    private BigDecimal quantity;
    private String unit;
    private BigDecimal unitPrice;
    private BigDecimal bookValue;
    private String cardStatus;
    private String usageStatus;
    private String roomId;
    private String roomCode;
    private String roomName;
    private String locationRaw;
    private String locationNote;
    private String department;
    private String building;
    private String custodian;
    private Date purchaseDate;
    private Date scrapDate;
    private String supplier;
    private String manufacturer;
    private String imageUrl;
    private Boolean isAbnormal;
    private Boolean borrowable;
    private String allowedBorrowTypes;
    private Date updatedAt;
}
