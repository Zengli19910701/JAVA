
package com.example.demo.wsdl;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>RESULT complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="RESULT">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RESULT_FLAG" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="RESULT_INFO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RESULT", namespace = "http://schemas.datacontract.org/2004/07/SiaSun.LMS.Model", propOrder = {
    "resultflag",
    "resultinfo"
})
public class RESULT {

    @XmlElement(name = "RESULT_FLAG")
    protected Boolean resultflag;
    @XmlElementRef(name = "RESULT_INFO", namespace = "http://schemas.datacontract.org/2004/07/SiaSun.LMS.Model", type = JAXBElement.class, required = false)
    protected JAXBElement<String> resultinfo;

    /**
     * ��ȡresultflag���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isRESULTFLAG() {
        return resultflag;
    }

    /**
     * ����resultflag���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setRESULTFLAG(Boolean value) {
        this.resultflag = value;
    }

    /**
     * ��ȡresultinfo���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRESULTINFO() {
        return resultinfo;
    }

    /**
     * ����resultinfo���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRESULTINFO(JAXBElement<String> value) {
        this.resultinfo = value;
    }

}
