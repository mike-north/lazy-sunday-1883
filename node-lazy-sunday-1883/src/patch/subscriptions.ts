import Stripe from "stripe";
const stripeMethod = Stripe.StripeResource.method;

export type SubscriptionCyclingPeriod = "month" | "year";
export interface SubscriptionCyclingOptions {
  period: SubscriptionCyclingPeriod;
}
export interface SubscriptionParamsPatch {
  cycling_options: SubscriptionCyclingOptions;
}

export type PatchSubscriptionCreateParams = Stripe.SubscriptionCreateParams &
  SubscriptionParamsPatch;
export type PatchSubscriptionUpdateParams = Stripe.SubscriptionUpdateParams &
  SubscriptionParamsPatch;
export type PatchedSubscription = Stripe.Subscription & SubscriptionParamsPatch;

export function generatePatchedSubscriptionResource(stripe: Stripe) {
  return new (Stripe.StripeResource.extend({
    create(
      params: PatchSubscriptionCreateParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<PatchedSubscription>> {
      return stripe.rawRequest(
        "POST",
        "/v1/billing/subscriptions",
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<PatchedSubscription>>;
    },
    update(
      id: string,
      params: PatchSubscriptionUpdateParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<PatchedSubscription>> {
      return stripe.rawRequest(
        "PUT",
        `/v1/billing/subscription/${id}`,
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<PatchedSubscription>>;
    },
    retrieve(
      id: string,
      params?: Stripe.SubscriptionRetrieveParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<PatchedSubscription>> {
      return stripe.rawRequest(
        "GET",
        `/v1/billing/subscription/${id}`,
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<PatchedSubscription>>;
    },

    list(
      params?: Stripe.SubscriptionListParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<PatchedSubscription[]>> {
      return stripe.rawRequest(
        "GET",
        "/v1/billing/subscriptions",
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<PatchedSubscription[]>>;
    },
    /**
     * Initiates resumption of a paused subscription, optionally resetting the billing cycle anchor and creating prorations. If a resumption invoice is generated, it must be paid or marked uncollectible before the subscription will be unpaused. If payment succeeds the subscription will become active, and if payment fails the subscription will be past_due. The resumption invoice will void automatically if not paid by the expiration date.
     */
    resume(
      id: string,
      params?: Stripe.SubscriptionResumeParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<PatchedSubscription>> {
      return stripe.rawRequest(
        "POST",
        `/v1/billing/subscription/${id}/resume`,
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<PatchedSubscription>>;
    },
    cancel(
      id: string,
      params?: Stripe.SubscriptionCancelParams,
      options?: Stripe.RequestOptions
    ): Promise<Stripe.Response<PatchedSubscription>> {
      return stripe.rawRequest(
        "POST",
        `/v1/billing/subscription/${id}/cancel`,
        (params as unknown) as { [key: string]: unknown },
        options
      ) as Promise<Stripe.Response<PatchedSubscription>>;
    },
  }))(stripe);
}
