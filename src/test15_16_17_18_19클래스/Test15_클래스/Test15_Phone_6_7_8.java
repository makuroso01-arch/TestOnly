package test15_16_17_18_19클래스.Test15_클래스;

public class Test15_Phone_6_7_8 {
    String brand;
    String modelName;
    String color;
    int price;
    String phoneNumber;

    public Test15_Phone_6_7_8(String brand, String modelName, String color, int price, String phoneNumber){
        this.brand = brand;
        this.modelName = modelName;
        this.color = color;
        this.price = price;
        this.phoneNumber = phoneNumber;
    }

    public void showTest15_Phone_6_7_8(){
        System.out.println("제조사: " + brand);
        System.out.println("모델명: " + modelName);
        System.out.println("색상: " + color);
        System.out.println("가격: " + price);
        System.out.println("휴대폰 번호: " + phoneNumber);
    }

}
