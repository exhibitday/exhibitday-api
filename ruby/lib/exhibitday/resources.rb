# frozen_string_literal: true

# Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.

module ExhibitDay
  # Calls for events booth services invoice.
  class EventsBoothServicesInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Booth Service Invoice Attachment.
    #
    # @param booth_service_id [Integer] The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-invoice_attachment-download
    def download(booth_service_id)
      @transport.request(:get, "/v1/events/booth_services/invoice_attachment/download", retries: :safe, query: { "booth_service_id": booth_service_id }, binary: true)
    end

    # Add Booth Service Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param booth_service_id [Integer] The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services-invoice_attachment
    def upload(booth_service_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/booth_services/invoice_attachment", retries: :safe_with_idempotency_key, form: { "booth_service_id": booth_service_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Booth Service Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param booth_service_id [Integer] The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#patch-v1-events-booth_services-invoice_attachment
    def replace(booth_service_id:, file:)
      @transport.request(:patch, "/v1/events/booth_services/invoice_attachment", retries: :safe, form: { "booth_service_id": booth_service_id, "file": file })
    end

    # Remove Booth Service Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param booth_service_id [Integer] The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services-invoice_attachment
    def delete(booth_service_id)
      @transport.request(:delete, "/v1/events/booth_services/invoice_attachment", retries: :safe, query: { "booth_service_id": booth_service_id })
    end
  end

  # Calls for events booth services attachments.
  class EventsBoothServicesAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Booth Service General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param booth_service_id [Integer] The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments
    def list(booth_service_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/booth_services/attachments", retries: :safe, query: { "booth_service_id": booth_service_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Booth Service General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param booth_service_id [Integer] The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments
    def list_all(booth_service_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(booth_service_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Booth Service General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param booth_service_id [Integer] The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services-attachments
    def upload(booth_service_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/booth_services/attachments", retries: :safe_with_idempotency_key, form: { "booth_service_id": booth_service_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove a Booth Service General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/booth_services/attachments", retries: :safe, query: { "id": id })
    end

    # Download a Booth Service General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/booth_services/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for events staff invoice.
  class EventsStaffInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Attendee / Registration Invoice Attachment.
    #
    # @param staff_entry_id [Integer] The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-invoice_attachment-download
    def download(staff_entry_id)
      @transport.request(:get, "/v1/events/staff/invoice_attachment/download", retries: :safe, query: { "staff_entry_id": staff_entry_id }, binary: true)
    end

    # Add Attendee / Registration Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param staff_entry_id [Integer] The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff-invoice_attachment
    def upload(staff_entry_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/staff/invoice_attachment", retries: :safe_with_idempotency_key, form: { "staff_entry_id": staff_entry_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Attendee / Registration Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param staff_entry_id [Integer] The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#patch-v1-events-staff-invoice_attachment
    def replace(staff_entry_id:, file:)
      @transport.request(:patch, "/v1/events/staff/invoice_attachment", retries: :safe, form: { "staff_entry_id": staff_entry_id, "file": file })
    end

    # Remove Attendee / Registration Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param staff_entry_id [Integer] The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff-invoice_attachment
    def delete(staff_entry_id)
      @transport.request(:delete, "/v1/events/staff/invoice_attachment", retries: :safe, query: { "staff_entry_id": staff_entry_id })
    end
  end

  # Calls for events staff attachments.
  class EventsStaffAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Attendee / Registration General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param staff_entry_id [Integer] The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments
    def list(staff_entry_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/staff/attachments", retries: :safe, query: { "staff_entry_id": staff_entry_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Attendee / Registration General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param staff_entry_id [Integer] The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments
    def list_all(staff_entry_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(staff_entry_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Attendee / Registration General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param staff_entry_id [Integer] The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff-attachments
    def upload(staff_entry_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/staff/attachments", retries: :safe_with_idempotency_key, form: { "staff_entry_id": staff_entry_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove an Attendee / Registration General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/staff/attachments", retries: :safe, query: { "id": id })
    end

    # Download an Attendee / Registration General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/staff/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for events travel reservations invoice.
  class EventsTravelReservationsInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Travel Reservation Invoice Attachment.
    #
    # @param travel_reservation_id [Integer] The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-invoice_attachment-download
    def download(travel_reservation_id)
      @transport.request(:get, "/v1/events/travel_reservations/invoice_attachment/download", retries: :safe, query: { "travel_reservation_id": travel_reservation_id }, binary: true)
    end

    # Add Travel Reservation Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param travel_reservation_id [Integer] The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations-invoice_attachment
    def upload(travel_reservation_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/travel_reservations/invoice_attachment", retries: :safe_with_idempotency_key, form: { "travel_reservation_id": travel_reservation_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Travel Reservation Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param travel_reservation_id [Integer] The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#patch-v1-events-travel_reservations-invoice_attachment
    def replace(travel_reservation_id:, file:)
      @transport.request(:patch, "/v1/events/travel_reservations/invoice_attachment", retries: :safe, form: { "travel_reservation_id": travel_reservation_id, "file": file })
    end

    # Remove Travel Reservation Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param travel_reservation_id [Integer] The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations-invoice_attachment
    def delete(travel_reservation_id)
      @transport.request(:delete, "/v1/events/travel_reservations/invoice_attachment", retries: :safe, query: { "travel_reservation_id": travel_reservation_id })
    end
  end

  # Calls for events travel reservations attachments.
  class EventsTravelReservationsAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Travel Reservation General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param travel_reservation_id [Integer] The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments
    def list(travel_reservation_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/travel_reservations/attachments", retries: :safe, query: { "travel_reservation_id": travel_reservation_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Travel Reservation General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param travel_reservation_id [Integer] The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments
    def list_all(travel_reservation_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(travel_reservation_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Travel Reservation General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param travel_reservation_id [Integer] The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations-attachments
    def upload(travel_reservation_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/travel_reservations/attachments", retries: :safe_with_idempotency_key, form: { "travel_reservation_id": travel_reservation_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove a Travel Reservation General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/travel_reservations/attachments", retries: :safe, query: { "id": id })
    end

    # Download a Travel Reservation General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/travel_reservations/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for events giveaways invoice.
  class EventsGiveawaysInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Giveaway Invoice Attachment.
    #
    # @param giveaway_id [Integer] The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-invoice_attachment-download
    def download(giveaway_id)
      @transport.request(:get, "/v1/events/giveaways/invoice_attachment/download", retries: :safe, query: { "giveaway_id": giveaway_id }, binary: true)
    end

    # Add Giveaway Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param giveaway_id [Integer] The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways-invoice_attachment
    def upload(giveaway_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/giveaways/invoice_attachment", retries: :safe_with_idempotency_key, form: { "giveaway_id": giveaway_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Giveaway Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param giveaway_id [Integer] The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#patch-v1-events-giveaways-invoice_attachment
    def replace(giveaway_id:, file:)
      @transport.request(:patch, "/v1/events/giveaways/invoice_attachment", retries: :safe, form: { "giveaway_id": giveaway_id, "file": file })
    end

    # Remove Giveaway Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param giveaway_id [Integer] The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways-invoice_attachment
    def delete(giveaway_id)
      @transport.request(:delete, "/v1/events/giveaways/invoice_attachment", retries: :safe, query: { "giveaway_id": giveaway_id })
    end
  end

  # Calls for events giveaways attachments.
  class EventsGiveawaysAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Giveaway General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param giveaway_id [Integer] The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments
    def list(giveaway_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/giveaways/attachments", retries: :safe, query: { "giveaway_id": giveaway_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Giveaway General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param giveaway_id [Integer] The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments
    def list_all(giveaway_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(giveaway_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Giveaway General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param giveaway_id [Integer] The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways-attachments
    def upload(giveaway_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/giveaways/attachments", retries: :safe_with_idempotency_key, form: { "giveaway_id": giveaway_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove a Giveaway General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/giveaways/attachments", retries: :safe, query: { "id": id })
    end

    # Download a Giveaway General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/giveaways/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for events shipments invoice.
  class EventsShipmentsInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Shipment Invoice Attachment.
    #
    # @param shipment_id [Integer] The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-invoice_attachment-download
    def download(shipment_id)
      @transport.request(:get, "/v1/events/shipments/invoice_attachment/download", retries: :safe, query: { "shipment_id": shipment_id }, binary: true)
    end

    # Add Shipment Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param shipment_id [Integer] The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments-invoice_attachment
    def upload(shipment_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/shipments/invoice_attachment", retries: :safe_with_idempotency_key, form: { "shipment_id": shipment_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Shipment Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param shipment_id [Integer] The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#patch-v1-events-shipments-invoice_attachment
    def replace(shipment_id:, file:)
      @transport.request(:patch, "/v1/events/shipments/invoice_attachment", retries: :safe, form: { "shipment_id": shipment_id, "file": file })
    end

    # Remove Shipment Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param shipment_id [Integer] The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments-invoice_attachment
    def delete(shipment_id)
      @transport.request(:delete, "/v1/events/shipments/invoice_attachment", retries: :safe, query: { "shipment_id": shipment_id })
    end
  end

  # Calls for events shipments attachments.
  class EventsShipmentsAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Shipment General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param shipment_id [Integer] The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments
    def list(shipment_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/shipments/attachments", retries: :safe, query: { "shipment_id": shipment_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Shipment General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param shipment_id [Integer] The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments
    def list_all(shipment_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(shipment_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Shipment General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param shipment_id [Integer] The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments-attachments
    def upload(shipment_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/shipments/attachments", retries: :safe_with_idempotency_key, form: { "shipment_id": shipment_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove a Shipment General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/shipments/attachments", retries: :safe, query: { "id": id })
    end

    # Download a Shipment General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/shipments/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for events sponsorships invoice.
  class EventsSponsorshipsInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Sponsorship Invoice Attachment.
    #
    # @param sponsorship_id [Integer] The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-invoice_attachment-download
    def download(sponsorship_id)
      @transport.request(:get, "/v1/events/sponsorships/invoice_attachment/download", retries: :safe, query: { "sponsorship_id": sponsorship_id }, binary: true)
    end

    # Add Sponsorship Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param sponsorship_id [Integer] The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships-invoice_attachment
    def upload(sponsorship_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/sponsorships/invoice_attachment", retries: :safe_with_idempotency_key, form: { "sponsorship_id": sponsorship_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Sponsorship Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param sponsorship_id [Integer] The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#patch-v1-events-sponsorships-invoice_attachment
    def replace(sponsorship_id:, file:)
      @transport.request(:patch, "/v1/events/sponsorships/invoice_attachment", retries: :safe, form: { "sponsorship_id": sponsorship_id, "file": file })
    end

    # Remove Sponsorship Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param sponsorship_id [Integer] The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships-invoice_attachment
    def delete(sponsorship_id)
      @transport.request(:delete, "/v1/events/sponsorships/invoice_attachment", retries: :safe, query: { "sponsorship_id": sponsorship_id })
    end
  end

  # Calls for events sponsorships attachments.
  class EventsSponsorshipsAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Sponsorship General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param sponsorship_id [Integer] The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments
    def list(sponsorship_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/sponsorships/attachments", retries: :safe, query: { "sponsorship_id": sponsorship_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Sponsorship General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param sponsorship_id [Integer] The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments
    def list_all(sponsorship_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(sponsorship_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Sponsorship General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param sponsorship_id [Integer] The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships-attachments
    def upload(sponsorship_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/sponsorships/attachments", retries: :safe_with_idempotency_key, form: { "sponsorship_id": sponsorship_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove a Sponsorship General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/sponsorships/attachments", retries: :safe, query: { "id": id })
    end

    # Download a Sponsorship General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/sponsorships/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for events playbook activities attachments.
  class EventsPlaybookActivitiesAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Playbook Activity General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param playbook_activity_id [Integer] The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments
    def list(playbook_activity_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/playbook_activities/attachments", retries: :safe, query: { "playbook_activity_id": playbook_activity_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Playbook Activity General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param playbook_activity_id [Integer] The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments
    def list_all(playbook_activity_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(playbook_activity_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Playbook Activity General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param playbook_activity_id [Integer] The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activities-attachments
    def upload(playbook_activity_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/playbook_activities/attachments", retries: :safe_with_idempotency_key, form: { "playbook_activity_id": playbook_activity_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove a Playbook Activity General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activities-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/playbook_activities/attachments", retries: :safe, query: { "id": id })
    end

    # Download a Playbook Activity General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/playbook_activities/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for events playbook activity costs invoice.
  class EventsPlaybookActivityCostsInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Playbook Cost Invoice Attachment.
    #
    # @param playbook_activity_cost_id [Integer] The ID of the Playbook cost entry.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs-invoice_attachment-download
    def download(playbook_activity_cost_id)
      @transport.request(:get, "/v1/events/playbook_activity_costs/invoice_attachment/download", retries: :safe, query: { "playbook_activity_cost_id": playbook_activity_cost_id }, binary: true)
    end

    # Add Playbook Cost Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param playbook_activity_cost_id [Integer] The ID of the Playbook cost entry.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activity_costs-invoice_attachment
    def upload(playbook_activity_cost_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/playbook_activity_costs/invoice_attachment", retries: :safe_with_idempotency_key, form: { "playbook_activity_cost_id": playbook_activity_cost_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Playbook Cost Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param playbook_activity_cost_id [Integer] The ID of the Playbook cost entry.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activity_costs-invoice_attachment
    def replace(playbook_activity_cost_id:, file:)
      @transport.request(:patch, "/v1/events/playbook_activity_costs/invoice_attachment", retries: :safe, form: { "playbook_activity_cost_id": playbook_activity_cost_id, "file": file })
    end

    # Remove Playbook Cost Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param playbook_activity_cost_id [Integer] The ID of the Playbook cost entry.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activity_costs-invoice_attachment
    def delete(playbook_activity_cost_id)
      @transport.request(:delete, "/v1/events/playbook_activity_costs/invoice_attachment", retries: :safe, query: { "playbook_activity_cost_id": playbook_activity_cost_id })
    end
  end

  # Calls for events misc expenses credits invoice.
  class EventsMiscExpensesCreditsInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Misc. Expense / Credit Invoice Attachment.
    #
    # @param misc_expense_credit_id [Integer] The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-invoice_attachment-download
    def download(misc_expense_credit_id)
      @transport.request(:get, "/v1/events/misc_expenses_credits/invoice_attachment/download", retries: :safe, query: { "misc_expense_credit_id": misc_expense_credit_id }, binary: true)
    end

    # Add Misc. Expense / Credit Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param misc_expense_credit_id [Integer] The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-invoice_attachment
    def upload(misc_expense_credit_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/misc_expenses_credits/invoice_attachment", retries: :safe_with_idempotency_key, form: { "misc_expense_credit_id": misc_expense_credit_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Misc. Expense / Credit Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param misc_expense_credit_id [Integer] The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=100#patch-v1-events-misc_expenses_credits-invoice_attachment
    def replace(misc_expense_credit_id:, file:)
      @transport.request(:patch, "/v1/events/misc_expenses_credits/invoice_attachment", retries: :safe, form: { "misc_expense_credit_id": misc_expense_credit_id, "file": file })
    end

    # Remove Misc. Expense / Credit Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param misc_expense_credit_id [Integer] The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits-invoice_attachment
    def delete(misc_expense_credit_id)
      @transport.request(:delete, "/v1/events/misc_expenses_credits/invoice_attachment", retries: :safe, query: { "misc_expense_credit_id": misc_expense_credit_id })
    end
  end

  # Calls for events misc expenses credits attachments.
  class EventsMiscExpensesCreditsAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Misc. Expense / Credit General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param misc_expense_credit_id [Integer] The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments
    def list(misc_expense_credit_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/misc_expenses_credits/attachments", retries: :safe, query: { "misc_expense_credit_id": misc_expense_credit_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Misc. Expense / Credit General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param misc_expense_credit_id [Integer] The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments
    def list_all(misc_expense_credit_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(misc_expense_credit_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Misc. Expense / Credit General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param misc_expense_credit_id [Integer] The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-attachments
    def upload(misc_expense_credit_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/misc_expenses_credits/attachments", retries: :safe_with_idempotency_key, form: { "misc_expense_credit_id": misc_expense_credit_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove a Misc. Expense / Credit General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/misc_expenses_credits/attachments", retries: :safe, query: { "id": id })
    end

    # Download a Misc. Expense / Credit General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/misc_expenses_credits/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for assets storage locations capital assets.
  class AssetsStorageLocationsCapitalAssetsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Capital Assets at a Storage Location.
    #
    # Each record has these keys: workspace_id, id, asset_reservation_policy_id, exhibitday_url, internal_identifier, asset_type_id, make_or_model, asset_status_id, asset_status, description, name, default_storage_location_id, current_status, storage_location_name, returns_to_storage, storage_location_address_display_name, storage_area, pull_notes, status_message, in_progress_reservation_count, quantity_available_in_storage, status_message_expires, projected_future_balance, cost, current_storage_footprint, dimensions_length, projected_future_footprint, dimensions_width, dimensions_unit, dimensions_height, volume_unit, dimensions_notes, has_complete_dimensions, dimensions_packaged_length, dimensions_packaged_width, dimensions_packaged_height, dimensions_packaged_notes, weight, weight_notes, weight_packaged, weight_packaged_notes, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, asset_created_timestamp, weight_unit, tags, optional_accessories, custom_fields, images, reservations, record_revision.
    #
    # @param storage_location_id [Integer] The ID of the Storage Location you want to read.
    # @param filter_by_asset_id [Integer] The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
    # @param filter_by_asset_status_id [Integer] Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
    # @param filter_by_asset_tag [String] The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
    # @param filter_by_integration_metadata_field_1 [String] The value to match in integration metadata field 1.
    # @param filter_by_integration_metadata_field_2 [String] The value to match in integration metadata field 2.
    # @param filter_by_integration_metadata_field_3 [String] The value to match in integration metadata field 3.
    # @param filter_by_integration_metadata_field_4 [String] The value to match in integration metadata field 4.
    # @param filter_by_integration_metadata_field_5 [String] The value to match in integration metadata field 5.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of a visible Asset text or dropdown custom field in your workspace.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] The earliest reservation return date. Capital Assets only.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] The latest reservation return date. Capital Assets only.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param result_sort [String] Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
    # @param limit [Integer] Maximum number of Assets to return. Omit to return all remaining matches.
    # @param offset [Integer] Number of matching Assets to skip.
    # @param hydrate_reservations [Boolean] Set to `true` to include all reservations you can access for each full Asset result.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
    def list(storage_location_id, filter_by_asset_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_asset_tag: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_reservations: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/storage_locations/capital_assets", retries: :safe, query: { "storage_location_id": storage_location_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_asset_tag": filter_by_asset_tag, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "hydrate_reservations": hydrate_reservations }))
    end

    # Retrieve Capital Assets at a Storage Location. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: workspace_id, id, asset_reservation_policy_id, exhibitday_url, internal_identifier, asset_type_id, make_or_model, asset_status_id, asset_status, description, name, default_storage_location_id, current_status, storage_location_name, returns_to_storage, storage_location_address_display_name, storage_area, pull_notes, status_message, in_progress_reservation_count, quantity_available_in_storage, status_message_expires, projected_future_balance, cost, current_storage_footprint, dimensions_length, projected_future_footprint, dimensions_width, dimensions_unit, dimensions_height, volume_unit, dimensions_notes, has_complete_dimensions, dimensions_packaged_length, dimensions_packaged_width, dimensions_packaged_height, dimensions_packaged_notes, weight, weight_notes, weight_packaged, weight_packaged_notes, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, asset_created_timestamp, weight_unit, tags, optional_accessories, custom_fields, images, reservations, record_revision.
    #
    # @param storage_location_id [Integer] The ID of the Storage Location you want to read.
    # @param filter_by_asset_id [Integer] The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
    # @param filter_by_asset_status_id [Integer] Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
    # @param filter_by_asset_tag [String] The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
    # @param filter_by_integration_metadata_field_1 [String] The value to match in integration metadata field 1.
    # @param filter_by_integration_metadata_field_2 [String] The value to match in integration metadata field 2.
    # @param filter_by_integration_metadata_field_3 [String] The value to match in integration metadata field 3.
    # @param filter_by_integration_metadata_field_4 [String] The value to match in integration metadata field 4.
    # @param filter_by_integration_metadata_field_5 [String] The value to match in integration metadata field 5.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of a visible Asset text or dropdown custom field in your workspace.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] The earliest reservation return date. Capital Assets only.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] The latest reservation return date. Capital Assets only.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param result_sort [String] Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
    # @param hydrate_reservations [Boolean] Set to `true` to include all reservations you can access for each full Asset result.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
    def list_all(storage_location_id, filter_by_asset_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_asset_tag: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, hydrate_reservations: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(storage_location_id, filter_by_asset_id: filter_by_asset_id, filter_by_asset_status_id: filter_by_asset_status_id, filter_by_asset_name_contains_text: filter_by_asset_name_contains_text, filter_by_asset_tag: filter_by_asset_tag, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, filter_by_custom_field_value_setting_id: filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value: filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match: filter_by_custom_field_value_setting_match, filter_by_reservation_date_greater_than_or_equal_to: filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to: filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to: filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to: filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date: filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date: filter_by_reservation_overlaps_end_date, result_sort: result_sort, hydrate_reservations: hydrate_reservations, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Retrieve Capital Assets at a Storage Location (shorter records).
    #
    # Each record has these keys: id, exhibitday_url, asset_type_id, asset_status_id, asset_status, name, current_status, returns_to_storage, in_progress_reservation_count, quantity_available_in_storage, projected_future_balance, current_storage_footprint, projected_future_footprint, dimensions_unit, volume_unit, has_complete_dimensions.
    #
    # @param storage_location_id [Integer] The ID of the Storage Location you want to read.
    # @param filter_by_asset_id [Integer] The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
    # @param filter_by_asset_status_id [Integer] Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
    # @param filter_by_asset_tag [String] The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
    # @param filter_by_integration_metadata_field_1 [String] The value to match in integration metadata field 1.
    # @param filter_by_integration_metadata_field_2 [String] The value to match in integration metadata field 2.
    # @param filter_by_integration_metadata_field_3 [String] The value to match in integration metadata field 3.
    # @param filter_by_integration_metadata_field_4 [String] The value to match in integration metadata field 4.
    # @param filter_by_integration_metadata_field_5 [String] The value to match in integration metadata field 5.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of a visible Asset text or dropdown custom field in your workspace.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] The earliest reservation return date. Capital Assets only.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] The latest reservation return date. Capital Assets only.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param result_sort [String] Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
    # @param limit [Integer] Maximum number of Assets to return. Omit to return all remaining matches.
    # @param offset [Integer] Number of matching Assets to skip.
    # @param hydrate_reservations [Boolean] Set to `true` to include all reservations you can access for each full Asset result.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
    def list_lites(storage_location_id, filter_by_asset_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_asset_tag: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_reservations: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/storage_locations/capital_assets", retries: :safe, query: { "storage_location_id": storage_location_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_asset_tag": filter_by_asset_tag, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "hydrate_reservations": hydrate_reservations, "$return_asset_lites": true }))
    end

    # Retrieve Capital Assets at a Storage Location (shorter records). Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, asset_type_id, asset_status_id, asset_status, name, current_status, returns_to_storage, in_progress_reservation_count, quantity_available_in_storage, projected_future_balance, current_storage_footprint, projected_future_footprint, dimensions_unit, volume_unit, has_complete_dimensions.
    #
    # @param storage_location_id [Integer] The ID of the Storage Location you want to read.
    # @param filter_by_asset_id [Integer] The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
    # @param filter_by_asset_status_id [Integer] Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
    # @param filter_by_asset_tag [String] The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
    # @param filter_by_integration_metadata_field_1 [String] The value to match in integration metadata field 1.
    # @param filter_by_integration_metadata_field_2 [String] The value to match in integration metadata field 2.
    # @param filter_by_integration_metadata_field_3 [String] The value to match in integration metadata field 3.
    # @param filter_by_integration_metadata_field_4 [String] The value to match in integration metadata field 4.
    # @param filter_by_integration_metadata_field_5 [String] The value to match in integration metadata field 5.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of a visible Asset text or dropdown custom field in your workspace.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] The earliest reservation return date. Capital Assets only.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] The latest reservation return date. Capital Assets only.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param result_sort [String] Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
    # @param hydrate_reservations [Boolean] Set to `true` to include all reservations you can access for each full Asset result.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
    def list_all_lites(storage_location_id, filter_by_asset_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_asset_tag: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, hydrate_reservations: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list_lites(storage_location_id, filter_by_asset_id: filter_by_asset_id, filter_by_asset_status_id: filter_by_asset_status_id, filter_by_asset_name_contains_text: filter_by_asset_name_contains_text, filter_by_asset_tag: filter_by_asset_tag, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, filter_by_custom_field_value_setting_id: filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value: filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match: filter_by_custom_field_value_setting_match, filter_by_reservation_date_greater_than_or_equal_to: filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to: filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to: filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to: filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date: filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date: filter_by_reservation_overlaps_end_date, result_sort: result_sort, hydrate_reservations: hydrate_reservations, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for assets storage locations collateral transactions.
  class AssetsStorageLocationsCollateralTransactionsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Collateral Transactions at a Storage Location.
    #
    # Each record has these keys: id, asset_id, asset_name, asset_status_id, storage_location_id, storage_location_name, effective_date, return_date, quantity_adjustment, quantity, is_quantity_editable, inventory_balance_on_date, is_event_reservation, reservation_id, inventory_adjustment_id, event_id, event_name, notes, shipping_logistics_id, is_flagged, is_starred, is_checked, collateral_transaction_created_timestamp, exhibitday_url.
    #
    # @param storage_location_id [Integer] The ID of the Storage Location you want to read.
    # @param filter_by_asset_id [Integer] Only return transactions for this Collateral item.
    # @param filter_by_asset_status_id [Integer] Only return transactions for Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Only return transactions for Assets whose names contain this text.
    # @param filter_by_event_reservations_only [Boolean] Choose Event reservations or manual inventory changes.
    # @param filter_by_effective_date_greater_than_or_equal_to [String, Date] Only return transactions effective on or after this date.
    # @param filter_by_effective_date_smaller_than_or_equal_to [String, Date] Only return transactions effective on or before this date.
    # @param result_sort [String] Order transactions by effective date or ID. Omit for effective date descending. Date ties use ID in the same direction. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param limit [Integer] The maximum number of matching transactions to return.
    # @param offset [Integer] The number of matching transactions to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions
    def list(storage_location_id, filter_by_asset_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_event_reservations_only: NOT_GIVEN, filter_by_effective_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_effective_date_smaller_than_or_equal_to: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/storage_locations/collateral_transactions", retries: :safe, query: { "storage_location_id": storage_location_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_event_reservations_only": filter_by_event_reservations_only, "filter_by_effective_date_greater_than_or_equal_to": filter_by_effective_date_greater_than_or_equal_to, "filter_by_effective_date_smaller_than_or_equal_to": filter_by_effective_date_smaller_than_or_equal_to, "$result_sort": result_sort, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Collateral Transactions at a Storage Location. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, asset_id, asset_name, asset_status_id, storage_location_id, storage_location_name, effective_date, return_date, quantity_adjustment, quantity, is_quantity_editable, inventory_balance_on_date, is_event_reservation, reservation_id, inventory_adjustment_id, event_id, event_name, notes, shipping_logistics_id, is_flagged, is_starred, is_checked, collateral_transaction_created_timestamp, exhibitday_url.
    #
    # @param storage_location_id [Integer] The ID of the Storage Location you want to read.
    # @param filter_by_asset_id [Integer] Only return transactions for this Collateral item.
    # @param filter_by_asset_status_id [Integer] Only return transactions for Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Only return transactions for Assets whose names contain this text.
    # @param filter_by_event_reservations_only [Boolean] Choose Event reservations or manual inventory changes.
    # @param filter_by_effective_date_greater_than_or_equal_to [String, Date] Only return transactions effective on or after this date.
    # @param filter_by_effective_date_smaller_than_or_equal_to [String, Date] Only return transactions effective on or before this date.
    # @param result_sort [String] Order transactions by effective date or ID. Omit for effective date descending. Date ties use ID in the same direction. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions
    def list_all(storage_location_id, filter_by_asset_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_event_reservations_only: NOT_GIVEN, filter_by_effective_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_effective_date_smaller_than_or_equal_to: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(storage_location_id, filter_by_asset_id: filter_by_asset_id, filter_by_asset_status_id: filter_by_asset_status_id, filter_by_asset_name_contains_text: filter_by_asset_name_contains_text, filter_by_event_reservations_only: filter_by_event_reservations_only, filter_by_effective_date_greater_than_or_equal_to: filter_by_effective_date_greater_than_or_equal_to, filter_by_effective_date_smaller_than_or_equal_to: filter_by_effective_date_smaller_than_or_equal_to, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for assets storage locations logs.
  class AssetsStorageLocationsLogsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Storage Location's Logs.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param storage_location_id [Integer] The ID of the Storage Location whose history you want to read.
    # @param filter_by_actor_user_id [String] Only return entries written by this user.
    # @param filter_by_log_entry_contains_text [String] Only return entries containing this text.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Only return entries at or after this timestamp.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Only return entries at or before this timestamp.
    # @param filter_by_event_id [Integer] Only return entries filed under this Event ID in your workspace’s history.
    # @param filter_by_event_tab_id [Integer] Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param limit [Integer] The maximum number of matching entries to return.
    # @param offset [Integer] The number of matching entries to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-logs
    def list(storage_location_id, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/storage_locations/logs", retries: :safe, query: { "storage_location_id": storage_location_id, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type, "$result_sort": result_sort, "$limit": limit, "$offset": offset }))
    end

    # Retrieve a Storage Location's Logs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param storage_location_id [Integer] The ID of the Storage Location whose history you want to read.
    # @param filter_by_actor_user_id [String] Only return entries written by this user.
    # @param filter_by_log_entry_contains_text [String] Only return entries containing this text.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Only return entries at or after this timestamp.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Only return entries at or before this timestamp.
    # @param filter_by_event_id [Integer] Only return entries filed under this Event ID in your workspace’s history.
    # @param filter_by_event_tab_id [Integer] Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-logs
    def list_all(storage_location_id, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(storage_location_id, filter_by_actor_user_id: filter_by_actor_user_id, filter_by_log_entry_contains_text: filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to: filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to: filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id: filter_by_event_id, filter_by_event_tab_id: filter_by_event_tab_id, filter_by_context_type: filter_by_context_type, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for assets reservations attachments.
  class AssetsReservationsAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Asset Reservation General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param asset_type_id [Integer] The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities.
    # @param reservation_id [Integer] The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments
    def list(asset_type_id, reservation_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/reservations/attachments", retries: :safe, query: { "asset_type_id": asset_type_id, "reservation_id": reservation_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Asset Reservation General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param asset_type_id [Integer] The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities.
    # @param reservation_id [Integer] The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments
    def list_all(asset_type_id, reservation_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(asset_type_id, reservation_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Asset Reservation General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param asset_type_id [Integer] The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities.
    # @param reservation_id [Integer] The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-reservations-attachments
    def upload(asset_type_id:, reservation_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/assets/reservations/attachments", retries: :safe_with_idempotency_key, form: { "asset_type_id": asset_type_id, "reservation_id": reservation_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove an Asset Reservation General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#delete-v1-assets-reservations-attachments
    def delete(id)
      @transport.request(:delete, "/v1/assets/reservations/attachments", retries: :safe, query: { "id": id })
    end

    # Download an Asset Reservation General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments-download
    def download(id)
      @transport.request(:get, "/v1/assets/reservations/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for assets reservations logistical records.
  class AssetsReservationsLogisticalRecordsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Single Reservation Logistical Record by ID.
    #
    # Keys: id, asset_type_id, reservation_id, asset_id, record_type_id, record_type, record_date, description, logistical_record_created_by, logistical_record_created_timestamp.
    #
    # @param id [Integer] The ID of the Logistical Record you want to retrieve. It must belong to this reservation.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records-info
    def get(id)
      @transport.request(:get, "/v1/assets/reservation_logistical_records/info", retries: :safe, query: { "id": id })
    end

    # Retrieve Reservation Logistical Records.
    #
    # Each record has these keys: id, asset_type_id, reservation_id, asset_id, record_type_id, record_type, record_date, description, logistical_record_created_by, logistical_record_created_timestamp.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param reservation_id [Integer] The ID of the reservation for the selected Asset type.
    # @param filter_by_logistical_record_id [Integer] Only return the record with this ID on the selected reservation.
    # @param filter_by_record_type_id [Integer] Only return records with this Record Type ID.
    # @param filter_by_record_date_greater_than_or_equal_to [String, Date] Only return records dated on or after this date.
    # @param filter_by_record_date_smaller_than_or_equal_to [String, Date] Only return records dated on or before this date.
    # @param result_sort [String] Order records by record date, creation time or ID. Omit for record date ascending. Date and time ties use ID ascending. Unsupported values are refused.
    # @param limit [Integer] The maximum number of matching records to return.
    # @param offset [Integer] The number of matching records to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records
    def list(asset_type_id, reservation_id, filter_by_logistical_record_id: NOT_GIVEN, filter_by_record_type_id: NOT_GIVEN, filter_by_record_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_record_date_smaller_than_or_equal_to: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/reservation_logistical_records", retries: :safe, query: { "asset_type_id": asset_type_id, "reservation_id": reservation_id, "filter_by_logistical_record_id": filter_by_logistical_record_id, "filter_by_record_type_id": filter_by_record_type_id, "filter_by_record_date_greater_than_or_equal_to": filter_by_record_date_greater_than_or_equal_to, "filter_by_record_date_smaller_than_or_equal_to": filter_by_record_date_smaller_than_or_equal_to, "$result_sort": result_sort, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Reservation Logistical Records. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, asset_type_id, reservation_id, asset_id, record_type_id, record_type, record_date, description, logistical_record_created_by, logistical_record_created_timestamp.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param reservation_id [Integer] The ID of the reservation for the selected Asset type.
    # @param filter_by_logistical_record_id [Integer] Only return the record with this ID on the selected reservation.
    # @param filter_by_record_type_id [Integer] Only return records with this Record Type ID.
    # @param filter_by_record_date_greater_than_or_equal_to [String, Date] Only return records dated on or after this date.
    # @param filter_by_record_date_smaller_than_or_equal_to [String, Date] Only return records dated on or before this date.
    # @param result_sort [String] Order records by record date, creation time or ID. Omit for record date ascending. Date and time ties use ID ascending. Unsupported values are refused.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records
    def list_all(asset_type_id, reservation_id, filter_by_logistical_record_id: NOT_GIVEN, filter_by_record_type_id: NOT_GIVEN, filter_by_record_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_record_date_smaller_than_or_equal_to: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(asset_type_id, reservation_id, filter_by_logistical_record_id: filter_by_logistical_record_id, filter_by_record_type_id: filter_by_record_type_id, filter_by_record_date_greater_than_or_equal_to: filter_by_record_date_greater_than_or_equal_to, filter_by_record_date_smaller_than_or_equal_to: filter_by_record_date_smaller_than_or_equal_to, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Reservation Logistical Record.
    #
    # Keys: id, asset_type_id, reservation_id, asset_id, record_type_id, record_type, record_date, description, logistical_record_created_by, logistical_record_created_timestamp.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param reservation_id [Integer] The ID of the reservation for the selected Asset type.
    # @param record_type_id [Integer] The current Record Type ID for this Logistical Record.
    # @param record_date [String, Date] The date when this logistical action took place.
    # @param description [String] A short description of the Logistical Record.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#post-v1-assets-reservation_logistical_records
    def create(asset_type_id:, reservation_id:, record_type_id:, record_date:, description: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/assets/reservation_logistical_records", retries: :safe_with_idempotency_key, body: { "asset_type_id": asset_type_id, "reservation_id": reservation_id, "record_type_id": record_type_id, "record_date": record_date, "description": description }, idempotency_key: idempotency_key)
    end

    # Update a Reservation Logistical Record.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Logistical Record.
    # @param record_type_id [Integer] The current Record Type ID for this Logistical Record.
    # @param record_date [String, Date] The date when this logistical action took place.
    # @param description [String] A short description of the Logistical Record.
    # @param expected_revision [String] The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#patch-v1-assets-reservation_logistical_records
    def update(id:, record_type_id: NOT_GIVEN, record_date: NOT_GIVEN, description: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/assets/reservation_logistical_records", retries: :safe, body: { "id": id, "record_type_id": record_type_id, "record_date": record_date, "description": description, "expected_revision": expected_revision })
    end

    # Delete a Reservation Logistical Record.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Logistical Record.
    # @param expected_revision [String] The record_revision from the reservation's Info response. Include it to delete the record only if that reservation and its Logistical Records are unchanged since your read. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#delete-v1-assets-reservation_logistical_records
    def delete(id, expected_revision: NOT_GIVEN)
      @transport.request(:delete, "/v1/assets/reservation_logistical_records", retries: :safe, query: { "id": id, "expected_revision": expected_revision })
    end
  end

  # Calls for workspace settings users involvements.
  class WorkspaceSettingsUsersInvolvementsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a User's Event Involvements.
    #
    # Each record has these keys: involvements, event.
    #
    # @param user_id [String] The user id of the active user or Resource in this workspace. Use the value from /v1/workspace_settings/users and treat it as text.
    # @param filter_by_involvement [String] Only return Events where the member has this involvement. Leave it out to match any involvement. Use the exact lower-case value.
    # @param filter_by_event_date_category [String] Only include Events that have ended, or Events that are upcoming or in progress. Leave it out for both. This uses the full Event date range and your workspace time zone. Surrounding spaces and letter case are ignored. Sending JSON null is the same as leaving this filter out.
    # @param limit [Integer] The most matching records to return (a whole number of 1 or more). Leave it out to return all remaining matching records.
    # @param offset [Integer] How many matching records to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
    # @param result_sort [String] Sort by Event start date. If you omit this option, past Events sort newest first and other results sort oldest first. Event ID breaks ties in the same direction.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-involvements
    def list(user_id, filter_by_involvement: NOT_GIVEN, filter_by_event_date_category: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, result_sort: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/workspace_settings/users/involvements", retries: :safe, query: { "user_id": user_id, "filter_by_involvement": filter_by_involvement, "filter_by_event_date_category": filter_by_event_date_category, "$limit": limit, "$offset": offset, "$result_sort": result_sort }))
    end

    # Retrieve a User's Event Involvements. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: involvements, event.
    #
    # @param user_id [String] The user id of the active user or Resource in this workspace. Use the value from /v1/workspace_settings/users and treat it as text.
    # @param filter_by_involvement [String] Only return Events where the member has this involvement. Leave it out to match any involvement. Use the exact lower-case value.
    # @param filter_by_event_date_category [String] Only include Events that have ended, or Events that are upcoming or in progress. Leave it out for both. This uses the full Event date range and your workspace time zone. Surrounding spaces and letter case are ignored. Sending JSON null is the same as leaving this filter out.
    # @param result_sort [String] Sort by Event start date. If you omit this option, past Events sort newest first and other results sort oldest first. Event ID breaks ties in the same direction.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-involvements
    def list_all(user_id, filter_by_involvement: NOT_GIVEN, filter_by_event_date_category: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(user_id, filter_by_involvement: filter_by_involvement, filter_by_event_date_category: filter_by_event_date_category, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for workspace settings users logs.
  class WorkspaceSettingsUsersLogsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a User's Workspace Logs.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param user_id [String] The user id of the active workspace member whose authored entries you would like to retrieve. Treat it as text. Non-login Resources do not author this activity.
    # @param limit [Integer] The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries.
    # @param offset [Integer] How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param filter_by_actor_user_id [String] Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
    # @param filter_by_log_entry_contains_text [String] Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
    # @param filter_by_event_id [Integer] Only include entries filed under this Event id in your workspace history.
    # @param filter_by_event_tab_id [Integer] Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-logs
    def list(user_id, limit: NOT_GIVEN, offset: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/workspace_settings/users/logs", retries: :safe, query: { "user_id": user_id, "$limit": limit, "$offset": offset, "$result_sort": result_sort, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type }))
    end

    # Retrieve a User's Workspace Logs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param user_id [String] The user id of the active workspace member whose authored entries you would like to retrieve. Treat it as text. Non-login Resources do not author this activity.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param filter_by_actor_user_id [String] Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
    # @param filter_by_log_entry_contains_text [String] Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
    # @param filter_by_event_id [Integer] Only include entries filed under this Event id in your workspace history.
    # @param filter_by_event_tab_id [Integer] Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-logs
    def list_all(user_id, result_sort: NOT_GIVEN, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(user_id, result_sort: result_sort, filter_by_actor_user_id: filter_by_actor_user_id, filter_by_log_entry_contains_text: filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to: filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to: filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id: filter_by_event_id, filter_by_event_tab_id: filter_by_event_tab_id, filter_by_context_type: filter_by_context_type, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for workspace settings users invitations.
  class WorkspaceSettingsUsersInvitationsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Single Open Workspace Invitation by ID.
    #
    # Keys: id, email, status_id, status, workspace_role_id, workspace_role, invited_by, invitation_created_timestamp, invitation_accepted_timestamp, permission_denials, content_restrictions, send_invitation_email, record_revision.
    #
    # @param id [Integer] The invitation ID from the open invitation list, Info response or creation receipt.
    # @param include_record_revision [Boolean] Set to true to include record_revision. Use that value as expected_revision when revoking or re-sending this invitation.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/workspace_settings/users/invitations/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Open Workspace Invitations.
    #
    # Each record has these keys: id, email, status_id, status, workspace_role_id, workspace_role, invited_by, invitation_created_timestamp, invitation_accepted_timestamp.
    #
    # @param filter_by_status [String] Select one open status. Leave it out for both. Accepted means the person accepted the invitation but has not yet joined.
    # @param filter_by_email [String] Only include invitations sent to this email address, for example to check whether someone already has an open invitation before you invite them. The whole address must match; letter case, accents and surrounding spaces are ignored.
    # @param limit [Integer] The most invitations to return, as a positive whole number. Omit it for all remaining matching invitations.
    # @param offset [Integer] How many matching invitations to skip: 0 or more. The default is 0.
    # @param result_sort [String] Order invitations by their IDs. Omit for oldest first; request descending order for newest first. Unsupported choices are refused.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations
    def list(filter_by_status: NOT_GIVEN, filter_by_email: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, result_sort: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/workspace_settings/users/invitations", retries: :safe, query: { "filter_by_status": filter_by_status, "filter_by_email": filter_by_email, "$limit": limit, "$offset": offset, "$result_sort": result_sort }))
    end

    # Retrieve Open Workspace Invitations. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, email, status_id, status, workspace_role_id, workspace_role, invited_by, invitation_created_timestamp, invitation_accepted_timestamp.
    #
    # @param filter_by_status [String] Select one open status. Leave it out for both. Accepted means the person accepted the invitation but has not yet joined.
    # @param filter_by_email [String] Only include invitations sent to this email address, for example to check whether someone already has an open invitation before you invite them. The whole address must match; letter case, accents and surrounding spaces are ignored.
    # @param result_sort [String] Order invitations by their IDs. Omit for oldest first; request descending order for newest first. Unsupported choices are refused.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations
    def list_all(filter_by_status: NOT_GIVEN, filter_by_email: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_status: filter_by_status, filter_by_email: filter_by_email, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Invite a User to Your Workspace.
    #
    # Keys: id, email, status_id, status, workspace_role_id, workspace_role, invited_by, invitation_created_timestamp, invitation_accepted_timestamp, permission_denials, content_restrictions, send_invitation_email, record_revision.
    #
    # @param email [String] The email address of the person to invite.
    # @param workspace_role_id [Integer] Choose the intended workspace role. This choice is required.
    # @param send_invitation_email [Boolean] Whether to email the invitation right away and send the automatic reminder. Default: true. Set it to false to save the invitation without those emails. You can still send it whenever you choose with Resend, through the API or in the web app; that sends the email without changing this preference.
    # @param permission_denial_ids [Array<Integer>] Team Member or Guest only. A JSON array of the permission IDs to deny. Get the IDs, each role's defaults and the rules from GET /v1/references/permissions_and_content_restrictions. Omit it to use the role's defaults. [] denies nothing the role can choose
    # @param content_restrictions [Hash] Team Member or Guest only. An object with any of only_my_events, only_my_travel, only_my_playbook, only_my_activity and only_accessible_related_items, each true or false. Leave a setting out for false. only_my_events, only_my_travel and only_my_playbook also turn on only_my_activity. Keys: only_my_events, only_my_travel, only_my_playbook, only_my_activity, only_accessible_related_items.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#post-v1-workspace_settings-users-invitations
    def create(email:, workspace_role_id:, send_invitation_email: NOT_GIVEN, permission_denial_ids: NOT_GIVEN, content_restrictions: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/workspace_settings/users/invitations", retries: :safe_with_idempotency_key, body: { "email": email, "workspace_role_id": workspace_role_id, "send_invitation_email": send_invitation_email, "permission_denial_ids": permission_denial_ids, "content_restrictions": content_restrictions }, idempotency_key: idempotency_key)
    end

    # Revoke a Pending Workspace Invitation.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The invitation ID from the open invitation list, Info response or creation receipt.
    # @param expected_revision [String] The record_revision from this invitation's Info response. Include it to revoke only if its recipient, intended access, status and notification preference still match that read. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#delete-v1-workspace_settings-users-invitations
    def delete(id, expected_revision: NOT_GIVEN)
      @transport.request(:delete, "/v1/workspace_settings/users/invitations", retries: :safe, query: { "id": id, "expected_revision": expected_revision })
    end

    # Re-send a Workspace Invitation.
    #
    # Keys: id, email, status_id, status, workspace_role_id, workspace_role, invited_by, invitation_created_timestamp, invitation_accepted_timestamp, permission_denials, content_restrictions, send_invitation_email, record_revision.
    #
    # @param id [Integer] The invitation ID from the open invitation list, Info response or creation receipt.
    # @param expected_revision [String] The record_revision from this invitation's Info response. Include it to re-send the invitation only if its recipient, intended access, status and notification preference still match that read. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#post-v1-workspace_settings-users-invitations-resend
    def resend(id:, expected_revision: NOT_GIVEN)
      @transport.request(:post, "/v1/workspace_settings/users/invitations/resend", retries: :not_safe, body: { "id": id, "expected_revision": expected_revision })
    end
  end

  # Calls for events dates.
  class EventsDatesResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Event Dates and Hours.
    #
    # Each record has these keys: event_id, date_type_id, date_type, dates, record_revision.
    #
    # @param event_id [Integer] The ID of the Event whose dates you want to retrieve.
    # @param filter_by_date_type_id [Integer] The Dates and Hours group to retrieve. Omit or leave blank to return every group, including empty groups.
    # @param limit [Integer] The most Dates and Hours groups to return.
    # @param offset [Integer] How many matching groups to skip.
    # @param include_record_revision [Boolean] Set to true to include a record_revision on each returned group.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates
    def list(event_id, filter_by_date_type_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, include_record_revision: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/dates", retries: :safe, query: { "event_id": event_id, "filter_by_date_type_id": filter_by_date_type_id, "$limit": limit, "$offset": offset, "$include_record_revision": include_record_revision }))
    end

    # Retrieve Event Dates and Hours. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: event_id, date_type_id, date_type, dates, record_revision.
    #
    # @param event_id [Integer] The ID of the Event whose dates you want to retrieve.
    # @param filter_by_date_type_id [Integer] The Dates and Hours group to retrieve. Omit or leave blank to return every group, including empty groups.
    # @param include_record_revision [Boolean] Set to true to include a record_revision on each returned group.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates
    def list_all(event_id, filter_by_date_type_id: NOT_GIVEN, include_record_revision: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(event_id, filter_by_date_type_id: filter_by_date_type_id, include_record_revision: include_record_revision, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Update Event Dates and Hours.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param event_id [Integer] The ID of the Event whose dates you want to update.
    # @param date_type_id [Integer] The Dates and Hours group whose schedule is replaced. Other groups stay unchanged.
    # @param dates [Array<Hash>] The complete list of dates and hours to keep in this group. Keys: date, start_time, end_time, timezone, description.
    # @param expected_revision [String] The record_revision from your last read. Send it to avoid overwriting a later change.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-dates
    def update(event_id:, date_type_id:, dates: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/dates", retries: :safe, body: { "event_id": event_id, "date_type_id": date_type_id, "dates": dates, "expected_revision": expected_revision })
    end
  end

  # Calls for events binder.
  class EventsBinderResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Export an Event Binder.
    #
    # @param event_id [Integer] The ID of the Event whose Binder you want to download.
    # @param format [String] The document format. Leave it out to get a PDF. Word requires a plan that includes Event Binders. Values are not case-sensitive. A blank value is refused unless $ignore_params_with_empty_values is true.
    # @param include_cover_page [Boolean] Include the cover page.
    # @param include_info [Boolean] Include Event Information.
    # @param include_special_tab [Boolean] Include the workspace's Special tab.
    # @param include_booth [Boolean] Include the Booth section.
    # @param include_booth_costs [Boolean] Include permitted Booth cost and payment details.
    # @param include_booth_services [Boolean] Include Booth Services.
    # @param include_booth_services_costs [Boolean] Include permitted Booth Service cost and payment details.
    # @param include_staff [Boolean] Include Staff.
    # @param include_staff_costs [Boolean] Include permitted Staff cost and payment details.
    # @param include_travel [Boolean] Include Travel Reservations.
    # @param include_travel_costs [Boolean] Include permitted Travel cost and payment details.
    # @param include_asset_reservations [Boolean] Include Asset Reservations and their Optional Accessories.
    # @param include_giveaways [Boolean] Include Giveaways.
    # @param include_giveaways_costs [Boolean] Include permitted Giveaway cost and payment details.
    # @param include_shipments [Boolean] Include Shipments.
    # @param include_shipments_costs [Boolean] Include permitted Shipment cost and payment details.
    # @param include_sponsorships [Boolean] Include Sponsorships.
    # @param include_sponsorships_costs [Boolean] Include permitted Sponsorship cost and payment details.
    # @param include_tasks [Boolean] Include Tasks in the Event's section order.
    # @param include_playbook [Boolean] Include Playbook Activities.
    # @param include_playbook_costs [Boolean] Include permitted Playbook cost and payment details.
    # @param include_misc_expenses_credits [Boolean] Include Miscellaneous Expenses and Credits.
    # @param include_misc_expenses_credits_costs [Boolean] Include permitted Miscellaneous Expense and Credit amounts and payment details.
    # @param include_budget [Boolean] Include the Event Budget summary when available.
    # @param include_roi [Boolean] Include the Event's ROI summary when available.
    # @param include_roo [Boolean] Include the Event's Objectives and ROO summary when available.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-binder-export
    def export(event_id, format: NOT_GIVEN, include_cover_page: NOT_GIVEN, include_info: NOT_GIVEN, include_special_tab: NOT_GIVEN, include_booth: NOT_GIVEN, include_booth_costs: NOT_GIVEN, include_booth_services: NOT_GIVEN, include_booth_services_costs: NOT_GIVEN, include_staff: NOT_GIVEN, include_staff_costs: NOT_GIVEN, include_travel: NOT_GIVEN, include_travel_costs: NOT_GIVEN, include_asset_reservations: NOT_GIVEN, include_giveaways: NOT_GIVEN, include_giveaways_costs: NOT_GIVEN, include_shipments: NOT_GIVEN, include_shipments_costs: NOT_GIVEN, include_sponsorships: NOT_GIVEN, include_sponsorships_costs: NOT_GIVEN, include_tasks: NOT_GIVEN, include_playbook: NOT_GIVEN, include_playbook_costs: NOT_GIVEN, include_misc_expenses_credits: NOT_GIVEN, include_misc_expenses_credits_costs: NOT_GIVEN, include_budget: NOT_GIVEN, include_roi: NOT_GIVEN, include_roo: NOT_GIVEN)
      @transport.request(:get, "/v1/events/binder/export", retries: :safe, query: { "event_id": event_id, "format": format, "include_cover_page": include_cover_page, "include_info": include_info, "include_special_tab": include_special_tab, "include_booth": include_booth, "include_booth_costs": include_booth_costs, "include_booth_services": include_booth_services, "include_booth_services_costs": include_booth_services_costs, "include_staff": include_staff, "include_staff_costs": include_staff_costs, "include_travel": include_travel, "include_travel_costs": include_travel_costs, "include_asset_reservations": include_asset_reservations, "include_giveaways": include_giveaways, "include_giveaways_costs": include_giveaways_costs, "include_shipments": include_shipments, "include_shipments_costs": include_shipments_costs, "include_sponsorships": include_sponsorships, "include_sponsorships_costs": include_sponsorships_costs, "include_tasks": include_tasks, "include_playbook": include_playbook, "include_playbook_costs": include_playbook_costs, "include_misc_expenses_credits": include_misc_expenses_credits, "include_misc_expenses_credits_costs": include_misc_expenses_credits_costs, "include_budget": include_budget, "include_roi": include_roi, "include_roo": include_roo }, binary: true)
    end
  end

  # Calls for events attachments.
  class EventsAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve General File Attachments for an Event.
    #
    # Each record has these keys: id, filename, description, is_invoice, attachment_created_timestamp.
    #
    # @param event_id [Integer] The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace.
    # @param limit [Integer] The most files to return (a whole number of 1 or more). Leave this out to return all matching files.
    # @param offset [Integer] How many files to skip before the first result (a whole number of 0 or more). Use this with $limit to read the next page.
    # @param filter_by_is_invoice [Boolean] Send true to include only files marked as invoices, or false to include only the other general files. Omit this option or leave it blank to include both kinds. Files marked as invoices need financial access; without it they are left out before paging and counts.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments
    def list(event_id, limit: NOT_GIVEN, offset: NOT_GIVEN, filter_by_is_invoice: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/attachments", retries: :safe, query: { "event_id": event_id, "$limit": limit, "$offset": offset, "filter_by_is_invoice": filter_by_is_invoice }))
    end

    # Retrieve General File Attachments for an Event. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, description, is_invoice, attachment_created_timestamp.
    #
    # @param event_id [Integer] The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace.
    # @param filter_by_is_invoice [Boolean] Send true to include only files marked as invoices, or false to include only the other general files. Omit this option or leave it blank to include both kinds. Files marked as invoices need financial access; without it they are left out before paging and counts.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments
    def list_all(event_id, filter_by_is_invoice: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(event_id, filter_by_is_invoice: filter_by_is_invoice, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a General File Attachment to an Event.
    #
    # Each record has these keys: id, filename, description, is_invoice, attachment_created_timestamp.
    #
    # @param event_id [Integer] The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace.
    # @param file [Pathname, File, Array(String, String)] The file to attach. Send exactly one complete multipart/form-data part named file. The file size, extension and complete request limits shown here apply.
    # @param description [String] A description of this attachment, just like the required Description field in the Event's Attachments tab. Surrounding spaces are ignored. The description must contain 1 to 70 characters; a missing, blank or longer description is refused without adding a file.
    # @param is_invoice [Boolean] Send true to mark this file as an invoice, or false to upload it as an ordinary file. The default is false when omitted or blank. Current financial invoice access is required for an invoice file. This does not attach a file to any individual cost or change payment details.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-attachments
    def upload(event_id:, file:, description:, is_invoice: NOT_GIVEN, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/events/attachments", retries: :safe_with_idempotency_key, form: { "event_id": event_id, "file": file, "description": description, "is_invoice": is_invoice }, idempotency_key: idempotency_key))
    end

    # Remove a General File Attachment From an Event.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The id of the file, from an Event's Attachments tab list. The API finds the Event it belongs to. A file from another file field is not accepted.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-attachments
    def delete(id)
      @transport.request(:delete, "/v1/events/attachments", retries: :safe, query: { "id": id })
    end

    # Download an Event's General File Attachment.
    #
    # @param id [Integer] The id of the file, from an Event's Attachments tab list. The API finds the Event it belongs to. A file from another file field is not accepted.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments-download
    def download(id)
      @transport.request(:get, "/v1/events/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for events custom field files.
  class EventsCustomFieldFilesResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Custom File Attachments for an Event.
    #
    # Each record has these keys: field_name, field_label, is_hidden, file_attachment.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param limit [Integer] The most populated fields to return. Use a positive whole number; omit this parameter to return all readable matching fields.
    # @param offset [Integer] How many results to skip. The default is zero. Use a nonnegative whole number.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment
    def list(event_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/custom_fields/file_attachment", retries: :safe, query: { "event_id": event_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Custom File Attachments for an Event. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: field_name, field_label, is_hidden, file_attachment.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment
    def list_all(event_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(event_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Custom File Attachment to an Event.
    #
    # Keys: field_name, field_label, is_hidden, file_attachment.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param field_name [String] The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields.
    # @param file [Pathname, File, Array(String, String)] One complete multipart/form-data file part named file. The supported extensions, 25 MiB file limit and complete-request limit apply. A website link is not accepted.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-custom_fields-file_attachment
    def upload(event_id:, field_name:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/custom_fields/file_attachment", retries: :safe_with_idempotency_key, form: { "event_id": event_id, "field_name": field_name, "file": file }, idempotency_key: idempotency_key)
    end

    # Remove a Custom File Attachment From an Event.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param field_name [String] The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-custom_fields-file_attachment
    def delete(event_id, field_name)
      @transport.request(:delete, "/v1/events/custom_fields/file_attachment", retries: :safe, query: { "event_id": event_id, "field_name": field_name })
    end

    # Download a Custom File Attachment of an Event.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param field_name [String] The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment-download
    def download(event_id, field_name)
      @transport.request(:get, "/v1/events/custom_fields/file_attachment/download", retries: :safe, query: { "event_id": event_id, "field_name": field_name }, binary: true)
    end
  end

  # Calls for events information files.
  class EventsInformationFilesResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
    #
    # Keys: field_name, url, file_attachment.
    #
    # @param event_id [Integer] The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
    # @param field_name [String] The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-information-file_attachment
    def get(event_id, field_name)
      @transport.request(:get, "/v1/events/information/file_attachment", retries: :safe, query: { "event_id": event_id, "field_name": field_name })
    end

    # Add an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
    #
    # Keys: field_name, url, file_attachment.
    #
    # @param event_id [Integer] The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
    # @param field_name [String] The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.
    # @param file [Pathname, File, Array(String, String)] Send one complete file, or use url with no file part. The same supported file types and size limit as the Web app apply, including documents, images, email files and ZIP files; these fields are not limited to PDF and images. The full extension list and size limit are shown below.
    # @param url [String] An HTTP(S) link in multipart form data, with no file part. http:// is added if omitted. The link must fit within 2,000 characters. Use DELETE to clear the field; null or empty url is invalid here. The server does not open the link.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-information-file_attachment
    def upload(event_id:, field_name:, file: NOT_GIVEN, url: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/information/file_attachment", retries: :safe_with_idempotency_key, form: { "event_id": event_id, "field_name": field_name, "file": file, "url": url }, idempotency_key: idempotency_key)
    end

    # Replace an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
    #
    # Keys: field_name, url, file_attachment.
    #
    # @param event_id [Integer] The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
    # @param field_name [String] The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.
    # @param file [Pathname, File, Array(String, String)] Send one complete file, or use url with no file part. The same supported file types and size limit as the Web app apply, including documents, images, email files and ZIP files; these fields are not limited to PDF and images. The full extension list and size limit are shown below.
    # @param url [String] An HTTP(S) link in multipart form data, with no file part. http:// is added if omitted. The link must fit within 2,000 characters. Use DELETE to clear the field; null or empty url is invalid here. The server does not open the link.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-information-file_attachment
    def replace(event_id:, field_name:, file: NOT_GIVEN, url: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/information/file_attachment", retries: :safe, form: { "event_id": event_id, "field_name": field_name, "file": file, "url": url })
    end

    # Remove an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param event_id [Integer] The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
    # @param field_name [String] The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-information-file_attachment
    def delete(event_id, field_name)
      @transport.request(:delete, "/v1/events/information/file_attachment", retries: :safe, query: { "event_id": event_id, "field_name": field_name })
    end

    # Download an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
    #
    # @param event_id [Integer] The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
    # @param field_name [String] The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-information-file_attachment-download
    def download(event_id, field_name)
      @transport.request(:get, "/v1/events/information/file_attachment/download", retries: :safe, query: { "event_id": event_id, "field_name": field_name }, binary: true)
    end
  end

  # Calls for events booth invoice.
  class EventsBoothInvoiceResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Download Booth Reservation Invoice Attachment.
    #
    # @param event_id [Integer] The ID of the Event.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-booth-invoice_attachment-download
    def download(event_id)
      @transport.request(:get, "/v1/events/booth/invoice_attachment/download", retries: :safe, query: { "event_id": event_id }, binary: true)
    end

    # Add Booth Reservation Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-booth-invoice_attachment
    def upload(event_id:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/events/booth/invoice_attachment", retries: :safe_with_idempotency_key, form: { "event_id": event_id, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace Booth Reservation Invoice Attachment.
    #
    # Keys: invoice_attachment.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param file [Pathname, File, Array(String, String)] The Invoice Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-booth-invoice_attachment
    def replace(event_id:, file:)
      @transport.request(:patch, "/v1/events/booth/invoice_attachment", retries: :safe, form: { "event_id": event_id, "file": file })
    end

    # Remove Booth Reservation Invoice Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param event_id [Integer] The ID of the Event.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-booth-invoice_attachment
    def delete(event_id)
      @transport.request(:delete, "/v1/events/booth/invoice_attachment", retries: :safe, query: { "event_id": event_id })
    end
  end

  # Calls for events booth services.
  class EventsBoothServicesResource
    # @return [EventsBoothServicesInvoiceResource]
    attr_reader :invoice

    # @return [EventsBoothServicesAttachmentsResource]
    attr_reader :attachments

    # @api private
    def initialize(transport)
      @transport = transport
      @invoice = EventsBoothServicesInvoiceResource.new(transport)
      @attachments = EventsBoothServicesAttachmentsResource.new(transport)
    end

    # Retrieve a Single Booth Service by ID.
    #
    # Keys: id, exhibitday_url, event_id, event_name, booth_service_type_id, booth_service_type, acquisition_status_id, acquisition_status, description, notes, reserve_by_date, order_date, order_confirmation_number, vendor_name, vendor_point_of_contact, vendor_phone, vendor_email, vendor_website_url, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, related_items, audio_video, signage, flooring, floral, furniture, lead_retrieval, utility, material_handling, labor, meeting_space, catering, booth_structure, media, refrigeration, record_revision.
    #
    # @param id [Integer] The ID of the Booth Service.
    # @param include_record_revision [Boolean] Whether to include record_revision in the response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/booth_services/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Booth Services.
    #
    # Each record has these keys: id, exhibitday_url, event_id, event_name, booth_service_type_id, booth_service_type, acquisition_status_id, acquisition_status, description, notes, reserve_by_date, order_date, order_confirmation_number, vendor_name, vendor_point_of_contact, vendor_phone, vendor_email, vendor_website_url, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, related_items, audio_video, signage, flooring, floral, furniture, lead_retrieval, utility, material_handling, labor, meeting_space, catering, booth_structure, media, refrigeration, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param limit [Integer] The most services to return, as a whole number of 1 or more. Omit it to return all remaining matching services.
    # @param offset [Integer] How many services to skip, as a whole number of 0 or more; 0 by default.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services
    def list(filter_by_event_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_related_items: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/booth_services", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items }))
    end

    # Retrieve Booth Services. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, event_id, event_name, booth_service_type_id, booth_service_type, acquisition_status_id, acquisition_status, description, notes, reserve_by_date, order_date, order_confirmation_number, vendor_name, vendor_point_of_contact, vendor_phone, vendor_email, vendor_website_url, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, related_items, audio_video, signage, flooring, floral, furniture, lead_retrieval, utility, material_handling, labor, meeting_space, catering, booth_structure, media, refrigeration, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services
    def list_all(filter_by_event_id: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, hydrate_related_items: hydrate_related_items, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Booth Service.
    #
    # Keys: id, exhibitday_url, event_id, event_name, booth_service_type_id, booth_service_type, acquisition_status_id, acquisition_status, description, notes, reserve_by_date, order_date, order_confirmation_number, vendor_name, vendor_point_of_contact, vendor_phone, vendor_email, vendor_website_url, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, related_items, audio_video, signage, flooring, floral, furniture, lead_retrieval, utility, material_handling, labor, meeting_space, catering, booth_structure, media, refrigeration, record_revision.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param booth_service_type_id [Integer] The type of Booth Service. Choose an ID from this supported set that is also present in the current GET /v1/references/booth_service_types lookup; use that lookup for the current names. The selected type determines which service-detail object and members apply. Required when adding a service.
    # @param acquisition_status_id [Integer] Whether the service still needs to be reserved. Required when adding a service; blank or null is refused as missing. Order date and confirmation number apply only to Already Reserved.
    # @param description [String] A description of this service.
    # @param notes [String] Notes about this Booth Service.
    # @param reserve_by_date [String] The date by which this service should be reserved or ordered.
    # @param order_date [String] The date the service was ordered.
    # @param order_confirmation_number [String] The order confirmation or reference number.
    # @param vendor_name [String] The service vendor's name.
    # @param vendor_point_of_contact [String] The vendor contact's name.
    # @param vendor_phone [String] The vendor contact's phone number.
    # @param vendor_email [String] The vendor contact's email address.
    # @param vendor_website_url [String] The vendor's website or portal link.
    # @param payment_status_id [Integer] The service's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The service payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the service payment.
    # @param audio_video [Hash] The service's audio video details. Keys: equipment_services_required, display_screen_requirements, audio_microphone_requirements, playback_source_requirements, mounting_placement_requirements, power_connectivity_requirements, setup_testing_requirements.
    # @param signage [Hash] The service's signage details. Keys: sign_graphic_type, quantity, dimensions, material_finish, placement_location, mounting_installation_requirements, artwork_specifications, artwork_due_date, artwork_status_id, delivery_installation_due_date.
    # @param flooring [Hash] The service's flooring details. Keys: flooring_type, color_finish, area_dimensions, padding_required, edge_transition_requirements, installation_requirements, removal_requirements.
    # @param floral [Hash] The service's floral details. Keys: arrangement_decor_type, quantity, color_theme, placement, container_planter_requirements, refresh_maintenance_requirements, removal_pickup_requirements.
    # @param furniture [Hash] The service's furniture details. Keys: furniture_items_required, dimensions_size, color_finish, placement_area, assembly_placement_requirements, return_pickup_requirements.
    # @param lead_retrieval [Hash] The service's lead retrieval details. Keys: provider_platform, device_license_type, number_of_devices_licenses, pickup_delivery_method, training_requirements, data_export_integration_requirements, return_required, return_deadline, return_drop_off_instructions, app_access_instructions.
    # @param utility [Hash] The service's utility details. Keys: quantity, service_location, installation_requirements, equipment_served, service_outlet_type, voltage, amperage, distribution_power_requirements, water_service_type, supply_required, drain_required, connection_type, number_of_connections, bandwidth_requirement, dedicated_connection_required, static_ip_required, public_ip_required, utility_requirements, supply_connection_requirements, drain_connection_requirements, pressure_flow_requirements, utility_type, twenty_four_hour_power_required, required_air_pressure, required_airflow, air_supply_requirements, service_power_rating, air_connection_size_type.
    # @param material_handling [Hash] The service's material handling details. Keys: material_freight_description, number_of_pieces, estimated_weight, freight_handling_classification, freight_routing_id, empty_container_storage_required, return_handling_required, special_equipment_handling_requirements, storage_retrieval_requirements.
    # @param labor [Hash] The service's labor details. Keys: scope_of_work, crew_size, estimated_labor_hours, work_area, skill_classification_requirements, tools_equipment_requirements, special_instructions, work_phase_id, booth_components_materials, specialty_discipline, required_credentials, forklift_type_capacity, operator_included, lift_material_description, pickup_placement_requirements, service_frequency, transportation_type, people_materials_transported, vehicle_capacity_requirements, pickup_drop_off_requirements, security_service_type, access_coverage_requirements, role_function, skills_qualifications, language_requirements, dress_uniform_requirements, training_briefing_requirements, rigging_scope, suspended_item_structure, number_of_rigging_points, height, motor_hoist_requirements, engineering_drawing_required, drawing_due_date, approval_status_id, cleaning_services_required, forklift_service_hours, heaviest_load_weight, total_suspended_weight.
    # @param meeting_space [Hash] The service's meeting space details. Keys: room_space_name, capacity, room_setup_seating_arrangement, access_credential_requirements, signage_requirements, other_space_requirements, room_space_location, av_included, internet_included, catering_included, included_services_amenities_details.
    # @param catering [Hash] The service's catering details. Keys: service_meal_period, food_beverage_menu_requirements, expected_guest_count, service_style, dietary_allergy_requirements, serving_supplies_requirements, equipment_requirements, utility_requirements, service_area_placement, replenishment_service_requirements, service_staff_requirements.
    # @param booth_structure [Hash] The service's booth structure details. Keys: exhibit_structure_type_id, booth_size_footprint, structure_components, configuration_layout_requirements, height_structural_requirements, graphics_included, flooring_included, furniture_included, included_components_services, drawing_rendering_required, drawing_rendering_due_date, drawing_rendering_approval_status_id, other_structure_requirements, installation_dismantle_coverage_id.
    # @param media [Hash] The service's media details. Keys: coverage_type_id, coverage_scope_requirements, shot_list_key_moments, estimated_coverage_hours, deliverables, editing_post_production_requirements, delivery_format_resolution, delivery_due_date, usage_licensing_requirements, special_instructions.
    # @param refrigeration [Hash] The service's refrigeration details. Keys: equipment_items_required, capacity_dimension_requirements, temperature_requirements, power_requirements, water_drain_requirements, placement_installation_requirements, delivery_pickup_requirements, return_cleaning_requirements.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services
    def create(event_id:, booth_service_type_id:, acquisition_status_id:, description: NOT_GIVEN, notes: NOT_GIVEN, reserve_by_date: NOT_GIVEN, order_date: NOT_GIVEN, order_confirmation_number: NOT_GIVEN, vendor_name: NOT_GIVEN, vendor_point_of_contact: NOT_GIVEN, vendor_phone: NOT_GIVEN, vendor_email: NOT_GIVEN, vendor_website_url: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, audio_video: NOT_GIVEN, signage: NOT_GIVEN, flooring: NOT_GIVEN, floral: NOT_GIVEN, furniture: NOT_GIVEN, lead_retrieval: NOT_GIVEN, utility: NOT_GIVEN, material_handling: NOT_GIVEN, labor: NOT_GIVEN, meeting_space: NOT_GIVEN, catering: NOT_GIVEN, booth_structure: NOT_GIVEN, media: NOT_GIVEN, refrigeration: NOT_GIVEN, cost: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/booth_services", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "booth_service_type_id": booth_service_type_id, "acquisition_status_id": acquisition_status_id, "description": description, "notes": notes, "reserve_by_date": reserve_by_date, "order_date": order_date, "order_confirmation_number": order_confirmation_number, "vendor_name": vendor_name, "vendor_point_of_contact": vendor_point_of_contact, "vendor_phone": vendor_phone, "vendor_email": vendor_email, "vendor_website_url": vendor_website_url, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "audio_video": audio_video, "signage": signage, "flooring": flooring, "floral": floral, "furniture": furniture, "lead_retrieval": lead_retrieval, "utility": utility, "material_handling": material_handling, "labor": labor, "meeting_space": meeting_space, "catering": catering, "booth_structure": booth_structure, "media": media, "refrigeration": refrigeration, "cost": cost }, idempotency_key: idempotency_key)
    end

    # Update a Booth Service.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Booth Service.
    # @param booth_service_type_id [Integer] The type of Booth Service. Choose an ID from this supported set that is also present in the current GET /v1/references/booth_service_types lookup; use that lookup for the current names. The selected type determines which service-detail object and members apply. Omit or leave blank to keep it; `null` cannot clear it.
    # @param acquisition_status_id [Integer] Whether the service still needs to be reserved. Omit or leave blank to keep it; null cannot clear it. Choosing Need to Reserve clears the order date and confirmation number.
    # @param description [String] A description of this service.
    # @param notes [String] Notes about this Booth Service.
    # @param reserve_by_date [String] The date by which this service should be reserved or ordered.
    # @param order_date [String] The date the service was ordered.
    # @param order_confirmation_number [String] The order confirmation or reference number.
    # @param vendor_name [String] The service vendor's name.
    # @param vendor_point_of_contact [String] The vendor contact's name.
    # @param vendor_phone [String] The vendor contact's phone number.
    # @param vendor_email [String] The vendor contact's email address.
    # @param vendor_website_url [String] The vendor's website or portal link.
    # @param payment_status_id [Integer] The service's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The service payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the service payment.
    # @param audio_video [Hash] The service's audio video details. Keys: equipment_services_required, display_screen_requirements, audio_microphone_requirements, playback_source_requirements, mounting_placement_requirements, power_connectivity_requirements, setup_testing_requirements.
    # @param signage [Hash] The service's signage details. Keys: sign_graphic_type, quantity, dimensions, material_finish, placement_location, mounting_installation_requirements, artwork_specifications, artwork_due_date, artwork_status_id, delivery_installation_due_date.
    # @param flooring [Hash] The service's flooring details. Keys: flooring_type, color_finish, area_dimensions, padding_required, edge_transition_requirements, installation_requirements, removal_requirements.
    # @param floral [Hash] The service's floral details. Keys: arrangement_decor_type, quantity, color_theme, placement, container_planter_requirements, refresh_maintenance_requirements, removal_pickup_requirements.
    # @param furniture [Hash] The service's furniture details. Keys: furniture_items_required, dimensions_size, color_finish, placement_area, assembly_placement_requirements, return_pickup_requirements.
    # @param lead_retrieval [Hash] The service's lead retrieval details. Keys: provider_platform, device_license_type, number_of_devices_licenses, pickup_delivery_method, training_requirements, data_export_integration_requirements, return_required, return_deadline, return_drop_off_instructions, app_access_instructions.
    # @param utility [Hash] The service's utility details. Keys: quantity, service_location, installation_requirements, equipment_served, service_outlet_type, voltage, amperage, distribution_power_requirements, water_service_type, supply_required, drain_required, connection_type, number_of_connections, bandwidth_requirement, dedicated_connection_required, static_ip_required, public_ip_required, utility_requirements, supply_connection_requirements, drain_connection_requirements, pressure_flow_requirements, utility_type, twenty_four_hour_power_required, required_air_pressure, required_airflow, air_supply_requirements, service_power_rating, air_connection_size_type.
    # @param material_handling [Hash] The service's material handling details. Keys: material_freight_description, number_of_pieces, estimated_weight, freight_handling_classification, freight_routing_id, empty_container_storage_required, return_handling_required, special_equipment_handling_requirements, storage_retrieval_requirements.
    # @param labor [Hash] The service's labor details. Keys: scope_of_work, crew_size, estimated_labor_hours, work_area, skill_classification_requirements, tools_equipment_requirements, special_instructions, work_phase_id, booth_components_materials, specialty_discipline, required_credentials, forklift_type_capacity, operator_included, lift_material_description, pickup_placement_requirements, service_frequency, transportation_type, people_materials_transported, vehicle_capacity_requirements, pickup_drop_off_requirements, security_service_type, access_coverage_requirements, role_function, skills_qualifications, language_requirements, dress_uniform_requirements, training_briefing_requirements, rigging_scope, suspended_item_structure, number_of_rigging_points, height, motor_hoist_requirements, engineering_drawing_required, drawing_due_date, approval_status_id, cleaning_services_required, forklift_service_hours, heaviest_load_weight, total_suspended_weight.
    # @param meeting_space [Hash] The service's meeting space details. Keys: room_space_name, capacity, room_setup_seating_arrangement, access_credential_requirements, signage_requirements, other_space_requirements, room_space_location, av_included, internet_included, catering_included, included_services_amenities_details.
    # @param catering [Hash] The service's catering details. Keys: service_meal_period, food_beverage_menu_requirements, expected_guest_count, service_style, dietary_allergy_requirements, serving_supplies_requirements, equipment_requirements, utility_requirements, service_area_placement, replenishment_service_requirements, service_staff_requirements.
    # @param booth_structure [Hash] The service's booth structure details. Keys: exhibit_structure_type_id, booth_size_footprint, structure_components, configuration_layout_requirements, height_structural_requirements, graphics_included, flooring_included, furniture_included, included_components_services, drawing_rendering_required, drawing_rendering_due_date, drawing_rendering_approval_status_id, other_structure_requirements, installation_dismantle_coverage_id.
    # @param media [Hash] The service's media details. Keys: coverage_type_id, coverage_scope_requirements, shot_list_key_moments, estimated_coverage_hours, deliverables, editing_post_production_requirements, delivery_format_resolution, delivery_due_date, usage_licensing_requirements, special_instructions.
    # @param refrigeration [Hash] The service's refrigeration details. Keys: equipment_items_required, capacity_dimension_requirements, temperature_requirements, power_requirements, water_drain_requirements, placement_installation_requirements, delivery_pickup_requirements, return_cleaning_requirements.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param expected_revision [String] The record_revision from an earlier read of this Booth Service.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#patch-v1-events-booth_services
    def update(id:, booth_service_type_id: NOT_GIVEN, acquisition_status_id: NOT_GIVEN, description: NOT_GIVEN, notes: NOT_GIVEN, reserve_by_date: NOT_GIVEN, order_date: NOT_GIVEN, order_confirmation_number: NOT_GIVEN, vendor_name: NOT_GIVEN, vendor_point_of_contact: NOT_GIVEN, vendor_phone: NOT_GIVEN, vendor_email: NOT_GIVEN, vendor_website_url: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, audio_video: NOT_GIVEN, signage: NOT_GIVEN, flooring: NOT_GIVEN, floral: NOT_GIVEN, furniture: NOT_GIVEN, lead_retrieval: NOT_GIVEN, utility: NOT_GIVEN, material_handling: NOT_GIVEN, labor: NOT_GIVEN, meeting_space: NOT_GIVEN, catering: NOT_GIVEN, booth_structure: NOT_GIVEN, media: NOT_GIVEN, refrigeration: NOT_GIVEN, cost: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/booth_services", retries: :safe, body: { "id": id, "booth_service_type_id": booth_service_type_id, "acquisition_status_id": acquisition_status_id, "description": description, "notes": notes, "reserve_by_date": reserve_by_date, "order_date": order_date, "order_confirmation_number": order_confirmation_number, "vendor_name": vendor_name, "vendor_point_of_contact": vendor_point_of_contact, "vendor_phone": vendor_phone, "vendor_email": vendor_email, "vendor_website_url": vendor_website_url, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "audio_video": audio_video, "signage": signage, "flooring": flooring, "floral": floral, "furniture": furniture, "lead_retrieval": lead_retrieval, "utility": utility, "material_handling": material_handling, "labor": labor, "meeting_space": meeting_space, "catering": catering, "booth_structure": booth_structure, "media": media, "refrigeration": refrigeration, "cost": cost, "expected_revision": expected_revision })
    end

    # Delete a Booth Service.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Booth Service.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services
    def delete(id)
      @transport.request(:delete, "/v1/events/booth_services", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events staff.
  class EventsStaffResource
    # @return [EventsStaffInvoiceResource]
    attr_reader :invoice

    # @return [EventsStaffAttachmentsResource]
    attr_reader :attachments

    # @api private
    def initialize(transport)
      @transport = transport
      @invoice = EventsStaffInvoiceResource.new(transport)
      @attachments = EventsStaffAttachmentsResource.new(transport)
    end

    # Retrieve a Single Attendee / Registration by ID.
    #
    # Keys: exhibitday_url, related_items, id, event_id, event_name, attendee, attendee_role_id, attendee_role, attendance_format_id, attendance_format, registration_type, registration_confirmation_number, registration_url, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, created_by, record_revision.
    #
    # @param id [Integer] The ID of the attendee / registration record.
    # @param include_record_revision [Boolean] Whether to include record_revision in the response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/staff/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Attendees / Registrations.
    #
    # Each record has these keys: exhibitday_url, related_items, id, event_id, event_name, attendee, attendee_role_id, attendee_role, attendance_format_id, attendance_format, registration_type, registration_confirmation_number, registration_url, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, created_by, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param filter_by_attendee_user_ids [Array<String>] Return entries assigned to any of these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no user filter. Duplicate IDs collapse.
    # @param limit [Integer] The most registrations to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead.
    # @param offset [Integer] How many matching registrations to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff
    def list(filter_by_event_id: NOT_GIVEN, filter_by_attendee_user_ids: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_related_items: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/staff", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_attendee_user_ids": filter_by_attendee_user_ids, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items }))
    end

    # Retrieve Attendees / Registrations. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: exhibitday_url, related_items, id, event_id, event_name, attendee, attendee_role_id, attendee_role, attendance_format_id, attendance_format, registration_type, registration_confirmation_number, registration_url, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, created_by, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param filter_by_attendee_user_ids [Array<String>] Return entries assigned to any of these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no user filter. Duplicate IDs collapse.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff
    def list_all(filter_by_event_id: NOT_GIVEN, filter_by_attendee_user_ids: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, filter_by_attendee_user_ids: filter_by_attendee_user_ids, hydrate_related_items: hydrate_related_items, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add an Attendee / Registration.
    #
    # Keys: exhibitday_url, related_items, id, event_id, event_name, attendee, attendee_role_id, attendee_role, attendance_format_id, attendance_format, registration_type, registration_confirmation_number, registration_url, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, created_by, record_revision.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param attendee_user_id [String] The person or resource assigned to this registration.
    # @param attendee_role_id [Integer] The assigned person's attendee role.
    # @param attendance_format_id [Integer] Whether the assigned person attends onsite or remotely. Null means Not Specified. For an assigned person, omission uses the workspace's default. An unassigned entry always has no attendance format; a value sent for one is ignored, and the response includes a warning saying so.
    # @param notes [String] Notes about this attendee or registration.
    # @param registration_url [String] The registration or ticket link.
    # @param registration_type [String] The registration or ticket type.
    # @param registration_confirmation_number [String] The registration confirmation or reference number.
    # @param payment_status_id [Integer] The registration's payment status. Omit or send null for N/A. A status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The registration payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the registration payment.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param notify_attendee [Boolean] Whether to send the usual assignment email to a newly assigned person.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff
    def create(event_id:, attendee_user_id: NOT_GIVEN, attendee_role_id: NOT_GIVEN, attendance_format_id: NOT_GIVEN, notes: NOT_GIVEN, registration_url: NOT_GIVEN, registration_type: NOT_GIVEN, registration_confirmation_number: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, cost: NOT_GIVEN, notify_attendee: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/staff", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "attendee_user_id": attendee_user_id, "attendee_role_id": attendee_role_id, "attendance_format_id": attendance_format_id, "notes": notes, "registration_url": registration_url, "registration_type": registration_type, "registration_confirmation_number": registration_confirmation_number, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "cost": cost, "notify_attendee": notify_attendee }, idempotency_key: idempotency_key)
    end

    # Update an Attendee / Registration.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the attendee / registration record.
    # @param attendee_user_id [String] The person or resource assigned to this registration.
    # @param attendee_role_id [Integer] The assigned person's attendee role.
    # @param attendance_format_id [Integer] Whether the assigned person attends onsite or remotely. Omit or leave blank to keep it; null means Not Specified. An unassigned entry always has no attendance format; a value sent for one is ignored, and the response includes a warning saying so.
    # @param notes [String] Notes about this attendee or registration.
    # @param registration_url [String] The registration or ticket link.
    # @param registration_type [String] The registration or ticket type.
    # @param registration_confirmation_number [String] The registration confirmation or reference number.
    # @param payment_status_id [Integer] The registration's payment status. Omit or leave blank to keep it; null cannot clear it. A status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The registration payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the registration payment.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param notify_attendee [Boolean] Whether to send the usual assignment email to a newly assigned person.
    # @param expected_revision [String] The record_revision from an earlier read of this registration.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#patch-v1-events-staff
    def update(id:, attendee_user_id: NOT_GIVEN, attendee_role_id: NOT_GIVEN, attendance_format_id: NOT_GIVEN, notes: NOT_GIVEN, registration_url: NOT_GIVEN, registration_type: NOT_GIVEN, registration_confirmation_number: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, cost: NOT_GIVEN, notify_attendee: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/staff", retries: :not_safe, body: { "id": id, "attendee_user_id": attendee_user_id, "attendee_role_id": attendee_role_id, "attendance_format_id": attendance_format_id, "notes": notes, "registration_url": registration_url, "registration_type": registration_type, "registration_confirmation_number": registration_confirmation_number, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "cost": cost, "notify_attendee": notify_attendee, "expected_revision": expected_revision })
    end

    # Delete an Attendee / Registration.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the attendee / registration record.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff
    def delete(id)
      @transport.request(:delete, "/v1/events/staff", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events travel reservations.
  class EventsTravelReservationsResource
    # @return [EventsTravelReservationsInvoiceResource]
    attr_reader :invoice

    # @return [EventsTravelReservationsAttachmentsResource]
    attr_reader :attachments

    # @api private
    def initialize(transport)
      @transport = transport
      @invoice = EventsTravelReservationsInvoiceResource.new(transport)
      @attachments = EventsTravelReservationsAttachmentsResource.new(transport)
    end

    # Retrieve a Single Travel Reservation by ID.
    #
    # Keys: id, exhibitday_url, event_id, event_name, reservation_type_id, booking_status_id, book_by_date, date_booked, booking_url, cancellation_instructions, vehicle_drop_off_location, reservation_number, origin_vendor_name, origin_flight_number, origin_reservation_item_info, origin_checkin_location, origin_checkin_date, origin_checkin_time, origin_reservation_details, origin_destination_location, origin_destination_date, origin_destination_time, origin_reservation_final_details, return_vendor_name, return_flight_number, return_reservation_item_info, return_checkin_location, return_checkin_date, return_checkin_time, return_reservation_details, return_destination_location, return_destination_date, return_destination_time, return_reservation_final_details, origin_vendor_address, notes, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, reservation_type, reservation_group, booking_status, payment_status, cost, tagged_users, created_by, related_items, record_revision.
    #
    # @param id [Integer] The ID of the Travel Reservation.
    # @param include_record_revision [Boolean] Whether to include record_revision in the response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/travel_reservations/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Travel Reservations.
    #
    # Each record has these keys: id, exhibitday_url, event_id, event_name, reservation_type_id, booking_status_id, book_by_date, date_booked, booking_url, cancellation_instructions, vehicle_drop_off_location, reservation_number, origin_vendor_name, origin_flight_number, origin_reservation_item_info, origin_checkin_location, origin_checkin_date, origin_checkin_time, origin_reservation_details, origin_destination_location, origin_destination_date, origin_destination_time, origin_reservation_final_details, return_vendor_name, return_flight_number, return_reservation_item_info, return_checkin_location, return_checkin_date, return_checkin_time, return_reservation_details, return_destination_location, return_destination_date, return_destination_time, return_reservation_final_details, origin_vendor_address, notes, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, reservation_type, reservation_group, booking_status, payment_status, cost, tagged_users, created_by, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param filter_by_tagged_user_ids [Array<String>] Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
    # @param filter_by_tagged_user_ids_match_type [String] How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
    # @param limit [Integer] The most Travel Reservations to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead.
    # @param offset [Integer] How many matching Travel Reservations to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations
    def list(filter_by_event_id: NOT_GIVEN, filter_by_tagged_user_ids: NOT_GIVEN, filter_by_tagged_user_ids_match_type: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_related_items: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/travel_reservations", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_tagged_user_ids": filter_by_tagged_user_ids, "filter_by_tagged_user_ids_match_type": filter_by_tagged_user_ids_match_type, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items }))
    end

    # Retrieve Travel Reservations. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, event_id, event_name, reservation_type_id, booking_status_id, book_by_date, date_booked, booking_url, cancellation_instructions, vehicle_drop_off_location, reservation_number, origin_vendor_name, origin_flight_number, origin_reservation_item_info, origin_checkin_location, origin_checkin_date, origin_checkin_time, origin_reservation_details, origin_destination_location, origin_destination_date, origin_destination_time, origin_reservation_final_details, return_vendor_name, return_flight_number, return_reservation_item_info, return_checkin_location, return_checkin_date, return_checkin_time, return_reservation_details, return_destination_location, return_destination_date, return_destination_time, return_reservation_final_details, origin_vendor_address, notes, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, reservation_type, reservation_group, booking_status, payment_status, cost, tagged_users, created_by, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param filter_by_tagged_user_ids [Array<String>] Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
    # @param filter_by_tagged_user_ids_match_type [String] How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations
    def list_all(filter_by_event_id: NOT_GIVEN, filter_by_tagged_user_ids: NOT_GIVEN, filter_by_tagged_user_ids_match_type: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, filter_by_tagged_user_ids: filter_by_tagged_user_ids, filter_by_tagged_user_ids_match_type: filter_by_tagged_user_ids_match_type, hydrate_related_items: hydrate_related_items, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Travel Reservation.
    #
    # Keys: id, exhibitday_url, event_id, event_name, reservation_type_id, booking_status_id, book_by_date, date_booked, booking_url, cancellation_instructions, vehicle_drop_off_location, reservation_number, origin_vendor_name, origin_flight_number, origin_reservation_item_info, origin_checkin_location, origin_checkin_date, origin_checkin_time, origin_reservation_details, origin_destination_location, origin_destination_date, origin_destination_time, origin_reservation_final_details, return_vendor_name, return_flight_number, return_reservation_item_info, return_checkin_location, return_checkin_date, return_checkin_time, return_reservation_details, return_destination_location, return_destination_date, return_destination_time, return_reservation_final_details, origin_vendor_address, notes, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, reservation_type, reservation_group, booking_status, payment_status, cost, tagged_users, created_by, related_items, record_revision.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param reservation_type_id [Integer] The transportation or lodging type. Required when adding a reservation. Choose a type currently returned by GET /v1/references/travel_reservation_types. The selected type determines which travel-detail fields apply; blank or null is refused as missing.
    # @param booking_status_id [Integer] The reservation's booking status. Omit or send null for Not Specified.
    # @param book_by_date [String] The date by which you want to book the reservation.
    # @param date_booked [String] The date the reservation was booked.
    # @param booking_url [String] A link to book or manage the reservation.
    # @param cancellation_instructions [String] Instructions for canceling the reservation.
    # @param vehicle_drop_off_location [String] The drop-off location for Automobile or Other Transportation.
    # @param reservation_number [String] The confirmation or reservation number.
    # @param origin_vendor_name [String] The outbound airline, transport operator, rental company or lodging name.
    # @param origin_flight_number [String] The outbound flight number.
    # @param origin_reservation_item_info [String] The outbound class or seat information, vehicle type or lodging room information.
    # @param origin_checkin_location [String] The outbound departure airport or station.
    # @param origin_checkin_date [String] The outbound departure, vehicle pickup or lodging check-in date.
    # @param origin_checkin_time [String] The local outbound departure, vehicle pickup or lodging check-in time.
    # @param origin_reservation_details [String] Outbound layover or connection information.
    # @param origin_destination_location [String] The outbound arrival airport or station.
    # @param origin_destination_date [String] The outbound arrival date.
    # @param origin_destination_time [String] The local outbound arrival time.
    # @param origin_reservation_final_details [String] Outbound arrival information, pickup notes or lodging check-in information.
    # @param return_vendor_name [String] The return airline or transport operator.
    # @param return_flight_number [String] The return flight number.
    # @param return_reservation_item_info [String] The return class, cabin or seat information.
    # @param return_checkin_location [String] The return departure airport or station.
    # @param return_checkin_date [String] The return departure, vehicle drop-off or lodging check-out date.
    # @param return_checkin_time [String] The local return departure, vehicle drop-off or lodging check-out time.
    # @param return_reservation_details [String] Return layover or connection information.
    # @param return_destination_location [String] The return arrival airport or station.
    # @param return_destination_date [String] The return arrival date.
    # @param return_destination_time [String] The local return arrival time.
    # @param return_reservation_final_details [String] Return arrival information, drop-off notes or lodging check-out information.
    # @param origin_vendor_address [String] The pickup or lodging address.
    # @param notes [String] Notes about this Travel Reservation.
    # @param payment_status_id [Integer] The reservation's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The reservation payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the reservation payment.
    # @param tagged_user_ids [Array<String>] The people associated with this reservation.
    # @param notify_tagged_users [Boolean] Whether to notify newly tagged people.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations
    def create(event_id:, reservation_type_id:, booking_status_id: NOT_GIVEN, book_by_date: NOT_GIVEN, date_booked: NOT_GIVEN, booking_url: NOT_GIVEN, cancellation_instructions: NOT_GIVEN, vehicle_drop_off_location: NOT_GIVEN, reservation_number: NOT_GIVEN, origin_vendor_name: NOT_GIVEN, origin_flight_number: NOT_GIVEN, origin_reservation_item_info: NOT_GIVEN, origin_checkin_location: NOT_GIVEN, origin_checkin_date: NOT_GIVEN, origin_checkin_time: NOT_GIVEN, origin_reservation_details: NOT_GIVEN, origin_destination_location: NOT_GIVEN, origin_destination_date: NOT_GIVEN, origin_destination_time: NOT_GIVEN, origin_reservation_final_details: NOT_GIVEN, return_vendor_name: NOT_GIVEN, return_flight_number: NOT_GIVEN, return_reservation_item_info: NOT_GIVEN, return_checkin_location: NOT_GIVEN, return_checkin_date: NOT_GIVEN, return_checkin_time: NOT_GIVEN, return_reservation_details: NOT_GIVEN, return_destination_location: NOT_GIVEN, return_destination_date: NOT_GIVEN, return_destination_time: NOT_GIVEN, return_reservation_final_details: NOT_GIVEN, origin_vendor_address: NOT_GIVEN, notes: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, tagged_user_ids: NOT_GIVEN, notify_tagged_users: NOT_GIVEN, cost: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/travel_reservations", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "reservation_type_id": reservation_type_id, "booking_status_id": booking_status_id, "book_by_date": book_by_date, "date_booked": date_booked, "booking_url": booking_url, "cancellation_instructions": cancellation_instructions, "vehicle_drop_off_location": vehicle_drop_off_location, "reservation_number": reservation_number, "origin_vendor_name": origin_vendor_name, "origin_flight_number": origin_flight_number, "origin_reservation_item_info": origin_reservation_item_info, "origin_checkin_location": origin_checkin_location, "origin_checkin_date": origin_checkin_date, "origin_checkin_time": origin_checkin_time, "origin_reservation_details": origin_reservation_details, "origin_destination_location": origin_destination_location, "origin_destination_date": origin_destination_date, "origin_destination_time": origin_destination_time, "origin_reservation_final_details": origin_reservation_final_details, "return_vendor_name": return_vendor_name, "return_flight_number": return_flight_number, "return_reservation_item_info": return_reservation_item_info, "return_checkin_location": return_checkin_location, "return_checkin_date": return_checkin_date, "return_checkin_time": return_checkin_time, "return_reservation_details": return_reservation_details, "return_destination_location": return_destination_location, "return_destination_date": return_destination_date, "return_destination_time": return_destination_time, "return_reservation_final_details": return_reservation_final_details, "origin_vendor_address": origin_vendor_address, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "cost": cost }, idempotency_key: idempotency_key)
    end

    # Update a Travel Reservation.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Travel Reservation.
    # @param reservation_type_id [Integer] The transportation or lodging type. Choose a type currently returned by GET /v1/references/travel_reservation_types. Omit or leave blank to keep it; null cannot clear it. Changing type clears details not used by the new type.
    # @param booking_status_id [Integer] The reservation's booking status. Omit or leave blank to keep it; null means Not Specified.
    # @param book_by_date [String] The date by which you want to book the reservation.
    # @param date_booked [String] The date the reservation was booked.
    # @param booking_url [String] A link to book or manage the reservation.
    # @param cancellation_instructions [String] Instructions for canceling the reservation.
    # @param vehicle_drop_off_location [String] The drop-off location for Automobile or Other Transportation.
    # @param reservation_number [String] The confirmation or reservation number.
    # @param origin_vendor_name [String] The outbound airline, transport operator, rental company or lodging name.
    # @param origin_flight_number [String] The outbound flight number.
    # @param origin_reservation_item_info [String] The outbound class or seat information, vehicle type or lodging room information.
    # @param origin_checkin_location [String] The outbound departure airport or station.
    # @param origin_checkin_date [String] The outbound departure, vehicle pickup or lodging check-in date.
    # @param origin_checkin_time [String] The local outbound departure, vehicle pickup or lodging check-in time.
    # @param origin_reservation_details [String] Outbound layover or connection information.
    # @param origin_destination_location [String] The outbound arrival airport or station.
    # @param origin_destination_date [String] The outbound arrival date.
    # @param origin_destination_time [String] The local outbound arrival time.
    # @param origin_reservation_final_details [String] Outbound arrival information, pickup notes or lodging check-in information.
    # @param return_vendor_name [String] The return airline or transport operator.
    # @param return_flight_number [String] The return flight number.
    # @param return_reservation_item_info [String] The return class, cabin or seat information.
    # @param return_checkin_location [String] The return departure airport or station.
    # @param return_checkin_date [String] The return departure, vehicle drop-off or lodging check-out date.
    # @param return_checkin_time [String] The local return departure, vehicle drop-off or lodging check-out time.
    # @param return_reservation_details [String] Return layover or connection information.
    # @param return_destination_location [String] The return arrival airport or station.
    # @param return_destination_date [String] The return arrival date.
    # @param return_destination_time [String] The local return arrival time.
    # @param return_reservation_final_details [String] Return arrival information, drop-off notes or lodging check-out information.
    # @param origin_vendor_address [String] The pickup or lodging address.
    # @param notes [String] Notes about this Travel Reservation.
    # @param payment_status_id [Integer] The reservation's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The reservation payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the reservation payment.
    # @param tagged_user_ids [Array<String>] The people associated with this reservation.
    # @param notify_tagged_users [Boolean] Whether to notify newly tagged people.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param expected_revision [String] The record_revision from an earlier read of this Travel Reservation.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#patch-v1-events-travel_reservations
    def update(id:, reservation_type_id: NOT_GIVEN, booking_status_id: NOT_GIVEN, book_by_date: NOT_GIVEN, date_booked: NOT_GIVEN, booking_url: NOT_GIVEN, cancellation_instructions: NOT_GIVEN, vehicle_drop_off_location: NOT_GIVEN, reservation_number: NOT_GIVEN, origin_vendor_name: NOT_GIVEN, origin_flight_number: NOT_GIVEN, origin_reservation_item_info: NOT_GIVEN, origin_checkin_location: NOT_GIVEN, origin_checkin_date: NOT_GIVEN, origin_checkin_time: NOT_GIVEN, origin_reservation_details: NOT_GIVEN, origin_destination_location: NOT_GIVEN, origin_destination_date: NOT_GIVEN, origin_destination_time: NOT_GIVEN, origin_reservation_final_details: NOT_GIVEN, return_vendor_name: NOT_GIVEN, return_flight_number: NOT_GIVEN, return_reservation_item_info: NOT_GIVEN, return_checkin_location: NOT_GIVEN, return_checkin_date: NOT_GIVEN, return_checkin_time: NOT_GIVEN, return_reservation_details: NOT_GIVEN, return_destination_location: NOT_GIVEN, return_destination_date: NOT_GIVEN, return_destination_time: NOT_GIVEN, return_reservation_final_details: NOT_GIVEN, origin_vendor_address: NOT_GIVEN, notes: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, tagged_user_ids: NOT_GIVEN, notify_tagged_users: NOT_GIVEN, cost: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/travel_reservations", retries: :not_safe, body: { "id": id, "reservation_type_id": reservation_type_id, "booking_status_id": booking_status_id, "book_by_date": book_by_date, "date_booked": date_booked, "booking_url": booking_url, "cancellation_instructions": cancellation_instructions, "vehicle_drop_off_location": vehicle_drop_off_location, "reservation_number": reservation_number, "origin_vendor_name": origin_vendor_name, "origin_flight_number": origin_flight_number, "origin_reservation_item_info": origin_reservation_item_info, "origin_checkin_location": origin_checkin_location, "origin_checkin_date": origin_checkin_date, "origin_checkin_time": origin_checkin_time, "origin_reservation_details": origin_reservation_details, "origin_destination_location": origin_destination_location, "origin_destination_date": origin_destination_date, "origin_destination_time": origin_destination_time, "origin_reservation_final_details": origin_reservation_final_details, "return_vendor_name": return_vendor_name, "return_flight_number": return_flight_number, "return_reservation_item_info": return_reservation_item_info, "return_checkin_location": return_checkin_location, "return_checkin_date": return_checkin_date, "return_checkin_time": return_checkin_time, "return_reservation_details": return_reservation_details, "return_destination_location": return_destination_location, "return_destination_date": return_destination_date, "return_destination_time": return_destination_time, "return_reservation_final_details": return_reservation_final_details, "origin_vendor_address": origin_vendor_address, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "cost": cost, "expected_revision": expected_revision })
    end

    # Delete a Travel Reservation.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Travel Reservation.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations
    def delete(id)
      @transport.request(:delete, "/v1/events/travel_reservations", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events giveaways.
  class EventsGiveawaysResource
    # @return [EventsGiveawaysInvoiceResource]
    attr_reader :invoice

    # @return [EventsGiveawaysAttachmentsResource]
    attr_reader :attachments

    # @api private
    def initialize(transport)
      @transport = transport
      @invoice = EventsGiveawaysInvoiceResource.new(transport)
      @attachments = EventsGiveawaysAttachmentsResource.new(transport)
    end

    # Retrieve a Single Giveaway by ID.
    #
    # Keys: id, exhibitday_url, event_id, event_name, name, item_source_id, acquisition_status_id, acquire_by_date, supplier_source, contact_name, contact_email, contact_phone, product_order_url, acquired_date, order_reference_number, planned_quantity, entry_method_id, entry_rules_url, selection_distribution_method_id, number_of_winners_recipients, must_be_present_to_win, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, notes, item_package_details, branding_customization, preparation_requirements, handling_storage_requirements, intended_use_recipients, eligibility_restrictions, fulfillment_instructions, results_follow_up, item_source, acquisition_status, entry_method, selection_distribution_method, payment_status, cost, related_items, record_revision.
    #
    # @param id [Integer] The ID of the Giveaway.
    # @param include_record_revision [Boolean] Whether to include record_revision in the response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/giveaways/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Giveaways.
    #
    # Each record has these keys: id, exhibitday_url, event_id, event_name, name, item_source_id, acquisition_status_id, acquire_by_date, supplier_source, contact_name, contact_email, contact_phone, product_order_url, acquired_date, order_reference_number, planned_quantity, entry_method_id, entry_rules_url, selection_distribution_method_id, number_of_winners_recipients, must_be_present_to_win, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, notes, item_package_details, branding_customization, preparation_requirements, handling_storage_requirements, intended_use_recipients, eligibility_restrictions, fulfillment_instructions, results_follow_up, item_source, acquisition_status, entry_method, selection_distribution_method, payment_status, cost, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param limit [Integer] The most Giveaways to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead.
    # @param offset [Integer] How many matching Giveaways to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways
    def list(filter_by_event_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_related_items: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/giveaways", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items }))
    end

    # Retrieve Giveaways. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, event_id, event_name, name, item_source_id, acquisition_status_id, acquire_by_date, supplier_source, contact_name, contact_email, contact_phone, product_order_url, acquired_date, order_reference_number, planned_quantity, entry_method_id, entry_rules_url, selection_distribution_method_id, number_of_winners_recipients, must_be_present_to_win, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, notes, item_package_details, branding_customization, preparation_requirements, handling_storage_requirements, intended_use_recipients, eligibility_restrictions, fulfillment_instructions, results_follow_up, item_source, acquisition_status, entry_method, selection_distribution_method, payment_status, cost, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways
    def list_all(filter_by_event_id: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, hydrate_related_items: hydrate_related_items, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Giveaway.
    #
    # Keys: id, exhibitday_url, event_id, event_name, name, item_source_id, acquisition_status_id, acquire_by_date, supplier_source, contact_name, contact_email, contact_phone, product_order_url, acquired_date, order_reference_number, planned_quantity, entry_method_id, entry_rules_url, selection_distribution_method_id, number_of_winners_recipients, must_be_present_to_win, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, notes, item_package_details, branding_customization, preparation_requirements, handling_storage_requirements, intended_use_recipients, eligibility_restrictions, fulfillment_instructions, results_follow_up, item_source, acquisition_status, entry_method, selection_distribution_method, payment_status, cost, related_items, record_revision.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param name [String] A name for the Giveaway, such as Welcome kits.
    # @param item_source_id [Integer] Where the giveaway items will come from. Omit to use From a Supplier / Vendor. See Choosing a source below for supplier fields and linked inventory.
    # @param acquisition_status_id [Integer] Whether the supplier items have been acquired. This applies only when Source includes a supplier. Omit for Need to Acquire. Null resets supplier items to Need to Acquire. Existing Inventory clears this status.
    # @param acquire_by_date [String] The deadline to purchase or secure the supplier items.
    # @param supplier_source [String] The supplier or source of purchased items.
    # @param contact_name [String] The supplier contact's name.
    # @param contact_email [String] The supplier contact's email address.
    # @param contact_phone [String] The supplier contact's phone number.
    # @param product_order_url [String] A link to order the items or manage the purchase.
    # @param acquired_date [String] The date the supplier purchase or arrangement was confirmed.
    # @param order_reference_number [String] The supplier's order or reference number.
    # @param planned_quantity [String] How many items or packages you plan to use.
    # @param entry_method_id [Integer] What someone needs to do to enter or qualify. Omit or send null for Not Specified.
    # @param entry_rules_url [String] A link to the giveaway's entry rules.
    # @param selection_distribution_method_id [Integer] How winners are chosen or the items are distributed. Omit or send null for Not Specified. See Distribution rules below.
    # @param number_of_winners_recipients [String] How many people will win or receive the giveaway.
    # @param must_be_present_to_win [Boolean] Whether a winner must be present when selected.
    # @param payment_status_id [Integer] The Giveaway's payment status. Omit for N/A. Choosing a status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The Giveaway payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the giveaway payment.
    # @param notes [String] General notes about this Giveaway.
    # @param item_package_details [String] What is included in each item or package.
    # @param branding_customization [String] How the items should be branded or customized.
    # @param preparation_requirements [String] What needs to be prepared before the giveaway.
    # @param handling_storage_requirements [String] How the items should be handled or stored.
    # @param intended_use_recipients [String] Who the giveaway is intended for and how they will use it.
    # @param eligibility_restrictions [String] Who is eligible to enter or receive the giveaway.
    # @param fulfillment_instructions [String] How the items should be delivered or handed out.
    # @param results_follow_up [String] Results to record and follow-up work after the giveaway.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways
    def create(event_id:, name:, item_source_id: NOT_GIVEN, acquisition_status_id: NOT_GIVEN, acquire_by_date: NOT_GIVEN, supplier_source: NOT_GIVEN, contact_name: NOT_GIVEN, contact_email: NOT_GIVEN, contact_phone: NOT_GIVEN, product_order_url: NOT_GIVEN, acquired_date: NOT_GIVEN, order_reference_number: NOT_GIVEN, planned_quantity: NOT_GIVEN, entry_method_id: NOT_GIVEN, entry_rules_url: NOT_GIVEN, selection_distribution_method_id: NOT_GIVEN, number_of_winners_recipients: NOT_GIVEN, must_be_present_to_win: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, notes: NOT_GIVEN, item_package_details: NOT_GIVEN, branding_customization: NOT_GIVEN, preparation_requirements: NOT_GIVEN, handling_storage_requirements: NOT_GIVEN, intended_use_recipients: NOT_GIVEN, eligibility_restrictions: NOT_GIVEN, fulfillment_instructions: NOT_GIVEN, results_follow_up: NOT_GIVEN, cost: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/giveaways", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "name": name, "item_source_id": item_source_id, "acquisition_status_id": acquisition_status_id, "acquire_by_date": acquire_by_date, "supplier_source": supplier_source, "contact_name": contact_name, "contact_email": contact_email, "contact_phone": contact_phone, "product_order_url": product_order_url, "acquired_date": acquired_date, "order_reference_number": order_reference_number, "planned_quantity": planned_quantity, "entry_method_id": entry_method_id, "entry_rules_url": entry_rules_url, "selection_distribution_method_id": selection_distribution_method_id, "number_of_winners_recipients": number_of_winners_recipients, "must_be_present_to_win": must_be_present_to_win, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "notes": notes, "item_package_details": item_package_details, "branding_customization": branding_customization, "preparation_requirements": preparation_requirements, "handling_storage_requirements": handling_storage_requirements, "intended_use_recipients": intended_use_recipients, "eligibility_restrictions": eligibility_restrictions, "fulfillment_instructions": fulfillment_instructions, "results_follow_up": results_follow_up, "cost": cost }, idempotency_key: idempotency_key)
    end

    # Update a Giveaway.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Giveaway.
    # @param name [String] A name for the Giveaway, such as Welcome kits.
    # @param item_source_id [Integer] Where the giveaway items will come from. Omit or leave blank to keep it; null cannot clear it. Older unspecified Sources can remain unchanged. See Choosing a source below for supplier fields and linked inventory.
    # @param acquisition_status_id [Integer] Whether the supplier items have been acquired. This applies only when Source includes a supplier. Omit or leave blank to keep it unless its source group changes. Null resets supplier items to Need to Acquire. Existing Inventory clears this status.
    # @param acquire_by_date [String] The deadline to purchase or secure the supplier items.
    # @param supplier_source [String] The supplier or source of purchased items.
    # @param contact_name [String] The supplier contact's name.
    # @param contact_email [String] The supplier contact's email address.
    # @param contact_phone [String] The supplier contact's phone number.
    # @param product_order_url [String] A link to order the items or manage the purchase.
    # @param acquired_date [String] The date the supplier purchase or arrangement was confirmed.
    # @param order_reference_number [String] The supplier's order or reference number.
    # @param planned_quantity [String] How many items or packages you plan to use.
    # @param entry_method_id [Integer] What someone needs to do to enter or qualify. Null means Not Specified. Omit or leave blank to keep it.
    # @param entry_rules_url [String] A link to the giveaway's entry rules.
    # @param selection_distribution_method_id [Integer] How winners are chosen or the items are distributed. Null means Not Specified. Omit or leave blank to keep it. See Distribution rules below.
    # @param number_of_winners_recipients [String] How many people will win or receive the giveaway.
    # @param must_be_present_to_win [Boolean] Whether a winner must be present when selected.
    # @param payment_status_id [Integer] The Giveaway's payment status. Omit or leave blank to keep it; null resets it to N/A. Choosing a status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The Giveaway payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the giveaway payment.
    # @param notes [String] General notes about this Giveaway.
    # @param item_package_details [String] What is included in each item or package.
    # @param branding_customization [String] How the items should be branded or customized.
    # @param preparation_requirements [String] What needs to be prepared before the giveaway.
    # @param handling_storage_requirements [String] How the items should be handled or stored.
    # @param intended_use_recipients [String] Who the giveaway is intended for and how they will use it.
    # @param eligibility_restrictions [String] Who is eligible to enter or receive the giveaway.
    # @param fulfillment_instructions [String] How the items should be delivered or handed out.
    # @param results_follow_up [String] Results to record and follow-up work after the giveaway.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param expected_revision [String] The record_revision from an earlier read of this Giveaway.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#patch-v1-events-giveaways
    def update(id:, name: NOT_GIVEN, item_source_id: NOT_GIVEN, acquisition_status_id: NOT_GIVEN, acquire_by_date: NOT_GIVEN, supplier_source: NOT_GIVEN, contact_name: NOT_GIVEN, contact_email: NOT_GIVEN, contact_phone: NOT_GIVEN, product_order_url: NOT_GIVEN, acquired_date: NOT_GIVEN, order_reference_number: NOT_GIVEN, planned_quantity: NOT_GIVEN, entry_method_id: NOT_GIVEN, entry_rules_url: NOT_GIVEN, selection_distribution_method_id: NOT_GIVEN, number_of_winners_recipients: NOT_GIVEN, must_be_present_to_win: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, notes: NOT_GIVEN, item_package_details: NOT_GIVEN, branding_customization: NOT_GIVEN, preparation_requirements: NOT_GIVEN, handling_storage_requirements: NOT_GIVEN, intended_use_recipients: NOT_GIVEN, eligibility_restrictions: NOT_GIVEN, fulfillment_instructions: NOT_GIVEN, results_follow_up: NOT_GIVEN, cost: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/giveaways", retries: :safe, body: { "id": id, "name": name, "item_source_id": item_source_id, "acquisition_status_id": acquisition_status_id, "acquire_by_date": acquire_by_date, "supplier_source": supplier_source, "contact_name": contact_name, "contact_email": contact_email, "contact_phone": contact_phone, "product_order_url": product_order_url, "acquired_date": acquired_date, "order_reference_number": order_reference_number, "planned_quantity": planned_quantity, "entry_method_id": entry_method_id, "entry_rules_url": entry_rules_url, "selection_distribution_method_id": selection_distribution_method_id, "number_of_winners_recipients": number_of_winners_recipients, "must_be_present_to_win": must_be_present_to_win, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "notes": notes, "item_package_details": item_package_details, "branding_customization": branding_customization, "preparation_requirements": preparation_requirements, "handling_storage_requirements": handling_storage_requirements, "intended_use_recipients": intended_use_recipients, "eligibility_restrictions": eligibility_restrictions, "fulfillment_instructions": fulfillment_instructions, "results_follow_up": results_follow_up, "cost": cost, "expected_revision": expected_revision })
    end

    # Delete a Giveaway.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Giveaway.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways
    def delete(id)
      @transport.request(:delete, "/v1/events/giveaways", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events shipments.
  class EventsShipmentsResource
    # @return [EventsShipmentsInvoiceResource]
    attr_reader :invoice

    # @return [EventsShipmentsAttachmentsResource]
    attr_reader :attachments

    # @api private
    def initialize(transport)
      @transport = transport
      @invoice = EventsShipmentsInvoiceResource.new(transport)
      @attachments = EventsShipmentsAttachmentsResource.new(transport)
    end

    # Retrieve a Single Shipment by ID.
    #
    # Keys: exhibitday_url, related_items, id, event_id, event_name, carrier, tracking_url, shipment_status, payment_status, dimensions_unit, weight_unit, components, cost, name, tracking_number, carrier_id, other_carrier_name, pickup_date, delivery_date, pickup_location, delivery_location, notes, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, shipment_status_id, service_level, shipment_reference_number, pickup_contact_name, pickup_contact_email, pickup_contact_phone, pickup_instructions, delivery_contact_name, delivery_contact_email, delivery_contact_phone, delivery_instructions, packing_handling_requirements, received_by, delivery_exception_notes, record_revision.
    #
    # @param id [Integer] The ID of the Shipment.
    # @param include_record_revision [Boolean] Whether to include record_revision in the response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/shipments/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Shipments.
    #
    # Each record has these keys: exhibitday_url, related_items, id, event_id, event_name, carrier, tracking_url, shipment_status, payment_status, dimensions_unit, weight_unit, components, cost, name, tracking_number, carrier_id, other_carrier_name, pickup_date, delivery_date, pickup_location, delivery_location, notes, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, shipment_status_id, service_level, shipment_reference_number, pickup_contact_name, pickup_contact_email, pickup_contact_phone, pickup_instructions, delivery_contact_name, delivery_contact_email, delivery_contact_phone, delivery_instructions, packing_handling_requirements, received_by, delivery_exception_notes, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param limit [Integer] The most Shipments to return, as a whole number of 1 or more. Omit it to return all remaining matching Shipments.
    # @param offset [Integer] How many Shipments to skip, as a whole number of 0 or more; 0 by default.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments
    def list(filter_by_event_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_related_items: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/shipments", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items }))
    end

    # Retrieve Shipments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: exhibitday_url, related_items, id, event_id, event_name, carrier, tracking_url, shipment_status, payment_status, dimensions_unit, weight_unit, components, cost, name, tracking_number, carrier_id, other_carrier_name, pickup_date, delivery_date, pickup_location, delivery_location, notes, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, shipment_status_id, service_level, shipment_reference_number, pickup_contact_name, pickup_contact_email, pickup_contact_phone, pickup_instructions, delivery_contact_name, delivery_contact_email, delivery_contact_phone, delivery_instructions, packing_handling_requirements, received_by, delivery_exception_notes, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments
    def list_all(filter_by_event_id: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, hydrate_related_items: hydrate_related_items, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Shipment.
    #
    # Keys: exhibitday_url, related_items, id, event_id, event_name, carrier, tracking_url, shipment_status, payment_status, dimensions_unit, weight_unit, components, cost, name, tracking_number, carrier_id, other_carrier_name, pickup_date, delivery_date, pickup_location, delivery_location, notes, payment_status_id, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, shipment_status_id, service_level, shipment_reference_number, pickup_contact_name, pickup_contact_email, pickup_contact_phone, pickup_instructions, delivery_contact_name, delivery_contact_email, delivery_contact_phone, delivery_instructions, packing_handling_requirements, received_by, delivery_exception_notes, record_revision.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param name [String] A name describing what is being sent.
    # @param tracking_number [String] The carrier's tracking number for the Shipment.
    # @param carrier_id [Integer] The carrier handling the Shipment.
    # @param other_carrier_name [String] The carrier's name when carrier_id is Other (1).
    # @param pickup_date [String] The planned or recorded pickup date.
    # @param delivery_date [String] The planned or recorded delivery date.
    # @param pickup_location [String] Where the Shipment will be picked up.
    # @param delivery_location [String] Where the Shipment should be delivered.
    # @param notes [String] General notes about this Shipment.
    # @param payment_status_id [Integer] The Shipment's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The Shipment payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the Shipment payment.
    # @param shipment_status_id [Integer] The Shipment's current status. Omit or send null for Not Specified. Pickup/delivery dates, costs and tracking do not automatically change this status.
    # @param service_level [String] The carrier service or delivery speed, such as overnight.
    # @param shipment_reference_number [String] Your reference number for the Shipment.
    # @param pickup_contact_name [String] The name of the person arranging pickup.
    # @param pickup_contact_email [String] The pickup contact's email address.
    # @param pickup_contact_phone [String] The pickup contact's phone number.
    # @param pickup_instructions [String] Instructions for collecting the Shipment.
    # @param delivery_contact_name [String] The name of the person receiving delivery.
    # @param delivery_contact_email [String] The delivery contact's email address.
    # @param delivery_contact_phone [String] The delivery contact's phone number.
    # @param delivery_instructions [String] Instructions for delivering the Shipment.
    # @param packing_handling_requirements [String] Packing, handling, temperature, equipment or documentation requirements.
    # @param received_by [String] The name of the person who received the Shipment.
    # @param delivery_exception_notes [String] Problems or exceptions to record about the delivery.
    # @param components [Array<Hash>] The complete list of Shipment Components: the individual packages or pieces that make up your shipment. Keys: id, component_type_id, description, tracking_number, dimensions_length, dimensions_width, dimensions_height, weight.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments
    def create(event_id:, name:, tracking_number: NOT_GIVEN, carrier_id: NOT_GIVEN, other_carrier_name: NOT_GIVEN, pickup_date: NOT_GIVEN, delivery_date: NOT_GIVEN, pickup_location: NOT_GIVEN, delivery_location: NOT_GIVEN, notes: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, shipment_status_id: NOT_GIVEN, service_level: NOT_GIVEN, shipment_reference_number: NOT_GIVEN, pickup_contact_name: NOT_GIVEN, pickup_contact_email: NOT_GIVEN, pickup_contact_phone: NOT_GIVEN, pickup_instructions: NOT_GIVEN, delivery_contact_name: NOT_GIVEN, delivery_contact_email: NOT_GIVEN, delivery_contact_phone: NOT_GIVEN, delivery_instructions: NOT_GIVEN, packing_handling_requirements: NOT_GIVEN, received_by: NOT_GIVEN, delivery_exception_notes: NOT_GIVEN, components: NOT_GIVEN, cost: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/shipments", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "name": name, "tracking_number": tracking_number, "carrier_id": carrier_id, "other_carrier_name": other_carrier_name, "pickup_date": pickup_date, "delivery_date": delivery_date, "pickup_location": pickup_location, "delivery_location": delivery_location, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "shipment_status_id": shipment_status_id, "service_level": service_level, "shipment_reference_number": shipment_reference_number, "pickup_contact_name": pickup_contact_name, "pickup_contact_email": pickup_contact_email, "pickup_contact_phone": pickup_contact_phone, "pickup_instructions": pickup_instructions, "delivery_contact_name": delivery_contact_name, "delivery_contact_email": delivery_contact_email, "delivery_contact_phone": delivery_contact_phone, "delivery_instructions": delivery_instructions, "packing_handling_requirements": packing_handling_requirements, "received_by": received_by, "delivery_exception_notes": delivery_exception_notes, "components": components, "cost": cost }, idempotency_key: idempotency_key)
    end

    # Update a Shipment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Shipment.
    # @param name [String] A name describing what is being sent.
    # @param tracking_number [String] The carrier's tracking number for the Shipment.
    # @param carrier_id [Integer] The carrier handling the Shipment.
    # @param other_carrier_name [String] The carrier's name when carrier_id is Other (1).
    # @param pickup_date [String] The planned or recorded pickup date.
    # @param delivery_date [String] The planned or recorded delivery date.
    # @param pickup_location [String] Where the Shipment will be picked up.
    # @param delivery_location [String] Where the Shipment should be delivered.
    # @param notes [String] General notes about this Shipment.
    # @param payment_status_id [Integer] The Shipment's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date.
    # @param payment_due_date [String] The Shipment payment due date.
    # @param next_payment_due_date [String, Date] The next partial payment due date.
    # @param payment_notes [String] Notes about the Shipment payment.
    # @param shipment_status_id [Integer] The Shipment's current status. Omit or leave blank to keep it; null means Not Specified. Pickup/delivery dates, costs and tracking do not automatically change this status.
    # @param service_level [String] The carrier service or delivery speed, such as overnight.
    # @param shipment_reference_number [String] Your reference number for the Shipment.
    # @param pickup_contact_name [String] The name of the person arranging pickup.
    # @param pickup_contact_email [String] The pickup contact's email address.
    # @param pickup_contact_phone [String] The pickup contact's phone number.
    # @param pickup_instructions [String] Instructions for collecting the Shipment.
    # @param delivery_contact_name [String] The name of the person receiving delivery.
    # @param delivery_contact_email [String] The delivery contact's email address.
    # @param delivery_contact_phone [String] The delivery contact's phone number.
    # @param delivery_instructions [String] Instructions for delivering the Shipment.
    # @param packing_handling_requirements [String] Packing, handling, temperature, equipment or documentation requirements.
    # @param received_by [String] The name of the person who received the Shipment.
    # @param delivery_exception_notes [String] Problems or exceptions to record about the delivery.
    # @param components [Array<Hash>] The complete list of Shipment Components: the individual packages or pieces that make up your shipment. Keys: id, component_type_id, description, tracking_number, dimensions_length, dimensions_width, dimensions_height, weight.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param expected_revision [String] The record_revision from an earlier read of this Shipment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#patch-v1-events-shipments
    def update(id:, name: NOT_GIVEN, tracking_number: NOT_GIVEN, carrier_id: NOT_GIVEN, other_carrier_name: NOT_GIVEN, pickup_date: NOT_GIVEN, delivery_date: NOT_GIVEN, pickup_location: NOT_GIVEN, delivery_location: NOT_GIVEN, notes: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, shipment_status_id: NOT_GIVEN, service_level: NOT_GIVEN, shipment_reference_number: NOT_GIVEN, pickup_contact_name: NOT_GIVEN, pickup_contact_email: NOT_GIVEN, pickup_contact_phone: NOT_GIVEN, pickup_instructions: NOT_GIVEN, delivery_contact_name: NOT_GIVEN, delivery_contact_email: NOT_GIVEN, delivery_contact_phone: NOT_GIVEN, delivery_instructions: NOT_GIVEN, packing_handling_requirements: NOT_GIVEN, received_by: NOT_GIVEN, delivery_exception_notes: NOT_GIVEN, components: NOT_GIVEN, cost: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/shipments", retries: :safe, body: { "id": id, "name": name, "tracking_number": tracking_number, "carrier_id": carrier_id, "other_carrier_name": other_carrier_name, "pickup_date": pickup_date, "delivery_date": delivery_date, "pickup_location": pickup_location, "delivery_location": delivery_location, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "shipment_status_id": shipment_status_id, "service_level": service_level, "shipment_reference_number": shipment_reference_number, "pickup_contact_name": pickup_contact_name, "pickup_contact_email": pickup_contact_email, "pickup_contact_phone": pickup_contact_phone, "pickup_instructions": pickup_instructions, "delivery_contact_name": delivery_contact_name, "delivery_contact_email": delivery_contact_email, "delivery_contact_phone": delivery_contact_phone, "delivery_instructions": delivery_instructions, "packing_handling_requirements": packing_handling_requirements, "received_by": received_by, "delivery_exception_notes": delivery_exception_notes, "components": components, "cost": cost, "expected_revision": expected_revision })
    end

    # Delete a Shipment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Shipment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments
    def delete(id)
      @transport.request(:delete, "/v1/events/shipments", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events sponsorships.
  class EventsSponsorshipsResource
    # @return [EventsSponsorshipsInvoiceResource]
    attr_reader :invoice

    # @return [EventsSponsorshipsAttachmentsResource]
    attr_reader :attachments

    # @api private
    def initialize(transport)
      @transport = transport
      @invoice = EventsSponsorshipsInvoiceResource.new(transport)
      @attachments = EventsSponsorshipsAttachmentsResource.new(transport)
    end

    # Retrieve a Single Sponsorship by ID.
    #
    # Keys: id, exhibitday_url, event_id, event_name, name, acquisition_status_id, acquisition_status, acquire_by_date, acquired_date, agreement_confirmation_number, organizer_provider, contact_name, contact_email, contact_phone, portal_url, benefits_inclusions, coverage_placement_details, conditions_restrictions, materials_contributions_required, submission_delivery_instructions, key_dates_deadlines, benefits_received_outstanding, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, related_items, record_revision.
    #
    # @param id [Integer] The ID of the Sponsorship. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response; you don't send the Event ID.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/sponsorships/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Sponsorships.
    #
    # Each record has these keys: id, exhibitday_url, event_id, event_name, name, acquisition_status_id, acquisition_status, acquire_by_date, acquired_date, agreement_confirmation_number, organizer_provider, contact_name, contact_email, contact_phone, portal_url, benefits_inclusions, coverage_placement_details, conditions_restrictions, materials_contributions_required, submission_delivery_instructions, key_dates_deadlines, benefits_received_outstanding, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param limit [Integer] The most Sponsorships to return (a whole number of 1 or more). Leave it out to return all remaining matching records.
    # @param offset [Integer] How many matching Sponsorships to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships
    def list(filter_by_event_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_related_items: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/sponsorships", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items }))
    end

    # Retrieve Sponsorships. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, event_id, event_name, name, acquisition_status_id, acquisition_status, acquire_by_date, acquired_date, agreement_confirmation_number, organizer_provider, contact_name, contact_email, contact_phone, portal_url, benefits_inclusions, coverage_placement_details, conditions_restrictions, materials_contributions_required, submission_delivery_instructions, key_dates_deadlines, benefits_received_outstanding, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships
    def list_all(filter_by_event_id: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, hydrate_related_items: hydrate_related_items, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Sponsorship.
    #
    # Keys: id, exhibitday_url, event_id, event_name, name, acquisition_status_id, acquisition_status, acquire_by_date, acquired_date, agreement_confirmation_number, organizer_provider, contact_name, contact_email, contact_phone, portal_url, benefits_inclusions, coverage_placement_details, conditions_restrictions, materials_contributions_required, submission_delivery_instructions, key_dates_deadlines, benefits_received_outstanding, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, related_items, record_revision.
    #
    # @param event_id [Integer] The id of the Event in your workspace to add the Sponsorship to.
    # @param name [String] The Sponsorship name, up to 300 characters. It can't be blank.
    # @param acquisition_status_id [Integer] Whether the Sponsorship still needs to be acquired. Optional when adding a Sponsorship: omitted, blank or null means Need to Acquire. Choosing Need to Acquire clears the acquisition date and agreement or confirmation number, while keeping financial details.
    # @param notes [String] Send plain text for notes; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param acquire_by_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status.
    # @param payment_status_id [Integer] The Sponsorship's payment status. Omit for N/A; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. Payment status can be recorded for either acquisition status.
    # @param payment_due_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status.
    # @param next_payment_due_date [String, Date] A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date.
    # @param payment_notes [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param acquired_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the acquisition status is Already Acquired (`acquisition_status_id=2`).
    # @param agreement_confirmation_number [String] The agreement or confirmation number, up to 200 characters. This applies only to Already Acquired (acquisition_status_id=2); otherwise it is cleared when the acquisition status, date or agreement information is supplied. On PATCH, an omitted or blank value keeps it; null clears it.
    # @param organizer_provider [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param contact_name [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param contact_email [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param contact_phone [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param portal_url [String] Up to 2000 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param benefits_inclusions [String] Send plain text for benefits inclusions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param coverage_placement_details [String] Send plain text for coverage placement details; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param conditions_restrictions [String] Send plain text for conditions restrictions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param materials_contributions_required [String] Send plain text for materials contributions required; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param submission_delivery_instructions [String] Send plain text for submission delivery instructions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param key_dates_deadlines [String] Send plain text for key dates deadlines; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param benefits_received_outstanding [String] Send plain text for benefits received outstanding; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships
    def create(event_id:, name:, acquisition_status_id: NOT_GIVEN, notes: NOT_GIVEN, acquire_by_date: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, acquired_date: NOT_GIVEN, agreement_confirmation_number: NOT_GIVEN, organizer_provider: NOT_GIVEN, contact_name: NOT_GIVEN, contact_email: NOT_GIVEN, contact_phone: NOT_GIVEN, portal_url: NOT_GIVEN, benefits_inclusions: NOT_GIVEN, coverage_placement_details: NOT_GIVEN, conditions_restrictions: NOT_GIVEN, materials_contributions_required: NOT_GIVEN, submission_delivery_instructions: NOT_GIVEN, key_dates_deadlines: NOT_GIVEN, benefits_received_outstanding: NOT_GIVEN, cost: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/sponsorships", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "name": name, "acquisition_status_id": acquisition_status_id, "notes": notes, "acquire_by_date": acquire_by_date, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "acquired_date": acquired_date, "agreement_confirmation_number": agreement_confirmation_number, "organizer_provider": organizer_provider, "contact_name": contact_name, "contact_email": contact_email, "contact_phone": contact_phone, "portal_url": portal_url, "benefits_inclusions": benefits_inclusions, "coverage_placement_details": coverage_placement_details, "conditions_restrictions": conditions_restrictions, "materials_contributions_required": materials_contributions_required, "submission_delivery_instructions": submission_delivery_instructions, "key_dates_deadlines": key_dates_deadlines, "benefits_received_outstanding": benefits_received_outstanding, "cost": cost }, idempotency_key: idempotency_key)
    end

    # Update a Sponsorship.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Sponsorship to update. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response.
    # @param name [String] The Sponsorship name, up to 300 characters. Omit or leave blank to keep the current name. The name can't be cleared.
    # @param acquisition_status_id [Integer] Whether the Sponsorship still needs to be acquired. Omit or leave blank to keep it; null is refused. Choosing Need to Acquire clears the acquisition date and agreement or confirmation number, while keeping financial details.
    # @param notes [String] Send plain text for notes; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param acquire_by_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status.
    # @param payment_status_id [Integer] The Sponsorship's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. Payment status can be recorded for either acquisition status.
    # @param payment_due_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status.
    # @param next_payment_due_date [String, Date] A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date.
    # @param payment_notes [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param acquired_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the acquisition status is Already Acquired (`acquisition_status_id=2`).
    # @param agreement_confirmation_number [String] The agreement or confirmation number, up to 200 characters. This applies only to Already Acquired (acquisition_status_id=2); otherwise it is cleared when the acquisition status, date or agreement information is supplied. On PATCH, an omitted or blank value keeps it; null clears it.
    # @param organizer_provider [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param contact_name [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param contact_email [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param contact_phone [String] Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param portal_url [String] Up to 2000 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
    # @param benefits_inclusions [String] Send plain text for benefits inclusions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param coverage_placement_details [String] Send plain text for coverage placement details; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param conditions_restrictions [String] Send plain text for conditions restrictions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param materials_contributions_required [String] Send plain text for materials contributions required; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param submission_delivery_instructions [String] Send plain text for submission delivery instructions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param key_dates_deadlines [String] Send plain text for key dates deadlines; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param benefits_received_outstanding [String] Send plain text for benefits received outstanding; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#patch-v1-events-sponsorships
    def update(id:, name: NOT_GIVEN, acquisition_status_id: NOT_GIVEN, notes: NOT_GIVEN, acquire_by_date: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, acquired_date: NOT_GIVEN, agreement_confirmation_number: NOT_GIVEN, organizer_provider: NOT_GIVEN, contact_name: NOT_GIVEN, contact_email: NOT_GIVEN, contact_phone: NOT_GIVEN, portal_url: NOT_GIVEN, benefits_inclusions: NOT_GIVEN, coverage_placement_details: NOT_GIVEN, conditions_restrictions: NOT_GIVEN, materials_contributions_required: NOT_GIVEN, submission_delivery_instructions: NOT_GIVEN, key_dates_deadlines: NOT_GIVEN, benefits_received_outstanding: NOT_GIVEN, cost: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/sponsorships", retries: :safe, body: { "id": id, "name": name, "acquisition_status_id": acquisition_status_id, "notes": notes, "acquire_by_date": acquire_by_date, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "acquired_date": acquired_date, "agreement_confirmation_number": agreement_confirmation_number, "organizer_provider": organizer_provider, "contact_name": contact_name, "contact_email": contact_email, "contact_phone": contact_phone, "portal_url": portal_url, "benefits_inclusions": benefits_inclusions, "coverage_placement_details": coverage_placement_details, "conditions_restrictions": conditions_restrictions, "materials_contributions_required": materials_contributions_required, "submission_delivery_instructions": submission_delivery_instructions, "key_dates_deadlines": key_dates_deadlines, "benefits_received_outstanding": benefits_received_outstanding, "cost": cost, "expected_revision": expected_revision })
    end

    # Delete a Sponsorship.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Sponsorship to delete. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships
    def delete(id)
      @transport.request(:delete, "/v1/events/sponsorships", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events playbook activities.
  class EventsPlaybookActivitiesResource
    # @return [EventsPlaybookActivitiesAttachmentsResource]
    attr_reader :attachments

    # @api private
    def initialize(transport)
      @transport = transport
      @attachments = EventsPlaybookActivitiesAttachmentsResource.new(transport)
    end

    # Retrieve a Single Playbook Activity by ID.
    #
    # Keys: exhibitday_url, related_items, id, event_id, event_name, title, description, activity_type_id, activity_status_id, our_role_id, day_type_id, day_number, is_all_day, start_time, end_time, timezone, location, tagged_users, created_by, booth_operations, meeting, presentation, networking, meal_break, registration, special_event, planning, record_revision.
    #
    # @param id [Integer] The ID of the Playbook activity.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/playbook_activities/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Playbook Activities.
    #
    # Each record has these keys: exhibitday_url, related_items, id, event_id, event_name, title, description, activity_type_id, activity_status_id, our_role_id, day_type_id, day_number, is_all_day, start_time, end_time, timezone, location, tagged_users, created_by, booth_operations, meeting, presentation, networking, meal_break, registration, special_event, planning, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param filter_by_tagged_user_ids [Array<String>] Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
    # @param filter_by_tagged_user_ids_match_type [String] How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
    # @param limit [Integer] The most records to return, as a positive whole number. Omit for all remaining records.
    # @param offset [Integer] How many records to skip: a whole number of 0 or more; 0 by default.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities
    def list(filter_by_event_id: NOT_GIVEN, filter_by_tagged_user_ids: NOT_GIVEN, filter_by_tagged_user_ids_match_type: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/playbook_activities", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_tagged_user_ids": filter_by_tagged_user_ids, "filter_by_tagged_user_ids_match_type": filter_by_tagged_user_ids_match_type, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Playbook Activities. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: exhibitday_url, related_items, id, event_id, event_name, title, description, activity_type_id, activity_status_id, our_role_id, day_type_id, day_number, is_all_day, start_time, end_time, timezone, location, tagged_users, created_by, booth_operations, meeting, presentation, networking, meal_break, registration, special_event, planning, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param filter_by_tagged_user_ids [Array<String>] Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
    # @param filter_by_tagged_user_ids_match_type [String] How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities
    def list_all(filter_by_event_id: NOT_GIVEN, filter_by_tagged_user_ids: NOT_GIVEN, filter_by_tagged_user_ids_match_type: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, filter_by_tagged_user_ids: filter_by_tagged_user_ids, filter_by_tagged_user_ids_match_type: filter_by_tagged_user_ids_match_type, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Playbook Activity.
    #
    # Keys: exhibitday_url, related_items, id, event_id, event_name, title, description, activity_type_id, activity_status_id, our_role_id, day_type_id, day_number, is_all_day, start_time, end_time, timezone, location, tagged_users, created_by, booth_operations, meeting, presentation, networking, meal_break, registration, special_event, planning, record_revision.
    #
    # @param event_id [Integer] The ID of the Event in your workspace.
    # @param title [String] A short title for the scheduled activity, up to 500 characters. This is required on create and cannot be cleared.
    # @param day_type_id [Integer] Where the scheduled day falls relative to the Event. Required when adding an activity; combine it with day_number and choose a day currently available in the Event's Playbook. All Pages is a display choice and cannot be saved.
    # @param day_number [Numeric] The positive day number within the selected day type. New activities and day changes must use a day available in this event's Playbook. An existing activity may keep its own older unresolved day while you edit other fields.
    # @param description [String] Accepts plain text; line breaks are retained. The saved text and its representation in the ExhibitDay editor must each fit within 30,000 characters, including formatting and encoded characters. Older text over the limit may be kept or shortened, but cannot grow.
    # @param location [String] The activity location, up to 200 characters.
    # @param timezone [String] The time-zone label displayed beside the activity's times, up to 20 characters. This does not convert the clock readings. All-day activities clear this label.
    # @param activity_type_id [Integer] Use an id from GET /v1/references/playbook_activity_types. The default on create is General — Other (1).
    # @param activity_status_id [Integer] Whether the activity is Confirmed (1), Tentative (2) or Canceled (3). The default on create is Confirmed. This is independent of proposal, registration and payment statuses.
    # @param our_role_id [Integer] Your team's role in the activity. The available choices depend on the activity type. Omit to use that type's default. A supplied role that does not apply, including null, becomes the type's default; types with no role store no role.
    # @param is_all_day [Boolean] Use true for an all-day activity, or false for a specific start and end time. The default on create is true. All-day activities have no start time, end time or time zone.
    # @param start_time [String] A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity.
    # @param end_time [String] A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity.
    # @param booth_operations [Hash] The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: area_or_station, required_headcount, team_staffing_requirements, on_site_contact_name, on_site_contact_phone, on_site_contact_email, materials_equipment, handoff_instructions, blocking_issue, inspection_result_id, inspection_scope_type, issues_deficiencies, corrective_action_follow_up, execution_status_id, staffing_status_id.
    # @param meeting [Hash] The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: meeting_format_id, organization, virtual_meeting_url, purpose, agenda, preparation_requirements, desired_outcome, actual_outcome, next_steps, follow_up_date, external_attendees.
    # @param presentation [Hash] The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: session_number, track, organizer, report_time, room_access_time, audience, expected_attendance, room_setup_id, session_abstract, learning_objectives, av_requirements, material_requirements, submission_deadline, rehearsal_required, speaker_preparation_notes, speakers_participants, submission_portal_url, report_location, recording_audio, recording_video, recording_livestream, recording_photography, qa_live_audience_questions, qa_moderated, qa_pre_submitted, submission_status_id, rehearsal_status_id, materials_due_date, session_format_id, session_join_url.
    # @param networking [Hash] The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: host_or_sponsor, preparation_requirements, rsvp_status_id, access_level_id, attendance_priority_id, internal_objective, invited_audience, dress_code_id, confirmation_number, guest_allowance, meeting_point, rsvp_registration_url, expected_attendance, team_meet_up_time, admission_registration_required, admission_ticket_required, admission_invitation_required, admission_credential_required, rsvp_registration_deadline.
    # @param meal_break [Hash] The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: purpose_id, host_or_sponsor, reservation_status_id, reservation_name, reservation_number, party_size, dietary_requirements, restaurant_contact_name, restaurant_contact_phone, seating_arrangement_id, guests_attendees, reservation_deadline.
    # @param registration [Hash] The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: credential_details, confirmation_number, required_documents_items, escalation_contact_name, escalation_contact_phone, escalation_contact_email, issue_notes, status_id.
    # @param special_event [Hash] The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: required_headcount, staffing_status_id, participant_registration_status_id, participant_waiver_status_id, organizer, ticket_confirmation_number, participation_instructions, attire_requirements, capacity_group_size, waiver_required, waiver_status_id, eligibility_restrictions, weather_dependent, contingency_plan, safety_instructions, emergency_contact_name, emergency_contact_phone, on_site_contact_name, on_site_contact_phone, on_site_contact_email, report_checkin_time, meeting_checkin_point, participants_guests, admission_registration_required, admission_ticket_required, admission_invitation_required, admission_credential_required, registration_status_id, registration_deadline, registration_url, waiver_deadline, preparation_requirements, floor_walk_exhibitors_areas, floor_walk_visit_focus.
    # @param planning [Hash] The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: notes, contacts.
    # @param tagged_user_ids [Array<String>] The full list of people tagged in this activity, as an array of unique user IDs from your workspace's active users and resources. Omit it to keep the current people; null or [] removes all tags. Existing tags keep their notification state.
    # @param notify_tagged_users [Boolean] Whether newly tagged people may receive the usual assignment email. Omit this option or leave it blank for true. Send false to suppress the new notifications from this request. Existing tags keep their notification state; this option does not resend or cancel earlier notifications.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activities
    def create(event_id:, title:, day_type_id:, day_number:, description: NOT_GIVEN, location: NOT_GIVEN, timezone: NOT_GIVEN, activity_type_id: NOT_GIVEN, activity_status_id: NOT_GIVEN, our_role_id: NOT_GIVEN, is_all_day: NOT_GIVEN, start_time: NOT_GIVEN, end_time: NOT_GIVEN, booth_operations: NOT_GIVEN, meeting: NOT_GIVEN, presentation: NOT_GIVEN, networking: NOT_GIVEN, meal_break: NOT_GIVEN, registration: NOT_GIVEN, special_event: NOT_GIVEN, planning: NOT_GIVEN, tagged_user_ids: NOT_GIVEN, notify_tagged_users: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/playbook_activities", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "title": title, "day_type_id": day_type_id, "day_number": day_number, "description": description, "location": location, "timezone": timezone, "activity_type_id": activity_type_id, "activity_status_id": activity_status_id, "our_role_id": our_role_id, "is_all_day": is_all_day, "start_time": start_time, "end_time": end_time, "booth_operations": booth_operations, "meeting": meeting, "presentation": presentation, "networking": networking, "meal_break": meal_break, "registration": registration, "special_event": special_event, "planning": planning, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users }, idempotency_key: idempotency_key)
    end

    # Update a Playbook Activity.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response.
    # @param title [String] A short title for the scheduled activity, up to 500 characters. This is required on create and cannot be cleared.
    # @param description [String] Accepts plain text; line breaks are retained. The saved text and its representation in the ExhibitDay editor must each fit within 30,000 characters, including formatting and encoded characters. Older text over the limit may be kept or shortened, but cannot grow.
    # @param location [String] The activity location, up to 200 characters.
    # @param timezone [String] The time-zone label displayed beside the activity's times, up to 20 characters. This does not convert the clock readings. All-day activities clear this label.
    # @param activity_type_id [Integer] Use an id from GET /v1/references/playbook_activity_types. The default on create is General — Other (1).
    # @param activity_status_id [Integer] Whether the activity is Confirmed (1), Tentative (2) or Canceled (3). The default on create is Confirmed. This is independent of proposal, registration and payment statuses.
    # @param our_role_id [Integer] Your team's role in the activity. The available choices depend on the activity type. Omit or leave blank to keep it unless the activity type changes. A supplied role that does not apply, including null, becomes the type's default; types with no role store no role.
    # @param day_type_id [Integer] Where the scheduled day falls relative to the Event. Combine it with day_number and choose a day currently available in the Event's Playbook. Omit or leave blank to keep it; null cannot clear it. An unchanged older unresolved day may remain while editing other fields. All Pages is a display choice and cannot be saved.
    # @param day_number [Numeric] The positive day number within the selected day type. New activities and day changes must use a day available in this event's Playbook. An existing activity may keep its own older unresolved day while you edit other fields.
    # @param is_all_day [Boolean] Use true for an all-day activity, or false for a specific start and end time. The default on create is true. All-day activities have no start time, end time or time zone.
    # @param start_time [String] A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity.
    # @param end_time [String] A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity.
    # @param booth_operations [Hash] The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: area_or_station, required_headcount, team_staffing_requirements, on_site_contact_name, on_site_contact_phone, on_site_contact_email, materials_equipment, handoff_instructions, blocking_issue, inspection_result_id, inspection_scope_type, issues_deficiencies, corrective_action_follow_up, execution_status_id, staffing_status_id.
    # @param meeting [Hash] The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: meeting_format_id, organization, virtual_meeting_url, purpose, agenda, preparation_requirements, desired_outcome, actual_outcome, next_steps, follow_up_date, external_attendees.
    # @param presentation [Hash] The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: session_number, track, organizer, report_time, room_access_time, audience, expected_attendance, room_setup_id, session_abstract, learning_objectives, av_requirements, material_requirements, submission_deadline, rehearsal_required, speaker_preparation_notes, speakers_participants, submission_portal_url, report_location, recording_audio, recording_video, recording_livestream, recording_photography, qa_live_audience_questions, qa_moderated, qa_pre_submitted, submission_status_id, rehearsal_status_id, materials_due_date, session_format_id, session_join_url.
    # @param networking [Hash] The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: host_or_sponsor, preparation_requirements, rsvp_status_id, access_level_id, attendance_priority_id, internal_objective, invited_audience, dress_code_id, confirmation_number, guest_allowance, meeting_point, rsvp_registration_url, expected_attendance, team_meet_up_time, admission_registration_required, admission_ticket_required, admission_invitation_required, admission_credential_required, rsvp_registration_deadline.
    # @param meal_break [Hash] The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: purpose_id, host_or_sponsor, reservation_status_id, reservation_name, reservation_number, party_size, dietary_requirements, restaurant_contact_name, restaurant_contact_phone, seating_arrangement_id, guests_attendees, reservation_deadline.
    # @param registration [Hash] The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: credential_details, confirmation_number, required_documents_items, escalation_contact_name, escalation_contact_phone, escalation_contact_email, issue_notes, status_id.
    # @param special_event [Hash] The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: required_headcount, staffing_status_id, participant_registration_status_id, participant_waiver_status_id, organizer, ticket_confirmation_number, participation_instructions, attire_requirements, capacity_group_size, waiver_required, waiver_status_id, eligibility_restrictions, weather_dependent, contingency_plan, safety_instructions, emergency_contact_name, emergency_contact_phone, on_site_contact_name, on_site_contact_phone, on_site_contact_email, report_checkin_time, meeting_checkin_point, participants_guests, admission_registration_required, admission_ticket_required, admission_invitation_required, admission_credential_required, registration_status_id, registration_deadline, registration_url, waiver_deadline, preparation_requirements, floor_walk_exhibitors_areas, floor_walk_visit_focus.
    # @param planning [Hash] The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. Keys: notes, contacts.
    # @param tagged_user_ids [Array<String>] The full list of people tagged in this activity, as an array of unique user IDs from your workspace's active users and resources. Omit it to keep the current people; null or [] removes all tags. Existing tags keep their notification state.
    # @param notify_tagged_users [Boolean] Whether newly tagged people may receive the usual assignment email. Omit this option or leave it blank for true. Send false to suppress the new notifications from this request. Existing tags keep their notification state; this option does not resend or cancel earlier notifications.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activities
    def update(id:, title: NOT_GIVEN, description: NOT_GIVEN, location: NOT_GIVEN, timezone: NOT_GIVEN, activity_type_id: NOT_GIVEN, activity_status_id: NOT_GIVEN, our_role_id: NOT_GIVEN, day_type_id: NOT_GIVEN, day_number: NOT_GIVEN, is_all_day: NOT_GIVEN, start_time: NOT_GIVEN, end_time: NOT_GIVEN, booth_operations: NOT_GIVEN, meeting: NOT_GIVEN, presentation: NOT_GIVEN, networking: NOT_GIVEN, meal_break: NOT_GIVEN, registration: NOT_GIVEN, special_event: NOT_GIVEN, planning: NOT_GIVEN, tagged_user_ids: NOT_GIVEN, notify_tagged_users: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/playbook_activities", retries: :not_safe, body: { "id": id, "title": title, "description": description, "location": location, "timezone": timezone, "activity_type_id": activity_type_id, "activity_status_id": activity_status_id, "our_role_id": our_role_id, "day_type_id": day_type_id, "day_number": day_number, "is_all_day": is_all_day, "start_time": start_time, "end_time": end_time, "booth_operations": booth_operations, "meeting": meeting, "presentation": presentation, "networking": networking, "meal_break": meal_break, "registration": registration, "special_event": special_event, "planning": planning, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "expected_revision": expected_revision })
    end

    # Delete a Playbook Activity.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activities
    def delete(id)
      @transport.request(:delete, "/v1/events/playbook_activities", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events playbook activity costs.
  class EventsPlaybookActivityCostsResource
    # @return [EventsPlaybookActivityCostsInvoiceResource]
    attr_reader :invoice

    # @api private
    def initialize(transport)
      @transport = transport
      @invoice = EventsPlaybookActivityCostsInvoiceResource.new(transport)
    end

    # Retrieve a Single Playbook Cost by ID.
    #
    # Keys: id, event_id, event_name, playbook_activity_id, description, vendor_payee, reference_number, expense_date, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, record_revision.
    #
    # @param id [Integer] The ID of the Playbook cost.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/playbook_activity_costs/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Playbook Costs.
    #
    # Each record has these keys: id, event_id, event_name, playbook_activity_id, description, vendor_payee, reference_number, expense_date, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, record_revision.
    #
    # @param filter_by_event_id [Integer] The ID of the Event whose Playbook costs to list. Every cost of every activity in that Event is returned unless filter_by_playbook_activity_id is also sent.
    # @param filter_by_playbook_activity_id [Integer] Optional: only list the costs of this Playbook activity in that Event.
    # @param limit [Integer] The most records to return, as a positive whole number. Omit for all remaining records.
    # @param offset [Integer] How many records to skip: a whole number of 0 or more; 0 by default.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs
    def list(filter_by_event_id, filter_by_playbook_activity_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/playbook_activity_costs", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_playbook_activity_id": filter_by_playbook_activity_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Playbook Costs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, event_id, event_name, playbook_activity_id, description, vendor_payee, reference_number, expense_date, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, record_revision.
    #
    # @param filter_by_event_id [Integer] The ID of the Event whose Playbook costs to list. Every cost of every activity in that Event is returned unless filter_by_playbook_activity_id is also sent.
    # @param filter_by_playbook_activity_id [Integer] Optional: only list the costs of this Playbook activity in that Event.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs
    def list_all(filter_by_event_id, filter_by_playbook_activity_id: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id, filter_by_playbook_activity_id: filter_by_playbook_activity_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Playbook Cost.
    #
    # Keys: id, event_id, event_name, playbook_activity_id, description, vendor_payee, reference_number, expense_date, notes, payment_status_id, payment_status, payment_due_date, next_payment_due_date, payment_notes, invoice_attachment, cost, record_revision.
    #
    # @param playbook_activity_id [Integer] The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response.
    # @param description [String] A description for this cost, up to 400 characters. This is required on create and cannot be cleared.
    # @param vendor_payee [String] Vendor Payee, up to 200 characters.
    # @param reference_number [String] Reference Number, up to 200 characters.
    # @param expense_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone.
    # @param notes [String] Plain-text Notes, up to 80,000 characters as saved, including formatting and encoded characters. Line breaks are retained. An over-limit value is refused, never shortened. On PATCH, an omitted or blank value keeps the current Notes; null clears them.
    # @param payment_status_id [Integer] The cost's payment status. Omit or send null for N/A. This does not change the recorded amount or attach an invoice.
    # @param payment_due_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone.
    # @param next_payment_due_date [String, Date] A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date.
    # @param payment_notes [String] Payment Notes, up to 200 characters.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activity_costs
    def create(playbook_activity_id:, description:, vendor_payee: NOT_GIVEN, reference_number: NOT_GIVEN, expense_date: NOT_GIVEN, notes: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, cost: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/playbook_activity_costs", retries: :safe_with_idempotency_key, body: { "playbook_activity_id": playbook_activity_id, "description": description, "vendor_payee": vendor_payee, "reference_number": reference_number, "expense_date": expense_date, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "cost": cost }, idempotency_key: idempotency_key)
    end

    # Update a Playbook Cost.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the cost in that activity. Use its ID from the cost list, Info or Create response; this is not an invoice or cost-allocation ID.
    # @param description [String] A description for this cost, up to 400 characters. This is required on create and cannot be cleared.
    # @param vendor_payee [String] Vendor Payee, up to 200 characters.
    # @param reference_number [String] Reference Number, up to 200 characters.
    # @param expense_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone.
    # @param notes [String] Plain-text Notes, up to 80,000 characters as saved, including formatting and encoded characters. Line breaks are retained. An over-limit value is refused, never shortened. On PATCH, an omitted or blank value keeps the current Notes; null clears them.
    # @param payment_status_id [Integer] The cost's payment status. Omit or leave blank to keep it; null cannot clear it. This does not change the recorded amount or attach an invoice.
    # @param payment_due_date [String] A calendar date in YYYY-MM-DD format, without a time or time zone.
    # @param next_payment_due_date [String, Date] A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date.
    # @param payment_notes [String] Payment Notes, up to 200 characters.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activity_costs
    def update(id:, description: NOT_GIVEN, vendor_payee: NOT_GIVEN, reference_number: NOT_GIVEN, expense_date: NOT_GIVEN, notes: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, cost: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/playbook_activity_costs", retries: :safe, body: { "id": id, "description": description, "vendor_payee": vendor_payee, "reference_number": reference_number, "expense_date": expense_date, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "cost": cost, "expected_revision": expected_revision })
    end

    # Delete a Playbook Cost.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the cost in that activity. Use its ID from the cost list, Info or Create response; this is not an invoice or cost-allocation ID.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activity_costs
    def delete(id)
      @transport.request(:delete, "/v1/events/playbook_activity_costs", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events misc expenses credits.
  class EventsMiscExpensesCreditsResource
    # @return [EventsMiscExpensesCreditsInvoiceResource]
    attr_reader :invoice

    # @return [EventsMiscExpensesCreditsAttachmentsResource]
    attr_reader :attachments

    # @api private
    def initialize(transport)
      @transport = transport
      @invoice = EventsMiscExpensesCreditsInvoiceResource.new(transport)
      @attachments = EventsMiscExpensesCreditsAttachmentsResource.new(transport)
    end

    # Retrieve a Single Misc. Expense / Credit by ID.
    #
    # Keys: id, exhibitday_url, description, is_credit, expense_date, vendor_payee, reference_number, cost, notes, payment_due_date, payment_status, next_payment_due_date, next_partial_payment_due_date, payment_notes, expected_credit_date, credit_status, credit_notes, invoice_attachment, tagged_users, event_id, event, event_misc_expense_credit_created_timestamp, event_misc_expense_credit_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, related_items, record_revision.
    #
    # @param id [Integer] Id of the specific event miscellaneous expense/credit that you would like to retrieve.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/misc_expenses_credits/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Misc. Expenses & Credits.
    #
    # Each record has these keys: id, exhibitday_url, description, is_credit, expense_date, vendor_payee, reference_number, cost, notes, payment_due_date, payment_status, next_payment_due_date, next_partial_payment_due_date, payment_notes, expected_credit_date, credit_status, credit_notes, invoice_attachment, tagged_users, event_id, event, event_misc_expense_credit_created_timestamp, event_misc_expense_credit_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Only include miscellaneous expenses/credits for a given event.
    # @param filter_by_integration_metadata_field_1 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_2 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_3 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_4 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_5 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include miscellaneous expenses/credits that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give event_misc_expense_credit_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
    # @param limit [Integer] The most miscellaneous expenses/credits to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching miscellaneous expense/credit and has_more is true while more pages follow (the X-Total-Count header carries the total too).
    # @param offset [Integer] How many miscellaneous expenses/credits to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of miscellaneous expenses/credits you received to $offset.
    # @param filter_by_tagged_user_ids [Array<String>] Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
    # @param filter_by_tagged_user_ids_match_type [String] How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits
    def list(filter_by_event_id: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, filter_by_tagged_user_ids: NOT_GIVEN, filter_by_tagged_user_ids_match_type: NOT_GIVEN, hydrate_related_items: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/misc_expenses_credits", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset, "filter_by_tagged_user_ids": filter_by_tagged_user_ids, "filter_by_tagged_user_ids_match_type": filter_by_tagged_user_ids_match_type, "hydrate_related_items": hydrate_related_items }))
    end

    # Retrieve Misc. Expenses & Credits. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, description, is_credit, expense_date, vendor_payee, reference_number, cost, notes, payment_due_date, payment_status, next_payment_due_date, next_partial_payment_due_date, payment_notes, expected_credit_date, credit_status, credit_notes, invoice_attachment, tagged_users, event_id, event, event_misc_expense_credit_created_timestamp, event_misc_expense_credit_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Only include miscellaneous expenses/credits for a given event.
    # @param filter_by_integration_metadata_field_1 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_2 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_3 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_4 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_5 [String] Only include event miscellaneous expenses/credits that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include miscellaneous expenses/credits that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give event_misc_expense_credit_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
    # @param filter_by_tagged_user_ids [Array<String>] Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
    # @param filter_by_tagged_user_ids_match_type [String] How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits
    def list_all(filter_by_event_id: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_tagged_user_ids: NOT_GIVEN, filter_by_tagged_user_ids_match_type: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, filter_by_last_update_timestamp_greater_than_or_equal_to: filter_by_last_update_timestamp_greater_than_or_equal_to, filter_by_tagged_user_ids: filter_by_tagged_user_ids, filter_by_tagged_user_ids_match_type: filter_by_tagged_user_ids_match_type, hydrate_related_items: hydrate_related_items, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Misc. Expense / Credit.
    #
    # Keys: id, exhibitday_url, description, is_credit, expense_date, vendor_payee, reference_number, cost, notes, payment_due_date, payment_status, next_payment_due_date, next_partial_payment_due_date, payment_notes, expected_credit_date, credit_status, credit_notes, invoice_attachment, tagged_users, event_id, event, event_misc_expense_credit_created_timestamp, event_misc_expense_credit_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, related_items, record_revision.
    #
    # @param event_id [Integer] The id of the event you would like to add the miscellaneous expense/credit to.
    # @param description [String] A short description of the miscellaneous expense or credit, up to 400 characters. A longer description is refused, and the entry isn't added.
    # @param is_credit [Boolean] The is_credit flag indicates whether or not the miscellaneous expense/credit you’re adding is a credit. For example, if you’re adding a partial credit the event organizer issued for a booth service, set the is_credit flag to true. Use true or false. If omitted or blank, the default is false.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param payment_status_id [Integer] The Payment Status Id for the miscellaneous expense/credit. Note: Payment status only applies to miscellaneous expenses. If you pass in a payment_status_id for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
    # @param payment_due_date [String, Date] Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
    # @param next_payment_due_date [String, Date] The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error.
    # @param payment_notes [String] Notes about the payment for the expense. Note: Payment notes only apply to miscellaneous expenses. If you pass in a payment_notes for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
    # @param notes [String] Notes about the miscellaneous expense/credit. Only accepts plain text. Any html tags in the value you pass in will be stripped. New line characters will get replaced with a <br/> tag, and the text is stored HTML-encoded, so it is returned as HTML (a < b comes back as a &lt; b).
    # @param expense_date [String, Date] The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date).
    # @param vendor_payee [String] Who was paid, up to 200 characters. On a credit this is who the credit is from (the website shows it as Credit From). Line breaks become spaces. A longer value is refused.
    # @param reference_number [String] A reference such as an invoice, order or receipt number, up to 200 characters. A longer value is refused.
    # @param tagged_user_ids [Array<String>] The full list of people tagged on this expense or credit, as a JSON array of unique user or Resource IDs from your workspace's active users and Resources. Omit it to tag nobody. Existing tags keep their notification state.
    # @param notify_tagged_users [Boolean] Whether people newly tagged by this request receive the usual tagging email, subject to their email settings. True when omitted or blank. False suppresses the email only for tags added by this request; existing tags are unchanged. This option is not stored on the record. JSON null is refused.
    # @param expected_credit_date [String, Date] Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning.
    # @param credit_status_id [Integer] Credits only: the credit status. One of 1 (Not Credited Yet), 2 (Partially Credited), 3 (Credited in Full). Sent for an expense, it is ignored with a warning.
    # @param credit_notes [String] Credits only: notes about the credit, up to 200 characters. Line breaks become spaces. A longer value is refused. Sent for an expense, it is ignored with a warning.
    # @param integration_metadata_field_1 [String] The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param integration_metadata_field_2 [String] The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param integration_metadata_field_3 [String] The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param integration_metadata_field_4 [String] The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param integration_metadata_field_5 [String] The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits
    def create(event_id:, description:, is_credit: NOT_GIVEN, cost: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, notes: NOT_GIVEN, expense_date: NOT_GIVEN, vendor_payee: NOT_GIVEN, reference_number: NOT_GIVEN, tagged_user_ids: NOT_GIVEN, notify_tagged_users: NOT_GIVEN, expected_credit_date: NOT_GIVEN, credit_status_id: NOT_GIVEN, credit_notes: NOT_GIVEN, integration_metadata_field_1: NOT_GIVEN, integration_metadata_field_2: NOT_GIVEN, integration_metadata_field_3: NOT_GIVEN, integration_metadata_field_4: NOT_GIVEN, integration_metadata_field_5: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/misc_expenses_credits", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "description": description, "is_credit": is_credit, "cost": cost, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "notes": notes, "expense_date": expense_date, "vendor_payee": vendor_payee, "reference_number": reference_number, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "expected_credit_date": expected_credit_date, "credit_status_id": credit_status_id, "credit_notes": credit_notes, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5 }, idempotency_key: idempotency_key)
    end

    # Update a Misc. Expense / Credit.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The id of the event miscellaneous expense/credit you would like to update.
    # @param description [String] A short description of the miscellaneous expense or credit, up to 400 characters. A longer description is refused, and nothing is changed. If a saved description is already over the limit, an update can keep or shorten it but can't make it longer.
    # @param is_credit [Boolean] Whether this record is a credit. Use true or false. Blank leaves the current type unchanged. An actual expense/credit conversion clears financial details belonging to the previous type while preserving amount, allocations, description and other applicable fields.
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param payment_status_id [Integer] The Payment Status Id for the miscellaneous expense/credit. Note: Payment status only applies to miscellaneous expenses. If you pass in a payment_status_id for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
    # @param payment_due_date [String, Date] Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
    # @param next_payment_due_date [String, Date] The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error.
    # @param payment_notes [String] Notes about the payment for the expense. Note: Payment notes only apply to miscellaneous expenses. If you pass in a payment_notes for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
    # @param notes [String] Notes about the miscellaneous expense/credit. Only accepts plain text. Any html tags in the value you pass in will be stripped. New line characters will get replaced with a <br/> tag, and the text is stored HTML-encoded, so it is returned as HTML (a < b comes back as a &lt; b).
    # @param expense_date [String, Date] The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date). An empty value leaves it unchanged; null clears it.
    # @param vendor_payee [String] Who was paid, up to 200 characters. On a credit this is who the credit is from (the website shows it as Credit From). Line breaks become spaces. A longer value is refused. An empty value leaves it unchanged; null clears it.
    # @param reference_number [String] A reference such as an invoice, order or receipt number, up to 200 characters. A longer value is refused. An empty value leaves it unchanged; null clears it.
    # @param tagged_user_ids [Array<String>] The full list of people tagged on this expense or credit, as a JSON array of unique user or Resource IDs from your workspace's active users and Resources. Omit it (or send an empty value) to keep the current people; null or [] removes all tags. Existing tags keep their notification state.
    # @param notify_tagged_users [Boolean] Whether people newly tagged by this request receive the usual tagging email, subject to their email settings. True when omitted or blank. False suppresses the email only for tags added by this request; existing tags are unchanged. This option is not stored on the record. JSON null is refused.
    # @param expected_credit_date [String, Date] Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it.
    # @param credit_status_id [Integer] Credits only: the credit status. One of 1 (Not Credited Yet), 2 (Partially Credited), 3 (Credited in Full). Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it.
    # @param credit_notes [String] Credits only: notes about the credit, up to 200 characters. Line breaks become spaces. A longer value is refused. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it.
    # @param integration_metadata_field_1 [String] The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param integration_metadata_field_2 [String] The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param integration_metadata_field_3 [String] The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param integration_metadata_field_4 [String] The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param integration_metadata_field_5 [String] The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=100#patch-v1-events-misc_expenses_credits
    def update(id:, description: NOT_GIVEN, is_credit: NOT_GIVEN, cost: NOT_GIVEN, payment_status_id: NOT_GIVEN, payment_due_date: NOT_GIVEN, next_payment_due_date: NOT_GIVEN, payment_notes: NOT_GIVEN, notes: NOT_GIVEN, expense_date: NOT_GIVEN, vendor_payee: NOT_GIVEN, reference_number: NOT_GIVEN, tagged_user_ids: NOT_GIVEN, notify_tagged_users: NOT_GIVEN, expected_credit_date: NOT_GIVEN, credit_status_id: NOT_GIVEN, credit_notes: NOT_GIVEN, integration_metadata_field_1: NOT_GIVEN, integration_metadata_field_2: NOT_GIVEN, integration_metadata_field_3: NOT_GIVEN, integration_metadata_field_4: NOT_GIVEN, integration_metadata_field_5: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/misc_expenses_credits", retries: :safe, body: { "id": id, "description": description, "is_credit": is_credit, "cost": cost, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "notes": notes, "expense_date": expense_date, "vendor_payee": vendor_payee, "reference_number": reference_number, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "expected_credit_date": expected_credit_date, "credit_status_id": credit_status_id, "credit_notes": credit_notes, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "expected_revision": expected_revision })
    end

    # Delete a Misc. Expense / Credit.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The id of the event miscellaneous expense/credit you would like to delete.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits
    def delete(id)
      @transport.request(:delete, "/v1/events/misc_expenses_credits", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events objectives.
  class EventsObjectivesResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Single Event Objective by ID.
    #
    # Keys: id, event_id, event_name, objective_type_id, objective_type, name, importance_id, importance, achievement_rating, objective_created_timestamp, record_revision.
    #
    # @param id [Integer] The ID of the Event Objective.
    # @param include_record_revision [Boolean] Whether to include a record_revision for a later update.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/objectives/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Event Objectives.
    #
    # Each record has these keys: id, event_id, event_name, objective_type_id, objective_type, name, importance_id, importance, achievement_rating, objective_created_timestamp, record_revision.
    #
    # @param filter_by_event_id [Integer] Only include Objectives from this Event.
    # @param limit [Integer] The most Objectives to return.
    # @param offset [Integer] The number of Objectives to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives
    def list(filter_by_event_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/objectives", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Event Objectives. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, event_id, event_name, objective_type_id, objective_type, name, importance_id, importance, achievement_rating, objective_created_timestamp, record_revision.
    #
    # @param filter_by_event_id [Integer] Only include Objectives from this Event.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives
    def list_all(filter_by_event_id: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add an Event Objective.
    #
    # Keys: id, event_id, event_name, objective_type_id, objective_type, name, importance_id, importance, achievement_rating, objective_created_timestamp, record_revision.
    #
    # @param event_id [Integer] The ID of the Event.
    # @param objective_type_id [Integer] The type of Objective to add.
    # @param name [String] The name of an Other Objective.
    # @param importance_id [Integer] How important this Objective is. Omit or send null for Medium. Choose an importance currently available in the workspace.
    # @param achievement_rating [Numeric] How well this Objective was achieved.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#post-v1-events-objectives
    def create(event_id:, objective_type_id:, name: NOT_GIVEN, importance_id: NOT_GIVEN, achievement_rating: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/objectives", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "objective_type_id": objective_type_id, "name": name, "importance_id": importance_id, "achievement_rating": achievement_rating }, idempotency_key: idempotency_key)
    end

    # Update an Event Objective.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Event Objective.
    # @param importance_id [Integer] How important this Objective is. Omit or leave blank to keep it; null cannot clear it. Choose an importance currently available in the workspace.
    # @param achievement_rating [Numeric] How well this Objective was achieved.
    # @param expected_revision [String] The record_revision from a previous read of this Objective.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#patch-v1-events-objectives
    def update(id:, importance_id: NOT_GIVEN, achievement_rating: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events/objectives", retries: :safe, body: { "id": id, "importance_id": importance_id, "achievement_rating": achievement_rating, "expected_revision": expected_revision })
    end

    # Delete an Event Objective.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Event Objective.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#delete-v1-events-objectives
    def delete(id)
      @transport.request(:delete, "/v1/events/objectives", retries: :safe, query: { "id": id })
    end
  end

  # Calls for events logs.
  class EventsLogsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve an Event's Logs.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param event_id [Integer] The ID of the Event whose activity history you want to retrieve.
    # @param limit [Integer] The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries.
    # @param offset [Integer] How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param filter_by_actor_user_id [String] Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
    # @param filter_by_log_entry_contains_text [String] Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
    # @param filter_by_event_id [Integer] Only include entries filed under this Event id in your workspace history.
    # @param filter_by_event_tab_id [Integer] Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=logs#get-v1-events-logs
    def list(event_id, limit: NOT_GIVEN, offset: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events/logs", retries: :safe, query: { "event_id": event_id, "$limit": limit, "$offset": offset, "$result_sort": result_sort, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type }))
    end

    # Retrieve an Event's Logs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param event_id [Integer] The ID of the Event whose activity history you want to retrieve.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param filter_by_actor_user_id [String] Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
    # @param filter_by_log_entry_contains_text [String] Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
    # @param filter_by_event_id [Integer] Only include entries filed under this Event id in your workspace history.
    # @param filter_by_event_tab_id [Integer] Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=logs#get-v1-events-logs
    def list_all(event_id, result_sort: NOT_GIVEN, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(event_id, result_sort: result_sort, filter_by_actor_user_id: filter_by_actor_user_id, filter_by_log_entry_contains_text: filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to: filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to: filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id: filter_by_event_id, filter_by_event_tab_id: filter_by_event_tab_id, filter_by_context_type: filter_by_context_type, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for tasks sections.
  class TasksSectionsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Single Task Section by ID.
    #
    # Keys: id, event_id, event_name, name, display_rank, task_section_created_timestamp, record_revision.
    #
    # @param id [Integer] The section ID from Task Sections, its Info response or the Create response. Its Event is determined from that section; do not send another Event ID.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/tasks/sections/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Task Sections.
    #
    # Each record has these keys: id, event_id, event_name, name, display_rank, task_section_created_timestamp, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param limit [Integer] The most sections to return, as a positive whole number. Leave this out for all remaining sections.
    # @param offset [Integer] How many sections to skip: 0 or more, with 0 as the default.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections
    def list(filter_by_event_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/tasks/sections", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Task Sections. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, event_id, event_name, name, display_rank, task_section_created_timestamp, record_revision.
    #
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections
    def list_all(filter_by_event_id: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Task Section.
    #
    # Keys: id, event_id, event_name, name, display_rank, task_section_created_timestamp, record_revision.
    #
    # @param event_id [Integer] The existing Event in your workspace whose task sections you want to use.
    # @param name [String] The section name, up to 100 UTF-16 characters. It can't be blank. Uncategorized and its reserved variants represent tasks without a saved section. Duplicate section names are allowed.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-sections
    def create(event_id:, name:, idempotency_key: nil)
      @transport.request(:post, "/v1/tasks/sections", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "name": name }, idempotency_key: idempotency_key)
    end

    # Update a Task Section.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Task Section you want to update.
    # @param name [String] The new name, such as High Priority or In Progress. Omit it to keep the current name.
    # @param expected_revision [String] The `record_revision` returned when you last retrieved this Task Section. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#patch-v1-tasks-sections
    def update(id:, name: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/tasks/sections", retries: :safe, body: { "id": id, "name": name, "expected_revision": expected_revision })
    end

    # Delete a Task Section.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The section ID from Task Sections, its Info response or the Create response. Its Event is determined from that section; do not send another Event ID.
    # @param keep_tasks [Boolean] Omit this option, leave it blank, or send true to keep this section's tasks and move them to Uncategorized after its current tasks. Send false only to permanently delete the section's tasks, comments, attachments and related-item links. This does not send assignment emails. JSON null is refused.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks-sections
    def delete(id, keep_tasks: NOT_GIVEN)
      @transport.request(:delete, "/v1/tasks/sections", retries: :not_safe, query: { "id": id, "keep_tasks": keep_tasks })
    end
  end

  # Calls for tasks attachments.
  class TasksAttachmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Task General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param task_id [Integer] The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response.
    # @param limit [Integer] The most File Attachments to return.
    # @param offset [Integer] The number of matching File Attachments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments
    def list(task_id, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/tasks/attachments", retries: :safe, query: { "task_id": task_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Task General File Attachments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param task_id [Integer] The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments
    def list_all(task_id, page_size: 100, &block)
      records = @transport.pages { |offset| list(task_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add Task General File Attachments.
    #
    # Each record has these keys: id, filename, attachment_created_timestamp.
    #
    # @param task_id [Integer] The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response.
    # @param file [Pathname, File, Array(String, String), Array] The File Attachments to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-attachments
    def upload(task_id:, file:, idempotency_key: nil)
      Page.new(@transport.request(:post, "/v1/tasks/attachments", retries: :safe_with_idempotency_key, form: { "task_id": task_id, "file": file }, idempotency_key: idempotency_key))
    end

    # Remove a Task General File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks-attachments
    def delete(id)
      @transport.request(:delete, "/v1/tasks/attachments", retries: :safe, query: { "id": id })
    end

    # Download a Task General File Attachment.
    #
    # @param id [Integer] The ID of the File Attachment.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments-download
    def download(id)
      @transport.request(:get, "/v1/tasks/attachments/download", retries: :safe, query: { "id": id }, binary: true)
    end
  end

  # Calls for tasks comments.
  class TasksCommentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Single Task Comment by ID.
    #
    # Keys: id, comment, comment_created_timestamp, comment_last_update_timestamp, commenter, event_id, task_id, task, record_revision.
    #
    # @param id [Integer] Id of the specific task comment that you would like to retrieve.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/tasks/comments/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Task Comments.
    #
    # Each record has these keys: id, comment, comment_created_timestamp, comment_last_update_timestamp, commenter, event_id, task_id, task, record_revision.
    #
    # @param filter_by_event_id [Integer] Only include task comments for tasks from this given event.
    # @param filter_by_task_id [Integer] Only include task comments for this specific task.
    # @param hydrate_task [Boolean] Set to `true` to include the Task object with each comment. This increases response size and can slow the request.
    # @param filter_by_commenter_user_id [String] Only include the comments made by this user. Use the user's id from /v1/references/users_and_resources.
    # @param result_sort [String] Sorts comments by when they were created or last updated. Omit, or use an unrecognized value, to group comments by Task in the Retrieve Tasks order, oldest first within each Task.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include task comments that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give comment_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
    # @param limit [Integer] The most task comments to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task comment and has_more is true while more pages follow (the X-Total-Count header carries the total too).
    # @param offset [Integer] How many task comments to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of task comments you received to $offset.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments
    def list(filter_by_event_id: NOT_GIVEN, filter_by_task_id: NOT_GIVEN, hydrate_task: NOT_GIVEN, filter_by_commenter_user_id: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/tasks/comments", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_task_id": filter_by_task_id, "hydrate_task": hydrate_task, "filter_by_commenter_user_id": filter_by_commenter_user_id, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Task Comments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, comment, comment_created_timestamp, comment_last_update_timestamp, commenter, event_id, task_id, task, record_revision.
    #
    # @param filter_by_event_id [Integer] Only include task comments for tasks from this given event.
    # @param filter_by_task_id [Integer] Only include task comments for this specific task.
    # @param hydrate_task [Boolean] Set to `true` to include the Task object with each comment. This increases response size and can slow the request.
    # @param filter_by_commenter_user_id [String] Only include the comments made by this user. Use the user's id from /v1/references/users_and_resources.
    # @param result_sort [String] Sorts comments by when they were created or last updated. Omit, or use an unrecognized value, to group comments by Task in the Retrieve Tasks order, oldest first within each Task.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include task comments that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give comment_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments
    def list_all(filter_by_event_id: NOT_GIVEN, filter_by_task_id: NOT_GIVEN, hydrate_task: NOT_GIVEN, filter_by_commenter_user_id: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, filter_by_task_id: filter_by_task_id, hydrate_task: hydrate_task, filter_by_commenter_user_id: filter_by_commenter_user_id, result_sort: result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to: filter_by_last_update_timestamp_greater_than_or_equal_to, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Comment to a Task.
    #
    # Keys: id, comment, comment_created_timestamp, comment_last_update_timestamp, commenter, event_id, task_id, task, record_revision.
    #
    # @param task_id [Integer] The id of the task you would like to add the comment to.
    # @param comment [String] The text of the comment you would like to add. Only accepts plain text. Any HTML tags will be stripped. Newline characters are displayed as line breaks in ExhibitDay and remain newline characters in API responses. Accepts up to 15,000 characters (some symbols count as two characters).
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#post-v1-tasks-comments
    def create(task_id:, comment:, idempotency_key: nil)
      @transport.request(:post, "/v1/tasks/comments", retries: :safe_with_idempotency_key, body: { "task_id": task_id, "comment": comment }, idempotency_key: idempotency_key)
    end

    # Update a Task Comment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The Id of the task comment you would like to update.
    # @param comment [String] The text that will replace the existing comment, including any formatting previously applied in ExhibitDay. Only accepts plain text. Any HTML tags will be stripped. Newline characters are displayed as line breaks in ExhibitDay and remain newline characters in API responses.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#patch-v1-tasks-comments
    def update(id:, comment:, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/tasks/comments", retries: :not_safe, body: { "id": id, "comment": comment, "expected_revision": expected_revision })
    end

    # Delete a Task Comment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The Id of the task comment you would like to delete.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#delete-v1-tasks-comments
    def delete(id)
      @transport.request(:delete, "/v1/tasks/comments", retries: :safe, query: { "id": id })
    end
  end

  # Calls for tasks history.
  class TasksHistoryResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Task's Logs.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param task_id [Integer] The ID of the Task whose history you want to retrieve. Use an ID from GET /v1/tasks.
    # @param limit [Integer] The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries.
    # @param offset [Integer] How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param filter_by_actor_user_id [String] Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
    # @param filter_by_log_entry_contains_text [String] Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
    # @param filter_by_event_id [Integer] Only include entries recorded under this Event ID. Useful when the Task has moved between Events.
    # @param filter_by_event_tab_id [Integer] Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=2&topic=logs#get-v1-tasks-history
    def list(task_id, limit: NOT_GIVEN, offset: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/tasks/history", retries: :safe, query: { "task_id": task_id, "$limit": limit, "$offset": offset, "$result_sort": result_sort, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id }))
    end

    # Retrieve a Task's Logs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param task_id [Integer] The ID of the Task whose history you want to retrieve. Use an ID from GET /v1/tasks.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param filter_by_actor_user_id [String] Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
    # @param filter_by_log_entry_contains_text [String] Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
    # @param filter_by_event_id [Integer] Only include entries recorded under this Event ID. Useful when the Task has moved between Events.
    # @param filter_by_event_tab_id [Integer] Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=2&topic=logs#get-v1-tasks-history
    def list_all(task_id, result_sort: NOT_GIVEN, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(task_id, result_sort: result_sort, filter_by_actor_user_id: filter_by_actor_user_id, filter_by_log_entry_contains_text: filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to: filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to: filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id: filter_by_event_id, filter_by_event_tab_id: filter_by_event_tab_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for assets custom field files.
  class AssetsCustomFieldFilesResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve an Asset Custom File Attachment.
    #
    # Keys: field_name, field_label, is_hidden, file_attachment.
    #
    # @param asset_id [Integer] The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param field_name [String] The custom File field to retrieve or change.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-custom_fields-file_attachment
    def get(asset_id, field_name)
      @transport.request(:get, "/v1/assets/custom_fields/file_attachment", retries: :safe, query: { "asset_id": asset_id, "field_name": field_name })
    end

    # Add an Asset Custom File Attachment.
    #
    # Keys: field_name, field_label, is_hidden, file_attachment.
    #
    # @param asset_id [Integer] The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param field_name [String] The custom File field to retrieve or change.
    # @param file [Pathname, File, Array(String, String)] The Asset Custom File Attachment to upload.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-custom_fields-file_attachment
    def upload(asset_id:, field_name:, file:, idempotency_key: nil)
      @transport.request(:post, "/v1/assets/custom_fields/file_attachment", retries: :safe_with_idempotency_key, form: { "asset_id": asset_id, "field_name": field_name, "file": file }, idempotency_key: idempotency_key)
    end

    # Replace an Asset Custom File Attachment.
    #
    # Keys: field_name, field_label, is_hidden, file_attachment.
    #
    # @param asset_id [Integer] The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param field_name [String] The custom File field to retrieve or change.
    # @param file [Pathname, File, Array(String, String)] The Asset Custom File Attachment to upload.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#patch-v1-assets-custom_fields-file_attachment
    def replace(asset_id:, field_name:, file:)
      @transport.request(:patch, "/v1/assets/custom_fields/file_attachment", retries: :safe, form: { "asset_id": asset_id, "field_name": field_name, "file": file })
    end

    # Remove an Asset Custom File Attachment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param asset_id [Integer] The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param field_name [String] The custom File field to retrieve or change.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#delete-v1-assets-custom_fields-file_attachment
    def delete(asset_id, field_name)
      @transport.request(:delete, "/v1/assets/custom_fields/file_attachment", retries: :safe, query: { "asset_id": asset_id, "field_name": field_name })
    end

    # Download an Asset Custom File Attachment.
    #
    # @param asset_id [Integer] The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param field_name [String] The custom File field to retrieve or change.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-custom_fields-file_attachment-download
    def download(asset_id, field_name)
      @transport.request(:get, "/v1/assets/custom_fields/file_attachment/download", retries: :safe, query: { "asset_id": asset_id, "field_name": field_name }, binary: true)
    end
  end

  # Calls for assets storage locations.
  class AssetsStorageLocationsResource
    # @return [AssetsStorageLocationsCapitalAssetsResource]
    attr_reader :capital_assets

    # @return [AssetsStorageLocationsCollateralTransactionsResource]
    attr_reader :collateral_transactions

    # @return [AssetsStorageLocationsLogsResource]
    attr_reader :logs

    # @api private
    def initialize(transport)
      @transport = transport
      @capital_assets = AssetsStorageLocationsCapitalAssetsResource.new(transport)
      @collateral_transactions = AssetsStorageLocationsCollateralTransactionsResource.new(transport)
      @logs = AssetsStorageLocationsLogsResource.new(transport)
    end

    # Retrieve a Single Storage Location by ID.
    #
    # Keys: exhibitday_url, id, name, address, address_display_name, point_of_contact_name, point_of_contact_phone, point_of_contact_email, storage_location_created_timestamp, record_revision.
    #
    # @param id [Integer] The ID of the Storage Location you want to retrieve.
    # @param include_record_revision [Boolean] Set to `true` to include a `record_revision` for checking later updates.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/assets/storage_locations/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Storage Locations.
    #
    # Each record has these keys: exhibitday_url, id, name, address, address_display_name, point_of_contact_name, point_of_contact_phone, point_of_contact_email, storage_location_created_timestamp, record_revision.
    #
    # @param filter_by_storage_location_id [Integer] Only return this Storage Location.
    # @param result_sort [String] Order locations by name, ID or creation time. Omit for name ascending. Name ties use ID descending; creation-time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param limit [Integer] The maximum number of locations to return.
    # @param offset [Integer] The number of matching locations to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations
    def list(filter_by_storage_location_id: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/storage_locations", retries: :safe, query: { "filter_by_storage_location_id": filter_by_storage_location_id, "$result_sort": result_sort, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Storage Locations. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: exhibitday_url, id, name, address, address_display_name, point_of_contact_name, point_of_contact_phone, point_of_contact_email, storage_location_created_timestamp, record_revision.
    #
    # @param filter_by_storage_location_id [Integer] Only return this Storage Location.
    # @param result_sort [String] Order locations by name, ID or creation time. Omit for name ascending. Name ties use ID descending; creation-time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations
    def list_all(filter_by_storage_location_id: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_storage_location_id: filter_by_storage_location_id, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Storage Location.
    #
    # Keys: exhibitday_url, id, name, address, address_display_name, point_of_contact_name, point_of_contact_phone, point_of_contact_email, storage_location_created_timestamp, record_revision.
    #
    # @param name [String] The name of the Storage Location.
    # @param address [String] The full street address of the Storage Location.
    # @param point_of_contact_name [String] The name of the contact for this location.
    # @param point_of_contact_phone [String] The contact phone number for this location.
    # @param point_of_contact_email [String] The contact email text for this location.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#post-v1-assets-storage_locations
    def create(name:, address:, point_of_contact_name: NOT_GIVEN, point_of_contact_phone: NOT_GIVEN, point_of_contact_email: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/assets/storage_locations", retries: :safe_with_idempotency_key, body: { "name": name, "address": address, "point_of_contact_name": point_of_contact_name, "point_of_contact_phone": point_of_contact_phone, "point_of_contact_email": point_of_contact_email }, idempotency_key: idempotency_key)
    end

    # Update a Storage Location.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Storage Location you want to update.
    # @param name [String] The name of the Storage Location.
    # @param address [String] The full street address of the Storage Location.
    # @param point_of_contact_name [String] The name of the contact for this location.
    # @param point_of_contact_phone [String] The contact phone number for this location.
    # @param point_of_contact_email [String] The contact email text for this location.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#patch-v1-assets-storage_locations
    def update(id:, name: NOT_GIVEN, address: NOT_GIVEN, point_of_contact_name: NOT_GIVEN, point_of_contact_phone: NOT_GIVEN, point_of_contact_email: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/assets/storage_locations", retries: :not_safe, body: { "id": id, "name": name, "address": address, "point_of_contact_name": point_of_contact_name, "point_of_contact_phone": point_of_contact_phone, "point_of_contact_email": point_of_contact_email, "expected_revision": expected_revision })
    end

    # Delete a Storage Location.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Storage Location you want to delete.
    # @param transfer_to_storage_location_id [Integer] The ID of the Storage Location that will receive the Assets and inventory records. It must be a different location in your workspace.
    # @param new_storage_location_name [String] The name of the Storage Location you want to create.
    # @param new_storage_location_address [String] The full street address of the new Storage Location.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#delete-v1-assets-storage_locations
    def delete(id, transfer_to_storage_location_id: NOT_GIVEN, new_storage_location_name: NOT_GIVEN, new_storage_location_address: NOT_GIVEN)
      @transport.request(:delete, "/v1/assets/storage_locations", retries: :not_safe, query: { "id": id, "transfer_to_storage_location_id": transfer_to_storage_location_id, "new_storage_location_name": new_storage_location_name, "new_storage_location_address": new_storage_location_address })
    end
  end

  # Calls for assets inventory adjustments.
  class AssetsInventoryAdjustmentsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Single Inventory Adjustment by ID.
    #
    # Keys: exhibitday_url, id, asset_id, asset_name, storage_location_id, storage_location_name, effective_date, return_date, quantity_adjustment, quantity, is_increase, is_quantity_editable, description, shipping_logistics_id, is_flagged, is_starred, is_checked, inventory_adjustment_created_timestamp, record_revision.
    #
    # @param id [Integer] The ID of the manual inventory adjustment.
    # @param include_record_revision [Boolean] Set to `true` to include a `record_revision` for checking a later update.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/assets/inventory_adjustments/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Inventory Adjustments.
    #
    # Each record has these keys: exhibitday_url, id, asset_id, asset_name, storage_location_id, storage_location_name, effective_date, return_date, quantity_adjustment, quantity, is_increase, is_quantity_editable, description, shipping_logistics_id, is_flagged, is_starred, is_checked, inventory_adjustment_created_timestamp, record_revision.
    #
    # @param filter_by_inventory_adjustment_id [Integer] Only return this manual inventory adjustment.
    # @param filter_by_asset_id [Integer] Only return adjustments for this Collateral item.
    # @param filter_by_storage_location_id [Integer] Only return adjustments at this Storage Location.
    # @param filter_by_effective_date_greater_than_or_equal_to [String, Date] Only return adjustments effective on or after this date.
    # @param filter_by_effective_date_smaller_than_or_equal_to [String, Date] Only return adjustments effective on or before this date.
    # @param result_sort [String] Order adjustments by effective date, creation time or ID. Omit for effective date ascending. Date and time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param limit [Integer] The maximum number of matching adjustments to return.
    # @param offset [Integer] The number of matching adjustments to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments
    def list(filter_by_inventory_adjustment_id: NOT_GIVEN, filter_by_asset_id: NOT_GIVEN, filter_by_storage_location_id: NOT_GIVEN, filter_by_effective_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_effective_date_smaller_than_or_equal_to: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/inventory_adjustments", retries: :safe, query: { "filter_by_inventory_adjustment_id": filter_by_inventory_adjustment_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_storage_location_id": filter_by_storage_location_id, "filter_by_effective_date_greater_than_or_equal_to": filter_by_effective_date_greater_than_or_equal_to, "filter_by_effective_date_smaller_than_or_equal_to": filter_by_effective_date_smaller_than_or_equal_to, "$result_sort": result_sort, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Inventory Adjustments. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: exhibitday_url, id, asset_id, asset_name, storage_location_id, storage_location_name, effective_date, return_date, quantity_adjustment, quantity, is_increase, is_quantity_editable, description, shipping_logistics_id, is_flagged, is_starred, is_checked, inventory_adjustment_created_timestamp, record_revision.
    #
    # @param filter_by_inventory_adjustment_id [Integer] Only return this manual inventory adjustment.
    # @param filter_by_asset_id [Integer] Only return adjustments for this Collateral item.
    # @param filter_by_storage_location_id [Integer] Only return adjustments at this Storage Location.
    # @param filter_by_effective_date_greater_than_or_equal_to [String, Date] Only return adjustments effective on or after this date.
    # @param filter_by_effective_date_smaller_than_or_equal_to [String, Date] Only return adjustments effective on or before this date.
    # @param result_sort [String] Order adjustments by effective date, creation time or ID. Omit for effective date ascending. Date and time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments
    def list_all(filter_by_inventory_adjustment_id: NOT_GIVEN, filter_by_asset_id: NOT_GIVEN, filter_by_storage_location_id: NOT_GIVEN, filter_by_effective_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_effective_date_smaller_than_or_equal_to: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_inventory_adjustment_id: filter_by_inventory_adjustment_id, filter_by_asset_id: filter_by_asset_id, filter_by_storage_location_id: filter_by_storage_location_id, filter_by_effective_date_greater_than_or_equal_to: filter_by_effective_date_greater_than_or_equal_to, filter_by_effective_date_smaller_than_or_equal_to: filter_by_effective_date_smaller_than_or_equal_to, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add an Inventory Adjustment.
    #
    # Keys: exhibitday_url, id, asset_id, asset_name, storage_location_id, storage_location_name, effective_date, return_date, quantity_adjustment, quantity, is_increase, is_quantity_editable, description, shipping_logistics_id, is_flagged, is_starred, is_checked, inventory_adjustment_created_timestamp, record_revision.
    #
    # @param asset_id [Integer] The ID of the Active Collateral/Multi-quantity item whose inventory you want to adjust. Capital Assets are not accepted.
    # @param quantity [Numeric] The size of the increase or decrease.
    # @param is_increase [Boolean] Set to `true` to add stock, or `false` to remove stock.
    # @param description [String] The description explaining this inventory change.
    # @param is_effective_immediately [Boolean] Set to `true` to use today, or `false` when choosing an Effective Date.
    # @param effective_date [String, Date] The date when this inventory change should take effect.
    # @param storage_location_id [Integer] The Storage Location for this inventory change.
    # @param new_storage_location_name [String] The name of a new Storage Location for this increase.
    # @param new_storage_location_address [String] The full street address of the new Storage Location.
    # @param shipping_logistics_id [Integer] The Shipping Logistics choice to record for this adjustment. Omit for Unspecified.
    # @param is_flagged [Boolean] Whether to flag this inventory entry.
    # @param is_starred [Boolean] Whether to star this inventory entry.
    # @param is_checked [Boolean] Whether to mark this inventory entry as checked.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#post-v1-assets-inventory_adjustments
    def create(asset_id:, quantity:, is_increase:, description:, is_effective_immediately: NOT_GIVEN, effective_date: NOT_GIVEN, storage_location_id: NOT_GIVEN, new_storage_location_name: NOT_GIVEN, new_storage_location_address: NOT_GIVEN, shipping_logistics_id: NOT_GIVEN, is_flagged: NOT_GIVEN, is_starred: NOT_GIVEN, is_checked: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/assets/inventory_adjustments", retries: :safe_with_idempotency_key, body: { "asset_id": asset_id, "quantity": quantity, "is_increase": is_increase, "description": description, "is_effective_immediately": is_effective_immediately, "effective_date": effective_date, "storage_location_id": storage_location_id, "new_storage_location_name": new_storage_location_name, "new_storage_location_address": new_storage_location_address, "shipping_logistics_id": shipping_logistics_id, "is_flagged": is_flagged, "is_starred": is_starred, "is_checked": is_checked }, idempotency_key: idempotency_key)
    end

    # Update an Inventory Adjustment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the manual inventory adjustment you want to update.
    # @param effective_date [String, Date] The date the adjustment affects inventory. Omit to keep the saved date and any previously stored time of day.
    # @param storage_location_id [Integer] The ID of the Storage Location for the adjustment. To move the adjustment, choose another Storage Location in your workspace.
    # @param quantity [Numeric] The corrected number of units for this adjustment. Use `is_increase` to set the direction.
    # @param is_increase [Boolean] Set to `true` for an inventory increase or `false` for a decrease. Omit to keep the saved direction.
    # @param description [String] The reason for the adjustment, in plain text. An older description that exceeds a limit can retain its existing length.
    # @param shipping_logistics_id [Integer] The Shipping Logistics choice. Omit to keep the current choice.
    # @param is_flagged [Boolean] Set to `true` to flag the adjustment or `false` to remove the flag.
    # @param is_starred [Boolean] Set to `true` to star the adjustment or `false` to remove the star.
    # @param is_checked [Boolean] Set to `true` to mark the adjustment as checked or `false` to uncheck it.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#patch-v1-assets-inventory_adjustments
    def update(id:, effective_date: NOT_GIVEN, storage_location_id: NOT_GIVEN, quantity: NOT_GIVEN, is_increase: NOT_GIVEN, description: NOT_GIVEN, shipping_logistics_id: NOT_GIVEN, is_flagged: NOT_GIVEN, is_starred: NOT_GIVEN, is_checked: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/assets/inventory_adjustments", retries: :safe, body: { "id": id, "effective_date": effective_date, "storage_location_id": storage_location_id, "quantity": quantity, "is_increase": is_increase, "description": description, "shipping_logistics_id": shipping_logistics_id, "is_flagged": is_flagged, "is_starred": is_starred, "is_checked": is_checked, "expected_revision": expected_revision })
    end

    # Delete an Inventory Adjustment.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the manual adjustment to remove.
    # @param expected_revision [String] The record_revision returned when you retrieved this adjustment. Include it to delete the adjustment only if it is unchanged since that read. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#delete-v1-assets-inventory_adjustments
    def delete(id, expected_revision: NOT_GIVEN)
      @transport.request(:delete, "/v1/assets/inventory_adjustments", retries: :not_safe, query: { "id": id, "expected_revision": expected_revision })
    end
  end

  # Calls for assets reservations.
  class AssetsReservationsResource
    # @return [AssetsReservationsAttachmentsResource]
    attr_reader :attachments

    # @return [AssetsReservationsLogisticalRecordsResource]
    attr_reader :logistical_records

    # @api private
    def initialize(transport)
      @transport = transport
      @attachments = AssetsReservationsAttachmentsResource.new(transport)
      @logistical_records = AssetsReservationsLogisticalRecordsResource.new(transport)
    end

    # Retrieve a Single Asset Reservation.
    #
    # Keys: related_items, id, exhibitday_url, asset_type_id, asset_id, asset_name, is_asset_owned_by_this_workspace, event_id, event_name, reservation_date, return_date, storage_location_id, storage_location_name, quantity, quantity_adjustment, is_quantity_editable, notes, shipping_logistics_id, is_flagged, is_starred, is_checked, asset_reservation_created_timestamp, optional_accessories, logistical_records, attachments, record_revision.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param id [Integer] The reservation ID for the selected Asset type.
    # @param hydrate_optional_accessories [Boolean] Set to `false` to skip the Capital reservation’s Optional Accessories and quantities.
    # @param hydrate_logistical_records [Boolean] Set to `false` to skip the reservation’s Logistical Records.
    # @param hydrate_attachment_metadata [Boolean] Set to `false` to skip the attachment metadata.
    # @param include_record_revision [Boolean] Set to `true` to include a `record_revision` for checking a later update.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-info
    def get(asset_type_id, id, hydrate_optional_accessories: NOT_GIVEN, hydrate_logistical_records: NOT_GIVEN, hydrate_attachment_metadata: NOT_GIVEN, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/assets/reservations/info", retries: :safe, query: { "asset_type_id": asset_type_id, "id": id, "hydrate_optional_accessories": hydrate_optional_accessories, "hydrate_logistical_records": hydrate_logistical_records, "hydrate_attachment_metadata": hydrate_attachment_metadata, "$include_record_revision": include_record_revision })
    end

    # Retrieve Asset Reservations.
    #
    # Each record has these keys: related_items, id, exhibitday_url, asset_type_id, asset_id, asset_name, is_asset_owned_by_this_workspace, event_id, event_name, reservation_date, return_date, storage_location_id, storage_location_name, quantity, quantity_adjustment, is_quantity_editable, notes, shipping_logistics_id, is_flagged, is_starred, is_checked, asset_reservation_created_timestamp, optional_accessories, logistical_records, attachments, record_revision.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param filter_by_reservation_id [Integer] Only return this reservation for the selected type.
    # @param filter_by_asset_id [Integer] Only return reservations for this Asset.
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param hydrate_optional_accessories [Boolean] Set to `true` to load Optional Accessories and quantities for each Capital reservation.
    # @param hydrate_logistical_records [Boolean] Set to `true` to load Logistical Records for each returned reservation.
    # @param hydrate_attachment_metadata [Boolean] Set to `true` to load attachment metadata you can read for each returned reservation.
    # @param filter_by_shipping_logistics_id [Integer] Only return reservations with this Shipping Logistics ID.
    # @param filter_by_is_flagged [Boolean] Only return reservations matching this flag status.
    # @param filter_by_is_starred [Boolean] Only return reservations matching this star status.
    # @param filter_by_is_checked [Boolean] Only return reservations matching this checked status.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] Only return reservations dated on or after this date.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] Only return reservations dated on or before this date.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] Only return Capital reservations with a saved Return Date on or after this date.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] Only return Capital reservations with a saved Return Date on or before this date.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first date of a period that a Capital reservation must overlap.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last date of the overlap period.
    # @param limit [Integer] The maximum number of matching reservations to return.
    # @param offset [Integer] The number of matching reservations to skip.
    # @param result_sort [String] Order reservations by reservation date, creation time or ID. Omit for reservation date ascending. Date and time ties use ID ascending. Unsupported values are refused.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations
    def list(asset_type_id, filter_by_reservation_id: NOT_GIVEN, filter_by_asset_id: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, hydrate_optional_accessories: NOT_GIVEN, hydrate_logistical_records: NOT_GIVEN, hydrate_attachment_metadata: NOT_GIVEN, filter_by_shipping_logistics_id: NOT_GIVEN, filter_by_is_flagged: NOT_GIVEN, filter_by_is_starred: NOT_GIVEN, filter_by_is_checked: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, result_sort: NOT_GIVEN, hydrate_related_items: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/reservations", retries: :safe, query: { "asset_type_id": asset_type_id, "filter_by_reservation_id": filter_by_reservation_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_event_id": filter_by_event_id, "hydrate_optional_accessories": hydrate_optional_accessories, "hydrate_logistical_records": hydrate_logistical_records, "hydrate_attachment_metadata": hydrate_attachment_metadata, "filter_by_shipping_logistics_id": filter_by_shipping_logistics_id, "filter_by_is_flagged": filter_by_is_flagged, "filter_by_is_starred": filter_by_is_starred, "filter_by_is_checked": filter_by_is_checked, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$limit": limit, "$offset": offset, "$result_sort": result_sort, "hydrate_related_items": hydrate_related_items }))
    end

    # Retrieve Asset Reservations. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: related_items, id, exhibitday_url, asset_type_id, asset_id, asset_name, is_asset_owned_by_this_workspace, event_id, event_name, reservation_date, return_date, storage_location_id, storage_location_name, quantity, quantity_adjustment, is_quantity_editable, notes, shipping_logistics_id, is_flagged, is_starred, is_checked, asset_reservation_created_timestamp, optional_accessories, logistical_records, attachments, record_revision.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param filter_by_reservation_id [Integer] Only return this reservation for the selected type.
    # @param filter_by_asset_id [Integer] Only return reservations for this Asset.
    # @param filter_by_event_id [Integer] Return records for this Event only. Omit for all readable Events in your workspace.
    # @param hydrate_optional_accessories [Boolean] Set to `true` to load Optional Accessories and quantities for each Capital reservation.
    # @param hydrate_logistical_records [Boolean] Set to `true` to load Logistical Records for each returned reservation.
    # @param hydrate_attachment_metadata [Boolean] Set to `true` to load attachment metadata you can read for each returned reservation.
    # @param filter_by_shipping_logistics_id [Integer] Only return reservations with this Shipping Logistics ID.
    # @param filter_by_is_flagged [Boolean] Only return reservations matching this flag status.
    # @param filter_by_is_starred [Boolean] Only return reservations matching this star status.
    # @param filter_by_is_checked [Boolean] Only return reservations matching this checked status.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] Only return reservations dated on or after this date.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] Only return reservations dated on or before this date.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] Only return Capital reservations with a saved Return Date on or after this date.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] Only return Capital reservations with a saved Return Date on or before this date.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first date of a period that a Capital reservation must overlap.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last date of the overlap period.
    # @param result_sort [String] Order reservations by reservation date, creation time or ID. Omit for reservation date ascending. Date and time ties use ID ascending. Unsupported values are refused.
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations
    def list_all(asset_type_id, filter_by_reservation_id: NOT_GIVEN, filter_by_asset_id: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, hydrate_optional_accessories: NOT_GIVEN, hydrate_logistical_records: NOT_GIVEN, hydrate_attachment_metadata: NOT_GIVEN, filter_by_shipping_logistics_id: NOT_GIVEN, filter_by_is_flagged: NOT_GIVEN, filter_by_is_starred: NOT_GIVEN, filter_by_is_checked: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(asset_type_id, filter_by_reservation_id: filter_by_reservation_id, filter_by_asset_id: filter_by_asset_id, filter_by_event_id: filter_by_event_id, hydrate_optional_accessories: hydrate_optional_accessories, hydrate_logistical_records: hydrate_logistical_records, hydrate_attachment_metadata: hydrate_attachment_metadata, filter_by_shipping_logistics_id: filter_by_shipping_logistics_id, filter_by_is_flagged: filter_by_is_flagged, filter_by_is_starred: filter_by_is_starred, filter_by_is_checked: filter_by_is_checked, filter_by_reservation_date_greater_than_or_equal_to: filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to: filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to: filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to: filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date: filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date: filter_by_reservation_overlaps_end_date, result_sort: result_sort, hydrate_related_items: hydrate_related_items, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add an Asset Reservation.
    #
    # Keys: related_items, id, exhibitday_url, asset_type_id, asset_id, asset_name, is_asset_owned_by_this_workspace, event_id, event_name, reservation_date, return_date, storage_location_id, storage_location_name, quantity, quantity_adjustment, is_quantity_editable, notes, shipping_logistics_id, is_flagged, is_starred, is_checked, asset_reservation_created_timestamp, optional_accessories, logistical_records, attachments, record_revision.
    #
    # @param asset_type_id [Integer] The type of Asset to reserve. Capital tracks one item; Collateral tracks quantities. Supply this with the Asset ID.
    # @param asset_id [Integer] The ID of the Asset to reserve.
    # @param reservation_date [String, Date] The checkout date.
    # @param event_id [Integer] The Event for the new reservation.
    # @param return_date [String, Date] The reservation’s return date.
    # @param storage_location_id [Integer] The Storage Location from which to reserve Collateral.
    # @param quantity [Numeric] The quantity of Collateral to reserve.
    # @param shipping_logistics_id [Integer] The Shipping Logistics choice. Omit for Unspecified.
    # @param notes [String] Reservation Notes, or the description of an Other Purpose reservation.
    # @param is_flagged [Boolean] Whether to flag this reservation.
    # @param is_starred [Boolean] Whether to star this reservation.
    # @param is_checked [Boolean] Whether to mark this reservation as checked.
    # @param optional_accessories [Array<Hash>] The complete Optional Accessory selection for a Capital reservation. Keys: optional_accessory_id, quantity.
    # @param notify_new_reservation [Boolean] Whether to notify eligible Storage Location followers.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-reservations
    def create(asset_type_id:, asset_id:, reservation_date:, event_id: NOT_GIVEN, return_date: NOT_GIVEN, storage_location_id: NOT_GIVEN, quantity: NOT_GIVEN, shipping_logistics_id: NOT_GIVEN, notes: NOT_GIVEN, is_flagged: NOT_GIVEN, is_starred: NOT_GIVEN, is_checked: NOT_GIVEN, optional_accessories: NOT_GIVEN, notify_new_reservation: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/assets/reservations", retries: :safe_with_idempotency_key, body: { "asset_type_id": asset_type_id, "asset_id": asset_id, "reservation_date": reservation_date, "event_id": event_id, "return_date": return_date, "storage_location_id": storage_location_id, "quantity": quantity, "shipping_logistics_id": shipping_logistics_id, "notes": notes, "is_flagged": is_flagged, "is_starred": is_starred, "is_checked": is_checked, "optional_accessories": optional_accessories, "notify_new_reservation": notify_new_reservation }, idempotency_key: idempotency_key)
    end

    # Update an Asset Reservation.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param id [Integer] The reservation’s ID.
    # @param new_event_id [Integer] A new Event for this reservation, or null for Other Purpose.
    # @param reservation_date [String, Date] A replacement checkout date.
    # @param return_date [String, Date] The reservation’s return date.
    # @param storage_location_id [Integer] The Storage Location from which to reserve Collateral.
    # @param quantity [Numeric] The quantity of Collateral to reserve.
    # @param shipping_logistics_id [Integer] The Shipping Logistics choice. Omit to keep the current choice.
    # @param notes [String] Reservation Notes, or the description of an Other Purpose reservation.
    # @param is_flagged [Boolean] Whether to flag this reservation.
    # @param is_starred [Boolean] Whether to star this reservation.
    # @param is_checked [Boolean] Whether to mark this reservation as checked.
    # @param optional_accessories [Array<Hash>] The complete Optional Accessory selection for a Capital reservation. Keys: optional_accessory_id, quantity.
    # @param notify_reservation_update [Boolean] Whether to notify eligible followers about a meaningful reservation change.
    # @param expected_revision [String] The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#patch-v1-assets-reservations
    def update(asset_type_id:, id:, new_event_id: NOT_GIVEN, reservation_date: NOT_GIVEN, return_date: NOT_GIVEN, storage_location_id: NOT_GIVEN, quantity: NOT_GIVEN, shipping_logistics_id: NOT_GIVEN, notes: NOT_GIVEN, is_flagged: NOT_GIVEN, is_starred: NOT_GIVEN, is_checked: NOT_GIVEN, optional_accessories: NOT_GIVEN, notify_reservation_update: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/assets/reservations", retries: :not_safe, body: { "asset_type_id": asset_type_id, "id": id, "new_event_id": new_event_id, "reservation_date": reservation_date, "return_date": return_date, "storage_location_id": storage_location_id, "quantity": quantity, "shipping_logistics_id": shipping_logistics_id, "notes": notes, "is_flagged": is_flagged, "is_starred": is_starred, "is_checked": is_checked, "optional_accessories": optional_accessories, "notify_reservation_update": notify_reservation_update, "expected_revision": expected_revision })
    end

    # Retrieve Reservation Cancellation Options.
    #
    # Keys: asset_type_id, asset_id, reservation_id, is_event_reservation, can_cancel, can_choose_inventory_outcome, is_recorded_history, suggested_inventory_outcome, has_suggested_outcome, requires_explicit_inventory_outcome, unavailable_message, inventory_outcomes, can_record_return, suggested_return_quantity, suggested_return_date, suggested_receiving_storage_location_id, receiving_storage_locations.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param id [Integer] The reservation’s ID.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservation_cancellation_inventory_options
    def cancellation_inventory_options(asset_type_id, id)
      @transport.request(:get, "/v1/assets/reservation_cancellation_inventory_options", retries: :safe, query: { "asset_type_id": asset_type_id, "id": id })
    end

    # Cancel an Asset Reservation.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param asset_type_id [Integer] The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
    # @param id [Integer] The reservation’s ID.
    # @param inventory_outcome [String] The exact outcome value to apply from the current options response.
    # @param return_quantity [Numeric] The quantity actually returned.
    # @param return_date [String, Date] The actual return date.
    # @param receiving_storage_location_id [Integer] The Storage Location receiving the return.
    # @param notify_reservation_cancellation [Boolean] Whether to notify eligible followers of the affected locations.
    # @param expected_revision [String] The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-cancel_reservation
    def cancel(asset_type_id:, id:, inventory_outcome: NOT_GIVEN, return_quantity: NOT_GIVEN, return_date: NOT_GIVEN, receiving_storage_location_id: NOT_GIVEN, notify_reservation_cancellation: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:post, "/v1/assets/cancel_reservation", retries: :not_safe, body: { "asset_type_id": asset_type_id, "id": id, "inventory_outcome": inventory_outcome, "return_quantity": return_quantity, "return_date": return_date, "receiving_storage_location_id": receiving_storage_location_id, "notify_reservation_cancellation": notify_reservation_cancellation, "expected_revision": expected_revision })
    end
  end

  # Calls for assets pull sheet.
  class AssetsPullSheetResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Export an Asset Pull Sheet.
    #
    # @param event_id [Integer] The ID of the Event whose Pull Sheet you want to create.
    # @param file_format [String] Choose a printable Pull Sheet or an editable Word document. Omit for a PDF. Values are case-insensitive; a supplied blank, null or unsupported value is refused.
    # @param title [String] An optional heading for this Pull Sheet.
    # @param instructions [String] Optional special instructions printed at the top.
    # @param include_internal_identifier [Boolean] Whether to include the Asset’s internal identifier.
    # @param include_make_or_model [Boolean] Whether to include the type, make or model.
    # @param include_weight [Boolean] Whether to include item weight.
    # @param include_packaged_weight [Boolean] Whether to include packaged weight.
    # @param include_dimensions [Boolean] Whether to include item dimensions.
    # @param include_packaged_dimensions [Boolean] Whether to include packaged dimensions.
    # @param include_storage_location [Boolean] Whether to include the Storage Location.
    # @param include_storage_area [Boolean] Whether to include the storage area.
    # @param include_pull_notes [Boolean] Whether to include pull notes.
    # @param include_shipping_logistics [Boolean] Whether to include Shipping Logistics.
    # @param include_reservation_date [Boolean] Whether to include reservation and return dates.
    # @param include_reservation_notes [Boolean] Whether to include reservation notes.
    # @param include_pulled_checkboxes [Boolean] Whether to print a Pulled checkbox for each reservation and Optional Accessory.
    # @param include_returned_checkboxes [Boolean] Whether to print a Returned checkbox for each reservation and Optional Accessory.
    # @param filter_by_asset_type_ids [Array<String>] Only include selected Asset types. Send a comma-separated string or a JSON array of the IDs; omit it for both types. A supplied list must be nonempty and contain no duplicates.
    # @param filter_by_shipping_logistics_ids [Array<String>] Only include these Shipping Logistics choices.
    # @param filter_by_storage_location_ids [Array<String>] Only include selected reservations associated with these Storage Location IDs.
    # @param flags [String] Only include reservations matching any selected marker. Send comma-separated choices or a JSON array of them; omit this filter to include all markers. Values are case-insensitive; a supplied list must be nonempty and contain no duplicates.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=pull-sheet#get-v1-assets-pull_sheet-export
    def export(event_id, file_format: NOT_GIVEN, title: NOT_GIVEN, instructions: NOT_GIVEN, include_internal_identifier: NOT_GIVEN, include_make_or_model: NOT_GIVEN, include_weight: NOT_GIVEN, include_packaged_weight: NOT_GIVEN, include_dimensions: NOT_GIVEN, include_packaged_dimensions: NOT_GIVEN, include_storage_location: NOT_GIVEN, include_storage_area: NOT_GIVEN, include_pull_notes: NOT_GIVEN, include_shipping_logistics: NOT_GIVEN, include_reservation_date: NOT_GIVEN, include_reservation_notes: NOT_GIVEN, include_pulled_checkboxes: NOT_GIVEN, include_returned_checkboxes: NOT_GIVEN, filter_by_asset_type_ids: NOT_GIVEN, filter_by_shipping_logistics_ids: NOT_GIVEN, filter_by_storage_location_ids: NOT_GIVEN, flags: NOT_GIVEN)
      @transport.request(:get, "/v1/assets/pull_sheet/export", retries: :safe, query: { "event_id": event_id, "file_format": file_format, "title": title, "instructions": instructions, "include_internal_identifier": include_internal_identifier, "include_make_or_model": include_make_or_model, "include_weight": include_weight, "include_packaged_weight": include_packaged_weight, "include_dimensions": include_dimensions, "include_packaged_dimensions": include_packaged_dimensions, "include_storage_location": include_storage_location, "include_storage_area": include_storage_area, "include_pull_notes": include_pull_notes, "include_shipping_logistics": include_shipping_logistics, "include_reservation_date": include_reservation_date, "include_reservation_notes": include_reservation_notes, "include_pulled_checkboxes": include_pulled_checkboxes, "include_returned_checkboxes": include_returned_checkboxes, "filter_by_asset_type_ids": filter_by_asset_type_ids, "filter_by_shipping_logistics_ids": filter_by_shipping_logistics_ids, "filter_by_storage_location_ids": filter_by_storage_location_ids, "flags": flags }, binary: true)
    end
  end

  # Calls for assets images.
  class AssetsImagesResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve All Asset Images.
    #
    # Each record has these keys: asset_id, image_filename, display_rank, image_last_update_timestamp.
    #
    # @param asset_id [Integer] The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
    # @return [Array<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images
    def list(asset_id)
      @transport.request(:get, "/v1/assets/images", retries: :safe, query: { "asset_id": asset_id })
    end

    # Retrieve an Asset's images with the revision needed to reorder them safely.
    #
    # Keys: record_revision, images.
    #
    # @param asset_id [Integer] The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images
    def get_gallery(asset_id)
      @transport.request(:get, "/v1/assets/images", retries: :safe, query: { "asset_id": asset_id, "$include_record_revision": true })
    end

    # Add an Asset Image.
    #
    # Keys: asset_id, image_filename, display_rank, image_last_update_timestamp.
    #
    # @param asset_id [Integer] The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param file [Pathname, File, Array(String, String)] One PNG, JPEG or GIF image.
    # @param crop [String] An optional crop rectangle in the uploaded image's raw pixels.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#post-v1-assets-images
    def upload(asset_id:, file:, crop: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/assets/images", retries: :safe_with_idempotency_key, form: { "asset_id": asset_id, "file": file, "crop": crop }, idempotency_key: idempotency_key)
    end

    # Delete an Asset Image.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param asset_id [Integer] The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param image_filename [String] The image_filename from this Asset's image list.
    # @param expected_revision [String] The record_revision returned by GET /v1/assets/images with $include_record_revision=true. Include it to avoid overwriting changes to its image gallery. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#delete-v1-assets-images
    def delete(asset_id, image_filename, expected_revision: NOT_GIVEN)
      @transport.request(:delete, "/v1/assets/images", retries: :safe, query: { "asset_id": asset_id, "image_filename": image_filename, "expected_revision": expected_revision })
    end

    # Reorder Asset Images.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param asset_id [Integer] The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param image_filenames [Array<String>] Every current image filename, once each, in the desired order.
    # @param expected_revision [String] The record_revision returned by GET /v1/assets/images with $include_record_revision=true. Include it to avoid overwriting changes to its image gallery. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#patch-v1-assets-images-order
    def reorder(asset_id:, image_filenames:, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/assets/images/order", retries: :safe, body: { "asset_id": asset_id, "image_filenames": image_filenames, "expected_revision": expected_revision })
    end

    # Download an Asset Image.
    #
    # @param asset_id [Integer] The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
    # @param image_filename [String] The image_filename from this Asset's image list.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images-download
    def download(asset_id, image_filename)
      @transport.request(:get, "/v1/assets/images/download", retries: :safe, query: { "asset_id": asset_id, "image_filename": image_filename }, binary: true)
    end
  end

  # Calls for assets logs.
  class AssetsLogsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve an Asset's Logs.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param asset_id [Integer] The ID of the Asset whose history you want to read.
    # @param filter_by_actor_user_id [String] Only return entries written by this user.
    # @param filter_by_log_entry_contains_text [String] Only return entries containing this text.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Only return entries at or after this timestamp.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Only return entries at or before this timestamp.
    # @param filter_by_event_id [Integer] Only return entries filed under this Event ID in your workspace’s history.
    # @param filter_by_event_tab_id [Integer] Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param limit [Integer] The maximum number of matching entries to return.
    # @param offset [Integer] The number of matching entries to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=logs#get-v1-assets-logs
    def list(asset_id, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets/logs", retries: :safe, query: { "asset_id": asset_id, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type, "$result_sort": result_sort, "$limit": limit, "$offset": offset }))
    end

    # Retrieve an Asset's Logs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param asset_id [Integer] The ID of the Asset whose history you want to read.
    # @param filter_by_actor_user_id [String] Only return entries written by this user.
    # @param filter_by_log_entry_contains_text [String] Only return entries containing this text.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Only return entries at or after this timestamp.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Only return entries at or before this timestamp.
    # @param filter_by_event_id [Integer] Only return entries filed under this Event ID in your workspace’s history.
    # @param filter_by_event_tab_id [Integer] Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=logs#get-v1-assets-logs
    def list_all(asset_id, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(asset_id, filter_by_actor_user_id: filter_by_actor_user_id, filter_by_log_entry_contains_text: filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to: filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to: filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id: filter_by_event_id, filter_by_event_tab_id: filter_by_event_tab_id, filter_by_context_type: filter_by_context_type, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for financials annual budgets.
  class FinancialsAnnualBudgetsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Annual Budgets.
    #
    # Each record has these keys: exhibitday_url, id, budget_year, fiscal_start_date, fiscal_end_date, planned_num_events, actual_num_events, planned_exhibit_amount, planned_sponsorship_amount, allocated_event_amount, actual_exhibit_amount, actual_sponsorship_amount, planned_annual_misc_amount, actual_annual_misc_amount, total_planned_amount, total_actual_amount, variance, notes, annual_budget_created_timestamp, annual_budget_last_update_timestamp, record_revision.
    #
    # @param filter_by_budget_year [Numeric] Return only the saved budget for this year. Omit to list all saved budget years. A year that hasn't been set up returns an empty list.
    # @param limit [Integer] The maximum number of rows to return. Omit to return all remaining matching rows.
    # @param offset [Integer] How many matching rows to skip.
    # @param include_record_revision [Boolean] Set to `true` to include each year's `record_revision`. Send that value as `expected_revision` when you update the same year to check for conflicting changes. Changes to formatting saved in ExhibitDay can change the revision even when the Notes look the same.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets
    def list(filter_by_budget_year: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, include_record_revision: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/financials/annual_budgets", retries: :safe, query: { "filter_by_budget_year": filter_by_budget_year, "$limit": limit, "$offset": offset, "$include_record_revision": include_record_revision }))
    end

    # Retrieve Annual Budgets. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: exhibitday_url, id, budget_year, fiscal_start_date, fiscal_end_date, planned_num_events, actual_num_events, planned_exhibit_amount, planned_sponsorship_amount, allocated_event_amount, actual_exhibit_amount, actual_sponsorship_amount, planned_annual_misc_amount, actual_annual_misc_amount, total_planned_amount, total_actual_amount, variance, notes, annual_budget_created_timestamp, annual_budget_last_update_timestamp, record_revision.
    #
    # @param filter_by_budget_year [Numeric] Return only the saved budget for this year. Omit to list all saved budget years. A year that hasn't been set up returns an empty list.
    # @param include_record_revision [Boolean] Set to `true` to include each year's `record_revision`. Send that value as `expected_revision` when you update the same year to check for conflicting changes. Changes to formatting saved in ExhibitDay can change the revision even when the Notes look the same.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets
    def list_all(filter_by_budget_year: NOT_GIVEN, include_record_revision: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_budget_year: filter_by_budget_year, include_record_revision: include_record_revision, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Update an Annual Budget.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param budget_year [Numeric] The budget year to update. To set up an eligible year, supply at least one budget field and omit `expected_revision`. A saved budget cannot be moved to a different year.
    # @param planned_num_events [Numeric] The planned number of Events, as a whole number from 0 through 2,147,483,647. Omit or leave blank to keep the current number. This field cannot be cleared.
    # @param planned_exhibit_amount [Numeric] The planned Exhibit amount in your workspace currency, from 0 through 999,999,999,999,999.99. Send a number without currency symbols or grouping commas. Values are rounded to two decimal places with midpoint values away from zero, matching the budget editor. Omit or leave blank to keep the current amount
    # @param planned_sponsorship_amount [Numeric] The planned Sponsorship amount in your workspace currency, from 0 through 999,999,999,999,999.99. Send a number without currency symbols or grouping commas. Values are rounded to two decimal places with midpoint values away from zero, matching the budget editor. Omit or leave blank to keep the current amount
    # @param notes [String] Send Budget Notes as plain text with line breaks. Omit or leave blank to keep the current Notes. Send `null` to clear them. When saved Notes already exceed a limit, an update can keep or shorten them.
    # @param expected_revision [String] The revision from the same Annual Budget year. Omit it to initialize an available missing year or save without a revision check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=4#patch-v1-financials-annual_budgets
    def update(budget_year:, planned_num_events: NOT_GIVEN, planned_exhibit_amount: NOT_GIVEN, planned_sponsorship_amount: NOT_GIVEN, notes: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/financials/annual_budgets", retries: :safe, body: { "budget_year": budget_year, "planned_num_events": planned_num_events, "planned_exhibit_amount": planned_exhibit_amount, "planned_sponsorship_amount": planned_sponsorship_amount, "notes": notes, "expected_revision": expected_revision })
    end
  end

  # Calls for financials cost center breakdown.
  class FinancialsCostCenterBreakdownResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Costs by Cost Center.
    #
    # Each record has these keys: cost_center_id, cost_center, expense_type, event_id, event_name, booth_reservation, booth_services, attendee_registration_and_tickets, travel_reservations, giveaways, shipments, sponsorships, event_activities, misc_expenses_and_credits, total.
    #
    # @param filter_by_budget_year [Numeric] The saved budget year to report on. See `GET /v1/references/budget_years` for available years.
    # @param filter_by_cost_center_id [Integer] Omit for all cost centers, use `0` for costs marked Not Specified, or use a cost center ID from your workspace.
    # @param limit [Integer] The maximum number of rows to return. Omit to return all remaining matching rows.
    # @param offset [Integer] How many matching rows to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown
    def list(filter_by_budget_year, filter_by_cost_center_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/financials/cost_center_breakdown", retries: :safe, query: { "filter_by_budget_year": filter_by_budget_year, "filter_by_cost_center_id": filter_by_cost_center_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Costs by Cost Center. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: cost_center_id, cost_center, expense_type, event_id, event_name, booth_reservation, booth_services, attendee_registration_and_tickets, travel_reservations, giveaways, shipments, sponsorships, event_activities, misc_expenses_and_credits, total.
    #
    # @param filter_by_budget_year [Numeric] The saved budget year to report on. See `GET /v1/references/budget_years` for available years.
    # @param filter_by_cost_center_id [Integer] Omit for all cost centers, use `0` for costs marked Not Specified, or use a cost center ID from your workspace.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown
    def list_all(filter_by_budget_year, filter_by_cost_center_id: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_budget_year, filter_by_cost_center_id: filter_by_cost_center_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for financials budgets.
  class FinancialsBudgetsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Export Annual Budget Allocation Breakdown.
    #
    # @param budget_year [Numeric] The saved Annual Budget year to export.
    # @return [DownloadedFile]
    # @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-budgets-export
    def export(budget_year)
      @transport.request(:get, "/v1/financials/budgets/export", retries: :safe, query: { "budget_year": budget_year }, binary: true)
    end
  end

  # Calls for financials event costs.
  class FinancialsEventCostsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Event Costs.
    #
    # Each record has these keys: id, cost_type_id, cost_type, cost_subtype, details, cost, amount, amount_cost_center_breakdown, payment_due_date, payment_status, next_payment_due_date, next_partial_payment_due_date, payment_notes, event.
    #
    # @param filter_by_event_id [Integer] Return costs for this Event only. Omit to return costs for all Events that match the other filters.
    # @param filter_by_event_start_date_greater_than_or_equal_to [String, Date] Include Events that start on or after this date.
    # @param filter_by_event_start_date_smaller_than_or_equal_to [String, Date] Include Events that start on or before this date.
    # @param filter_by_event_end_date_greater_than_or_equal_to [String, Date] Include Events that end on or after this date.
    # @param filter_by_event_end_date_smaller_than_or_equal_to [String, Date] Include Events that end on or before this date.
    # @param filter_by_event_start_date_category [String] Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
    # @param filter_by_budget_year [Numeric] Include Events that start in this fiscal year, using the same fiscal-year start month as Annual Budgets. Events must also match any start or end date filters you supply. Use either this filter or `filter_by_event_start_date_category`. If the date bounds don't overlap, the response contains an empty list and a warning.
    # @param limit [Integer] The maximum number of cost records to return. Omit to return all remaining matches. Use `$offset` for paging. `total_records` and the `X-Total-Count` header give the full count. `has_more` tells you whether more records are available.
    # @param offset [Integer] How many cost records to skip. For the next page, add the number of records you received to the current offset.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=event-costs#get-v1-financials-event_costs
    def list(filter_by_event_id: NOT_GIVEN, filter_by_event_start_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_event_start_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_end_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_event_end_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_start_date_category: NOT_GIVEN, filter_by_budget_year: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/financials/event_costs", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_event_start_date_greater_than_or_equal_to": filter_by_event_start_date_greater_than_or_equal_to, "filter_by_event_start_date_smaller_than_or_equal_to": filter_by_event_start_date_smaller_than_or_equal_to, "filter_by_event_end_date_greater_than_or_equal_to": filter_by_event_end_date_greater_than_or_equal_to, "filter_by_event_end_date_smaller_than_or_equal_to": filter_by_event_end_date_smaller_than_or_equal_to, "filter_by_event_start_date_category": filter_by_event_start_date_category, "filter_by_budget_year": filter_by_budget_year, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Event Costs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, cost_type_id, cost_type, cost_subtype, details, cost, amount, amount_cost_center_breakdown, payment_due_date, payment_status, next_payment_due_date, next_partial_payment_due_date, payment_notes, event.
    #
    # @param filter_by_event_id [Integer] Return costs for this Event only. Omit to return costs for all Events that match the other filters.
    # @param filter_by_event_start_date_greater_than_or_equal_to [String, Date] Include Events that start on or after this date.
    # @param filter_by_event_start_date_smaller_than_or_equal_to [String, Date] Include Events that start on or before this date.
    # @param filter_by_event_end_date_greater_than_or_equal_to [String, Date] Include Events that end on or after this date.
    # @param filter_by_event_end_date_smaller_than_or_equal_to [String, Date] Include Events that end on or before this date.
    # @param filter_by_event_start_date_category [String] Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
    # @param filter_by_budget_year [Numeric] Include Events that start in this fiscal year, using the same fiscal-year start month as Annual Budgets. Events must also match any start or end date filters you supply. Use either this filter or `filter_by_event_start_date_category`. If the date bounds don't overlap, the response contains an empty list and a warning.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=event-costs#get-v1-financials-event_costs
    def list_all(filter_by_event_id: NOT_GIVEN, filter_by_event_start_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_event_start_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_end_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_event_end_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_start_date_category: NOT_GIVEN, filter_by_budget_year: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, filter_by_event_start_date_greater_than_or_equal_to: filter_by_event_start_date_greater_than_or_equal_to, filter_by_event_start_date_smaller_than_or_equal_to: filter_by_event_start_date_smaller_than_or_equal_to, filter_by_event_end_date_greater_than_or_equal_to: filter_by_event_end_date_greater_than_or_equal_to, filter_by_event_end_date_smaller_than_or_equal_to: filter_by_event_end_date_smaller_than_or_equal_to, filter_by_event_start_date_category: filter_by_event_start_date_category, filter_by_budget_year: filter_by_budget_year, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for financials misc annual expenses.
  class FinancialsMiscAnnualExpensesResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Single Annual Miscellaneous Expense by ID.
    #
    # Keys: id, budget_year, description, planned_amount, cost, record_revision.
    #
    # @param id [Integer] The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/financials/misc_annual_expenses/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # List Annual Miscellaneous Expenses.
    #
    # Each record has these keys: id, budget_year, description, planned_amount, cost, record_revision.
    #
    # @param filter_by_budget_year [Numeric] Only list the expenses of this budget year, for example 2030. Omit it for every year. GET /v1/references/budget_years lists the years you can choose, with or without a saved budget.
    # @param limit [Integer] The most expenses to return, as a whole number of 1 or more. Omit it for all remaining expenses.
    # @param offset [Integer] How many expenses to skip before the first one returned (0 by default).
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses
    def list(filter_by_budget_year: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/financials/misc_annual_expenses", retries: :safe, query: { "filter_by_budget_year": filter_by_budget_year, "$limit": limit, "$offset": offset }))
    end

    # List Annual Miscellaneous Expenses. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, budget_year, description, planned_amount, cost, record_revision.
    #
    # @param filter_by_budget_year [Numeric] Only list the expenses of this budget year, for example 2030. Omit it for every year. GET /v1/references/budget_years lists the years you can choose, with or without a saved budget.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses
    def list_all(filter_by_budget_year: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_budget_year: filter_by_budget_year, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Create an Annual Miscellaneous Expense.
    #
    # Keys: id, budget_year, description, planned_amount, cost, record_revision.
    #
    # @param budget_year [Numeric] The budget year to add the expense to, such as 2026. Choose a year from GET /v1/references/budget_years. If that year does not have an annual budget yet, ExhibitDay creates it with zero planned budgets, the same way the Annual Budgets page does.
    # @param description [String] The description shown under Annual Budgets, up to 500 characters. Omit it or leave it blank to use Misc. Expense.
    # @param planned_amount [Numeric] The amount you plan to spend on this annual expense. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#post-v1-financials-misc_annual_expenses
    def create(budget_year:, description: NOT_GIVEN, planned_amount: NOT_GIVEN, cost: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/financials/misc_annual_expenses", retries: :safe_with_idempotency_key, body: { "budget_year": budget_year, "description": description, "planned_amount": planned_amount, "cost": cost }, idempotency_key: idempotency_key)
    end

    # Update an Annual Miscellaneous Expense.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense.
    # @param budget_year [Numeric] Optionally confirm the budget year for this expense. If supplied, it must match the current year; an existing expense cannot be moved to another budget year.
    # @param description [String] The description shown under Annual Budgets, up to 500 characters. Omit it or send a blank value to keep the current description. Send `null` to use Misc. Expense.
    # @param planned_amount [Numeric] The amount you plan to spend on this annual expense. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
    # @param cost [Numeric, Hash] The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#patch-v1-financials-misc_annual_expenses
    def update(id:, budget_year: NOT_GIVEN, description: NOT_GIVEN, planned_amount: NOT_GIVEN, cost: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/financials/misc_annual_expenses", retries: :safe, body: { "id": id, "budget_year": budget_year, "description": description, "planned_amount": planned_amount, "cost": cost, "expected_revision": expected_revision })
    end

    # Delete an Annual Miscellaneous Expense.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#delete-v1-financials-misc_annual_expenses
    def delete(id)
      @transport.request(:delete, "/v1/financials/misc_annual_expenses", retries: :safe, query: { "id": id })
    end
  end

  # Calls for financials misc annual expense costs.
  class FinancialsMiscAnnualExpenseCostsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Miscellaneous Annual Expense Costs.
    #
    # Each record has these keys: id, budget_year, description, planned_amount, cost, actual_amount, actual_amount_cost_center_breakdown.
    #
    # @param filter_by_budget_year [Numeric] Only return the miscellaneous annual expense costs of this budget year, for example 2030. Omit it (or send all) for every year. budget_year is an older name for this parameter and is still accepted; send one of them.
    # @param limit [Integer] The most cost records to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching cost record and has_more is true while more pages follow (the X-Total-Count header carries the total too).
    # @param offset [Integer] How many cost records to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of cost records you received to $offset.
    # @param budget_year [Numeric] Older name for filter_by_budget_year, still accepted. The specific budget year that you would like to retrieve miscellaneous annual expense costs for (e.g., 2026).
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs
    def list(filter_by_budget_year: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, budget_year: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/financials/misc_annual_expense_costs", retries: :safe, query: { "filter_by_budget_year": filter_by_budget_year, "$limit": limit, "$offset": offset, "budget_year": budget_year }))
    end

    # Retrieve Miscellaneous Annual Expense Costs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, budget_year, description, planned_amount, cost, actual_amount, actual_amount_cost_center_breakdown.
    #
    # @param filter_by_budget_year [Numeric] Only return the miscellaneous annual expense costs of this budget year, for example 2030. Omit it (or send all) for every year. budget_year is an older name for this parameter and is still accepted; send one of them.
    # @param budget_year [Numeric] Older name for filter_by_budget_year, still accepted. The specific budget year that you would like to retrieve miscellaneous annual expense costs for (e.g., 2026).
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs
    def list_all(filter_by_budget_year: NOT_GIVEN, budget_year: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_budget_year: filter_by_budget_year, budget_year: budget_year, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for workspace settings users.
  class WorkspaceSettingsUsersResource
    # @return [WorkspaceSettingsUsersInvolvementsResource]
    attr_reader :involvements

    # @return [WorkspaceSettingsUsersLogsResource]
    attr_reader :logs

    # @return [WorkspaceSettingsUsersInvitationsResource]
    attr_reader :invitations

    # @api private
    def initialize(transport)
      @transport = transport
      @involvements = WorkspaceSettingsUsersInvolvementsResource.new(transport)
      @logs = WorkspaceSettingsUsersLogsResource.new(transport)
      @invitations = WorkspaceSettingsUsersInvitationsResource.new(transport)
    end

    # Retrieve a Single Workspace User or Resource by ID.
    #
    # Keys: id, exhibitday_url, is_resource, first_name, last_name, display_name, email, organization, title, phone_number, profile_photo_url, workspace_role_id, workspace_role, workspace_member_joined_timestamp, permissions, admin_notes, default_event_attendee_role.
    #
    # @param id [String] The user id of the active user or Resource in this workspace. Use the value from /v1/workspace_settings/users and treat it as text.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-info
    def get(id)
      @transport.request(:get, "/v1/workspace_settings/users/info", retries: :safe, query: { "id": id })
    end

    # Retrieve Workspace Users and Resources.
    #
    # Each record has these keys: id, exhibitday_url, is_resource, first_name, last_name, display_name, email, organization, title, phone_number, profile_photo_url, workspace_role_id, workspace_role, workspace_member_joined_timestamp, permissions.
    #
    # @param filter_by_user_ids [Array<String>] Only return the matching active users or Resources. Send one ID or an array of IDs from this workspace's Users list. Omit or send [] for no ID filter. Each ID allows up to 128 characters. IDs are case-sensitive text, not numbers. No matches returns an empty list.
    # @param filter_by_name_contains_text [String] Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched.
    # @param filter_by_email [String] Only include the user or Resource with this email address (a Resource's recorded contact email). The whole address must match; letter case, accents and surrounding spaces are ignored.
    # @param filter_by_workspace_role_id [Integer] Only include members with this workspace role: 1 (Admin), 2 (Team Member), 3 (Guest) or 4 (Resource). Leave it out for every role.
    # @param filter_by_is_resource [Boolean] Pass true to return only Resources, or false to return only users who can sign in. Leave it out to include both.
    # @param hydrate_permissions [Boolean] Pass true to include each user's current effective permissions and all five content restrictions. The default is false, which leaves permissions=null for users. Resources always have permissions=null.
    # @param limit [Integer] The most matching records to return (a whole number of 1 or more). Leave it out to return all remaining matching records.
    # @param offset [Integer] How many matching records to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
    # @param result_sort [String] Order workspace members by their opaque user IDs (the default, ascending; membership ID breaks ties), or by display name as ExhibitDay shows it in your workspace's name format, such as `Jane Smith` or `Smith, Jane` (user ID breaks ties). Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users
    def list(filter_by_user_ids: NOT_GIVEN, filter_by_name_contains_text: NOT_GIVEN, filter_by_email: NOT_GIVEN, filter_by_workspace_role_id: NOT_GIVEN, filter_by_is_resource: NOT_GIVEN, hydrate_permissions: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, result_sort: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/workspace_settings/users", retries: :safe, query: { "filter_by_user_ids": filter_by_user_ids, "filter_by_name_contains_text": filter_by_name_contains_text, "filter_by_email": filter_by_email, "filter_by_workspace_role_id": filter_by_workspace_role_id, "filter_by_is_resource": filter_by_is_resource, "hydrate_permissions": hydrate_permissions, "$limit": limit, "$offset": offset, "$result_sort": result_sort }))
    end

    # Retrieve Workspace Users and Resources. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, is_resource, first_name, last_name, display_name, email, organization, title, phone_number, profile_photo_url, workspace_role_id, workspace_role, workspace_member_joined_timestamp, permissions.
    #
    # @param filter_by_user_ids [Array<String>] Only return the matching active users or Resources. Send one ID or an array of IDs from this workspace's Users list. Omit or send [] for no ID filter. Each ID allows up to 128 characters. IDs are case-sensitive text, not numbers. No matches returns an empty list.
    # @param filter_by_name_contains_text [String] Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched.
    # @param filter_by_email [String] Only include the user or Resource with this email address (a Resource's recorded contact email). The whole address must match; letter case, accents and surrounding spaces are ignored.
    # @param filter_by_workspace_role_id [Integer] Only include members with this workspace role: 1 (Admin), 2 (Team Member), 3 (Guest) or 4 (Resource). Leave it out for every role.
    # @param filter_by_is_resource [Boolean] Pass true to return only Resources, or false to return only users who can sign in. Leave it out to include both.
    # @param hydrate_permissions [Boolean] Pass true to include each user's current effective permissions and all five content restrictions. The default is false, which leaves permissions=null for users. Resources always have permissions=null.
    # @param result_sort [String] Order workspace members by their opaque user IDs (the default, ascending; membership ID breaks ties), or by display name as ExhibitDay shows it in your workspace's name format, such as `Jane Smith` or `Smith, Jane` (user ID breaks ties). Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users
    def list_all(filter_by_user_ids: NOT_GIVEN, filter_by_name_contains_text: NOT_GIVEN, filter_by_email: NOT_GIVEN, filter_by_workspace_role_id: NOT_GIVEN, filter_by_is_resource: NOT_GIVEN, hydrate_permissions: NOT_GIVEN, result_sort: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_user_ids: filter_by_user_ids, filter_by_name_contains_text: filter_by_name_contains_text, filter_by_email: filter_by_email, filter_by_workspace_role_id: filter_by_workspace_role_id, filter_by_is_resource: filter_by_is_resource, hydrate_permissions: hydrate_permissions, result_sort: result_sort, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for workspace settings logs.
  class WorkspaceSettingsLogsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve Workspace Logs.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param limit [Integer] The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries.
    # @param offset [Integer] How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param filter_by_actor_user_id [String] Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
    # @param filter_by_log_entry_contains_text [String] Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
    # @param filter_by_event_id [Integer] Only include entries filed under this Event id in your workspace history.
    # @param filter_by_event_tab_id [Integer] Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @param filter_by_asset_id [Integer] Only include entries filed under this Asset id. Supply a positive whole number.
    # @param filter_by_storage_location_id [Integer] Only include entries filed under this Storage Location id. Supply a positive whole number.
    # @param filter_by_task_id [Integer] Only include entries filed under this Task id. Supply a positive whole number.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=logs#get-v1-workspace_settings-logs
    def list(limit: NOT_GIVEN, offset: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN, filter_by_asset_id: NOT_GIVEN, filter_by_storage_location_id: NOT_GIVEN, filter_by_task_id: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/workspace_settings/logs", retries: :safe, query: { "$limit": limit, "$offset": offset, "$result_sort": result_sort, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type, "filter_by_asset_id": filter_by_asset_id, "filter_by_storage_location_id": filter_by_storage_location_id, "filter_by_task_id": filter_by_task_id }))
    end

    # Retrieve Workspace Logs. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, log_entry_created_timestamp, actor_user_id, actor_display_name, log_entry, event_id, event_name, event_tab_id, task_id, task_name, asset_id, asset_name, storage_location_id, storage_location_name.
    #
    # @param result_sort [String] Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
    # @param filter_by_actor_user_id [String] Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
    # @param filter_by_log_entry_contains_text [String] Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
    # @param filter_by_create_timestamp_greater_than_or_equal_to [String] Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
    # @param filter_by_create_timestamp_smaller_than_or_equal_to [String] Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
    # @param filter_by_event_id [Integer] Only include entries filed under this Event id in your workspace history.
    # @param filter_by_event_tab_id [Integer] Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
    # @param filter_by_context_type [String] Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
    # @param filter_by_asset_id [Integer] Only include entries filed under this Asset id. Supply a positive whole number.
    # @param filter_by_storage_location_id [Integer] Only include entries filed under this Storage Location id. Supply a positive whole number.
    # @param filter_by_task_id [Integer] Only include entries filed under this Task id. Supply a positive whole number.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=6&topic=logs#get-v1-workspace_settings-logs
    def list_all(result_sort: NOT_GIVEN, filter_by_actor_user_id: NOT_GIVEN, filter_by_log_entry_contains_text: NOT_GIVEN, filter_by_create_timestamp_greater_than_or_equal_to: NOT_GIVEN, filter_by_create_timestamp_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_id: NOT_GIVEN, filter_by_event_tab_id: NOT_GIVEN, filter_by_context_type: NOT_GIVEN, filter_by_asset_id: NOT_GIVEN, filter_by_storage_location_id: NOT_GIVEN, filter_by_task_id: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(result_sort: result_sort, filter_by_actor_user_id: filter_by_actor_user_id, filter_by_log_entry_contains_text: filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to: filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to: filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id: filter_by_event_id, filter_by_event_tab_id: filter_by_event_tab_id, filter_by_context_type: filter_by_context_type, filter_by_asset_id: filter_by_asset_id, filter_by_storage_location_id: filter_by_storage_location_id, filter_by_task_id: filter_by_task_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end

  # Calls for events.
  class EventsResource
    # @return [EventsDatesResource]
    attr_reader :dates

    # @return [EventsBinderResource]
    attr_reader :binder

    # @return [EventsAttachmentsResource]
    attr_reader :attachments

    # @return [EventsCustomFieldFilesResource]
    attr_reader :custom_field_files

    # @return [EventsInformationFilesResource]
    attr_reader :information_files

    # @return [EventsBoothInvoiceResource]
    attr_reader :booth_invoice

    # @return [EventsBoothServicesResource]
    attr_reader :booth_services

    # @return [EventsStaffResource]
    attr_reader :staff

    # @return [EventsTravelReservationsResource]
    attr_reader :travel_reservations

    # @return [EventsGiveawaysResource]
    attr_reader :giveaways

    # @return [EventsShipmentsResource]
    attr_reader :shipments

    # @return [EventsSponsorshipsResource]
    attr_reader :sponsorships

    # @return [EventsPlaybookActivitiesResource]
    attr_reader :playbook_activities

    # @return [EventsPlaybookActivityCostsResource]
    attr_reader :playbook_activity_costs

    # @return [EventsMiscExpensesCreditsResource]
    attr_reader :misc_expenses_credits

    # @return [EventsObjectivesResource]
    attr_reader :objectives

    # @return [EventsLogsResource]
    attr_reader :logs

    # @api private
    def initialize(transport)
      @transport = transport
      @dates = EventsDatesResource.new(transport)
      @binder = EventsBinderResource.new(transport)
      @attachments = EventsAttachmentsResource.new(transport)
      @custom_field_files = EventsCustomFieldFilesResource.new(transport)
      @information_files = EventsInformationFilesResource.new(transport)
      @booth_invoice = EventsBoothInvoiceResource.new(transport)
      @booth_services = EventsBoothServicesResource.new(transport)
      @staff = EventsStaffResource.new(transport)
      @travel_reservations = EventsTravelReservationsResource.new(transport)
      @giveaways = EventsGiveawaysResource.new(transport)
      @shipments = EventsShipmentsResource.new(transport)
      @sponsorships = EventsSponsorshipsResource.new(transport)
      @playbook_activities = EventsPlaybookActivitiesResource.new(transport)
      @playbook_activity_costs = EventsPlaybookActivityCostsResource.new(transport)
      @misc_expenses_credits = EventsMiscExpensesCreditsResource.new(transport)
      @objectives = EventsObjectivesResource.new(transport)
      @logs = EventsLogsResource.new(transport)
    end

    # Retrieve a Single Event by ID.
    #
    # Keys: id, exhibitday_url, name, start_date, end_date, participation_type_id, participation_type, format_id, format, star_rating, tags, website_url, venue_name, venue_address, venue_location_display_name, venue_address_latitude, venue_address_longitude, booth_size, booth_number, booth_reservation_status_id, booth_reservation_status, booth_reserve_by_date, booth_date_reserved, budget_booth_reservation, budget_booth_services, budget_attendee_registrations, budget_travel, budget_giveaways, budget_shipments, budget_event_activities, budget_misc_expenses, budget_sponsorships, total_sum_event_budgets, booth_reservation_cost, cost_booth_reservation, booth_reservation_payment_status_id, booth_reservation_payment_status, booth_reservation_payment_due_date, booth_reservation_next_payment_due_date, booth_reservation_payment_notes, booth_reservation_invoice_attachment, cost_booth_services, cost_attendee_registrations, cost_travel_reservations, cost_giveaways, cost_shipments, cost_event_activities, cost_misc_expenses, cost_sponsorships, total_sum_event_costs, event_notes, booth_notes, budget_notes, roi_notes, roi_num_leads, roi_num_impressions_booth, roi_num_impressions_sponsorships, roi_num_impressions_media, roi_num_meetings_existing_customers, roi_num_meetings_new_customers, roi_amount_actual_sales, roi_amount_potential_sales, roo_score, event_created_timestamp, event_last_update_timestamp, event_created_by, custom_fields, task_sections, tasks, misc_expenses_credits, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, record_revision.
    #
    # @param id [Integer] The ID of the Event you want to retrieve.
    # @param include_record_revision [Boolean] Set to true to include record_revision for a later Event update.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/events/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Events.
    #
    # Each record has these keys: id, exhibitday_url, name, start_date, end_date, participation_type_id, participation_type, format_id, format, star_rating, tags, website_url, venue_name, venue_address, venue_location_display_name, venue_address_latitude, venue_address_longitude, booth_size, booth_number, booth_reservation_status_id, booth_reservation_status, booth_reserve_by_date, booth_date_reserved, budget_booth_reservation, budget_booth_services, budget_attendee_registrations, budget_travel, budget_giveaways, budget_shipments, budget_event_activities, budget_misc_expenses, budget_sponsorships, total_sum_event_budgets, booth_reservation_cost, cost_booth_reservation, booth_reservation_payment_status_id, booth_reservation_payment_status, booth_reservation_payment_due_date, booth_reservation_next_payment_due_date, booth_reservation_payment_notes, booth_reservation_invoice_attachment, cost_booth_services, cost_attendee_registrations, cost_travel_reservations, cost_giveaways, cost_shipments, cost_event_activities, cost_misc_expenses, cost_sponsorships, total_sum_event_costs, event_notes, booth_notes, budget_notes, roi_notes, roi_num_leads, roi_num_impressions_booth, roi_num_impressions_sponsorships, roi_num_impressions_media, roi_num_meetings_existing_customers, roi_num_meetings_new_customers, roi_amount_actual_sales, roi_amount_potential_sales, roo_score, event_created_timestamp, event_last_update_timestamp, event_created_by, custom_fields, task_sections, tasks, misc_expenses_credits, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, record_revision.
    #
    # @param filter_by_event_name_contains_text [String] Text to find anywhere in the Event name.
    # @param filter_by_start_date_greater_than_or_equal_to [String, Date] Include Events that start on or after this date.
    # @param filter_by_start_date_smaller_than_or_equal_to [String, Date] Include Events that start on or before this date.
    # @param filter_by_end_date_greater_than_or_equal_to [String, Date] Include Events that end on or after this date.
    # @param filter_by_end_date_smaller_than_or_equal_to [String, Date] Include Events that end on or before this date.
    # @param filter_by_event_participation_type_id [Integer] Only include Events with this Participation Status ID.
    # @param filter_by_event_format_id [Integer] Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored.
    # @param filter_by_event_star_rating [Numeric] Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error.
    # @param filter_by_event_tag [String] Only include Events with this tag.
    # @param filter_by_integration_metadata_field_1 [String] Only include Events whose integration metadata field 1 matches this value.
    # @param filter_by_integration_metadata_field_2 [String] Only include Events whose integration metadata field 2 matches this value.
    # @param filter_by_integration_metadata_field_3 [String] Only include Events whose integration metadata field 3 matches this value.
    # @param filter_by_integration_metadata_field_4 [String] Only include Events whose integration metadata field 4 matches this value.
    # @param filter_by_integration_metadata_field_5 [String] Only include Events whose integration metadata field 5 matches this value.
    # @param hydrate_tasks [Boolean] Set to true to include each Event's Tasks.
    # @param hydrate_task_sections_list [Boolean] Set to true to include each Event's Task Sections.
    # @param hydrate_event_misc_expenses_and_credits [Boolean] Set to true to include each Event's Misc. Expenses & Credits.
    # @param hydrate_roo_score [Boolean] Set to true to include the ROO score for each full Event.
    # @param hydrate_custom_fields [Boolean] Set to true to include each Event's custom-field values.
    # @param event_id [Integer] Only include the Event with this ID.
    # @param filter_by_event_start_date_category [String] Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of the custom text or dropdown field to filter.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected custom field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form.
    # @param result_sort [String] How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include Events added or updated at or after this date and time.
    # @param limit [Integer] The maximum number of Events to return. Omit to return all remaining matches.
    # @param offset [Integer] How many matching Events to skip. To get the next page, add the number of Events you received to the current offset.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
    def list(filter_by_event_name_contains_text: NOT_GIVEN, filter_by_start_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_start_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_end_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_end_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_participation_type_id: NOT_GIVEN, filter_by_event_format_id: NOT_GIVEN, filter_by_event_star_rating: NOT_GIVEN, filter_by_event_tag: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, hydrate_tasks: NOT_GIVEN, hydrate_task_sections_list: NOT_GIVEN, hydrate_event_misc_expenses_and_credits: NOT_GIVEN, hydrate_roo_score: NOT_GIVEN, hydrate_custom_fields: NOT_GIVEN, event_id: NOT_GIVEN, filter_by_event_start_date_category: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events", retries: :safe, query: { "filter_by_event_name_contains_text": filter_by_event_name_contains_text, "filter_by_start_date_greater_than_or_equal_to": filter_by_start_date_greater_than_or_equal_to, "filter_by_start_date_smaller_than_or_equal_to": filter_by_start_date_smaller_than_or_equal_to, "filter_by_end_date_greater_than_or_equal_to": filter_by_end_date_greater_than_or_equal_to, "filter_by_end_date_smaller_than_or_equal_to": filter_by_end_date_smaller_than_or_equal_to, "filter_by_event_participation_type_id": filter_by_event_participation_type_id, "filter_by_event_format_id": filter_by_event_format_id, "filter_by_event_star_rating": filter_by_event_star_rating, "filter_by_event_tag": filter_by_event_tag, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "hydrate_tasks": hydrate_tasks, "hydrate_task_sections_list": hydrate_task_sections_list, "hydrate_event_misc_expenses_and_credits": hydrate_event_misc_expenses_and_credits, "hydrate_roo_score": hydrate_roo_score, "hydrate_custom_fields": hydrate_custom_fields, "event_id": event_id, "filter_by_event_start_date_category": filter_by_event_start_date_category, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Events. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, name, start_date, end_date, participation_type_id, participation_type, format_id, format, star_rating, tags, website_url, venue_name, venue_address, venue_location_display_name, venue_address_latitude, venue_address_longitude, booth_size, booth_number, booth_reservation_status_id, booth_reservation_status, booth_reserve_by_date, booth_date_reserved, budget_booth_reservation, budget_booth_services, budget_attendee_registrations, budget_travel, budget_giveaways, budget_shipments, budget_event_activities, budget_misc_expenses, budget_sponsorships, total_sum_event_budgets, booth_reservation_cost, cost_booth_reservation, booth_reservation_payment_status_id, booth_reservation_payment_status, booth_reservation_payment_due_date, booth_reservation_next_payment_due_date, booth_reservation_payment_notes, booth_reservation_invoice_attachment, cost_booth_services, cost_attendee_registrations, cost_travel_reservations, cost_giveaways, cost_shipments, cost_event_activities, cost_misc_expenses, cost_sponsorships, total_sum_event_costs, event_notes, booth_notes, budget_notes, roi_notes, roi_num_leads, roi_num_impressions_booth, roi_num_impressions_sponsorships, roi_num_impressions_media, roi_num_meetings_existing_customers, roi_num_meetings_new_customers, roi_amount_actual_sales, roi_amount_potential_sales, roo_score, event_created_timestamp, event_last_update_timestamp, event_created_by, custom_fields, task_sections, tasks, misc_expenses_credits, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, record_revision.
    #
    # @param filter_by_event_name_contains_text [String] Text to find anywhere in the Event name.
    # @param filter_by_start_date_greater_than_or_equal_to [String, Date] Include Events that start on or after this date.
    # @param filter_by_start_date_smaller_than_or_equal_to [String, Date] Include Events that start on or before this date.
    # @param filter_by_end_date_greater_than_or_equal_to [String, Date] Include Events that end on or after this date.
    # @param filter_by_end_date_smaller_than_or_equal_to [String, Date] Include Events that end on or before this date.
    # @param filter_by_event_participation_type_id [Integer] Only include Events with this Participation Status ID.
    # @param filter_by_event_format_id [Integer] Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored.
    # @param filter_by_event_star_rating [Numeric] Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error.
    # @param filter_by_event_tag [String] Only include Events with this tag.
    # @param filter_by_integration_metadata_field_1 [String] Only include Events whose integration metadata field 1 matches this value.
    # @param filter_by_integration_metadata_field_2 [String] Only include Events whose integration metadata field 2 matches this value.
    # @param filter_by_integration_metadata_field_3 [String] Only include Events whose integration metadata field 3 matches this value.
    # @param filter_by_integration_metadata_field_4 [String] Only include Events whose integration metadata field 4 matches this value.
    # @param filter_by_integration_metadata_field_5 [String] Only include Events whose integration metadata field 5 matches this value.
    # @param hydrate_tasks [Boolean] Set to true to include each Event's Tasks.
    # @param hydrate_task_sections_list [Boolean] Set to true to include each Event's Task Sections.
    # @param hydrate_event_misc_expenses_and_credits [Boolean] Set to true to include each Event's Misc. Expenses & Credits.
    # @param hydrate_roo_score [Boolean] Set to true to include the ROO score for each full Event.
    # @param hydrate_custom_fields [Boolean] Set to true to include each Event's custom-field values.
    # @param event_id [Integer] Only include the Event with this ID.
    # @param filter_by_event_start_date_category [String] Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of the custom text or dropdown field to filter.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected custom field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form.
    # @param result_sort [String] How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include Events added or updated at or after this date and time.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
    def list_all(filter_by_event_name_contains_text: NOT_GIVEN, filter_by_start_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_start_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_end_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_end_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_participation_type_id: NOT_GIVEN, filter_by_event_format_id: NOT_GIVEN, filter_by_event_star_rating: NOT_GIVEN, filter_by_event_tag: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, hydrate_tasks: NOT_GIVEN, hydrate_task_sections_list: NOT_GIVEN, hydrate_event_misc_expenses_and_credits: NOT_GIVEN, hydrate_roo_score: NOT_GIVEN, hydrate_custom_fields: NOT_GIVEN, event_id: NOT_GIVEN, filter_by_event_start_date_category: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_name_contains_text: filter_by_event_name_contains_text, filter_by_start_date_greater_than_or_equal_to: filter_by_start_date_greater_than_or_equal_to, filter_by_start_date_smaller_than_or_equal_to: filter_by_start_date_smaller_than_or_equal_to, filter_by_end_date_greater_than_or_equal_to: filter_by_end_date_greater_than_or_equal_to, filter_by_end_date_smaller_than_or_equal_to: filter_by_end_date_smaller_than_or_equal_to, filter_by_event_participation_type_id: filter_by_event_participation_type_id, filter_by_event_format_id: filter_by_event_format_id, filter_by_event_star_rating: filter_by_event_star_rating, filter_by_event_tag: filter_by_event_tag, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, hydrate_tasks: hydrate_tasks, hydrate_task_sections_list: hydrate_task_sections_list, hydrate_event_misc_expenses_and_credits: hydrate_event_misc_expenses_and_credits, hydrate_roo_score: hydrate_roo_score, hydrate_custom_fields: hydrate_custom_fields, event_id: event_id, filter_by_event_start_date_category: filter_by_event_start_date_category, filter_by_custom_field_value_setting_id: filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value: filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match: filter_by_custom_field_value_setting_match, result_sort: result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to: filter_by_last_update_timestamp_greater_than_or_equal_to, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Retrieve Events (shorter records).
    #
    # Each record has these keys: id, exhibitday_url, name, start_date, end_date, participation_type_id, participation_type, format_id, format, star_rating, event_created_timestamp, event_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5.
    #
    # @param filter_by_event_name_contains_text [String] Text to find anywhere in the Event name.
    # @param filter_by_start_date_greater_than_or_equal_to [String, Date] Include Events that start on or after this date.
    # @param filter_by_start_date_smaller_than_or_equal_to [String, Date] Include Events that start on or before this date.
    # @param filter_by_end_date_greater_than_or_equal_to [String, Date] Include Events that end on or after this date.
    # @param filter_by_end_date_smaller_than_or_equal_to [String, Date] Include Events that end on or before this date.
    # @param filter_by_event_participation_type_id [Integer] Only include Events with this Participation Status ID.
    # @param filter_by_event_format_id [Integer] Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored.
    # @param filter_by_event_star_rating [Numeric] Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error.
    # @param filter_by_event_tag [String] Only include Events with this tag.
    # @param filter_by_integration_metadata_field_1 [String] Only include Events whose integration metadata field 1 matches this value.
    # @param filter_by_integration_metadata_field_2 [String] Only include Events whose integration metadata field 2 matches this value.
    # @param filter_by_integration_metadata_field_3 [String] Only include Events whose integration metadata field 3 matches this value.
    # @param filter_by_integration_metadata_field_4 [String] Only include Events whose integration metadata field 4 matches this value.
    # @param filter_by_integration_metadata_field_5 [String] Only include Events whose integration metadata field 5 matches this value.
    # @param hydrate_tasks [Boolean] Set to true to include each Event's Tasks.
    # @param hydrate_task_sections_list [Boolean] Set to true to include each Event's Task Sections.
    # @param hydrate_event_misc_expenses_and_credits [Boolean] Set to true to include each Event's Misc. Expenses & Credits.
    # @param hydrate_roo_score [Boolean] Set to true to include the ROO score for each full Event.
    # @param hydrate_custom_fields [Boolean] Set to true to include each Event's custom-field values.
    # @param event_id [Integer] Only include the Event with this ID.
    # @param filter_by_event_start_date_category [String] Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of the custom text or dropdown field to filter.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected custom field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form.
    # @param result_sort [String] How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include Events added or updated at or after this date and time.
    # @param limit [Integer] The maximum number of Events to return. Omit to return all remaining matches.
    # @param offset [Integer] How many matching Events to skip. To get the next page, add the number of Events you received to the current offset.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
    def list_lites(filter_by_event_name_contains_text: NOT_GIVEN, filter_by_start_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_start_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_end_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_end_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_participation_type_id: NOT_GIVEN, filter_by_event_format_id: NOT_GIVEN, filter_by_event_star_rating: NOT_GIVEN, filter_by_event_tag: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, hydrate_tasks: NOT_GIVEN, hydrate_task_sections_list: NOT_GIVEN, hydrate_event_misc_expenses_and_credits: NOT_GIVEN, hydrate_roo_score: NOT_GIVEN, hydrate_custom_fields: NOT_GIVEN, event_id: NOT_GIVEN, filter_by_event_start_date_category: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/events", retries: :safe, query: { "filter_by_event_name_contains_text": filter_by_event_name_contains_text, "filter_by_start_date_greater_than_or_equal_to": filter_by_start_date_greater_than_or_equal_to, "filter_by_start_date_smaller_than_or_equal_to": filter_by_start_date_smaller_than_or_equal_to, "filter_by_end_date_greater_than_or_equal_to": filter_by_end_date_greater_than_or_equal_to, "filter_by_end_date_smaller_than_or_equal_to": filter_by_end_date_smaller_than_or_equal_to, "filter_by_event_participation_type_id": filter_by_event_participation_type_id, "filter_by_event_format_id": filter_by_event_format_id, "filter_by_event_star_rating": filter_by_event_star_rating, "filter_by_event_tag": filter_by_event_tag, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "hydrate_tasks": hydrate_tasks, "hydrate_task_sections_list": hydrate_task_sections_list, "hydrate_event_misc_expenses_and_credits": hydrate_event_misc_expenses_and_credits, "hydrate_roo_score": hydrate_roo_score, "hydrate_custom_fields": hydrate_custom_fields, "event_id": event_id, "filter_by_event_start_date_category": filter_by_event_start_date_category, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset, "$return_event_lites": true }))
    end

    # Retrieve Events (shorter records). Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, name, start_date, end_date, participation_type_id, participation_type, format_id, format, star_rating, event_created_timestamp, event_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5.
    #
    # @param filter_by_event_name_contains_text [String] Text to find anywhere in the Event name.
    # @param filter_by_start_date_greater_than_or_equal_to [String, Date] Include Events that start on or after this date.
    # @param filter_by_start_date_smaller_than_or_equal_to [String, Date] Include Events that start on or before this date.
    # @param filter_by_end_date_greater_than_or_equal_to [String, Date] Include Events that end on or after this date.
    # @param filter_by_end_date_smaller_than_or_equal_to [String, Date] Include Events that end on or before this date.
    # @param filter_by_event_participation_type_id [Integer] Only include Events with this Participation Status ID.
    # @param filter_by_event_format_id [Integer] Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored.
    # @param filter_by_event_star_rating [Numeric] Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error.
    # @param filter_by_event_tag [String] Only include Events with this tag.
    # @param filter_by_integration_metadata_field_1 [String] Only include Events whose integration metadata field 1 matches this value.
    # @param filter_by_integration_metadata_field_2 [String] Only include Events whose integration metadata field 2 matches this value.
    # @param filter_by_integration_metadata_field_3 [String] Only include Events whose integration metadata field 3 matches this value.
    # @param filter_by_integration_metadata_field_4 [String] Only include Events whose integration metadata field 4 matches this value.
    # @param filter_by_integration_metadata_field_5 [String] Only include Events whose integration metadata field 5 matches this value.
    # @param hydrate_tasks [Boolean] Set to true to include each Event's Tasks.
    # @param hydrate_task_sections_list [Boolean] Set to true to include each Event's Task Sections.
    # @param hydrate_event_misc_expenses_and_credits [Boolean] Set to true to include each Event's Misc. Expenses & Credits.
    # @param hydrate_roo_score [Boolean] Set to true to include the ROO score for each full Event.
    # @param hydrate_custom_fields [Boolean] Set to true to include each Event's custom-field values.
    # @param event_id [Integer] Only include the Event with this ID.
    # @param filter_by_event_start_date_category [String] Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of the custom text or dropdown field to filter.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected custom field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form.
    # @param result_sort [String] How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include Events added or updated at or after this date and time.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
    def list_all_lites(filter_by_event_name_contains_text: NOT_GIVEN, filter_by_start_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_start_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_end_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_end_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_event_participation_type_id: NOT_GIVEN, filter_by_event_format_id: NOT_GIVEN, filter_by_event_star_rating: NOT_GIVEN, filter_by_event_tag: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, hydrate_tasks: NOT_GIVEN, hydrate_task_sections_list: NOT_GIVEN, hydrate_event_misc_expenses_and_credits: NOT_GIVEN, hydrate_roo_score: NOT_GIVEN, hydrate_custom_fields: NOT_GIVEN, event_id: NOT_GIVEN, filter_by_event_start_date_category: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list_lites(filter_by_event_name_contains_text: filter_by_event_name_contains_text, filter_by_start_date_greater_than_or_equal_to: filter_by_start_date_greater_than_or_equal_to, filter_by_start_date_smaller_than_or_equal_to: filter_by_start_date_smaller_than_or_equal_to, filter_by_end_date_greater_than_or_equal_to: filter_by_end_date_greater_than_or_equal_to, filter_by_end_date_smaller_than_or_equal_to: filter_by_end_date_smaller_than_or_equal_to, filter_by_event_participation_type_id: filter_by_event_participation_type_id, filter_by_event_format_id: filter_by_event_format_id, filter_by_event_star_rating: filter_by_event_star_rating, filter_by_event_tag: filter_by_event_tag, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, hydrate_tasks: hydrate_tasks, hydrate_task_sections_list: hydrate_task_sections_list, hydrate_event_misc_expenses_and_credits: hydrate_event_misc_expenses_and_credits, hydrate_roo_score: hydrate_roo_score, hydrate_custom_fields: hydrate_custom_fields, event_id: event_id, filter_by_event_start_date_category: filter_by_event_start_date_category, filter_by_custom_field_value_setting_id: filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value: filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match: filter_by_custom_field_value_setting_match, result_sort: result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to: filter_by_last_update_timestamp_greater_than_or_equal_to, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add an Event.
    #
    # Keys: id, exhibitday_url, name, start_date, end_date, participation_type_id, participation_type, format_id, format, star_rating, tags, website_url, venue_name, venue_address, venue_location_display_name, venue_address_latitude, venue_address_longitude, booth_size, booth_number, booth_reservation_status_id, booth_reservation_status, booth_reserve_by_date, booth_date_reserved, budget_booth_reservation, budget_booth_services, budget_attendee_registrations, budget_travel, budget_giveaways, budget_shipments, budget_event_activities, budget_misc_expenses, budget_sponsorships, total_sum_event_budgets, booth_reservation_cost, cost_booth_reservation, booth_reservation_payment_status_id, booth_reservation_payment_status, booth_reservation_payment_due_date, booth_reservation_next_payment_due_date, booth_reservation_payment_notes, booth_reservation_invoice_attachment, cost_booth_services, cost_attendee_registrations, cost_travel_reservations, cost_giveaways, cost_shipments, cost_event_activities, cost_misc_expenses, cost_sponsorships, total_sum_event_costs, event_notes, booth_notes, budget_notes, roi_notes, roi_num_leads, roi_num_impressions_booth, roi_num_impressions_sponsorships, roi_num_impressions_media, roi_num_meetings_existing_customers, roi_num_meetings_new_customers, roi_amount_actual_sales, roi_amount_potential_sales, roo_score, event_created_timestamp, event_last_update_timestamp, event_created_by, custom_fields, task_sections, tasks, misc_expenses_credits, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, record_revision.
    #
    # @param name [String] The name of the new Event.
    # @param start_date [String, Date] The Event's start date.
    # @param end_date [String, Date] The Event's end date.
    # @param format_id [Integer] The Event format. Omit, leave blank or send JSON `null` to use In-Person. Named formats are also accepted; spaces, hyphens and underscores in a name are ignored.
    # @param participation_type_id [Integer] The Event's Participation Status ID.
    # @param star_rating [Numeric] The Event's star rating. Omit, leave blank or send JSON `null` to create it with no stars. Forms such as `3 stars`, `3-star` or `3_star` are also accepted.
    # @param tags [String] The new Event's tags, as a comma-separated list or a JSON array of names.
    # @param booth_reservation_status_id [Integer] The Booth tab reservation status.
    # @param booth_reserve_by_date [String, Date] The Booth tab reserve-by date.
    # @param booth_date_reserved [String, Date] The Booth tab date reserved.
    # @param integration_metadata_field_1 [String] Your integration's own text about this Event.
    # @param integration_metadata_field_2 [String] Your integration's own text about this Event.
    # @param integration_metadata_field_3 [String] Your integration's own text about this Event.
    # @param integration_metadata_field_4 [String] Your integration's own text about this Event.
    # @param integration_metadata_field_5 [String] Your integration's own text about this Event.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events
    def create(name:, start_date:, end_date:, format_id: NOT_GIVEN, participation_type_id: NOT_GIVEN, star_rating: NOT_GIVEN, tags: NOT_GIVEN, booth_reservation_status_id: NOT_GIVEN, booth_reserve_by_date: NOT_GIVEN, booth_date_reserved: NOT_GIVEN, integration_metadata_field_1: NOT_GIVEN, integration_metadata_field_2: NOT_GIVEN, integration_metadata_field_3: NOT_GIVEN, integration_metadata_field_4: NOT_GIVEN, integration_metadata_field_5: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events", retries: :safe_with_idempotency_key, body: { "name": name, "start_date": start_date, "end_date": end_date, "format_id": format_id, "participation_type_id": participation_type_id, "star_rating": star_rating, "tags": tags, "booth_reservation_status_id": booth_reservation_status_id, "booth_reserve_by_date": booth_reserve_by_date, "booth_date_reserved": booth_date_reserved, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5 }, idempotency_key: idempotency_key)
    end

    # Update an Event.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Event you want to update.
    # @param name [String] The new Event name.
    # @param start_date [String, Date] The Event's new start date.
    # @param end_date [String, Date] The Event's new end date.
    # @param participation_type_id [Integer] The new Participation Status ID.
    # @param format_id [Integer] The new Event format. Omit or leave blank to keep it. JSON `null` is refused because an Event must have a format. Named formats are also accepted; spaces, hyphens and underscores in a name are ignored.
    # @param star_rating [Numeric] The new star rating. Omit or leave blank to keep it; `null` removes all stars. Forms such as `3 stars`, `3-star` or `3_star` are also accepted.
    # @param tags [String] The complete list of Event tags, as a comma-separated list or a JSON array of names.
    # @param website_url [String] The Event website URL.
    # @param venue_name [String] The venue name.
    # @param venue_address [String] The venue address.
    # @param booth_size [String] Your booth dimensions or size.
    # @param booth_number [String] Your booth number.
    # @param event_notes [String] The notes shown on the Event's Information tab.
    # @param booth_notes [String] The notes shown on the Event's Booth tab.
    # @param budget_notes [String] The notes shown on the Event's Budget tab.
    # @param roi_notes [String] The notes shown on the Event's ROI tab.
    # @param booth_reservation_cost [Numeric, Hash] The Booth Reservation cost, as a number or cost object. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount, cost_center_breakdown.
    # @param booth_reservation_payment_status_id [Integer] The Booth Reservation payment status. Omit or leave blank to keep it; null resets it to N/A. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
    # @param booth_reservation_payment_due_date [String, Date] The Booth Reservation payment due date. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
    # @param booth_reservation_next_payment_due_date [String, Date] The next partial payment date for the Booth Reservation. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
    # @param booth_reservation_payment_notes [String] Notes about the Booth Reservation payment. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
    # @param booth_reservation_status_id [Integer] The Booth tab reservation status.
    # @param booth_reserve_by_date [String, Date] The Booth tab reserve-by date.
    # @param booth_date_reserved [String, Date] The Booth tab date reserved.
    # @param budget_booth_reservation [Numeric] The Booth Reservation budget for this Event.
    # @param budget_booth_services [Numeric] The Booth Services budget for this Event.
    # @param budget_attendee_registrations [Numeric] The Attendee / Registration budget for this Event.
    # @param budget_travel [Numeric] The Travel budget for this Event.
    # @param budget_giveaways [Numeric] The Giveaways budget for this Event.
    # @param budget_shipments [Numeric] The Shipments budget for this Event.
    # @param budget_event_activities [Numeric] The Event Activities budget (costs on the Playbook tab) for this Event.
    # @param budget_misc_expenses [Numeric] The Misc. Expenses budget for this Event.
    # @param budget_sponsorships [Numeric] The Sponsorships budget for this Event.
    # @param roi_num_leads [Numeric] The number of leads generated attributable to this Event.
    # @param roi_num_impressions_booth [Numeric] The number of Booth impressions or walk-bys attributable to this Event.
    # @param roi_num_impressions_sponsorships [Numeric] The number of Sponsorship impressions attributable to this Event.
    # @param roi_num_impressions_media [Numeric] The number of social or traditional media impressions attributable to this Event.
    # @param roi_num_meetings_existing_customers [Numeric] The number of meetings with existing customers attributable to this Event.
    # @param roi_num_meetings_new_customers [Numeric] The number of meetings with new or potential customers attributable to this Event.
    # @param roi_amount_actual_sales [Numeric] The sales amount already closed and attributable to this Event.
    # @param roi_amount_potential_sales [Numeric] The additional potential sales amount attributable to this Event.
    # @param integration_metadata_field_1 [String] Your integration's own text about this Event.
    # @param integration_metadata_field_2 [String] Your integration's own text about this Event.
    # @param integration_metadata_field_3 [String] Your integration's own text about this Event.
    # @param integration_metadata_field_4 [String] Your integration's own text about this Event.
    # @param integration_metadata_field_5 [String] Your integration's own text about this Event.
    # @param expected_revision [String] The record_revision from your last read. Send it to avoid overwriting a later change.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events
    def update(id:, name: NOT_GIVEN, start_date: NOT_GIVEN, end_date: NOT_GIVEN, participation_type_id: NOT_GIVEN, format_id: NOT_GIVEN, star_rating: NOT_GIVEN, tags: NOT_GIVEN, website_url: NOT_GIVEN, venue_name: NOT_GIVEN, venue_address: NOT_GIVEN, booth_size: NOT_GIVEN, booth_number: NOT_GIVEN, event_notes: NOT_GIVEN, booth_notes: NOT_GIVEN, budget_notes: NOT_GIVEN, roi_notes: NOT_GIVEN, booth_reservation_cost: NOT_GIVEN, booth_reservation_payment_status_id: NOT_GIVEN, booth_reservation_payment_due_date: NOT_GIVEN, booth_reservation_next_payment_due_date: NOT_GIVEN, booth_reservation_payment_notes: NOT_GIVEN, booth_reservation_status_id: NOT_GIVEN, booth_reserve_by_date: NOT_GIVEN, booth_date_reserved: NOT_GIVEN, budget_booth_reservation: NOT_GIVEN, budget_booth_services: NOT_GIVEN, budget_attendee_registrations: NOT_GIVEN, budget_travel: NOT_GIVEN, budget_giveaways: NOT_GIVEN, budget_shipments: NOT_GIVEN, budget_event_activities: NOT_GIVEN, budget_misc_expenses: NOT_GIVEN, budget_sponsorships: NOT_GIVEN, roi_num_leads: NOT_GIVEN, roi_num_impressions_booth: NOT_GIVEN, roi_num_impressions_sponsorships: NOT_GIVEN, roi_num_impressions_media: NOT_GIVEN, roi_num_meetings_existing_customers: NOT_GIVEN, roi_num_meetings_new_customers: NOT_GIVEN, roi_amount_actual_sales: NOT_GIVEN, roi_amount_potential_sales: NOT_GIVEN, integration_metadata_field_1: NOT_GIVEN, integration_metadata_field_2: NOT_GIVEN, integration_metadata_field_3: NOT_GIVEN, integration_metadata_field_4: NOT_GIVEN, integration_metadata_field_5: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/events", retries: :not_safe, body: { "id": id, "name": name, "start_date": start_date, "end_date": end_date, "participation_type_id": participation_type_id, "format_id": format_id, "star_rating": star_rating, "tags": tags, "website_url": website_url, "venue_name": venue_name, "venue_address": venue_address, "booth_size": booth_size, "booth_number": booth_number, "event_notes": event_notes, "booth_notes": booth_notes, "budget_notes": budget_notes, "roi_notes": roi_notes, "booth_reservation_cost": booth_reservation_cost, "booth_reservation_payment_status_id": booth_reservation_payment_status_id, "booth_reservation_payment_due_date": booth_reservation_payment_due_date, "booth_reservation_next_payment_due_date": booth_reservation_next_payment_due_date, "booth_reservation_payment_notes": booth_reservation_payment_notes, "booth_reservation_status_id": booth_reservation_status_id, "booth_reserve_by_date": booth_reserve_by_date, "booth_date_reserved": booth_date_reserved, "budget_booth_reservation": budget_booth_reservation, "budget_booth_services": budget_booth_services, "budget_attendee_registrations": budget_attendee_registrations, "budget_travel": budget_travel, "budget_giveaways": budget_giveaways, "budget_shipments": budget_shipments, "budget_event_activities": budget_event_activities, "budget_misc_expenses": budget_misc_expenses, "budget_sponsorships": budget_sponsorships, "roi_num_leads": roi_num_leads, "roi_num_impressions_booth": roi_num_impressions_booth, "roi_num_impressions_sponsorships": roi_num_impressions_sponsorships, "roi_num_impressions_media": roi_num_impressions_media, "roi_num_meetings_existing_customers": roi_num_meetings_existing_customers, "roi_num_meetings_new_customers": roi_num_meetings_new_customers, "roi_amount_actual_sales": roi_amount_actual_sales, "roi_amount_potential_sales": roi_amount_potential_sales, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "expected_revision": expected_revision })
    end

    # Delete an Event.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Event you want to delete.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events
    def delete(id)
      @transport.request(:delete, "/v1/events", retries: :not_safe, query: { "id": id })
    end

    # Copy an Event.
    #
    # Keys: source_event_id, id, exhibitday_url, name, start_date, end_date, tasks_copied, files_queued, files_skipped, tasks, files.
    #
    # @param event_id [Integer] The ID of the existing Event to copy in your workspace. Get a current ID from GET /v1/events.
    # @param name [String] The new Event's name. Omit it to use Copy of followed by the source Event's name, shortened to fit if necessary. An explicitly blank or null name is refused unless $ignore_params_with_empty_values is enabled.
    # @param start_date [String] The new start date in yyyy-MM-dd format. Supply both dates or omit both to keep the source Event's dates.
    # @param end_date [String] The new end date in yyyy-MM-dd format, on or after start_date. Supply both dates or omit both.
    # @param participation_type_id [Integer] An available Event participation status ID. Omit it to keep the source status if it is still available, or use Considering when it is no longer available.
    # @param copy_info [Boolean] Copy the Information fields and their saved documents and custom fields. Omitted, blank or null uses the documented default.
    # @param copy_tasks [Boolean] Copy Tasks, their named sections and saved attachments. Omitted, blank or null uses the documented default.
    # @param copy_booth [Boolean] Copy Booth details, Booth Services and their saved file attachments. Omitted, blank or null uses the documented default.
    # @param copy_staff [Boolean] Copy Attendee / Registration records and their saved file attachments. Omitted, blank or null uses the documented default.
    # @param copy_travel [Boolean] Copy Travel Reservations and their saved file attachments. Omitted, blank or null uses the documented default.
    # @param copy_shipments [Boolean] Copy Shipments, their Shipment Components and their saved file attachments. Omitted, blank or null uses the documented default.
    # @param copy_giveaways [Boolean] Copy Giveaways and their saved file attachments. Omitted, blank or null uses the documented default.
    # @param copy_sponsorships [Boolean] Copy Sponsorships and their saved file attachments. Omitted, blank or null uses the documented default.
    # @param copy_playbook [Boolean] Copy Playbook Activities and their saved file attachments. Omitted, blank or null uses the documented default.
    # @param copy_misc_expenses_credits [Boolean] Copy Misc. Expenses & Credits and their saved file attachments. Omitted, blank or null uses the documented default.
    # @param copy_budget [Boolean] Copy the Event's budget amounts and budget notes. Omitted, blank or null uses the documented default.
    # @param copy_special_tab [Boolean] Copy the Special tab's custom fields. Omitted, blank or null uses the documented default.
    # @param copy_objectives [Boolean] Copy the Event Objectives and their priorities. Omitted, blank or null uses the documented default.
    # @param copy_booth_costs [Boolean] Also copy Booth Reservation and Booth Service costs, payment information and invoice attachments when copy_booth is true. Omitted, blank or null uses the documented default.
    # @param copy_staff_costs [Boolean] Also copy Attendee / Registration costs, payment information and invoice attachments when copy_staff is true. Omitted, blank or null uses the documented default.
    # @param copy_travel_costs [Boolean] Also copy Travel costs, payment information and invoice attachments when copy_travel is true. Omitted, blank or null uses the documented default.
    # @param copy_shipments_costs [Boolean] Also copy Shipment costs, payment information and invoice attachments when copy_shipments is true. Omitted, blank or null uses the documented default.
    # @param copy_giveaways_costs [Boolean] Also copy Giveaway costs, payment information and invoice attachments when copy_giveaways is true. Omitted, blank or null uses the documented default.
    # @param copy_sponsorships_costs [Boolean] Also copy Sponsorship costs, payment information and invoice attachments when copy_sponsorships is true. Omitted, blank or null uses the documented default.
    # @param copy_misc_expenses_credits_costs [Boolean] Also copy Misc. Expense / Credit amounts, payment information and invoice attachments when copy_misc_expenses_credits is true. Omitted, blank or null uses the documented default.
    # @param copy_playbook_costs [Boolean] Also copy Playbook Activity Costs and their invoice attachments when copy_playbook is true. Omitted, blank or null uses the documented default.
    # @param copy_info_dates [Boolean] Keep saved Information dates when copy_info is true. Omitted, blank or null uses the documented default.
    # @param keep_task_assignees [Boolean] Keep the source Tasks' stored assignee and tagged-people associations when copy_tasks is true. The default creates unassigned Tasks without tagged people. Omitted, blank or null uses the documented default.
    # @param copy_objective_scores [Boolean] Keep Objective achievement scores and return-on-objectives notes when copy_objectives is true. Omitted, blank or null uses the documented default.
    # @param notify [Boolean] Allow the usual copied-Event notifications for eligible copied people. Send false to suppress that copied batch; due-date reminders remain a separate behavior. Omitted, blank or null uses the documented default.
    # @param task_due_date_mode [String] How copied Tasks get due dates when copy_tasks is true. none leaves them empty; same_date keeps the stored dates; same_offset keeps each Task's calendar-day offset from the Event start date, applied to the new start date. Default: none.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-copy
    def copy(event_id:, name: NOT_GIVEN, start_date: NOT_GIVEN, end_date: NOT_GIVEN, participation_type_id: NOT_GIVEN, copy_info: NOT_GIVEN, copy_tasks: NOT_GIVEN, copy_booth: NOT_GIVEN, copy_staff: NOT_GIVEN, copy_travel: NOT_GIVEN, copy_shipments: NOT_GIVEN, copy_giveaways: NOT_GIVEN, copy_sponsorships: NOT_GIVEN, copy_playbook: NOT_GIVEN, copy_misc_expenses_credits: NOT_GIVEN, copy_budget: NOT_GIVEN, copy_special_tab: NOT_GIVEN, copy_objectives: NOT_GIVEN, copy_booth_costs: NOT_GIVEN, copy_staff_costs: NOT_GIVEN, copy_travel_costs: NOT_GIVEN, copy_shipments_costs: NOT_GIVEN, copy_giveaways_costs: NOT_GIVEN, copy_sponsorships_costs: NOT_GIVEN, copy_misc_expenses_credits_costs: NOT_GIVEN, copy_playbook_costs: NOT_GIVEN, copy_info_dates: NOT_GIVEN, keep_task_assignees: NOT_GIVEN, copy_objective_scores: NOT_GIVEN, notify: NOT_GIVEN, task_due_date_mode: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/events/copy", retries: :safe_with_idempotency_key, body: { "event_id": event_id, "name": name, "start_date": start_date, "end_date": end_date, "participation_type_id": participation_type_id, "copy_info": copy_info, "copy_tasks": copy_tasks, "copy_booth": copy_booth, "copy_staff": copy_staff, "copy_travel": copy_travel, "copy_shipments": copy_shipments, "copy_giveaways": copy_giveaways, "copy_sponsorships": copy_sponsorships, "copy_playbook": copy_playbook, "copy_misc_expenses_credits": copy_misc_expenses_credits, "copy_budget": copy_budget, "copy_special_tab": copy_special_tab, "copy_objectives": copy_objectives, "copy_booth_costs": copy_booth_costs, "copy_staff_costs": copy_staff_costs, "copy_travel_costs": copy_travel_costs, "copy_shipments_costs": copy_shipments_costs, "copy_giveaways_costs": copy_giveaways_costs, "copy_sponsorships_costs": copy_sponsorships_costs, "copy_misc_expenses_credits_costs": copy_misc_expenses_credits_costs, "copy_playbook_costs": copy_playbook_costs, "copy_info_dates": copy_info_dates, "keep_task_assignees": keep_task_assignees, "copy_objective_scores": copy_objective_scores, "notify": notify, "task_due_date_mode": task_due_date_mode }, idempotency_key: idempotency_key)
    end
  end

  # Calls for related items.
  class RelatedItemsResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Retrieve a Related Item Link.
    #
    # Keys: id, event_id, source_item_id, source_item_exhibitday_url, source_item_type_id, source_item_type, source_item_asset_type_id, source_item_name, related_item_id, related_item_exhibitday_url, related_item_type_id, related_item_type, related_item_asset_type_id, related_item_name, related_item_created_timestamp.
    #
    # @param id [Integer] The link's ID, from the record's links or GET /v1/related_items.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items-info
    def get(id)
      @transport.request(:get, "/v1/related_items/info", retries: :safe, query: { "id": id })
    end

    # Retrieve Related Items.
    #
    # Each record has these keys: id, related_item_id, related_item_exhibitday_url, related_item_type_id, related_item_type, related_item_asset_type_id, related_item_name, related_item_created_timestamp.
    #
    # @param source_item_type_id [Integer] The type of the record whose links you want: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration.
    # @param source_item_id [Integer] The ID of the record whose links you want, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services)
    # @param source_item_asset_type_id [Integer] Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type.
    # @param limit [Integer] The most links to return: a positive whole number. Leave it out to return all remaining links.
    # @param offset [Integer] How many links to skip: zero or a positive whole number; zero by default.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items
    def list(source_item_type_id, source_item_id, source_item_asset_type_id: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/related_items", retries: :safe, query: { "source_item_type_id": source_item_type_id, "source_item_id": source_item_id, "source_item_asset_type_id": source_item_asset_type_id, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Related Items. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, related_item_id, related_item_exhibitday_url, related_item_type_id, related_item_type, related_item_asset_type_id, related_item_name, related_item_created_timestamp.
    #
    # @param source_item_type_id [Integer] The type of the record whose links you want: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration.
    # @param source_item_id [Integer] The ID of the record whose links you want, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services)
    # @param source_item_asset_type_id [Integer] Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items
    def list_all(source_item_type_id, source_item_id, source_item_asset_type_id: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(source_item_type_id, source_item_id, source_item_asset_type_id: source_item_asset_type_id, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Link Related Items.
    #
    # Keys: changed, list_data.
    #
    # @param source_item_type_id [Integer] The type of the record you are linking from: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration.
    # @param source_item_id [Integer] The ID of the record you are linking from, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services)
    # @param related_items [Array<Hash>] The record or records to link: one JSON object or a JSON array of up to 100 objects, each with related_item_type_id, related_item_id and, for Asset Reservations only, related_item_asset_type_id (1 Capital, 2 Collateral). Keys: related_item_type_id, related_item_id, related_item_asset_type_id.
    # @param source_item_asset_type_id [Integer] Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#post-v1-related_items
    def create(source_item_type_id:, source_item_id:, related_items:, source_item_asset_type_id: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/related_items", retries: :safe_with_idempotency_key, body: { "source_item_type_id": source_item_type_id, "source_item_id": source_item_id, "related_items": related_items, "source_item_asset_type_id": source_item_asset_type_id }, idempotency_key: idempotency_key)
    end

    # Unlink Related Items.
    #
    # Keys: changed, removed_ids.
    #
    # @param ids [String] The link ID to remove, or a JSON array of up to 100 link IDs, such as [5551,5552,5553]. Send it in the query string (?ids=[5551,5552]) or in a JSON request body ({"ids":[5551,5552]}). All links in one request must belong to the same record. All are removed, or none are.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#delete-v1-related_items
    def delete(ids)
      @transport.request(:delete, "/v1/related_items", retries: :safe, query: { "ids": ids })
    end
  end

  # Calls for tasks.
  class TasksResource
    # @return [TasksSectionsResource]
    attr_reader :sections

    # @return [TasksAttachmentsResource]
    attr_reader :attachments

    # @return [TasksCommentsResource]
    attr_reader :comments

    # @return [TasksHistoryResource]
    attr_reader :history

    # @api private
    def initialize(transport)
      @transport = transport
      @sections = TasksSectionsResource.new(transport)
      @attachments = TasksAttachmentsResource.new(transport)
      @comments = TasksCommentsResource.new(transport)
      @history = TasksHistoryResource.new(transport)
    end

    # Retrieve a Single Task by ID.
    #
    # Keys: id, exhibitday_url, event_task_section_id, event_task_section, display_rank, name, due_date, assignee, assigned_by, contributors, is_completed, task_completed_timestamp, task_completed_by, details, comments, event, task_created_by, task_created_timestamp, task_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, related_items, record_revision.
    #
    # @param id [Integer] Id of the specific task that you would like to retrieve.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-info
    def get(id, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/tasks/info", retries: :safe, query: { "id": id, "$include_record_revision": include_record_revision })
    end

    # Retrieve Tasks.
    #
    # Each record has these keys: id, exhibitday_url, event_task_section_id, event_task_section, display_rank, name, due_date, assignee, assigned_by, contributors, is_completed, task_completed_timestamp, task_completed_by, details, comments, event, task_created_by, task_created_timestamp, task_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Only include tasks from this given event.
    # @param filter_by_general_tasks_only [Boolean] Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter.
    # @param filter_by_incomplete_only [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed.
    # @param filter_by_completed_only [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed.
    # @param filter_by_completed_date_greater_than_or_equal_to [String, Date] Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
    # @param filter_by_completed_date_smaller_than_or_equal_to [String, Date] Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
    # @param filter_by_no_due_date [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set.
    # @param filter_by_due_date_greater_than_or_equal_to [String, Date] Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
    # @param filter_by_due_date_smaller_than_or_equal_to [String, Date] Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
    # @param filter_by_has_assignee [Boolean] Only include tasks that have an assignee. Unassigned tasks will get excluded.
    # @param filter_by_assignee_user_id [String] Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it.
    # @param filter_by_task_name_contains_text [String] Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards).
    # @param filter_by_task_details_contains_text [String] Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param filter_by_integration_metadata_field_1 [String] Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_2 [String] Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_3 [String] Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_4 [String] Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_5 [String] Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param hydrate_task_comments [Boolean] Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments.
    # @param filter_by_contributor_user_ids [Array<String>] Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse.
    # @param filter_by_contributor_user_ids_match_type [String] How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging.
    # @param filter_by_completer_user_id [String] Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id.
    # @param result_sort [String] Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
    # @param limit [Integer] The most tasks to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task and has_more is true while more pages follow (the X-Total-Count header carries the total too). Without $limit, every matching task is returned.
    # @param offset [Integer] How many tasks to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of tasks you received to $offset.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
    def list(filter_by_event_id: NOT_GIVEN, filter_by_general_tasks_only: NOT_GIVEN, filter_by_incomplete_only: NOT_GIVEN, filter_by_completed_only: NOT_GIVEN, filter_by_completed_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_completed_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_no_due_date: NOT_GIVEN, filter_by_due_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_due_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_has_assignee: NOT_GIVEN, filter_by_assignee_user_id: NOT_GIVEN, filter_by_task_name_contains_text: NOT_GIVEN, filter_by_task_details_contains_text: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, hydrate_task_comments: NOT_GIVEN, filter_by_contributor_user_ids: NOT_GIVEN, filter_by_contributor_user_ids_match_type: NOT_GIVEN, filter_by_completer_user_id: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/tasks", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_general_tasks_only": filter_by_general_tasks_only, "filter_by_incomplete_only": filter_by_incomplete_only, "filter_by_completed_only": filter_by_completed_only, "filter_by_completed_date_greater_than_or_equal_to": filter_by_completed_date_greater_than_or_equal_to, "filter_by_completed_date_smaller_than_or_equal_to": filter_by_completed_date_smaller_than_or_equal_to, "filter_by_no_due_date": filter_by_no_due_date, "filter_by_due_date_greater_than_or_equal_to": filter_by_due_date_greater_than_or_equal_to, "filter_by_due_date_smaller_than_or_equal_to": filter_by_due_date_smaller_than_or_equal_to, "filter_by_has_assignee": filter_by_has_assignee, "filter_by_assignee_user_id": filter_by_assignee_user_id, "filter_by_task_name_contains_text": filter_by_task_name_contains_text, "filter_by_task_details_contains_text": filter_by_task_details_contains_text, "hydrate_related_items": hydrate_related_items, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "hydrate_task_comments": hydrate_task_comments, "filter_by_contributor_user_ids": filter_by_contributor_user_ids, "filter_by_contributor_user_ids_match_type": filter_by_contributor_user_ids_match_type, "filter_by_completer_user_id": filter_by_completer_user_id, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset }))
    end

    # Retrieve Tasks. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, event_task_section_id, event_task_section, display_rank, name, due_date, assignee, assigned_by, contributors, is_completed, task_completed_timestamp, task_completed_by, details, comments, event, task_created_by, task_created_timestamp, task_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, related_items, record_revision.
    #
    # @param filter_by_event_id [Integer] Only include tasks from this given event.
    # @param filter_by_general_tasks_only [Boolean] Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter.
    # @param filter_by_incomplete_only [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed.
    # @param filter_by_completed_only [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed.
    # @param filter_by_completed_date_greater_than_or_equal_to [String, Date] Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
    # @param filter_by_completed_date_smaller_than_or_equal_to [String, Date] Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
    # @param filter_by_no_due_date [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set.
    # @param filter_by_due_date_greater_than_or_equal_to [String, Date] Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
    # @param filter_by_due_date_smaller_than_or_equal_to [String, Date] Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
    # @param filter_by_has_assignee [Boolean] Only include tasks that have an assignee. Unassigned tasks will get excluded.
    # @param filter_by_assignee_user_id [String] Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it.
    # @param filter_by_task_name_contains_text [String] Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards).
    # @param filter_by_task_details_contains_text [String] Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param filter_by_integration_metadata_field_1 [String] Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_2 [String] Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_3 [String] Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_4 [String] Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_5 [String] Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param hydrate_task_comments [Boolean] Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments.
    # @param filter_by_contributor_user_ids [Array<String>] Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse.
    # @param filter_by_contributor_user_ids_match_type [String] How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging.
    # @param filter_by_completer_user_id [String] Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id.
    # @param result_sort [String] Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
    def list_all(filter_by_event_id: NOT_GIVEN, filter_by_general_tasks_only: NOT_GIVEN, filter_by_incomplete_only: NOT_GIVEN, filter_by_completed_only: NOT_GIVEN, filter_by_completed_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_completed_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_no_due_date: NOT_GIVEN, filter_by_due_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_due_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_has_assignee: NOT_GIVEN, filter_by_assignee_user_id: NOT_GIVEN, filter_by_task_name_contains_text: NOT_GIVEN, filter_by_task_details_contains_text: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, hydrate_task_comments: NOT_GIVEN, filter_by_contributor_user_ids: NOT_GIVEN, filter_by_contributor_user_ids_match_type: NOT_GIVEN, filter_by_completer_user_id: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_event_id: filter_by_event_id, filter_by_general_tasks_only: filter_by_general_tasks_only, filter_by_incomplete_only: filter_by_incomplete_only, filter_by_completed_only: filter_by_completed_only, filter_by_completed_date_greater_than_or_equal_to: filter_by_completed_date_greater_than_or_equal_to, filter_by_completed_date_smaller_than_or_equal_to: filter_by_completed_date_smaller_than_or_equal_to, filter_by_no_due_date: filter_by_no_due_date, filter_by_due_date_greater_than_or_equal_to: filter_by_due_date_greater_than_or_equal_to, filter_by_due_date_smaller_than_or_equal_to: filter_by_due_date_smaller_than_or_equal_to, filter_by_has_assignee: filter_by_has_assignee, filter_by_assignee_user_id: filter_by_assignee_user_id, filter_by_task_name_contains_text: filter_by_task_name_contains_text, filter_by_task_details_contains_text: filter_by_task_details_contains_text, hydrate_related_items: hydrate_related_items, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, hydrate_task_comments: hydrate_task_comments, filter_by_contributor_user_ids: filter_by_contributor_user_ids, filter_by_contributor_user_ids_match_type: filter_by_contributor_user_ids_match_type, filter_by_completer_user_id: filter_by_completer_user_id, result_sort: result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to: filter_by_last_update_timestamp_greater_than_or_equal_to, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Retrieve Tasks (shorter records).
    #
    # Each record has these keys: id, exhibitday_url, display_rank, name, due_date, assignee_user_id, assignee_display_name, is_completed, task_completed_timestamp_est, task_completed_by_user_id, event, task_created_by_user_id, task_created_timestamp, task_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5.
    #
    # @param filter_by_event_id [Integer] Only include tasks from this given event.
    # @param filter_by_general_tasks_only [Boolean] Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter.
    # @param filter_by_incomplete_only [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed.
    # @param filter_by_completed_only [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed.
    # @param filter_by_completed_date_greater_than_or_equal_to [String, Date] Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
    # @param filter_by_completed_date_smaller_than_or_equal_to [String, Date] Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
    # @param filter_by_no_due_date [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set.
    # @param filter_by_due_date_greater_than_or_equal_to [String, Date] Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
    # @param filter_by_due_date_smaller_than_or_equal_to [String, Date] Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
    # @param filter_by_has_assignee [Boolean] Only include tasks that have an assignee. Unassigned tasks will get excluded.
    # @param filter_by_assignee_user_id [String] Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it.
    # @param filter_by_task_name_contains_text [String] Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards).
    # @param filter_by_task_details_contains_text [String] Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param filter_by_integration_metadata_field_1 [String] Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_2 [String] Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_3 [String] Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_4 [String] Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_5 [String] Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param hydrate_task_comments [Boolean] Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments.
    # @param filter_by_contributor_user_ids [Array<String>] Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse.
    # @param filter_by_contributor_user_ids_match_type [String] How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging.
    # @param filter_by_completer_user_id [String] Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id.
    # @param result_sort [String] Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
    # @param limit [Integer] The most tasks to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task and has_more is true while more pages follow (the X-Total-Count header carries the total too). Without $limit, every matching task is returned.
    # @param offset [Integer] How many tasks to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of tasks you received to $offset.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
    def list_lites(filter_by_event_id: NOT_GIVEN, filter_by_general_tasks_only: NOT_GIVEN, filter_by_incomplete_only: NOT_GIVEN, filter_by_completed_only: NOT_GIVEN, filter_by_completed_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_completed_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_no_due_date: NOT_GIVEN, filter_by_due_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_due_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_has_assignee: NOT_GIVEN, filter_by_assignee_user_id: NOT_GIVEN, filter_by_task_name_contains_text: NOT_GIVEN, filter_by_task_details_contains_text: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, hydrate_task_comments: NOT_GIVEN, filter_by_contributor_user_ids: NOT_GIVEN, filter_by_contributor_user_ids_match_type: NOT_GIVEN, filter_by_completer_user_id: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/tasks", retries: :safe, query: { "filter_by_event_id": filter_by_event_id, "filter_by_general_tasks_only": filter_by_general_tasks_only, "filter_by_incomplete_only": filter_by_incomplete_only, "filter_by_completed_only": filter_by_completed_only, "filter_by_completed_date_greater_than_or_equal_to": filter_by_completed_date_greater_than_or_equal_to, "filter_by_completed_date_smaller_than_or_equal_to": filter_by_completed_date_smaller_than_or_equal_to, "filter_by_no_due_date": filter_by_no_due_date, "filter_by_due_date_greater_than_or_equal_to": filter_by_due_date_greater_than_or_equal_to, "filter_by_due_date_smaller_than_or_equal_to": filter_by_due_date_smaller_than_or_equal_to, "filter_by_has_assignee": filter_by_has_assignee, "filter_by_assignee_user_id": filter_by_assignee_user_id, "filter_by_task_name_contains_text": filter_by_task_name_contains_text, "filter_by_task_details_contains_text": filter_by_task_details_contains_text, "hydrate_related_items": hydrate_related_items, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "hydrate_task_comments": hydrate_task_comments, "filter_by_contributor_user_ids": filter_by_contributor_user_ids, "filter_by_contributor_user_ids_match_type": filter_by_contributor_user_ids_match_type, "filter_by_completer_user_id": filter_by_completer_user_id, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset, "$return_task_lites": true }))
    end

    # Retrieve Tasks (shorter records). Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, display_rank, name, due_date, assignee_user_id, assignee_display_name, is_completed, task_completed_timestamp_est, task_completed_by_user_id, event, task_created_by_user_id, task_created_timestamp, task_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5.
    #
    # @param filter_by_event_id [Integer] Only include tasks from this given event.
    # @param filter_by_general_tasks_only [Boolean] Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter.
    # @param filter_by_incomplete_only [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed.
    # @param filter_by_completed_only [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed.
    # @param filter_by_completed_date_greater_than_or_equal_to [String, Date] Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
    # @param filter_by_completed_date_smaller_than_or_equal_to [String, Date] Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
    # @param filter_by_no_due_date [Boolean] If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set.
    # @param filter_by_due_date_greater_than_or_equal_to [String, Date] Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
    # @param filter_by_due_date_smaller_than_or_equal_to [String, Date] Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
    # @param filter_by_has_assignee [Boolean] Only include tasks that have an assignee. Unassigned tasks will get excluded.
    # @param filter_by_assignee_user_id [String] Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it.
    # @param filter_by_task_name_contains_text [String] Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards).
    # @param filter_by_task_details_contains_text [String] Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp
    # @param hydrate_related_items [Boolean] Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
    # @param filter_by_integration_metadata_field_1 [String] Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_2 [String] Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_3 [String] Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_4 [String] Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param filter_by_integration_metadata_field_5 [String] Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
    # @param hydrate_task_comments [Boolean] Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments.
    # @param filter_by_contributor_user_ids [Array<String>] Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse.
    # @param filter_by_contributor_user_ids_match_type [String] How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging.
    # @param filter_by_completer_user_id [String] Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id.
    # @param result_sort [String] Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event.
    # @param filter_by_last_update_timestamp_greater_than_or_equal_to [String] Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
    def list_all_lites(filter_by_event_id: NOT_GIVEN, filter_by_general_tasks_only: NOT_GIVEN, filter_by_incomplete_only: NOT_GIVEN, filter_by_completed_only: NOT_GIVEN, filter_by_completed_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_completed_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_no_due_date: NOT_GIVEN, filter_by_due_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_due_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_has_assignee: NOT_GIVEN, filter_by_assignee_user_id: NOT_GIVEN, filter_by_task_name_contains_text: NOT_GIVEN, filter_by_task_details_contains_text: NOT_GIVEN, hydrate_related_items: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, hydrate_task_comments: NOT_GIVEN, filter_by_contributor_user_ids: NOT_GIVEN, filter_by_contributor_user_ids_match_type: NOT_GIVEN, filter_by_completer_user_id: NOT_GIVEN, result_sort: NOT_GIVEN, filter_by_last_update_timestamp_greater_than_or_equal_to: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list_lites(filter_by_event_id: filter_by_event_id, filter_by_general_tasks_only: filter_by_general_tasks_only, filter_by_incomplete_only: filter_by_incomplete_only, filter_by_completed_only: filter_by_completed_only, filter_by_completed_date_greater_than_or_equal_to: filter_by_completed_date_greater_than_or_equal_to, filter_by_completed_date_smaller_than_or_equal_to: filter_by_completed_date_smaller_than_or_equal_to, filter_by_no_due_date: filter_by_no_due_date, filter_by_due_date_greater_than_or_equal_to: filter_by_due_date_greater_than_or_equal_to, filter_by_due_date_smaller_than_or_equal_to: filter_by_due_date_smaller_than_or_equal_to, filter_by_has_assignee: filter_by_has_assignee, filter_by_assignee_user_id: filter_by_assignee_user_id, filter_by_task_name_contains_text: filter_by_task_name_contains_text, filter_by_task_details_contains_text: filter_by_task_details_contains_text, hydrate_related_items: hydrate_related_items, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, hydrate_task_comments: hydrate_task_comments, filter_by_contributor_user_ids: filter_by_contributor_user_ids, filter_by_contributor_user_ids_match_type: filter_by_contributor_user_ids_match_type, filter_by_completer_user_id: filter_by_completer_user_id, result_sort: result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to: filter_by_last_update_timestamp_greater_than_or_equal_to, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add a Task.
    #
    # Keys: id, exhibitday_url, event_task_section_id, event_task_section, display_rank, name, due_date, assignee, assigned_by, contributors, is_completed, task_completed_timestamp, task_completed_by, details, comments, event, task_created_by, task_created_timestamp, task_last_update_timestamp, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, related_items, record_revision.
    #
    # @param name [String] The name/short description of the task.
    # @param event_id [Integer] The id of the event you would like to add the task under. If this value is not provided, the task will be added as a general (non-event-specific) task in your workspace (under the main Task Board).
    # @param task_section_id [Integer] The id of the event task section that the task should be placed under. Leave this value blank if you don't want to place/categorize the task under a specific event task section. Note: you can get a list of available Task Section Ids for a given event using the /v1/events/info endpoint.
    # @param is_completed [Boolean] Whether the task is complete. Use true or false. If omitted or blank, the default is false.
    # @param due_date [String, Date] Task due date (format: YYYY-MM-DD).
    # @param assignee_user_id [String] The id of the user you would like to assign the task to. If you want the task to be unassigned, leave the value for this parameter blank. Use `GET /v1/references/users_and_resources` to find a workspace user ID. The `can_have_tasks_assigned` field is `true` for users eligible for assignment.
    # @param contributor_user_ids [Array<String>] The contributors (tagged users) for this task: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. Each ID must be a user who can be assigned tasks.
    # @param details [String] Task details as plain text, with line breaks. HTML tags are removed. GET returns the details as stored HTML. Convert `<br/>` to line breaks and decode HTML entities before comparing or resubmitting. Resubmitting rich text from the web app keeps its text but loses its formatting.
    # @param integration_metadata_field_1 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param integration_metadata_field_2 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param integration_metadata_field_3 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param integration_metadata_field_4 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param integration_metadata_field_5 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks
    def create(name:, event_id: NOT_GIVEN, task_section_id: NOT_GIVEN, is_completed: NOT_GIVEN, due_date: NOT_GIVEN, assignee_user_id: NOT_GIVEN, contributor_user_ids: NOT_GIVEN, details: NOT_GIVEN, integration_metadata_field_1: NOT_GIVEN, integration_metadata_field_2: NOT_GIVEN, integration_metadata_field_3: NOT_GIVEN, integration_metadata_field_4: NOT_GIVEN, integration_metadata_field_5: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/tasks", retries: :safe_with_idempotency_key, body: { "name": name, "event_id": event_id, "task_section_id": task_section_id, "is_completed": is_completed, "due_date": due_date, "assignee_user_id": assignee_user_id, "contributor_user_ids": contributor_user_ids, "details": details, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5 }, idempotency_key: idempotency_key)
    end

    # Update a Task.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The Id of the task you would like to update.
    # @param name [String] The name/short description of the task.
    # @param event_id [Integer] The id of the event you would like to move the task to. To make it a general task (one that is not under any event), pass in null. A moved task is placed at the top of its new task list and taken out of its task section; to place it under one of the new event's task sections, also pass in task_section_id.
    # @param task_section_id [Integer] The id of the event task section that the task should be placed under. If you don't want to place/categorize the task under a specific event task section, pass in the value "null" for this parameter. Note: you can get a list of available Task Section Ids for a given event using the /v1/events/info endpoint.
    # @param is_completed [Boolean] Whether the task is complete. Use true or false. Omission or a blank value leaves its completion status unchanged.
    # @param due_date [String, Date] Task due date in YYYY-MM-DD format. To remove the due date, pass in null (JSON null or the string "null"). Omit this parameter, or pass in an empty value, to leave the due date unchanged.
    # @param assignee_user_id [String] The User Id of the user you would like to assign the task to. If you want the task to be unassigned, pass in the value "null" for this parameter. Use `GET /v1/references/users_and_resources` to find a workspace user ID. The `can_have_tasks_assigned` field is `true` for users eligible for assignment.
    # @param contributor_user_ids [Array<String>] The complete list of contributors (tagged users) for this task: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. Sending it replaces the current contributors; [] or null removes them all.
    # @param add_contributor_user_ids [Array<String>] People to add as contributors (tagged users) of this task, keeping its current contributors: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID (GET /v1/references/users_and_resources lists the user IDs). In form or query requests, send the array as text.
    # @param remove_contributor_user_ids [Array<String>] Contributors (tagged users) to remove from this task, keeping the others: a JSON array of unique user IDs, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. The same ID twice, in any letter case, is refused.
    # @param details [String] Task details as plain text, with line breaks. HTML tags are removed. GET returns the details as stored HTML. Convert `<br/>` to line breaks and decode HTML entities before comparing or resubmitting. Resubmitting rich text from the web app keeps its text but loses its formatting.
    # @param integration_metadata_field_1 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param integration_metadata_field_2 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param integration_metadata_field_3 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param integration_metadata_field_4 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param integration_metadata_field_5 [String] This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#patch-v1-tasks
    def update(id:, name: NOT_GIVEN, event_id: NOT_GIVEN, task_section_id: NOT_GIVEN, is_completed: NOT_GIVEN, due_date: NOT_GIVEN, assignee_user_id: NOT_GIVEN, contributor_user_ids: NOT_GIVEN, add_contributor_user_ids: NOT_GIVEN, remove_contributor_user_ids: NOT_GIVEN, details: NOT_GIVEN, integration_metadata_field_1: NOT_GIVEN, integration_metadata_field_2: NOT_GIVEN, integration_metadata_field_3: NOT_GIVEN, integration_metadata_field_4: NOT_GIVEN, integration_metadata_field_5: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/tasks", retries: :not_safe, body: { "id": id, "name": name, "event_id": event_id, "task_section_id": task_section_id, "is_completed": is_completed, "due_date": due_date, "assignee_user_id": assignee_user_id, "contributor_user_ids": contributor_user_ids, "add_contributor_user_ids": add_contributor_user_ids, "remove_contributor_user_ids": remove_contributor_user_ids, "details": details, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "expected_revision": expected_revision })
    end

    # Delete a Task.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The id of the task you would like to delete.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks
    def delete(id)
      @transport.request(:delete, "/v1/tasks", retries: :safe, query: { "id": id })
    end

    # Copy Tasks from Another Event.
    #
    # Keys: source_event_id, event_id, tasks_copied, tasks.
    #
    # @param source_event_id [Integer] The ID of the existing Event whose Tasks you want to copy. It must be a different Event in your workspace.
    # @param event_id [Integer] The ID of the Event that will receive the copied Tasks.
    # @param task_ids [Array<Integer>] An optional nonempty JSON array of distinct positive Task IDs from the source Event, or one Task ID on its own (a list of one). Omit this parameter to copy all its Tasks. An ID that is not (or no longer) a Task of the source Event is skipped: the other Tasks are copied and a warning names each skipped ID.
    # @param task_section_id [Integer] An existing Task Section under the target Event. Omit it, or send JSON null or blank, to place the copied Tasks in Uncategorized. This does not copy the source section.
    # @param keep_assignees [Boolean] Send true to keep current eligible assignees and tagged people. The default false creates unassigned Tasks without tagged people. It sends no new assignment or tagging emails.
    # @param due_date_mode [String] Choose how copied Tasks get due dates. Omit this field to leave them empty. You can keep the original dates or keep each Task's calendar-day offset from the source Event start date, measured from the target Event start date. If a resulting date is outside the supported range, no Tasks are copied.
    # @param keep_attachments [Boolean] Send true to copy each selected Task's saved attachments that your access allows. The default is false. The attachments are added to the new Tasks right away, and their files are copied in the background shortly after. Source files are never changed.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-import_from_event
    def import_from_event(source_event_id:, event_id:, task_ids: NOT_GIVEN, task_section_id: NOT_GIVEN, keep_assignees: NOT_GIVEN, due_date_mode: NOT_GIVEN, keep_attachments: NOT_GIVEN, idempotency_key: nil)
      @transport.request(:post, "/v1/tasks/import_from_event", retries: :safe_with_idempotency_key, body: { "source_event_id": source_event_id, "event_id": event_id, "task_ids": task_ids, "task_section_id": task_section_id, "keep_assignees": keep_assignees, "due_date_mode": due_date_mode, "keep_attachments": keep_attachments }, idempotency_key: idempotency_key)
    end
  end

  # Calls for assets.
  class AssetsResource
    # @return [AssetsCustomFieldFilesResource]
    attr_reader :custom_field_files

    # @return [AssetsStorageLocationsResource]
    attr_reader :storage_locations

    # @return [AssetsInventoryAdjustmentsResource]
    attr_reader :inventory_adjustments

    # @return [AssetsReservationsResource]
    attr_reader :reservations

    # @return [AssetsPullSheetResource]
    attr_reader :pull_sheet

    # @return [AssetsImagesResource]
    attr_reader :images

    # @return [AssetsLogsResource]
    attr_reader :logs

    # @api private
    def initialize(transport)
      @transport = transport
      @custom_field_files = AssetsCustomFieldFilesResource.new(transport)
      @storage_locations = AssetsStorageLocationsResource.new(transport)
      @inventory_adjustments = AssetsInventoryAdjustmentsResource.new(transport)
      @reservations = AssetsReservationsResource.new(transport)
      @pull_sheet = AssetsPullSheetResource.new(transport)
      @images = AssetsImagesResource.new(transport)
      @logs = AssetsLogsResource.new(transport)
    end

    # Retrieve a Single Asset by ID.
    #
    # Keys: workspace_id, id, asset_reservation_policy_id, exhibitday_url, internal_identifier, asset_type_id, make_or_model, asset_status_id, asset_status, description, name, default_storage_location_id, current_status, storage_location_name, returns_to_storage, storage_location_address_display_name, storage_area, pull_notes, status_message, in_progress_reservation_count, quantity_available_in_storage, status_message_expires, projected_future_balance, cost, current_storage_footprint, dimensions_length, projected_future_footprint, dimensions_width, dimensions_unit, dimensions_height, volume_unit, dimensions_notes, has_complete_dimensions, dimensions_packaged_length, dimensions_packaged_width, dimensions_packaged_height, dimensions_packaged_notes, weight, weight_notes, weight_packaged, weight_packaged_notes, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, asset_created_timestamp, weight_unit, tags, optional_accessories, custom_fields, images, reservations, record_revision.
    #
    # @param id [Integer] The ID of the Asset to retrieve.
    # @param hydrate_reservations [Boolean] Whether to include the reservations you can read.
    # @param include_record_revision [Boolean] Whether to include record_revision for a later change.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-info
    def get(id, hydrate_reservations: NOT_GIVEN, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/assets/info", retries: :safe, query: { "id": id, "hydrate_reservations": hydrate_reservations, "$include_record_revision": include_record_revision })
    end

    # Retrieve Assets.
    #
    # Each record has these keys: workspace_id, id, asset_reservation_policy_id, exhibitday_url, internal_identifier, asset_type_id, make_or_model, asset_status_id, asset_status, description, name, default_storage_location_id, current_status, storage_location_name, returns_to_storage, storage_location_address_display_name, storage_area, pull_notes, status_message, in_progress_reservation_count, quantity_available_in_storage, status_message_expires, projected_future_balance, cost, current_storage_footprint, dimensions_length, projected_future_footprint, dimensions_width, dimensions_unit, dimensions_height, volume_unit, dimensions_notes, has_complete_dimensions, dimensions_packaged_length, dimensions_packaged_width, dimensions_packaged_height, dimensions_packaged_notes, weight, weight_notes, weight_packaged, weight_packaged_notes, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, asset_created_timestamp, weight_unit, tags, optional_accessories, custom_fields, images, reservations, record_revision.
    #
    # @param filter_by_asset_id [Integer] The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
    # @param filter_by_asset_type_id [Integer] Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types.
    # @param filter_by_asset_status_id [Integer] Include Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
    # @param filter_by_asset_tag [String] The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
    # @param filter_by_default_storage_location_id [Integer] Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`.
    # @param filter_by_integration_metadata_field_1 [String] The value to match in integration metadata field 1.
    # @param filter_by_integration_metadata_field_2 [String] The value to match in integration metadata field 2.
    # @param filter_by_integration_metadata_field_3 [String] The value to match in integration metadata field 3.
    # @param filter_by_integration_metadata_field_4 [String] The value to match in integration metadata field 4.
    # @param filter_by_integration_metadata_field_5 [String] The value to match in integration metadata field 5.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] The earliest reservation return date. Capital Assets only.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] The latest reservation return date. Capital Assets only.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param result_sort [String] Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
    # @param limit [Integer] The maximum number of Assets to return. Omit to return all remaining matches.
    # @param offset [Integer] How many matching Assets to skip. For the next page, add the number of Assets you received to the current offset.
    # @param hydrate_reservations [Boolean] Set to `true` to include all reservations you can access for each full Asset result.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
    def list(filter_by_asset_id: NOT_GIVEN, filter_by_asset_type_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_asset_tag: NOT_GIVEN, filter_by_default_storage_location_id: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_reservations: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets", retries: :safe, query: { "filter_by_asset_id": filter_by_asset_id, "filter_by_asset_type_id": filter_by_asset_type_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_asset_tag": filter_by_asset_tag, "filter_by_default_storage_location_id": filter_by_default_storage_location_id, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "hydrate_reservations": hydrate_reservations }))
    end

    # Retrieve Assets. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: workspace_id, id, asset_reservation_policy_id, exhibitday_url, internal_identifier, asset_type_id, make_or_model, asset_status_id, asset_status, description, name, default_storage_location_id, current_status, storage_location_name, returns_to_storage, storage_location_address_display_name, storage_area, pull_notes, status_message, in_progress_reservation_count, quantity_available_in_storage, status_message_expires, projected_future_balance, cost, current_storage_footprint, dimensions_length, projected_future_footprint, dimensions_width, dimensions_unit, dimensions_height, volume_unit, dimensions_notes, has_complete_dimensions, dimensions_packaged_length, dimensions_packaged_width, dimensions_packaged_height, dimensions_packaged_notes, weight, weight_notes, weight_packaged, weight_packaged_notes, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, asset_created_timestamp, weight_unit, tags, optional_accessories, custom_fields, images, reservations, record_revision.
    #
    # @param filter_by_asset_id [Integer] The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
    # @param filter_by_asset_type_id [Integer] Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types.
    # @param filter_by_asset_status_id [Integer] Include Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
    # @param filter_by_asset_tag [String] The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
    # @param filter_by_default_storage_location_id [Integer] Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`.
    # @param filter_by_integration_metadata_field_1 [String] The value to match in integration metadata field 1.
    # @param filter_by_integration_metadata_field_2 [String] The value to match in integration metadata field 2.
    # @param filter_by_integration_metadata_field_3 [String] The value to match in integration metadata field 3.
    # @param filter_by_integration_metadata_field_4 [String] The value to match in integration metadata field 4.
    # @param filter_by_integration_metadata_field_5 [String] The value to match in integration metadata field 5.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] The earliest reservation return date. Capital Assets only.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] The latest reservation return date. Capital Assets only.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param result_sort [String] Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
    # @param hydrate_reservations [Boolean] Set to `true` to include all reservations you can access for each full Asset result.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
    def list_all(filter_by_asset_id: NOT_GIVEN, filter_by_asset_type_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_asset_tag: NOT_GIVEN, filter_by_default_storage_location_id: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, hydrate_reservations: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list(filter_by_asset_id: filter_by_asset_id, filter_by_asset_type_id: filter_by_asset_type_id, filter_by_asset_status_id: filter_by_asset_status_id, filter_by_asset_name_contains_text: filter_by_asset_name_contains_text, filter_by_asset_tag: filter_by_asset_tag, filter_by_default_storage_location_id: filter_by_default_storage_location_id, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, filter_by_custom_field_value_setting_id: filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value: filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match: filter_by_custom_field_value_setting_match, filter_by_reservation_date_greater_than_or_equal_to: filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to: filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to: filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to: filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date: filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date: filter_by_reservation_overlaps_end_date, result_sort: result_sort, hydrate_reservations: hydrate_reservations, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Retrieve Assets (shorter records).
    #
    # Each record has these keys: id, exhibitday_url, asset_type_id, asset_status_id, asset_status, name, current_status, returns_to_storage, in_progress_reservation_count, quantity_available_in_storage, projected_future_balance, current_storage_footprint, projected_future_footprint, dimensions_unit, volume_unit, has_complete_dimensions.
    #
    # @param filter_by_asset_id [Integer] The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
    # @param filter_by_asset_type_id [Integer] Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types.
    # @param filter_by_asset_status_id [Integer] Include Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
    # @param filter_by_asset_tag [String] The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
    # @param filter_by_default_storage_location_id [Integer] Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`.
    # @param filter_by_integration_metadata_field_1 [String] The value to match in integration metadata field 1.
    # @param filter_by_integration_metadata_field_2 [String] The value to match in integration metadata field 2.
    # @param filter_by_integration_metadata_field_3 [String] The value to match in integration metadata field 3.
    # @param filter_by_integration_metadata_field_4 [String] The value to match in integration metadata field 4.
    # @param filter_by_integration_metadata_field_5 [String] The value to match in integration metadata field 5.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] The earliest reservation return date. Capital Assets only.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] The latest reservation return date. Capital Assets only.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param result_sort [String] Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
    # @param limit [Integer] The maximum number of Assets to return. Omit to return all remaining matches.
    # @param offset [Integer] How many matching Assets to skip. For the next page, add the number of Assets you received to the current offset.
    # @param hydrate_reservations [Boolean] Set to `true` to include all reservations you can access for each full Asset result.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
    def list_lites(filter_by_asset_id: NOT_GIVEN, filter_by_asset_type_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_asset_tag: NOT_GIVEN, filter_by_default_storage_location_id: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN, hydrate_reservations: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/assets", retries: :safe, query: { "filter_by_asset_id": filter_by_asset_id, "filter_by_asset_type_id": filter_by_asset_type_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_asset_tag": filter_by_asset_tag, "filter_by_default_storage_location_id": filter_by_default_storage_location_id, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "hydrate_reservations": hydrate_reservations, "$return_asset_lites": true }))
    end

    # Retrieve Assets (shorter records). Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: id, exhibitday_url, asset_type_id, asset_status_id, asset_status, name, current_status, returns_to_storage, in_progress_reservation_count, quantity_available_in_storage, projected_future_balance, current_storage_footprint, projected_future_footprint, dimensions_unit, volume_unit, has_complete_dimensions.
    #
    # @param filter_by_asset_id [Integer] The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
    # @param filter_by_asset_type_id [Integer] Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types.
    # @param filter_by_asset_status_id [Integer] Include Assets with the selected status. Omit to include both Active and Archived Assets.
    # @param filter_by_asset_name_contains_text [String] Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
    # @param filter_by_asset_tag [String] The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
    # @param filter_by_default_storage_location_id [Integer] Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`.
    # @param filter_by_integration_metadata_field_1 [String] The value to match in integration metadata field 1.
    # @param filter_by_integration_metadata_field_2 [String] The value to match in integration metadata field 2.
    # @param filter_by_integration_metadata_field_3 [String] The value to match in integration metadata field 3.
    # @param filter_by_integration_metadata_field_4 [String] The value to match in integration metadata field 4.
    # @param filter_by_integration_metadata_field_5 [String] The value to match in integration metadata field 5.
    # @param filter_by_custom_field_value_setting_id [Integer] The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used.
    # @param filter_by_custom_field_value_setting_value [String] The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field.
    # @param filter_by_custom_field_value_setting_match [String] How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
    # @param filter_by_reservation_date_greater_than_or_equal_to [String, Date] The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
    # @param filter_by_reservation_date_smaller_than_or_equal_to [String, Date] The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
    # @param filter_by_reservation_return_date_greater_than_or_equal_to [String, Date] The earliest reservation return date. Capital Assets only.
    # @param filter_by_reservation_return_date_smaller_than_or_equal_to [String, Date] The latest reservation return date. Capital Assets only.
    # @param filter_by_reservation_overlaps_start_date [String, Date] The first day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param filter_by_reservation_overlaps_end_date [String, Date] The last day of the period you want to check. Send both overlap dates. Capital Assets only.
    # @param result_sort [String] Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
    # @param hydrate_reservations [Boolean] Set to `true` to include all reservations you can access for each full Asset result.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
    def list_all_lites(filter_by_asset_id: NOT_GIVEN, filter_by_asset_type_id: NOT_GIVEN, filter_by_asset_status_id: NOT_GIVEN, filter_by_asset_name_contains_text: NOT_GIVEN, filter_by_asset_tag: NOT_GIVEN, filter_by_default_storage_location_id: NOT_GIVEN, filter_by_integration_metadata_field_1: NOT_GIVEN, filter_by_integration_metadata_field_2: NOT_GIVEN, filter_by_integration_metadata_field_3: NOT_GIVEN, filter_by_integration_metadata_field_4: NOT_GIVEN, filter_by_integration_metadata_field_5: NOT_GIVEN, filter_by_custom_field_value_setting_id: NOT_GIVEN, filter_by_custom_field_value_setting_value: NOT_GIVEN, filter_by_custom_field_value_setting_match: NOT_GIVEN, filter_by_reservation_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_greater_than_or_equal_to: NOT_GIVEN, filter_by_reservation_return_date_smaller_than_or_equal_to: NOT_GIVEN, filter_by_reservation_overlaps_start_date: NOT_GIVEN, filter_by_reservation_overlaps_end_date: NOT_GIVEN, result_sort: NOT_GIVEN, hydrate_reservations: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| list_lites(filter_by_asset_id: filter_by_asset_id, filter_by_asset_type_id: filter_by_asset_type_id, filter_by_asset_status_id: filter_by_asset_status_id, filter_by_asset_name_contains_text: filter_by_asset_name_contains_text, filter_by_asset_tag: filter_by_asset_tag, filter_by_default_storage_location_id: filter_by_default_storage_location_id, filter_by_integration_metadata_field_1: filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2: filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3: filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4: filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5: filter_by_integration_metadata_field_5, filter_by_custom_field_value_setting_id: filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value: filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match: filter_by_custom_field_value_setting_match, filter_by_reservation_date_greater_than_or_equal_to: filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to: filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to: filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to: filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date: filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date: filter_by_reservation_overlaps_end_date, result_sort: result_sort, hydrate_reservations: hydrate_reservations, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end

    # Add an Asset.
    #
    # Keys: workspace_id, id, asset_reservation_policy_id, exhibitday_url, internal_identifier, asset_type_id, make_or_model, asset_status_id, asset_status, description, name, default_storage_location_id, current_status, storage_location_name, returns_to_storage, storage_location_address_display_name, storage_area, pull_notes, status_message, in_progress_reservation_count, quantity_available_in_storage, status_message_expires, projected_future_balance, cost, current_storage_footprint, dimensions_length, projected_future_footprint, dimensions_width, dimensions_unit, dimensions_height, volume_unit, dimensions_notes, has_complete_dimensions, dimensions_packaged_length, dimensions_packaged_width, dimensions_packaged_height, dimensions_packaged_notes, weight, weight_notes, weight_packaged, weight_packaged_notes, integration_metadata_field_1, integration_metadata_field_2, integration_metadata_field_3, integration_metadata_field_4, integration_metadata_field_5, asset_created_timestamp, weight_unit, tags, optional_accessories, custom_fields, images, reservations, record_revision.
    #
    # @param asset_type_id [Integer] The type of Asset to create. Capital tracks one item; Collateral tracks quantities. The new Asset is Active, and its type cannot be changed later.
    # @param name [String] The Asset name.
    # @param default_storage_location_id [Integer] The default Storage Location for a Capital Asset. Collateral doesn't have one; a value sent for Collateral is refused.
    # @param asset_reservation_policy_id [Integer] For Capital, Strict blocks every day of an existing reservation, including checkout and return; Moderate allows those first and last days; Liberal allows overlaps. Omit to use your workspace default for Capital. Collateral always uses Liberal; any other value is refused.
    # @param internal_identifier [String] Your internal identifier for the Asset.
    # @param make_or_model [String] The Asset’s type, make or model.
    # @param description [String] The Asset description as plain text.
    # @param storage_area [String] A more specific storage area, such as a shelf or bin.
    # @param pull_notes [String] Plain-text instructions for preparing or pulling this Asset.
    # @param cost [Numeric, Hash] The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount.
    # @param dimensions_length [Numeric] The unpackaged length.
    # @param dimensions_width [Numeric] The unpackaged width.
    # @param dimensions_height [Numeric] The unpackaged height.
    # @param dimensions_notes [String] Notes about the unpackaged dimensions.
    # @param dimensions_packaged_length [Numeric] The packaged length.
    # @param dimensions_packaged_width [Numeric] The packaged width.
    # @param dimensions_packaged_height [Numeric] The packaged height.
    # @param dimensions_packaged_notes [String] Notes about the packaged dimensions.
    # @param weight [Numeric] The unpackaged weight.
    # @param weight_notes [String] Notes about the unpackaged weight.
    # @param weight_packaged [Numeric] The packaged weight.
    # @param weight_packaged_notes [String] Notes about the packaged weight.
    # @param integration_metadata_field_1 [String] A text value for your integration, such as an ID from another system.
    # @param integration_metadata_field_2 [String] A text value for your integration, such as an ID from another system.
    # @param integration_metadata_field_3 [String] A text value for your integration, such as an ID from another system.
    # @param integration_metadata_field_4 [String] A text value for your integration, such as an ID from another system.
    # @param integration_metadata_field_5 [String] A text value for your integration, such as an ID from another system.
    # @param tags [Array<String>] The complete list of tags for this Asset.
    # @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.
    # @param custom_fields [Hash] custom field values, keyed by custom field ID
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets
    def create(asset_type_id:, name: NOT_GIVEN, default_storage_location_id: NOT_GIVEN, asset_reservation_policy_id: NOT_GIVEN, internal_identifier: NOT_GIVEN, make_or_model: NOT_GIVEN, description: NOT_GIVEN, storage_area: NOT_GIVEN, pull_notes: NOT_GIVEN, cost: NOT_GIVEN, dimensions_length: NOT_GIVEN, dimensions_width: NOT_GIVEN, dimensions_height: NOT_GIVEN, dimensions_notes: NOT_GIVEN, dimensions_packaged_length: NOT_GIVEN, dimensions_packaged_width: NOT_GIVEN, dimensions_packaged_height: NOT_GIVEN, dimensions_packaged_notes: NOT_GIVEN, weight: NOT_GIVEN, weight_notes: NOT_GIVEN, weight_packaged: NOT_GIVEN, weight_packaged_notes: NOT_GIVEN, integration_metadata_field_1: NOT_GIVEN, integration_metadata_field_2: NOT_GIVEN, integration_metadata_field_3: NOT_GIVEN, integration_metadata_field_4: NOT_GIVEN, integration_metadata_field_5: NOT_GIVEN, tags: NOT_GIVEN, custom_fields: {}, idempotency_key: nil)
      @transport.request(:post, "/v1/assets", retries: :safe_with_idempotency_key, body: { "asset_type_id": asset_type_id, "name": name, "default_storage_location_id": default_storage_location_id, "asset_reservation_policy_id": asset_reservation_policy_id, "internal_identifier": internal_identifier, "make_or_model": make_or_model, "description": description, "storage_area": storage_area, "pull_notes": pull_notes, "cost": cost, "dimensions_length": dimensions_length, "dimensions_width": dimensions_width, "dimensions_height": dimensions_height, "dimensions_notes": dimensions_notes, "dimensions_packaged_length": dimensions_packaged_length, "dimensions_packaged_width": dimensions_packaged_width, "dimensions_packaged_height": dimensions_packaged_height, "dimensions_packaged_notes": dimensions_packaged_notes, "weight": weight, "weight_notes": weight_notes, "weight_packaged": weight_packaged, "weight_packaged_notes": weight_packaged_notes, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "tags": tags }.merge(custom_fields.to_h { |id, value| [:"custom_#{id}", value] }), idempotency_key: idempotency_key)
    end

    # Update an Asset.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Asset to update.
    # @param asset_type_id [Integer] Optionally confirm the existing Asset type. Capital tracks one item; Collateral tracks quantities. If supplied, it must match; the type cannot be changed or cleared.
    # @param name [String] The Asset name.
    # @param default_storage_location_id [Integer] The default Storage Location for a Capital Asset. Collateral doesn't have one; a value sent for Collateral is refused.
    # @param asset_reservation_policy_id [Integer] For Capital, Strict blocks every day of an existing reservation, including checkout and return; Moderate allows those first and last days; Liberal allows overlaps. Collateral only accepts Liberal. Omit to keep the current policy. It cannot be cleared.
    # @param internal_identifier [String] Your internal identifier for the Asset.
    # @param make_or_model [String] The Asset’s type, make or model.
    # @param description [String] The Asset description as plain text.
    # @param storage_area [String] A more specific storage area, such as a shelf or bin.
    # @param pull_notes [String] Plain-text instructions for preparing or pulling this Asset.
    # @param cost [Numeric, Hash] The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). A number, or a Hash with: amount.
    # @param dimensions_length [Numeric] The unpackaged length.
    # @param dimensions_width [Numeric] The unpackaged width.
    # @param dimensions_height [Numeric] The unpackaged height.
    # @param dimensions_notes [String] Notes about the unpackaged dimensions.
    # @param dimensions_packaged_length [Numeric] The packaged length.
    # @param dimensions_packaged_width [Numeric] The packaged width.
    # @param dimensions_packaged_height [Numeric] The packaged height.
    # @param dimensions_packaged_notes [String] Notes about the packaged dimensions.
    # @param weight [Numeric] The unpackaged weight.
    # @param weight_notes [String] Notes about the unpackaged weight.
    # @param weight_packaged [Numeric] The packaged weight.
    # @param weight_packaged_notes [String] Notes about the packaged weight.
    # @param integration_metadata_field_1 [String] A text value for your integration, such as an ID from another system.
    # @param integration_metadata_field_2 [String] A text value for your integration, such as an ID from another system.
    # @param integration_metadata_field_3 [String] A text value for your integration, such as an ID from another system.
    # @param integration_metadata_field_4 [String] A text value for your integration, such as an ID from another system.
    # @param integration_metadata_field_5 [String] A text value for your integration, such as an ID from another system.
    # @param tags [Array<String>] The complete list of tags for this Asset.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @param custom_fields [Hash] custom field values, keyed by custom field ID
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#patch-v1-assets
    def update(id:, asset_type_id: NOT_GIVEN, name: NOT_GIVEN, default_storage_location_id: NOT_GIVEN, asset_reservation_policy_id: NOT_GIVEN, internal_identifier: NOT_GIVEN, make_or_model: NOT_GIVEN, description: NOT_GIVEN, storage_area: NOT_GIVEN, pull_notes: NOT_GIVEN, cost: NOT_GIVEN, dimensions_length: NOT_GIVEN, dimensions_width: NOT_GIVEN, dimensions_height: NOT_GIVEN, dimensions_notes: NOT_GIVEN, dimensions_packaged_length: NOT_GIVEN, dimensions_packaged_width: NOT_GIVEN, dimensions_packaged_height: NOT_GIVEN, dimensions_packaged_notes: NOT_GIVEN, weight: NOT_GIVEN, weight_notes: NOT_GIVEN, weight_packaged: NOT_GIVEN, weight_packaged_notes: NOT_GIVEN, integration_metadata_field_1: NOT_GIVEN, integration_metadata_field_2: NOT_GIVEN, integration_metadata_field_3: NOT_GIVEN, integration_metadata_field_4: NOT_GIVEN, integration_metadata_field_5: NOT_GIVEN, tags: NOT_GIVEN, expected_revision: NOT_GIVEN, custom_fields: {})
      @transport.request(:patch, "/v1/assets", retries: :safe, body: { "id": id, "asset_type_id": asset_type_id, "name": name, "default_storage_location_id": default_storage_location_id, "asset_reservation_policy_id": asset_reservation_policy_id, "internal_identifier": internal_identifier, "make_or_model": make_or_model, "description": description, "storage_area": storage_area, "pull_notes": pull_notes, "cost": cost, "dimensions_length": dimensions_length, "dimensions_width": dimensions_width, "dimensions_height": dimensions_height, "dimensions_notes": dimensions_notes, "dimensions_packaged_length": dimensions_packaged_length, "dimensions_packaged_width": dimensions_packaged_width, "dimensions_packaged_height": dimensions_packaged_height, "dimensions_packaged_notes": dimensions_packaged_notes, "weight": weight, "weight_notes": weight_notes, "weight_packaged": weight_packaged, "weight_packaged_notes": weight_packaged_notes, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "tags": tags, "expected_revision": expected_revision }.merge(custom_fields.to_h { |id, value| [:"custom_#{id}", value] }))
    end

    # Delete an Asset.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Asset to delete permanently.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#delete-v1-assets
    def delete(id)
      @transport.request(:delete, "/v1/assets", retries: :safe, query: { "id": id })
    end

    # Archive an Asset.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Asset to archive.
    # @param unshare_on_archive [Boolean] Whether to remove the Asset’s sharing settings.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-archive
    def archive(id:, unshare_on_archive: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:post, "/v1/assets/archive", retries: :not_safe, body: { "id": id, "unshare_on_archive": unshare_on_archive, "expected_revision": expected_revision })
    end

    # Restore an Archived Asset.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param id [Integer] The ID of the Asset to restore.
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-unarchive
    def unarchive(id:, expected_revision: NOT_GIVEN)
      @transport.request(:post, "/v1/assets/unarchive", retries: :not_safe, body: { "id": id, "expected_revision": expected_revision })
    end

    # Retrieve Asset Reservation Availability.
    #
    # Keys: asset_id, asset_type_id, is_advisory, is_asset_owned_by_this_workspace, start_date, end_date, as_of_date, asset_reservation_policy_id, is_available_under_reservation_policy, overlapping_reservation_count, policy_conflict_count, is_requested_period_unchanged, quantity_available_in_storage, projected_future_balance, storage_locations.
    #
    # @param asset_id [Integer] The ID of the Asset to check.
    # @param asset_type_id [Integer] The type of Asset whose availability to check. Capital tracks one item; Collateral tracks quantities. Supply it even when you know the Asset ID.
    # @param start_date [String, Date] The first day of the proposed Capital reservation.
    # @param end_date [String, Date] The return date of the proposed Capital reservation.
    # @param as_of_date [String, Date] The date on which to check Collateral quantity.
    # @param storage_location_id [Integer] A Storage Location to restrict the Collateral quantity check to.
    # @param excluded_reservation_id [Integer] The existing reservation being edited, to exclude from this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=5&topic=availability#get-v1-assets-availability
    def check_availability(asset_id, asset_type_id, start_date: NOT_GIVEN, end_date: NOT_GIVEN, as_of_date: NOT_GIVEN, storage_location_id: NOT_GIVEN, excluded_reservation_id: NOT_GIVEN)
      @transport.request(:get, "/v1/assets/availability", retries: :safe, query: { "asset_id": asset_id, "asset_type_id": asset_type_id, "start_date": start_date, "end_date": end_date, "as_of_date": as_of_date, "storage_location_id": storage_location_id, "excluded_reservation_id": excluded_reservation_id })
    end
  end

  # Calls for financials.
  class FinancialsResource
    # @return [FinancialsAnnualBudgetsResource]
    attr_reader :annual_budgets

    # @return [FinancialsCostCenterBreakdownResource]
    attr_reader :cost_center_breakdown

    # @return [FinancialsBudgetsResource]
    attr_reader :budgets

    # @return [FinancialsEventCostsResource]
    attr_reader :event_costs

    # @return [FinancialsMiscAnnualExpensesResource]
    attr_reader :misc_annual_expenses

    # @return [FinancialsMiscAnnualExpenseCostsResource]
    attr_reader :misc_annual_expense_costs

    # @api private
    def initialize(transport)
      @transport = transport
      @annual_budgets = FinancialsAnnualBudgetsResource.new(transport)
      @cost_center_breakdown = FinancialsCostCenterBreakdownResource.new(transport)
      @budgets = FinancialsBudgetsResource.new(transport)
      @event_costs = FinancialsEventCostsResource.new(transport)
      @misc_annual_expenses = FinancialsMiscAnnualExpensesResource.new(transport)
      @misc_annual_expense_costs = FinancialsMiscAnnualExpenseCostsResource.new(transport)
    end
  end

  # Calls for references.
  class ReferencesResource
    # @api private
    def initialize(transport)
      @transport = transport
    end

    # Workspace Info.
    #
    # Keys: id, name, num_events, num_tasks, num_assets.
    #
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-workspace_info
    def workspace_info
      @transport.request(:get, "/v1/references/workspace_info", retries: :safe)
    end

    # Related Item Types.
    #
    # Each record has these keys: id, name, uses_asset_type_id, can_link_to_type_ids.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-related_item_types
    def related_item_types
      Page.new(@transport.request(:get, "/v1/references/related_item_types", retries: :safe))
    end

    # Users and Resources.
    #
    # Each record has these keys: id, exhibitday_url, type, role, can_have_tasks_assigned, display_name, last_name, first_name, email, phone_number, organization, title, admin_notes.
    #
    # @param filter_by_can_have_tasks_assigned [Boolean] Pass in true to only include the users who can have tasks assigned to them (resources, and users who can't be assigned tasks, are left out).
    # @param filter_by_name_contains_text [String] Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-users_and_resources
    def users_and_resources(filter_by_can_have_tasks_assigned: NOT_GIVEN, filter_by_name_contains_text: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/references/users_and_resources", retries: :safe, query: { "filter_by_can_have_tasks_assigned": filter_by_can_have_tasks_assigned, "filter_by_name_contains_text": filter_by_name_contains_text }))
    end

    # Event Tags.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_tags
    def event_tags
      Page.new(@transport.request(:get, "/v1/references/event_tags", retries: :safe))
    end

    # Event Participation Types.
    #
    # Each record has these keys: id, name.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_participation_types
    def event_participation_types
      Page.new(@transport.request(:get, "/v1/references/event_participation_types", retries: :safe))
    end

    # Event Start Date Categories.
    #
    # Each record has these keys: id, value.
    #
    # @return [Array<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_start_date_categories
    def event_start_date_categories
      @transport.request(:get, "/v1/references/event_start_date_categories", retries: :safe)
    end

    # Event Custom Fields.
    #
    # Each record has these keys: field_name, event_tab, field_type, field_label, options, is_hidden, is_filterable, id.
    #
    # @param hydrate_file_fields [Boolean] Set true to also include custom File fields and their field_name values. Omit this option or use false for the existing list. The option returns definitions only, without saved field values, attachment ids or file contents. Matching copies count once. Cookie-only options are refused.
    # @param include_hidden_fields [Boolean] Set to false to omit hidden custom fields.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_custom_fields
    def event_custom_fields(hydrate_file_fields: NOT_GIVEN, include_hidden_fields: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/references/event_custom_fields", retries: :safe, query: { "hydrate_file_fields": hydrate_file_fields, "include_hidden_fields": include_hidden_fields }))
    end

    # Filterable Event Custom Fields.
    #
    # Each record has these keys: id, value.
    #
    # @return [Array<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-filterable_event_custom_fields
    def filterable_event_custom_fields
      @transport.request(:get, "/v1/references/filterable_event_custom_fields", retries: :safe)
    end

    # Event Attendee Roles.
    #
    # Each record has these keys: id, name, is_custom.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_attendee_roles
    def event_attendee_roles
      Page.new(@transport.request(:get, "/v1/references/event_attendee_roles", retries: :safe))
    end

    # Booth Service Types.
    #
    # Each record has these keys: id, name, description, details_tab_name.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-booth_service_types
    def booth_service_types
      Page.new(@transport.request(:get, "/v1/references/booth_service_types", retries: :safe))
    end

    # Playbook Activity Types.
    #
    # Each record has these keys: id, name, description, category_id, category, display_rank.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-playbook_activity_types
    def playbook_activity_types
      Page.new(@transport.request(:get, "/v1/references/playbook_activity_types", retries: :safe))
    end

    # Travel Reservation Types.
    #
    # Each record has these keys: id, name, group_id, group.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-travel_reservation_types
    def travel_reservation_types
      Page.new(@transport.request(:get, "/v1/references/travel_reservation_types", retries: :safe))
    end

    # Shipment Carriers.
    #
    # Each record has these keys: id, name, display_name, is_active, display_rank, allows_carrier_name, carrier_name_max_length.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-shipment_carriers
    def shipment_carriers
      Page.new(@transport.request(:get, "/v1/references/shipment_carriers", retries: :safe))
    end

    # Shipment Component Types.
    #
    # Each record has these keys: id, name.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-shipment_component_types
    def shipment_component_types
      Page.new(@transport.request(:get, "/v1/references/shipment_component_types", retries: :safe))
    end

    # Event Tabs.
    #
    # Each record has these keys: id, name.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_tabs
    def event_tabs
      Page.new(@transport.request(:get, "/v1/references/event_tabs", retries: :safe))
    end

    # Objective Types.
    #
    # Each record has these keys: id, name, is_custom.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-objective_types
    def objective_types
      Page.new(@transport.request(:get, "/v1/references/objective_types", retries: :safe))
    end

    # Event Cost Types.
    #
    # Each record has these keys: id, name.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_cost_types
    def event_cost_types
      Page.new(@transport.request(:get, "/v1/references/event_cost_types", retries: :safe))
    end

    # Cost Centers.
    #
    # Each record has these keys: id, name.
    #
    # @return [Array<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-cost_centers
    def cost_centers
      @transport.request(:get, "/v1/references/cost_centers", retries: :safe)
    end

    # Budget Years.
    #
    # Each record has these keys: id, value.
    #
    # @return [Array<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-budget_years
    def budget_years
      @transport.request(:get, "/v1/references/budget_years", retries: :safe)
    end

    # Payment Statuses.
    #
    # Each record has these keys: id, name.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-payment_statuses
    def payment_statuses
      Page.new(@transport.request(:get, "/v1/references/payment_statuses", retries: :safe))
    end

    # Asset Custom Fields.
    #
    # Each record has these keys: id, field_type_id, field_type, name, is_multi_line, display_rank, options, is_hidden, is_filterable.
    #
    # @param include_hidden_fields [Boolean] Set to false to omit hidden custom fields.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-asset_custom_fields
    def asset_custom_fields(include_hidden_fields: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/references/asset_custom_fields", retries: :safe, query: { "include_hidden_fields": include_hidden_fields }))
    end

    # Permissions and Content Restrictions.
    #
    # Each record has these keys: type, permission_id, content_restriction, name, requires_permission_ids, allowed_with_permission_ids, turns_on, roles.
    #
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-permissions_and_content_restrictions
    def permissions_and_content_restrictions
      Page.new(@transport.request(:get, "/v1/references/permissions_and_content_restrictions", retries: :safe))
    end
  end

  # Calls for workspace settings.
  class WorkspaceSettingsResource
    # @return [WorkspaceSettingsUsersResource]
    attr_reader :users

    # @return [WorkspaceSettingsLogsResource]
    attr_reader :logs

    # @api private
    def initialize(transport)
      @transport = transport
      @users = WorkspaceSettingsUsersResource.new(transport)
      @logs = WorkspaceSettingsLogsResource.new(transport)
    end

    # Retrieve Workspace Settings.
    #
    # Keys: name, timezone_id, workspace_currency_id, workspace_currency_code, workspace_currency_symbol, user_display_name_format_id, attendee_double_book_warning_mode_id, is_activity_feed_enabled, is_event_id_display_enabled, event_cards_view_mode_id, user_permission_denial_behavior_type_id, related_items_summary_mode_id, asset_weight_unit_type_id, asset_dimensions_unit_type_id, workspace_fiscal_year_start_month, ai_chatbot_availability_type_id, mcp_server_availability_type_id, is_mcp_deletion_allowed, available_options, exhibitday_url, record_revision.
    #
    # @param include_available_options [Boolean] Include the available currency, time-zone and fiscal-year start-month choices. The default is false; available_options is null unless requested.
    # @param include_record_revision [Boolean] Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=6#get-v1-workspace_settings
    def get(include_available_options: NOT_GIVEN, include_record_revision: NOT_GIVEN)
      @transport.request(:get, "/v1/workspace_settings", retries: :safe, query: { "include_available_options": include_available_options, "$include_record_revision": include_record_revision })
    end

    # Update Workspace Settings.
    #
    # Keys: status_code, status, message, error_code, errors, error_params, warnings, request_id, record_revision.
    #
    # @param name [String] The workspace name. A changed name must have 1 to 30 characters, excluding surrounding spaces. Some emoji count as more than one character. A blank name keeps the current name and returns a warning; your other changes are still saved.
    # @param timezone_id [String] The ID of a time zone in available_options.timezones. IDs are matched without regard to case or surrounding spaces and saved with the listed spelling.
    # @param workspace_currency_id [Integer] The currency used to display workspace amounts. Choose an ID from available_options.currencies. Changing the currency changes the symbol shown on all amounts; the numbers are not converted.
    # @param user_display_name_format_id [Integer] Choose First Last to show the given name before the family name, or Last, First to show the family name first.
    # @param attendee_double_book_warning_mode_id [Integer] Smart considers each Event's Participation Status before warning about overlapping attendee bookings. Strict warns for all such overlaps. Disabled turns these warnings off.
    # @param is_activity_feed_enabled [Boolean] Whether the Recent Activity Feed is enabled.
    # @param is_event_id_display_enabled [Boolean] Whether Event IDs are displayed.
    # @param event_cards_view_mode_id [Integer] Choose Compact for smaller Event cards or Expanded for larger cards.
    # @param user_permission_denial_behavior_type_id [Integer] For Team Members and Guests, show an Access Denied message when an area is unavailable, or hide the unavailable area.
    # @param related_items_summary_mode_id [Integer] Hide Summary Details keeps linked-item summaries hidden from users who cannot view the item. Show Limited Summaries lets them see a brief summary without granting access to the full item.
    # @param asset_weight_unit_type_id [Integer] Choose Pounds or Kilograms for weight. Changing this preference does not rescale stored measurements.
    # @param asset_dimensions_unit_type_id [Integer] Choose Inches / Cubic Feet or Centimeters / Cubic Meters for dimensions and volume. Changing this preference does not rescale stored measurements.
    # @param workspace_fiscal_year_start_month [Numeric] The month in which the budget year starts. Changing it changes which budget year each cost belongs to. This affects Annual Budget and Metrics reports and API results grouped or filtered by budget year.
    # @param ai_chatbot_availability_type_id [Integer] This setting is for Planna (ExhibitDay's AI Assistant / Chatbot). Data-restricted answers questions about ExhibitDay features. Data-enabled can use workspace data. Disabled turns the AI Assistant off. Send a different value only when GET returns a number for this field.
    # @param mcp_server_availability_type_id [Integer] MCP Access controls how users can work with ChatGPT, Claude, and other AI assistants in ExhibitDay. With Read-only (Allow viewing only), users can ask their AI assistants to find information and answer questions about workspace data.
    # @param is_mcp_deletion_allowed [Boolean] The "Allow deleting records" checkbox under MCP Access. true lets users ask their AI assistants to delete things, such as Events, Tasks, Assets, records, comments, attachments, Task sections and Storage Locations. false keeps adding and changing records but blocks deleting through AI assistants
    # @param expected_revision [String] The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
    # @return [Hash]
    # @see https://api.exhibitday.com/Help/V1?epf=6#patch-v1-workspace_settings
    def update(name: NOT_GIVEN, timezone_id: NOT_GIVEN, workspace_currency_id: NOT_GIVEN, user_display_name_format_id: NOT_GIVEN, attendee_double_book_warning_mode_id: NOT_GIVEN, is_activity_feed_enabled: NOT_GIVEN, is_event_id_display_enabled: NOT_GIVEN, event_cards_view_mode_id: NOT_GIVEN, user_permission_denial_behavior_type_id: NOT_GIVEN, related_items_summary_mode_id: NOT_GIVEN, asset_weight_unit_type_id: NOT_GIVEN, asset_dimensions_unit_type_id: NOT_GIVEN, workspace_fiscal_year_start_month: NOT_GIVEN, ai_chatbot_availability_type_id: NOT_GIVEN, mcp_server_availability_type_id: NOT_GIVEN, is_mcp_deletion_allowed: NOT_GIVEN, expected_revision: NOT_GIVEN)
      @transport.request(:patch, "/v1/workspace_settings", retries: :not_safe, body: { "name": name, "timezone_id": timezone_id, "workspace_currency_id": workspace_currency_id, "user_display_name_format_id": user_display_name_format_id, "attendee_double_book_warning_mode_id": attendee_double_book_warning_mode_id, "is_activity_feed_enabled": is_activity_feed_enabled, "is_event_id_display_enabled": is_event_id_display_enabled, "event_cards_view_mode_id": event_cards_view_mode_id, "user_permission_denial_behavior_type_id": user_permission_denial_behavior_type_id, "related_items_summary_mode_id": related_items_summary_mode_id, "asset_weight_unit_type_id": asset_weight_unit_type_id, "asset_dimensions_unit_type_id": asset_dimensions_unit_type_id, "workspace_fiscal_year_start_month": workspace_fiscal_year_start_month, "ai_chatbot_availability_type_id": ai_chatbot_availability_type_id, "mcp_server_availability_type_id": mcp_server_availability_type_id, "is_mcp_deletion_allowed": is_mcp_deletion_allowed, "expected_revision": expected_revision })
    end
  end

  # The calls every client has.
  class RootResource
    # @return [EventsResource]
    attr_reader :events

    # @return [RelatedItemsResource]
    attr_reader :related_items

    # @return [TasksResource]
    attr_reader :tasks

    # @return [AssetsResource]
    attr_reader :assets

    # @return [FinancialsResource]
    attr_reader :financials

    # @return [ReferencesResource]
    attr_reader :references

    # @return [WorkspaceSettingsResource]
    attr_reader :workspace_settings

    # @api private
    def initialize(transport)
      @transport = transport
      @events = EventsResource.new(transport)
      @related_items = RelatedItemsResource.new(transport)
      @tasks = TasksResource.new(transport)
      @assets = AssetsResource.new(transport)
      @financials = FinancialsResource.new(transport)
      @references = ReferencesResource.new(transport)
      @workspace_settings = WorkspaceSettingsResource.new(transport)
    end

    # Search Events, Tasks, Assets and People.
    #
    # Each record has these keys: record_type, matched_on, api_url, event, task, asset, user.
    #
    # @param search_text [String] The text to search for.
    # @param record_types [String] The kinds of records to search.
    # @param include_past_events [Boolean] Set to false to leave out past Events.
    # @param include_completed_tasks [Boolean] Set to false to leave out Completed Tasks.
    # @param include_archived_assets [Boolean] Set to false to leave out Archived Assets.
    # @param limit [Integer] The most matches to return.
    # @param offset [Integer] How many matches to skip.
    # @return [Page]
    # @see https://api.exhibitday.com/Help/V1?epf=3&topic=search#get-v1-search
    def search(search_text, record_types: NOT_GIVEN, include_past_events: NOT_GIVEN, include_completed_tasks: NOT_GIVEN, include_archived_assets: NOT_GIVEN, limit: NOT_GIVEN, offset: NOT_GIVEN)
      Page.new(@transport.request(:get, "/v1/search", retries: :safe, query: { "search_text": search_text, "record_types": record_types, "include_past_events": include_past_events, "include_completed_tasks": include_completed_tasks, "include_archived_assets": include_archived_assets, "$limit": limit, "$offset": offset }))
    end

    # Search Events, Tasks, Assets and People. Reads every page for you, one page at a time as you loop.
    #
    # Each record has these keys: record_type, matched_on, api_url, event, task, asset, user.
    #
    # @param search_text [String] The text to search for.
    # @param record_types [String] The kinds of records to search.
    # @param include_past_events [Boolean] Set to false to leave out past Events.
    # @param include_completed_tasks [Boolean] Set to false to leave out Completed Tasks.
    # @param include_archived_assets [Boolean] Set to false to leave out Archived Assets.
    # @param page_size [Integer] how many records to read at a time
    # @return [Enumerator<Hash>]
    # @see https://api.exhibitday.com/Help/V1?epf=3&topic=search#get-v1-search
    def search_all(search_text, record_types: NOT_GIVEN, include_past_events: NOT_GIVEN, include_completed_tasks: NOT_GIVEN, include_archived_assets: NOT_GIVEN, page_size: 100, &block)
      records = @transport.pages { |offset| search(search_text, record_types: record_types, include_past_events: include_past_events, include_completed_tasks: include_completed_tasks, include_archived_assets: include_archived_assets, limit: page_size, offset: offset) }
      block ? records.each(&block) : records
    end
  end
end
