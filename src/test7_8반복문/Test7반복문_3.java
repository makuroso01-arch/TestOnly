package test7_8반복문;

public class Test7반복문_3 {
  public static void main(String[] args) {
    //3 출력문을 한번만 사용하여 ‘2 4 6 8 10’을 출력해 보세요.

    //2 4 6 8 10 출력
//    int i = 2;
//
//    while (i < 11){
//      System.out.println(i);
//      i = i + 2; // i += 2;
//    }
    //for(int i = 2; i < 11; i = i + 2){ System.out.println(i);}

    System.out.println(); // 한 줄 개행만 함
   ///////////////////////////////////
//    int j = 2;
//
//   while (j < 11){
//     if(j % 2 == 0){
//       System.out.println(j);
//     }
//     j++;
//   }
//    for (int i = 2 ; i < 11 ; i++){
//      if(j % 2 == 0){
//     System.out.println(j);
//    }
    int i = 1;

    while (i < 6){
      System.out.println(i*2);
      i++;
    }


    System.out.println();
    /// ////////////////////
    for (int j = 1; j < 6; j++){
      System.out.println(j*2);
    }


  }
}
