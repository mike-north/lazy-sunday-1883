import { LazySunday1883Patch } from "../src/index";
import Stripe from "stripe";
import { describe, it, expect, vi, afterEach, beforeEach } from "vitest";

describe("patch mechanics", () => {
  it("can be initialized with a Stripe client", () => {
    expect(LazySunday1883Patch).toBeDefined();
    const stripe = new Stripe("12ed1k2ndl12kndkl1d2");
    const patch = new LazySunday1883Patch(stripe);
    expect(patch).toBeDefined();
    expect(patch).toBeTypeOf("object");
  });
});

describe("script patch", () => {
  beforeEach(() => {
    vi.spyOn(Stripe.prototype, "rawRequest").mockImplementation(
      (method, path, params, options) => {
        return Promise.resolve({} as any);
      }
    );
  });
  afterEach(() => {
    vi.restoreAllMocks();
  });
  it("can be created", () => {
    const stripe = new Stripe("12ed1k2ndl12kndkl1d2");
    const patch = new LazySunday1883Patch(stripe);
    expect(patch.script).toBeDefined();
    expect(patch.script).toBeTypeOf("object");
  });
  it("has the appropriate methods", () => {
    const stripe = new Stripe("12ed1k2ndl12kndkl1d2");
    const patch = new LazySunday1883Patch(stripe);
    expect(patch.script.create).toBeTypeOf("function");
    expect(patch.script.update).toBeTypeOf("function");
    expect(patch.script.retrieve).toBeTypeOf("function");
    expect(patch.script.list).toBeTypeOf("function");
  });
  it("calls the rawRequest method with the appropriate parameters", () => {
    const stripe = new Stripe("12ed1k2ndl12kndkl1d2");
    const patch = new LazySunday1883Patch(stripe);
    expect(stripe.rawRequest).toHaveBeenCalledTimes(0)
    patch.script.create({
      name: "Test Script",
      enabled: true,
    });
    expect(stripe.rawRequest).toHaveBeenCalledTimes(1)
  });
});

describe("subscription patch", () => {
  beforeEach(() => {
    vi.spyOn(Stripe.prototype, "rawRequest").mockImplementation(
      (method, path, params, options) => {
        return Promise.resolve({} as any);
      }
    );
  });
  afterEach(() => {
    vi.restoreAllMocks();
  });
  it("can be created", () => {
    const stripe = new Stripe("12ed1k2ndl12kndkl1d2");
    const patch = new LazySunday1883Patch(stripe);
    expect(patch.subscription).toBeDefined();
    expect(patch.subscription).toBeTypeOf("object");
  });
  it("has the appropriate methods", () => {
    const stripe = new Stripe("12ed1k2ndl12kndkl1d2");
    const patch = new LazySunday1883Patch(stripe);
    expect(patch.subscription.create).toBeTypeOf("function");
    expect(patch.subscription.update).toBeTypeOf("function");
    expect(patch.subscription.retrieve).toBeTypeOf("function");
    expect(patch.subscription.list).toBeTypeOf("function");
    expect(patch.subscription.cancel).toBeTypeOf("function");
  });

  it("calls the rawRequest method with the appropriate parameters", () => {
    const stripe = new Stripe("12ed1k2ndl12kndkl1d2");
    const patch = new LazySunday1883Patch(stripe);
    expect(stripe.rawRequest).toHaveBeenCalledTimes(0)
    patch.subscription.create({
      customer: "cus_123",
      items: [{
        price: "price_123",
        quantity: 1,
      }],
      cycling_options: {
        period: "month",
      }
    });
    expect(stripe.rawRequest).toHaveBeenCalledTimes(1)
  });
});
