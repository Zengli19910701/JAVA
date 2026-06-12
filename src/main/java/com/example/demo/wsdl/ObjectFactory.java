
package com.example.demo.wsdl;

import java.math.BigDecimal;
import java.math.BigInteger;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.datatype.Duration;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the mobileCode package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _UnsignedLong_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "unsignedLong");
    private final static QName _UnsignedByte_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "unsignedByte");
    private final static QName _UnsignedInt_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "unsignedInt");
    private final static QName _Char_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "char");
    private final static QName _Short_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "short");
    private final static QName _Guid_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "guid");
    private final static QName _UnsignedShort_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "unsignedShort");
    private final static QName _Decimal_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "decimal");
    private final static QName _Boolean_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "boolean");
    private final static QName _Duration_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "duration");
    private final static QName _Base64Binary_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "base64Binary");
    private final static QName _RESULT_QNAME = new QName("http://schemas.datacontract.org/2004/07/SiaSun.LMS.Model", "RESULT");
    private final static QName _Int_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "int");
    private final static QName _Long_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "long");
    private final static QName _AnyURI_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "anyURI");
    private final static QName _Float_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "float");
    private final static QName _DateTime_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "dateTime");
    private final static QName _Byte_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "byte");
    private final static QName _Double_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "double");
    private final static QName _QName_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "QName");
    private final static QName _AnyType_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "anyType");
    private final static QName _String_QNAME = new QName("http://schemas.microsoft.com/2003/10/Serialization/", "string");
    private final static QName _MANAGEInTOWMSJson_QNAME = new QName("http://tempuri.org/", "json");
    private final static QName _AGVStartPosition_QNAME = new QName("http://tempuri.org/", "start_position");
    private final static QName _AGVEndPosition_QNAME = new QName("http://tempuri.org/", "end_position");
    private final static QName _MANAGEOutTOWMSResponseMANAGEOutTOWMSResult_QNAME = new QName("http://tempuri.org/", "MANAGE_Out_TO_WMSResult");
    private final static QName _MANAGEOUTCREATEMESResponseMANAGEOUTCREATEMESResult_QNAME = new QName("http://tempuri.org/", "MANAGE_OUT_CREATE_MESResult");
    private final static QName _MANAGEINCreateMESResponseMANAGEINCreateMESResult_QNAME = new QName("http://tempuri.org/", "MANAGE_IN_Create_MESResult");
    private final static QName _RESULTRESULTINFO_QNAME = new QName("http://schemas.datacontract.org/2004/07/SiaSun.LMS.Model", "RESULT_INFO");
    private final static QName _MANAGESTOCKBARCODECONVERTResponseMANAGESTOCKBARCODECONVERTResult_QNAME = new QName("http://tempuri.org/", "MANAGE_STOCK_BARCODE_CONVERTResult");
    private final static QName _MANAGEInTOWMSResponseMANAGEInTOWMSResult_QNAME = new QName("http://tempuri.org/", "MANAGE_In_TO_WMSResult");
    private final static QName _AGVResponseAGVResult_QNAME = new QName("http://tempuri.org/", "AGVResult");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: mobileCode
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link MANAGEInTOWMS }
     * 
     */
    public MANAGEInTOWMS createMANAGEInTOWMS() {
        return new MANAGEInTOWMS();
    }

    /**
     * Create an instance of {@link AGV }
     * 
     */
    public AGV createAGV() {
        return new AGV();
    }

    /**
     * Create an instance of {@link MANAGEINCreateMES }
     * 
     */
    public MANAGEINCreateMES createMANAGEINCreateMES() {
        return new MANAGEINCreateMES();
    }

    /**
     * Create an instance of {@link MANAGEINCreateMESResponse }
     * 
     */
    public MANAGEINCreateMESResponse createMANAGEINCreateMESResponse() {
        return new MANAGEINCreateMESResponse();
    }

    /**
     * Create an instance of {@link RESULT }
     * 
     */
    public RESULT createRESULT() {
        return new RESULT();
    }

    /**
     * Create an instance of {@link MANAGEOutTOWMSResponse }
     * 
     */
    public MANAGEOutTOWMSResponse createMANAGEOutTOWMSResponse() {
        return new MANAGEOutTOWMSResponse();
    }

    /**
     * Create an instance of {@link MANAGEInTOWMSResponse }
     * 
     */
    public MANAGEInTOWMSResponse createMANAGEInTOWMSResponse() {
        return new MANAGEInTOWMSResponse();
    }

    /**
     * Create an instance of {@link MANAGESTOCKBARCODECONVERT }
     * 
     */
    public MANAGESTOCKBARCODECONVERT createMANAGESTOCKBARCODECONVERT() {
        return new MANAGESTOCKBARCODECONVERT();
    }

    /**
     * Create an instance of {@link MANAGEOUTCREATEMESResponse }
     * 
     */
    public MANAGEOUTCREATEMESResponse createMANAGEOUTCREATEMESResponse() {
        return new MANAGEOUTCREATEMESResponse();
    }

    /**
     * Create an instance of {@link MANAGEOutTOWMS }
     * 
     */
    public MANAGEOutTOWMS createMANAGEOutTOWMS() {
        return new MANAGEOutTOWMS();
    }

    /**
     * Create an instance of {@link MANAGESTOCKBARCODECONVERTResponse }
     * 
     */
    public MANAGESTOCKBARCODECONVERTResponse createMANAGESTOCKBARCODECONVERTResponse() {
        return new MANAGESTOCKBARCODECONVERTResponse();
    }

    /**
     * Create an instance of {@link MANAGEOUTCREATEMES }
     * 
     */
    public MANAGEOUTCREATEMES createMANAGEOUTCREATEMES() {
        return new MANAGEOUTCREATEMES();
    }

    /**
     * Create an instance of {@link AGVResponse }
     * 
     */
    public AGVResponse createAGVResponse() {
        return new AGVResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "unsignedLong")
    public JAXBElement<BigInteger> createUnsignedLong(BigInteger value) {
        return new JAXBElement<BigInteger>(_UnsignedLong_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Short }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "unsignedByte")
    public JAXBElement<Short> createUnsignedByte(Short value) {
        return new JAXBElement<Short>(_UnsignedByte_QNAME, Short.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "unsignedInt")
    public JAXBElement<Long> createUnsignedInt(Long value) {
        return new JAXBElement<Long>(_UnsignedInt_QNAME, Long.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "char")
    public JAXBElement<Integer> createChar(Integer value) {
        return new JAXBElement<Integer>(_Char_QNAME, Integer.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Short }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "short")
    public JAXBElement<Short> createShort(Short value) {
        return new JAXBElement<Short>(_Short_QNAME, Short.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "guid")
    public JAXBElement<String> createGuid(String value) {
        return new JAXBElement<String>(_Guid_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "unsignedShort")
    public JAXBElement<Integer> createUnsignedShort(Integer value) {
        return new JAXBElement<Integer>(_UnsignedShort_QNAME, Integer.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "decimal")
    public JAXBElement<BigDecimal> createDecimal(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_Decimal_QNAME, BigDecimal.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "boolean")
    public JAXBElement<Boolean> createBoolean(Boolean value) {
        return new JAXBElement<Boolean>(_Boolean_QNAME, Boolean.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Duration }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "duration")
    public JAXBElement<Duration> createDuration(Duration value) {
        return new JAXBElement<Duration>(_Duration_QNAME, Duration.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link byte[]}{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "base64Binary")
    public JAXBElement<byte[]> createBase64Binary(byte[] value) {
        return new JAXBElement<byte[]>(_Base64Binary_QNAME, byte[].class, null, ((byte[]) value));
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RESULT }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.datacontract.org/2004/07/SiaSun.LMS.Model", name = "RESULT")
    public JAXBElement<RESULT> createRESULT(RESULT value) {
        return new JAXBElement<RESULT>(_RESULT_QNAME, RESULT.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "int")
    public JAXBElement<Integer> createInt(Integer value) {
        return new JAXBElement<Integer>(_Int_QNAME, Integer.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "long")
    public JAXBElement<Long> createLong(Long value) {
        return new JAXBElement<Long>(_Long_QNAME, Long.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "anyURI")
    public JAXBElement<String> createAnyURI(String value) {
        return new JAXBElement<String>(_AnyURI_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Float }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "float")
    public JAXBElement<Float> createFloat(Float value) {
        return new JAXBElement<Float>(_Float_QNAME, Float.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "dateTime")
    public JAXBElement<XMLGregorianCalendar> createDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<XMLGregorianCalendar>(_DateTime_QNAME, XMLGregorianCalendar.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Byte }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "byte")
    public JAXBElement<Byte> createByte(Byte value) {
        return new JAXBElement<Byte>(_Byte_QNAME, Byte.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "double")
    public JAXBElement<Double> createDouble(Double value) {
        return new JAXBElement<Double>(_Double_QNAME, Double.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link QName }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "QName")
    public JAXBElement<QName> createQName(QName value) {
        return new JAXBElement<QName>(_QName_QNAME, QName.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Object }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "anyType")
    public JAXBElement<Object> createAnyType(Object value) {
        return new JAXBElement<Object>(_AnyType_QNAME, Object.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.microsoft.com/2003/10/Serialization/", name = "string")
    public JAXBElement<String> createString(String value) {
        return new JAXBElement<String>(_String_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "json", scope = MANAGEInTOWMS.class)
    public JAXBElement<String> createMANAGEInTOWMSJson(String value) {
        return new JAXBElement<String>(_MANAGEInTOWMSJson_QNAME, String.class, MANAGEInTOWMS.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "start_position", scope = AGV.class)
    public JAXBElement<String> createAGVStartPosition(String value) {
        return new JAXBElement<String>(_AGVStartPosition_QNAME, String.class, AGV.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "end_position", scope = AGV.class)
    public JAXBElement<String> createAGVEndPosition(String value) {
        return new JAXBElement<String>(_AGVEndPosition_QNAME, String.class, AGV.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RESULT }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "MANAGE_Out_TO_WMSResult", scope = MANAGEOutTOWMSResponse.class)
    public JAXBElement<RESULT> createMANAGEOutTOWMSResponseMANAGEOutTOWMSResult(RESULT value) {
        return new JAXBElement<RESULT>(_MANAGEOutTOWMSResponseMANAGEOutTOWMSResult_QNAME, RESULT.class, MANAGEOutTOWMSResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RESULT }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "MANAGE_OUT_CREATE_MESResult", scope = MANAGEOUTCREATEMESResponse.class)
    public JAXBElement<RESULT> createMANAGEOUTCREATEMESResponseMANAGEOUTCREATEMESResult(RESULT value) {
        return new JAXBElement<RESULT>(_MANAGEOUTCREATEMESResponseMANAGEOUTCREATEMESResult_QNAME, RESULT.class, MANAGEOUTCREATEMESResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "json", scope = MANAGEOUTCREATEMES.class)
    public JAXBElement<String> createMANAGEOUTCREATEMESJson(String value) {
        return new JAXBElement<String>(_MANAGEInTOWMSJson_QNAME, String.class, MANAGEOUTCREATEMES.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "json", scope = MANAGEOutTOWMS.class)
    public JAXBElement<String> createMANAGEOutTOWMSJson(String value) {
        return new JAXBElement<String>(_MANAGEInTOWMSJson_QNAME, String.class, MANAGEOutTOWMS.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RESULT }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "MANAGE_IN_Create_MESResult", scope = MANAGEINCreateMESResponse.class)
    public JAXBElement<RESULT> createMANAGEINCreateMESResponseMANAGEINCreateMESResult(RESULT value) {
        return new JAXBElement<RESULT>(_MANAGEINCreateMESResponseMANAGEINCreateMESResult_QNAME, RESULT.class, MANAGEINCreateMESResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://schemas.datacontract.org/2004/07/SiaSun.LMS.Model", name = "RESULT_INFO", scope = RESULT.class)
    public JAXBElement<String> createRESULTRESULTINFO(String value) {
        return new JAXBElement<String>(_RESULTRESULTINFO_QNAME, String.class, RESULT.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "json", scope = MANAGEINCreateMES.class)
    public JAXBElement<String> createMANAGEINCreateMESJson(String value) {
        return new JAXBElement<String>(_MANAGEInTOWMSJson_QNAME, String.class, MANAGEINCreateMES.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RESULT }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "MANAGE_STOCK_BARCODE_CONVERTResult", scope = MANAGESTOCKBARCODECONVERTResponse.class)
    public JAXBElement<RESULT> createMANAGESTOCKBARCODECONVERTResponseMANAGESTOCKBARCODECONVERTResult(RESULT value) {
        return new JAXBElement<RESULT>(_MANAGESTOCKBARCODECONVERTResponseMANAGESTOCKBARCODECONVERTResult_QNAME, RESULT.class, MANAGESTOCKBARCODECONVERTResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "json", scope = MANAGESTOCKBARCODECONVERT.class)
    public JAXBElement<String> createMANAGESTOCKBARCODECONVERTJson(String value) {
        return new JAXBElement<String>(_MANAGEInTOWMSJson_QNAME, String.class, MANAGESTOCKBARCODECONVERT.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RESULT }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "MANAGE_In_TO_WMSResult", scope = MANAGEInTOWMSResponse.class)
    public JAXBElement<RESULT> createMANAGEInTOWMSResponseMANAGEInTOWMSResult(RESULT value) {
        return new JAXBElement<RESULT>(_MANAGEInTOWMSResponseMANAGEInTOWMSResult_QNAME, RESULT.class, MANAGEInTOWMSResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RESULT }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "AGVResult", scope = AGVResponse.class)
    public JAXBElement<RESULT> createAGVResponseAGVResult(RESULT value) {
        return new JAXBElement<RESULT>(_AGVResponseAGVResult_QNAME, RESULT.class, AGVResponse.class, value);
    }

}
