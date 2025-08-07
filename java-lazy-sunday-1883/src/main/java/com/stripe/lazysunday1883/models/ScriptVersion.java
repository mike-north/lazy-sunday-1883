package com.stripe.lazysunday1883.models;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.StripeObject;

public class ScriptVersion extends StripeObject {
  @SerializedName("id")
  public String id;

  @SerializedName("created")
  public Long created;

  @SerializedName("updated")
  public Long updated;

  @SerializedName("status")
  public String status;

  @SerializedName("name")
  public String name;

  @SerializedName("stripeScriptCode")
  public String stripeScriptCode;

  @SerializedName("runtimeVersion")
  public String runtimeVersion;

  @SerializedName("apiVersion")
  public String apiVersion;
}
