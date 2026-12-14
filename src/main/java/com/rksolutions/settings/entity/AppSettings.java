package com.rksolutions.settings.entity;

import com.rksolutions.common.entity.BaseEntity;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@org.springframework.data.mongodb.core.mapping.Document(collection = "app_settings")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class AppSettings extends BaseEntity {

    private String companyName = "RK Solutions";

    private Boolean commissionEnabled = true;

    private BigDecimal defaultCommissionRate = BigDecimal.ZERO;

    private String currencyCode = "INR";

    private String paymentSettings;

    private String notificationSettings;

    private Boolean otpEnabled = true;

    private Boolean maintenanceMode = false;
}
