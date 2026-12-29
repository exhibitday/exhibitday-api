# frozen_string_literal: true

require_relative "lib/exhibitday/version"

Gem::Specification.new do |spec|
  spec.name = "exhibitday"
  spec.version = ExhibitDay::VERSION
  spec.authors = ["ExhibitDay, Inc."]
  spec.email = ["support@exhibitday.com"]
  spec.summary = "Ruby client for the ExhibitDay API"
  spec.description = "Ruby client for the ExhibitDay API: trade show planning, project management, and event team " \
                     "collaboration software for exhibitors. Read and change Events, Tasks, budgets, booth services, " \
                     "shipments, travel and Asset reservations."
  spec.homepage = "https://api.exhibitday.com/"
  spec.license = "MIT"
  spec.required_ruby_version = ">= 3.0"
  spec.metadata = {
    "documentation_uri" => "https://api.exhibitday.com/",
    "source_code_uri" => "https://github.com/exhibitday/exhibitday-api",
    "bug_tracker_uri" => "https://github.com/exhibitday/exhibitday-api/issues",
    "rubygems_mfa_required" => "true"
  }
  spec.files = Dir["lib/**/*.rb"] + ["README.md", "LICENSE", "llms.txt", "llms-full.txt"]
  spec.require_paths = ["lib"]
end
