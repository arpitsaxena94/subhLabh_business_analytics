package in.shubhlabh.model;
import jakarta.persistence.*;
@Entity @Table(name="app_settings")
public class AppSetting {
 @Id private String settingKey;
 @Column(nullable=false) private String settingValue;
 public AppSetting(){} public AppSetting(String k,String v){settingKey=k;settingValue=v;}
 public String getSettingKey(){return settingKey;} public void setSettingKey(String v){settingKey=v;}
 public String getSettingValue(){return settingValue;} public void setSettingValue(String v){settingValue=v;}
}
