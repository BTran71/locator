import org.openqa.selenium.By;

public class airbnbHomePage {
    public static void main(String[] args) {
        //      1  Button Logo Cybersoft
        By byBtnLogo=By.xpath("//span/font/font[text()='CyberSoft']");

//     2   Button Home
        By byBtnHome= By.xpath("//li/a[text()='Home']");

//     3   Button About
        By byBtnAbout= By.xpath("//li/a[text()='About']");

//      4  Profile Button
        By byBtnProfile=By.xpath("//img[@class='h-10']/..");

//     5   Button Địa điểm
        By byBtnPlaces=By.xpath("//div/p[text()='Địa điểm']/..");

//     6   Button chọn ngày đặt phòng
        By byBtnDates=By.xpath("//div[@class='col-span-4 flex-1 smm:h-16 p-3 flex flex-col justify-center items-center cursor-pointer relative']");

//      7  Nút Thêm khách
        By byBtnCustomer=By.xpath("//div/p[text()='Thêm khách']/..");

        //      8  Nút cộng so lượng khach
        By byBtnPlus=By.xpath("//div[@class='flex justify-between items-center gap-3']/button[2]");

//      9  Nút trừ số lượng khách
        By byBtnMinus=By.xpath("//div[@class='flex justify-between items-center gap-3']/button[1]");

        //     10   Nút Hồ CHí Minh
        By byBtnHCM=By.xpath("//h2[text()='Hồ Chí Minh']/ancestor::div[4]");

//      11  Nút Cần Thơ
        By byBtnCanTho=By.xpath("//h2[text()='Cần Thơ']");

//      12  Nút Loại noi o
        By byBtnAccommodationtype=By.xpath("//button[text()='Loại nơi ở']");

//      13  Nút gia
        By byBtnPrice=By.xpath("//button[text()='Giá']");

//     14   Nút thời gian lái xe đến Nha Trang
        By byBtnDrivingHour=By.xpath("(//p[text()=' lái xe'])[3]");
    }
}
