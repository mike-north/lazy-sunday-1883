package com.stripe.lazysunday1883;

import com.stripe.StripeClient;
import com.stripe.lazysunday1883.services.PatchedSubscriptionService;
import com.stripe.lazysunday1883.services.ScriptService;

public class LazySunday1883Patch extends PatchBase {
  public final ScriptService script;
  public final PatchedSubscriptionService subscription;

  public LazySunday1883Patch(StripeClient client) {
    super(client);
    this.script = new ScriptService(client);
    this.subscription = new PatchedSubscriptionService(client);
  }
}
