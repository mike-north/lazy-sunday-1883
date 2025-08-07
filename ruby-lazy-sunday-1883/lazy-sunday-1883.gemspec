
lib = File.expand_path("../lib", __FILE__)
$LOAD_PATH.unshift(lib) unless $LOAD_PATH.include?(lib)
require "lazy/sunday/lazy_sunday_1883/version"

Gem::Specification.new do |spec|
  spec.name          = "lazy-sunday-1883"
  spec.version       = Lazy::Sunday::LazySunday1883::VERSION
  spec.authors       = ["Mike North"]
  spec.email         = ["michael.l.north@gmail.com"]

  spec.summary       = %q{A patch for the Stripe Ruby SDK to add support for private preview features.}
  spec.description   = %q{This gem provides a patch for the Stripe Ruby SDK, allowing access to private preview features.}
  spec.homepage      = ""

  spec.files         = Dir.chdir(File.expand_path('..', __FILE__)) do
    `git ls-files -z`.split("\x0").reject { |f| f.match(%r{^(test|spec|features)/}) }
  end
  spec.bindir        = "exe"
  spec.executables   = spec.files.grep(%r{^exe/}) { |f| File.basename(f) }
  spec.require_paths = ["lib"]

  spec.add_dependency "stripe"
  spec.add_dependency "activesupport"
  spec.add_development_dependency "rake", "~> 10.0"
  spec.add_development_dependency "rspec", "~> 3.0"
  spec.add_development_dependency "sorbet"
  spec.add_development_dependency "tapioca"
end
