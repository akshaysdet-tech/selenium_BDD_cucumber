package utils;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.properties.EncryptableProperties;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/*
 Read properties file, decrypting secrets
 Loads:
 1. config.properties
 2. config-{environment}.properties
 3. encryption.properties
*/
public class ConfigProperties {

    private static final String ENCRYPTION_PASSWORD = "encryption.password";

    private final Properties allProperties = new Properties();
    private final StandardPBEStringEncryptor encryptor;

    public ConfigProperties() {

        this.encryptor = new StandardPBEStringEncryptor();

        // set encryption password
        this.encryptor.setPassword(readEncryptionPassword());

        // Load default config.properties
        Properties props = readProps();

        for (Object key : props.keySet()) {
            allProperties.put(key, props.getProperty(key.toString()));
        }

        // Read environment from config.properties
        String environment =
                (System.getProperty("environment") != null)
                        ? System.getProperty("environment")
                        : allProperties.getProperty("environment");

        // Load environment specific file
        props = readProps(environment);

        for (Object key : props.keySet()) {
            allProperties.put(key, props.getProperty(key.toString()));
        }
    }

    public Properties getAllProperties() {
        return this.allProperties;
    }

    // Load default config.properties
    private Properties readProps() {
        return readProps(null);
    }

    // Load config.properties OR config-{env}.properties
    private Properties readProps(String env) {

        String path;

        if (env == null) {
            path = "src/test/resources/config.properties";
        } else {
            path = "src/test/resources/config-" + env + ".properties";
        }

        try (FileInputStream fis = new FileInputStream(path)) {

            Properties prop = new EncryptableProperties(encryptor);
            prop.load(fis);
            return prop;

        } catch (IOException e) {
            throw new RuntimeException("Unable to load file: " + path, e);
        }
    }

    // Read encryption password
    private String readEncryptionPassword() {

        // 1. From Environment Variable
        String encryptionPassword =
                System.getenv("encryptionPassword");

        if (encryptionPassword != null) {
            return encryptionPassword;
        }

        // 2. From JVM Parameter
        encryptionPassword =
                System.getProperty("encryptionPassword");

        if (encryptionPassword != null) {
            return encryptionPassword;
        }

        // 3. From encryption.properties file
        Properties props = new Properties();

        try (FileInputStream fis =
                     new FileInputStream(
                             "src/test/resources/encryption.properties")) {

            props.load(fis);

        } catch (IOException e) {
            return ENCRYPTION_PASSWORD;
        }

        return props.getProperty(ENCRYPTION_PASSWORD);
    }
}