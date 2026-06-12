
package com.example.demo.wsdl;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>anonymous complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="MANAGE_STOCK_BARCODE_CONVERTResult" type="{http://schemas.datacontract.org/2004/07/SiaSun.LMS.Model}RESULT" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "managestockbarcodeconvertResult"
})
@XmlRootElement(name = "MANAGE_STOCK_BARCODE_CONVERTResponse")
public class MANAGESTOCKBARCODECONVERTResponse {

    @XmlElementRef(name = "MANAGE_STOCK_BARCODE_CONVERTResult", namespace = "http://tempuri.org/", type = JAXBElement.class, required = false)
    protected JAXBElement<RESULT> managestockbarcodeconvertResult;

    /**
     * ��ȡmanagestockbarcodeconvertResult���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link RESULT }{@code >}
     *     
     */
    public JAXBElement<RESULT> getMANAGESTOCKBARCODECONVERTResult() {
        return managestockbarcodeconvertResult;
    }

    /**
     * ����managestockbarcodeconvertResult���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link RESULT }{@code >}
     *     
     */
    public void setMANAGESTOCKBARCODECONVERTResult(JAXBElement<RESULT> value) {
        this.managestockbarcodeconvertResult = value;
    }

}
