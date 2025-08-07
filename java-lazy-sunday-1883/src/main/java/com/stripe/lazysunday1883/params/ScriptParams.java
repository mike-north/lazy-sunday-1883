package com.stripe.lazysunday1883.params;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class ScriptParams {
  private ScriptParams() {}

  public static class Create {
    public String name;
    public Boolean enabled;
    public String description;

    public Map<String, Object> toMap() {
      Map<String, Object> m = new HashMap<>();
      if (name != null) m.put("name", name);
      if (enabled != null) m.put("enabled", enabled);
      if (description != null) m.put("description", description);
      return m;
    }
  }

  public static class Update {
    public String name;
    public String description;

    public Map<String, Object> toMap() {
      Map<String, Object> m = new HashMap<>();
      if (name != null) m.put("name", name);
      if (description != null) m.put("description", description);
      return m;
    }
  }

  public static class List {
    public Map<String, Object> toMap() {
      return Collections.emptyMap();
    }
  }

  public static class Retrieve {
    public Map<String, Object> toMap() {
      return Collections.emptyMap();
    }
  }

  public static class Delete {
    public Map<String, Object> toMap() {
      return Collections.emptyMap();
    }
  }
}
