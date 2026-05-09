import org.openqa.selenium.By;

public class amazonSearchResultPage {
    public static void main(String[] args) {
//    4  Thanh tìm kiếm
        By byTxtSearch= By.xpath("//input[@id='twotabsearchtextbox']");

//     5   Cart Button
        By byBtnCart=By.xpath("//a[@id='nav-cart']");

//     13   Label số lượng kết quả
        By byLblReturnedResults=By.xpath("//h2[@class='a-size-base a-spacing-small a-spacing-top-small a-text-normal']/span[1]");

//     12   CheckBox Men
        By byChkMen=By.xpath("(//i[@class='a-icon a-icon-checkbox'])[1]");

//      6
        By byBtnProduct=By.xpath("(//span[@class='a-declarative'])[4]");

//      7  Men Shoe Size
        By byBtnSize=By.xpath("(//span[text()=6])[2]");

    }
}
