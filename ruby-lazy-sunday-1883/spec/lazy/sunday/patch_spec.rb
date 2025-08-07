# typed: false
require 'spec_helper'
require 'stripe'

RSpec.describe Lazy::Sunday::Patch do
  describe 'patch mechanics' do
    it 'can be initialized with a Stripe client' do
      expect(described_class).to be_a(Module)
      stripe = Stripe::StripeClient.new({api_key: 'sk_test_123'})
      patch = described_class.new(stripe)
      expect(patch).to be_a(OpenStruct)
    end
  end

  describe 'script patch' do
    let(:stripe) { Stripe::StripeClient.new({api_key: 'sk_test_123'}) }
    let(:patch) { described_class.new(stripe) }

    it 'can be created' do
      expect(patch.scripts).to be_a(Lazy::Sunday::Patch::Scripts)
    end

    it 'has the appropriate methods' do
      expect(patch.scripts).to respond_to(:create)
      expect(patch.scripts).to respond_to(:update)
      expect(patch.scripts).to respond_to(:retrieve)
      expect(patch.scripts).to respond_to(:list)
    end

    it 'calls the request method with the appropriate parameters' do
      scripts = patch.scripts
      expect(scripts).to receive(:request) do |method, path, params|
        expect(method).to eq(:post)
        expect(path).to eq('/v2/core/script')
        expect(params).to include(name: 'Test Script', enabled: true)
      end.and_return({})
      scripts.create(
        name: 'Test Script',
        enabled: true
      )
    end
  end

  describe 'subscription patch' do
    let(:stripe) { Stripe::StripeClient.new({api_key: 'sk_test_123'}) }
    let(:patch) { described_class.new(stripe) }

    it 'can be created' do
      expect(patch.subscriptions).to be_a(Lazy::Sunday::Patch::Subscriptions)
    end

    it 'has the appropriate methods' do
      expect(patch.subscriptions).to respond_to(:create)
      expect(patch.subscriptions).to respond_to(:update)
      expect(patch.subscriptions).to respond_to(:retrieve)
      expect(patch.subscriptions).to respond_to(:list)
    end

    it 'calls the request method with the appropriate parameters' do
      subscriptions = patch.subscriptions
      expect(subscriptions).to receive(:request) do |method, path, params|
        expect(method).to eq(:post)
        expect(path).to eq('/v1/subscriptions')
        expect(params).to include(customer: 'cus_123')
      end.and_return({})
      subscriptions.create(
        customer: 'cus_123',
        items: [{
          price: 'price_123',
          quantity: 1
        }],
        cycling_options: {
          period: 'month'
        }
      )
    end
  end
end