package com.stripe.lazysunday1883.params;

import com.stripe.lazysunday1883.models.SubscriptionCyclingOptions;

import java.util.HashMap;
import java.util.Map;

public final class PatchedSubscriptionParams {
  private PatchedSubscriptionParams() {}

  public static class Create {
    public Map<String, Object> baseParams = new HashMap<>();
    public SubscriptionCyclingOptions cyclingOptions;

    public Map<String, Object> toMap() {
      Map<String, Object> m = new HashMap<>(baseParams);
      if (cyclingOptions != null) {
        Map<String, Object> co = new HashMap<>();
        if (cyclingOptions.period != null) {
          co.put("period", cyclingOptions.period.name().toLowerCase());
        }
        m.put("cycling_options", co);
      }
      return m;
    }
  }

  public static class Update {
    public Map<String, Object> baseParams = new HashMap<>();
    public SubscriptionCyclingOptions cyclingOptions;

    public Map<String, Object> toMap() {
      Map<String, Object> m = new HashMap<>(baseParams);
      if (cyclingOptions != null) {
        Map<String, Object> co = new HashMap<>();
        if (cyclingOptions.period != null) {
          co.put("period", cyclingOptions.period.name().toLowerCase());
        }
        m.put("cycling_options", co);
      }
      return m;
    }
  }
}
