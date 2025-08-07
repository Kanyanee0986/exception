package Lib;
/*
 * Checked Exeptin ที่จะถูกโยนเมื่อไม่พบสินค้าที่ต้องการ
 * เช่น การลบสินค้าที่ไม่มีอยู่ในตระกร้า
 */
public class ProductNotFoundException  extends Exception {   
        public ProductNotFoundException(String message){
            super(message);

        } 
    } 
