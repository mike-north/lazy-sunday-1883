package com.stripe.lazysunday1883.models;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.StripeObject;

public class SubscriptionCyclingOptions extends StripeObject {
  public enum Period {
    @SerializedName("month") MONTH,
    @SerializedName("year") YEAR
  }

  @SerializedName("period")
  public Period period;
}
