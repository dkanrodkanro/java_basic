package array.ex;

import java.util.Scanner;

public class ProductAdminEx {

    public static void main(String[] args) {

        int maxProducts = 10;
        Scanner scanner = new Scanner(System.in);
        int productCount = 0;
        String[] productNames = new String[maxProducts];
        int[] productPrices = new int[maxProducts];

        while (true) {

            System.out.println("1. 상품 등록 | 2. 상품 목록 | 3. 종료");
            System.out.print("메뉴를 선택하세요: ");
            int menu = scanner.nextInt();
            scanner.nextLine();

            if (menu == 1) {

                if (productCount < maxProducts) {

                    System.out.print("상품 이름을 입력하세요:");
                    productNames[productCount] = scanner.nextLine();
                    System.out.print("상품 가격을 입력하세요:");
                    productPrices[productCount] = scanner.nextInt();
                    scanner.nextLine();
                    productCount++;
                } else {

                    System.out.println("더 이상 상품을 등록할 수 없습니다.");
                }
            } else if (menu == 2) {

                if (productCount == 0) {

                    System.out.println("등록된 상품이 없습니다.");
                } else {

                    for (int j = 0; j < productCount; j++) {

                        System.out.println(productNames[j] + ": " + productPrices[j]);
                    }
                }
            } else if (menu == 3) {

                System.out.println("프로그램을 종료합니다.");
                break;
            } else {

                System.out.println("잘못된 입력입니다.");
                continue;
            }
        }
    }
}
