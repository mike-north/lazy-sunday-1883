# Proof of Concept - SDK Patches
This is a proof of concept for a Stripe SDK patch, to allow private preview features to be installed on top of a stable SDK version that supports the _raw request_ feature (e.g. `stripe.rawRequest(...)`)

## The "patch"
These patches should take the following form:
* Some initialization capability that takes a `stripe.Client` instance as an argument, and returns an object (structured similarly to `stripe.Client` but limited to _only_ "patched" APIs described below). 
* Unbeknowns to the caller, the "patch" methods are implemented by
  * Taking a well-typed parameter and options object
  * Creating the equivalent request payload to pass to the appropriate SDK raw request method (`stripe.rawRequest(...)`)
  * If the response is successful, cast the response to the expected return type and return it
  * If an error response is received, throw an appropriate error (which may be an error from the original SDK, or a new error type that is specific to the patch)

## The "patched" APIs

### A completely new API
A `/v2/core/script` API resource for managing StripeScript modules
* `POST /v2/core/script` - Create a new StripeScript module
* `GET /v2/core/script` - List all StripeScript modules
* `GET /v2/core/script/{id}` - Get a StripeScript module
* `PUT /v2/core/script/{id}` - Update a StripeScript module
* `DELETE /v2/core/script/{id}` - Delete a StripeScript module

### A modification to an existing API
`/v1/billing/subscription` has new configuration parameter `cycling_options: { period: 'month' | 'year' }`. This should appear on create, update, list, and retrieve requests and responses.

