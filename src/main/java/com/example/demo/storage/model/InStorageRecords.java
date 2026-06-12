package com.example.demo.storage.model;


import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class InStorageRecords {

        private String id;
        private String batchNo;
        private String inventoryId;
        private String inventoryName;
        private Integer quantity;
        private String roomName;
//        private String specifications;
        private String mainUnit;
        private String supplierName;
        private String _XID;
//        private String storageCode;
        private String remarks;
//        private Integer isSingle;

    public InStorageRecords() {

    }
}

