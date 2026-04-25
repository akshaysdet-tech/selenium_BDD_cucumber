package utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class Config {
      private final Properties properties;

      public final Map <String,String> uiUrls = new HashMap<>();
    public final Map <String,String> uiUserNames = new HashMap<>();
    public final Map <String,String> uiPasswords = new HashMap<>();

    public final String open_url;
    public final String open_username;
    public final String open_password;



      //it will read *env* variable from config.propertiesFile,then it will read config-Testdata file
    public Config() {
        properties = new ConfigProperties().getAllProperties();

        //set browser variable
        open_url=getProperty("open_url");
        open_username=getProperty("open_username");
        open_password=getProperty("open_password");

        //create UI Urls Hashmap
        uiUrls.put("OpenURL",open_url);

        //create UI username Hashmap
        uiUrls.put("open_username",open_username);
        //create UI password Hashmap
        uiUrls.put("open_password",open_password);
    }

    public String getUIPassword(final String component) {
        try {
            return uiPasswords.get(component);
        } catch (Exception e) {
            //LOG.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }
    public String uiUrls(final String component) {
        try {
            return uiUrls.get(component);
        } catch (Exception e) {
            //LOG.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public String getUIUserName(final String component) {
        try {
            return uiUserNames.get(component);
        } catch (Exception e) {
            //LOG.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private String getProperty(String property){
        return (System.getProperty(property)!=null) ? System.getProperty(property) :properties.getProperty(property);
}
}
