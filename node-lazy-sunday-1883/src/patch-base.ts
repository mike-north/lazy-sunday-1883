import Stripe from "stripe";

export default class PatchBase {
  constructor(public readonly patchId: string, protected readonly stripe: Stripe) {
  }
}