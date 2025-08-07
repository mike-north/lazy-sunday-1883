package com.stripe.lazysunday1883.services;

import com.stripe.StripeClient;
import com.stripe.exception.StripeException;
import com.stripe.lazysunday1883.PatchBase;
import com.stripe.lazysunday1883.models.PatchedSubscription;
import com.stripe.lazysunday1883.params.PatchedSubscriptionParams;
import com.stripe.net.ApiResource.RequestMethod;
import com.stripe.net.RequestOptions;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class PatchedSubscriptionService extends PatchBase {

  public PatchedSubscriptionService(StripeClient client) {
    super(client);
  }

  public PatchedSubscription create(PatchedSubscriptionParams.Create params, RequestOptions options) throws StripeException {
    return rawRequest(RequestMethod.POST, "/v1/billing/subscriptions", params.toMap(), PatchedSubscription.class, options);
  }

  public PatchedSubscription update(String id, PatchedSubscriptionParams.Update params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/billing/subscription/%s", id);
    return rawRequest(RequestMethod.POST, path, params.toMap(), PatchedSubscription.class, options);
  }

  public PatchedSubscription retrieve(String id, RequestOptions options) throws StripeException {
    String path = String.format("/v1/billing/subscription/%s", id);
    return rawRequest(RequestMethod.GET, path, Collections.emptyMap(), PatchedSubscription.class, options);
  }

  public PatchedSubscription[] list(Map<String, Object> listParams, RequestOptions options) throws StripeException {
    Map<String, Object> p = (listParams == null) ? new HashMap<>() : listParams;
    return rawRequest(RequestMethod.GET, "/v1/billing/subscriptions", p, PatchedSubscription[].class, options);
  }

  public PatchedSubscription resume(String id, Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/billing/subscription/%s/resume", id);
    Map<String, Object> p = (params == null) ? new HashMap<>() : params;
    return rawRequest(RequestMethod.POST, path, p, PatchedSubscription.class, options);
  }

  public PatchedSubscription cancel(String id, Map<String, Object> params, RequestOptions options) throws StripeException {
    String path = String.format("/v1/billing/subscription/%s/cancel", id);
    Map<String, Object> p = (params == null) ? new HashMap<>() : params;
    return rawRequest(RequestMethod.POST, path, p, PatchedSubscription.class, options);
  }

  public PatchedSubscription create(PatchedSubscriptionParams.Create params) throws StripeException { return create(params, null); }
  public PatchedSubscription update(String id, PatchedSubscriptionParams.Update params) throws StripeException { return update(id, params, null); }
  public PatchedSubscription retrieve(String id) throws StripeException { return retrieve(id, null); }
  public PatchedSubscription[] list() throws StripeException { return list(null, null); }
  public PatchedSubscription resume(String id) throws StripeException { return resume(id, null, null); }
  public PatchedSubscription cancel(String id) throws StripeException { return cancel(id, null, null); }
}
