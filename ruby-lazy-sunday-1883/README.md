# Lazy Sunday 1883

This gem provides a patch for the Stripe Ruby SDK, allowing access to private preview features.

## Installation

Add this line to your application's Gemfile:

```ruby
gem 'lazy-sunday-1883'
```

And then execute:

    $ bundle

Or install it yourself as:

    $ gem install lazy-sunday-1883

## Usage

First, initialize the Stripe client as you normally would. Then, create a new patch instance, passing the client to the `Lazy::Sunday::Patch.new` method.

```ruby
require 'stripe'
require 'lazy/sunday/lazy-sunday-1883'

stripe = Stripe::Client.new(api_key: 'sk_test_...')
patch = Lazy::Sunday::Patch.new(stripe)
```

### Scripts

The `Scripts` resource provides methods for interacting with the `/v2/core/script` API.

```ruby
# Create a script
script = patch.scripts.create(
  script: "...",
  name: "My Script"
)

# List all scripts
scripts = patch.scripts.list

# Retrieve a script
script = patch.scripts.retrieve(script.id)

# Update a script
script = patch.scripts.update(script.id, name: "My Updated Script")

# Delete a script
patch.scripts.delete(script.id)
```

### Subscriptions

The `Subscriptions` resource is a patched version of the standard Stripe `Subscription` resource. It adds support for the `cycling_options` parameter.

```ruby
# Create a subscription with cycling options
subscription = patch.subscriptions.create(
  customer: 'cus_...',
  items: [{ price: 'price_...' }],
  cycling_options: { period: 'month' }
)

# Retrieve a subscription
subscription = patch.subscriptions.retrieve(subscription.id)
```

## Development

After checking out the repo, run `bin/setup` to install dependencies. Then, run `rake spec` to run the tests. You can also run `bin/console` for an interactive prompt that will allow you to experiment.

To install this gem onto your local machine, run `bundle exec rake install`.

## Contributing

Bug reports and pull requests are welcome on GitHub.
