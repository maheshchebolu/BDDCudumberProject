Feature: To validate login using orangehrm app


@wip0304a
Scenario: To validate login using vaild vredentials


Given user is on "LoginPage"
And validate Title to be ""
When users enteres into textbox "username Textbox" "Admin"
And users enters text into textbox "password Textbox" "admin123";
And user clicks "loginbutton" 
