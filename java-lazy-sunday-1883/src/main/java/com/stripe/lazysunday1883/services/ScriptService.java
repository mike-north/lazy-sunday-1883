package com.stripe.lazysunday1883.services;

import com.stripe.StripeClient;
import com.stripe.exception.StripeException;
import com.stripe.lazysunday1883.PatchBase;
import com.stripe.lazysunday1883.models.Script;
import com.stripe.lazysunday1883.params.ScriptParams;
import com.stripe.net.ApiResource.RequestMethod;
import com.stripe.net.RequestOptions;

public class ScriptService extends PatchBase {

  public ScriptService(StripeClient client) {
    super(client);
  }

  public Script create(ScriptParams.Create params, RequestOptions options) throws StripeException {
    return rawRequest(RequestMethod.POST, "/v2/core/script", params.toMap(), Script.class, options);
  }

  public Script retrieve(String id, ScriptParams.Retrieve params, RequestOptions options) throws StripeException {
    String path = String.format("/v2/core/script/%s", id);
    return rawRequest(RequestMethod.GET, path, params.toMap(), Script.class, options);
  }

  public Script[] list(ScriptParams.List params, RequestOptions options) throws StripeException {
    return rawRequest(RequestMethod.GET, "/v2/core/script", params.toMap(), Script[].class, options);
  }

  public Script delete(String id, ScriptParams.Delete params, RequestOptions options) throws StripeException {
    String path = String.format("/v2/core/script/%s", id);
    return rawRequest(RequestMethod.DELETE, path, params.toMap(), Script.class, options);
  }

  public Script update(String id, ScriptParams.Update params, RequestOptions options) throws StripeException {
    String path = String.format("/v2/core/script/%s", id);
    return rawRequest(RequestMethod.POST, path, params.toMap(), Script.class, options);
  }

  public Script create(ScriptParams.Create params) throws StripeException { return create(params, null); }
  public Script retrieve(String id) throws StripeException { return retrieve(id, new ScriptParams.Retrieve(), null); }
  public Script[] list() throws StripeException { return list(new ScriptParams.List(), null); }
  public Script delete(String id) throws StripeException { return delete(id, new ScriptParams.Delete(), null); }
  public Script update(String id, ScriptParams.Update params) throws StripeException { return update(id, params, null); }
}
