package com.hitorro.test;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * HITORRO-19: the SSH test properties file must not carry a password literal; the
 * password has to come from the environment instead. The assertion message never
 * includes the value.
 */
public class SshUtilTestSecretsTest {

  @Test
  public void propertiesFileHasNoPasswordLiteral() throws Exception {
    Path p = Path.of("testinput/ht/test/SshUtilTest/SshUtilTest.properties");
    List<String> lines = Files.readAllLines(p);
    for (int i = 0; i < lines.size(); i++) {
      String l = lines.get(i).trim();
      if (l.startsWith("#") || l.startsWith("!")) continue;
      int sep = l.indexOf(':');
      int eq = l.indexOf('=');
      if (sep < 0 || (eq >= 0 && eq < sep)) sep = eq;
      if (sep < 0) continue;
      String key = l.substring(0, sep).trim().toLowerCase();
      String val = l.substring(sep + 1).trim();
      if (key.endsWith("password")) {
        assertTrue(val.isEmpty(),
            p + ":" + (i + 1) + " holds a non-empty password literal (value not shown)");
      }
    }
  }
}
