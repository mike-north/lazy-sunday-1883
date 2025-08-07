import Stripe from "stripe";
import PatchBase from "../patch-base";
import { generatePatchedScriptsResource } from "./scripts";
import { generatePatchedSubscriptionResource } from "./subscriptions";

export default class LazySunday1883Patch extends PatchBase {
  constructor(stripe: Stripe) {
    super("lazy-sunday-1883", stripe);
  }

  script = generatePatchedScriptsResource(this.stripe);
  subscription = generatePatchedSubscriptionResource(this.stripe);
}