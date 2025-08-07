package Lib;
/*
 * Checked Exception ที่จะถูกโยนเมื่อมีการพยายามดำการที่ไม่ถูกต้อง
 * เช่น การลบสินค้าที่ไม่มีอยู่ในตระกร้า
 */
public class InvalidOperationException extends Exception{
    public InvalidOperationException(String message){
            super(message);
    } 
}
