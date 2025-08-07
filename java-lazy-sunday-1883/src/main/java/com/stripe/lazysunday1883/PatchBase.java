package com.stripe.lazysunday1883;

import com.google.gson.Gson;
import com.stripe.StripeClient;
import com.stripe.exception.StripeException;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponse;
import com.stripe.net.ApiResource.RequestMethod;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Map;
import java.util.StringJoiner;

public abstract class PatchBase {
  protected final String patchId = "lazy-sunday-1883";
  protected final StripeClient client;
  private static final Gson gson = new Gson();

  protected PatchBase(StripeClient client) {
    this.client = client;
  }

  protected <T> T rawRequest(RequestMethod method,
                             String path,
                             Map<String, Object> params,
                             Class<T> clazz,
                             RequestOptions options) throws StripeException {
    if (path.startsWith("/v2")) {
      String jsonBody = gson.toJson(params != null ? params : Collections.emptyMap());
      StripeResponse response = client.rawRequest(method, path, jsonBody, null);
      return gson.fromJson(response.body(), clazz);
    } else {
      String formBody = formEncode(params);
      StripeResponse response = client.rawRequest(method, path, formBody, null);
      return gson.fromJson(response.body(), clazz);
    }
  }

  protected <T> T rawRequest(RequestMethod method,
                             String path,
                             Map<String, Object> params,
                             Class<T> clazz) throws StripeException {
    return rawRequest(method, path, params, clazz, null);
  }

  private static String formEncode(Map<String, Object> params) {
    if (params == null || params.isEmpty()) {
      return "";
    }
    StringJoiner sj = new StringJoiner("&");
    for (Map.Entry<String, Object> e : params.entrySet()) {
      String key = e.getKey();
      Object value = e.getValue();
      if (value == null) continue;
      String encodedKey = encodeKeyPreserveBrackets(key);
      String encodedVal = URLEncoder.encode(String.valueOf(value), StandardCharsets.UTF_8);
      sj.add(encodedKey + "=" + encodedVal);
    }
    return sj.toString();
  }

  private static String encodeKeyPreserveBrackets(String key) {
    String enc = URLEncoder.encode(key, StandardCharsets.UTF_8);
    // Turn %5B and %5D back into [ ] to match Stripe-style form keys
    return enc.replace("%5B", "[").replace("%5D", "]");
  }
}
