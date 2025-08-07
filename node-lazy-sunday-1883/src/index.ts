import Stripe from "stripe";
import LazySunday1883Patch from "./patch/index";
export { LazySunday1883Patch }



const stripe = new Stripe("12ed1k2ndl12kndkl1d2");
const previewPatch = new LazySunday1883Patch(stripe);

async function main() {
  stripe.invoices.create({
    customer: "cus_1234567890",
  });


  const script = await previewPatch.script.create({
    name: "Test Script",
    description: "This is a test script that I'm using to evaluate this private preview",
    enabled: true,
  });
}