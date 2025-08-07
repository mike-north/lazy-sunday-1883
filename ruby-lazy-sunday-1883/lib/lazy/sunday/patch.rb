# typed: true
# frozen_string_literal: true
require 'ostruct'
require_relative 'patch/scripts'
require_relative 'patch/subscriptions'
require "sorbet-runtime"

module Lazy
  module Sunday
    module Patch
      extend T::Sig
      sig { params(client: T.untyped).returns(T.untyped) }
      def self.new(client)
        OpenStruct.new(
          scripts: Scripts.new(client),
          subscriptions: Subscriptions.new(client)
        )
      end
    end
  end
end

