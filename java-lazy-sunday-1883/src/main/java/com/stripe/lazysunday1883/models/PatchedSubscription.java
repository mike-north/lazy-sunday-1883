package com.stripe.lazysunday1883.models;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.StripeObject;

public class PatchedSubscription extends StripeObject {
  @SerializedName("id")
  public String id;

  @SerializedName("status")
  public String status;

  @SerializedName("cycling_options")
  public SubscriptionCyclingOptions cyclingOptions;
}
