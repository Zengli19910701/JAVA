package com.example.demo.storage.model;

import lombok.Data;


@Data
public class andonCallBackModel {
    public String ReturnAddress;
    public String ReturnStatus;
    public String ReturnData;
    public String ReturnRFID;
    public int ControllerID;
    public String IPAddress;
    public int Port;
    public int MsgType;
    public int Key;
    public String Value;
    public String Msg;

}

