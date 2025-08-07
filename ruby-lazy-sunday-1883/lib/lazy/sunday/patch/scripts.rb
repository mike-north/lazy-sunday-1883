# typed: true
# frozen_string_literal: true
require_relative 'patch_base'
require "sorbet-runtime"

module Lazy
  module Sunday
    module Patch
      class Scripts < PatchBase
        extend T::Sig
        sig { params(client: T.untyped).void }
        def initialize(client)
          super(client)
        end

        sig { params(params: T::Hash[Symbol, T.untyped]).returns(T.untyped) }
        def create(params)
          request(:post, '/v2/core/script', params)
        end

        sig { params(params: T::Hash[Symbol, T.untyped]).returns(T.untyped) }
        def list(params = {})
          request(:get, '/v2/core/script', params)
        end

        sig { params(id: String, params: T::Hash[Symbol, T.untyped]).returns(T.untyped) }
        def retrieve(id, params = {})
          request(:get, "/v2/core/script/#{id}", params)
        end

        sig { params(id: String, params: T::Hash[Symbol, T.untyped]).returns(T.untyped) }
        def update(id, params)
          request(:put, "/v2/core/script/#{id}", params)
        end

        sig { params(id: String, params: T::Hash[Symbol, T.untyped]).returns(T.untyped) }
        def delete(id, params = {})
          request(:delete, "/v2/core/script/#{id}", params)
        end
      end
    end
  end
end

