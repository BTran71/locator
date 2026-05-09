import org.openqa.selenium.By;

public class hrmAdminPage {
    public static void main(String[] args) throws InterruptedException {
        //      1  Button Admin
        By byBtnAdmin= By.xpath("//li/a/span[text()='Admin']");

//      2  PIM Button
        By byBtnPim= By.xpath("//li/a/span[text()='PIM']");

//      3  Leave Button
        By byBtnLeave= By.xpath("//li/a/span[text()='Leave']");


//      4  Input Username
        By byTxtUsername=By.xpath("(//div/input[@class='oxd-input oxd-input--active'])[2]");

//      5 Dropdown Userrole
        By byUserRoleSelect=By.xpath("(//div/div[@class='oxd-select-text oxd-select-text--active'])[1]");

//      6 Dropdown Admin
        By bySelAdmin=By.xpath("//div/span[text()='Admin']");

//      7  Dropdown ESS
        By bySelEss=By.xpath("//div/span[text()='ESS']");


//      8  Text EmployeeName
        By byTxtEmployeeName=By.xpath("//div/input[@placeholder='Type for hints...']");

        //      9  Reset Button
        By byBtnReset=By.xpath("//div/button[text()=' Reset ']");

//      10  Search Button
        By byBtnSearch=By.xpath("//div/button[text()=' Search ']");

        //    11    User Management Button
        By byBtnUserManagement=By.xpath("//li/span[text()='User Management ']");

//        12
        By byLblAdminName=By.xpath("(//div[@class='oxd-table-row oxd-table-row--with-border'])[3]/div[2]");

//      13
        By byLblAdminRole=By.xpath("(//div[@class='oxd-table-row oxd-table-row--with-border'])[3]/div[3]");

//      14  Delete Button
        By byBtnDelete=By.xpath("(//button/i[@class='oxd-icon bi-trash'])[2]/..");

//      15  Update Button
        By byBtnUpdate=By.xpath("(//button/i[@class='oxd-icon bi-pencil-fill'])[2]/..");

//       16 Label UserName
        By byLblUserName=By.xpath("//div[text()='Username']");

//     17   Label UserName
        By byLblUserRole=By.xpath("//div[text()='User Role']");

//        18  Label Admin/User Management
        By byLblAdmin=By.xpath("//span[@class='oxd-topbar-header-breadcrumb']");

//        19  ClosePanel Button
        By byBtnPanel=By.xpath("//div/button[@class='oxd-icon-button oxd-main-menu-button']");

//      20  Narrow Button
        By byBtnArrow=By.xpath("(//div/button[@class='oxd-icon-button'])[2]");

//      21  Add Button
        By byBtnAdd=By.xpath("//button[text()=' Add ']");

    }
}
