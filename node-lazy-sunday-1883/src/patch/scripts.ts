import Stripe from "stripe";

export interface ScriptCreateParams {
  description?: string;
  name: string;
  enabled: boolean;
}
export interface ScriptListParams {}
export interface ScriptUpdateParams {
  name: string;
  description: string;
}
export interface ScriptDeleteParams {}
export interface ScriptRetrieveParams {}

export interface ScriptVersion {
  id: string;
  created: number;
  updated: number;
  status: string;
  name: string;
  stripeScriptCode: string;
  runtimeVersion: "1" | "2";
  apiVersion: string;
}

export interface Script {
  id: string;
  created: number;
  updated: number;
  status: string;
  name: string;
  latestVersion: ScriptVersion;
  description: string;
}

export function generatePatchedScriptsResource(stripe: Stripe) {
  return new (Stripe.StripeResource.extend({
    create: function(
      params: ScriptCreateParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<Script>> {
      return stripe.rawRequest(
        "POST",
        "/v2/core/script",
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<Script>>;
    },
    retrieve: function(
      id: string,
      params: ScriptRetrieveParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<Script>> {
      return stripe.rawRequest(
        "GET",
        `/v2/core/script/${id}`,
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<Script>>;
    },
    list: function(
      params: ScriptListParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<Script[]>> {
      return stripe.rawRequest(
        "GET",
        "/v2/core/script",
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<Script[]>>;
    },
    delete: function(
      id: string,
      params: ScriptDeleteParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<Script>> {
      return stripe.rawRequest(
        "DELETE",
        `/v2/core/script/${id}`,
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<Script>>;
    },
    update: function(
      id: string,
      params: ScriptUpdateParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<Script>> {
      return stripe.rawRequest(
        "PUT",
        `/v2/core/script/${id}`,
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<Script>>;
    },
  }))(stripe);
}
