# typed: true
# frozen_string_literal: true
require "sorbet-runtime"
module Lazy
  module Sunday
    module Patch
      class PatchBase
        extend T::Sig
        sig { params(client: T.untyped).void }
        def initialize(client)
          @client = client
        end

        sig { params(method: Symbol, path: String, params: T::Hash[Symbol, T.untyped]).returns(T.untyped) }
        def request(method, path, params = {})
          # Intentionally call the underlying connection using an options hash
          # to make the call easily observable in tests without relying on
          # Stripe's internal request builder block semantics.
          @client.conn.request({
            method: method,
            path: path,
            params: params
          })
        end
      end
    end
  end
end

