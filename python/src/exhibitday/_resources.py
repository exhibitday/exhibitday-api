# Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.

from __future__ import annotations

from decimal import Decimal
from typing import Any, Iterator, List, Mapping, Optional, Sequence, Union

from ._core import NOT_GIVEN, Date, DownloadedFile, FileInput, NotGiven, Page, Transport, pages
from .types import *  # noqa: F401,F403


class EventsBoothServicesInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        booth_service_id: int,
    ) -> DownloadedFile:
        """Download Booth Service Invoice Attachment.

        Args:
            booth_service_id: The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/booth_services/invoice_attachment/download",
            retry="safe",
            query={"booth_service_id": booth_service_id},
            binary=True)

    def upload(
        self,
        *,
        booth_service_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Booth Service Invoice Attachment.

        Args:
            booth_service_id: The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/booth_services/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"booth_service_id": booth_service_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        booth_service_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Booth Service Invoice Attachment.

        Args:
            booth_service_id: The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#patch-v1-events-booth_services-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/booth_services/invoice_attachment",
            retry="safe",
            form={"booth_service_id": booth_service_id, "file": file})

    def delete(
        self,
        booth_service_id: int,
    ) -> StatusResponse:
        """Remove Booth Service Invoice Attachment.

        Args:
            booth_service_id: The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/booth_services/invoice_attachment",
            retry="safe",
            query={"booth_service_id": booth_service_id})


class EventsBoothServicesAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        booth_service_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Booth Service General File Attachments.

        Args:
            booth_service_id: The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/booth_services/attachments",
            retry="safe",
            query={"booth_service_id": booth_service_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        booth_service_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Booth Service General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            booth_service_id: The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments
        """
        return pages(lambda offset: self.list(booth_service_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        booth_service_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Booth Service General File Attachments.

        Args:
            booth_service_id: The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/booth_services/attachments",
            retry="safe_with_idempotency_key",
            form={"booth_service_id": booth_service_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a Booth Service General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/booth_services/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download a Booth Service General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/booth_services/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class EventsStaffInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        staff_entry_id: int,
    ) -> DownloadedFile:
        """Download Attendee / Registration Invoice Attachment.

        Args:
            staff_entry_id: The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/staff/invoice_attachment/download",
            retry="safe",
            query={"staff_entry_id": staff_entry_id},
            binary=True)

    def upload(
        self,
        *,
        staff_entry_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Attendee / Registration Invoice Attachment.

        Args:
            staff_entry_id: The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/staff/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"staff_entry_id": staff_entry_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        staff_entry_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Attendee / Registration Invoice Attachment.

        Args:
            staff_entry_id: The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#patch-v1-events-staff-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/staff/invoice_attachment",
            retry="safe",
            form={"staff_entry_id": staff_entry_id, "file": file})

    def delete(
        self,
        staff_entry_id: int,
    ) -> StatusResponse:
        """Remove Attendee / Registration Invoice Attachment.

        Args:
            staff_entry_id: The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/staff/invoice_attachment",
            retry="safe",
            query={"staff_entry_id": staff_entry_id})


class EventsStaffAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        staff_entry_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Attendee / Registration General File Attachments.

        Args:
            staff_entry_id: The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/staff/attachments",
            retry="safe",
            query={"staff_entry_id": staff_entry_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        staff_entry_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Attendee / Registration General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            staff_entry_id: The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments
        """
        return pages(lambda offset: self.list(staff_entry_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        staff_entry_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Attendee / Registration General File Attachments.

        Args:
            staff_entry_id: The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/staff/attachments",
            retry="safe_with_idempotency_key",
            form={"staff_entry_id": staff_entry_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove an Attendee / Registration General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/staff/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download an Attendee / Registration General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/staff/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class EventsTravelReservationsInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        travel_reservation_id: int,
    ) -> DownloadedFile:
        """Download Travel Reservation Invoice Attachment.

        Args:
            travel_reservation_id: The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/travel_reservations/invoice_attachment/download",
            retry="safe",
            query={"travel_reservation_id": travel_reservation_id},
            binary=True)

    def upload(
        self,
        *,
        travel_reservation_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Travel Reservation Invoice Attachment.

        Args:
            travel_reservation_id: The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/travel_reservations/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"travel_reservation_id": travel_reservation_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        travel_reservation_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Travel Reservation Invoice Attachment.

        Args:
            travel_reservation_id: The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#patch-v1-events-travel_reservations-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/travel_reservations/invoice_attachment",
            retry="safe",
            form={"travel_reservation_id": travel_reservation_id, "file": file})

    def delete(
        self,
        travel_reservation_id: int,
    ) -> StatusResponse:
        """Remove Travel Reservation Invoice Attachment.

        Args:
            travel_reservation_id: The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/travel_reservations/invoice_attachment",
            retry="safe",
            query={"travel_reservation_id": travel_reservation_id})


class EventsTravelReservationsAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        travel_reservation_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Travel Reservation General File Attachments.

        Args:
            travel_reservation_id: The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/travel_reservations/attachments",
            retry="safe",
            query={"travel_reservation_id": travel_reservation_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        travel_reservation_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Travel Reservation General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            travel_reservation_id: The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments
        """
        return pages(lambda offset: self.list(travel_reservation_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        travel_reservation_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Travel Reservation General File Attachments.

        Args:
            travel_reservation_id: The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/travel_reservations/attachments",
            retry="safe_with_idempotency_key",
            form={"travel_reservation_id": travel_reservation_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a Travel Reservation General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/travel_reservations/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download a Travel Reservation General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/travel_reservations/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class EventsGiveawaysInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        giveaway_id: int,
    ) -> DownloadedFile:
        """Download Giveaway Invoice Attachment.

        Args:
            giveaway_id: The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/giveaways/invoice_attachment/download",
            retry="safe",
            query={"giveaway_id": giveaway_id},
            binary=True)

    def upload(
        self,
        *,
        giveaway_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Giveaway Invoice Attachment.

        Args:
            giveaway_id: The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/giveaways/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"giveaway_id": giveaway_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        giveaway_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Giveaway Invoice Attachment.

        Args:
            giveaway_id: The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#patch-v1-events-giveaways-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/giveaways/invoice_attachment",
            retry="safe",
            form={"giveaway_id": giveaway_id, "file": file})

    def delete(
        self,
        giveaway_id: int,
    ) -> StatusResponse:
        """Remove Giveaway Invoice Attachment.

        Args:
            giveaway_id: The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/giveaways/invoice_attachment",
            retry="safe",
            query={"giveaway_id": giveaway_id})


class EventsGiveawaysAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        giveaway_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Giveaway General File Attachments.

        Args:
            giveaway_id: The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/giveaways/attachments",
            retry="safe",
            query={"giveaway_id": giveaway_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        giveaway_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Giveaway General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            giveaway_id: The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments
        """
        return pages(lambda offset: self.list(giveaway_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        giveaway_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Giveaway General File Attachments.

        Args:
            giveaway_id: The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/giveaways/attachments",
            retry="safe_with_idempotency_key",
            form={"giveaway_id": giveaway_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a Giveaway General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/giveaways/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download a Giveaway General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/giveaways/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class EventsShipmentsInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        shipment_id: int,
    ) -> DownloadedFile:
        """Download Shipment Invoice Attachment.

        Args:
            shipment_id: The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/shipments/invoice_attachment/download",
            retry="safe",
            query={"shipment_id": shipment_id},
            binary=True)

    def upload(
        self,
        *,
        shipment_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Shipment Invoice Attachment.

        Args:
            shipment_id: The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/shipments/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"shipment_id": shipment_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        shipment_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Shipment Invoice Attachment.

        Args:
            shipment_id: The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#patch-v1-events-shipments-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/shipments/invoice_attachment",
            retry="safe",
            form={"shipment_id": shipment_id, "file": file})

    def delete(
        self,
        shipment_id: int,
    ) -> StatusResponse:
        """Remove Shipment Invoice Attachment.

        Args:
            shipment_id: The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/shipments/invoice_attachment",
            retry="safe",
            query={"shipment_id": shipment_id})


class EventsShipmentsAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        shipment_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Shipment General File Attachments.

        Args:
            shipment_id: The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/shipments/attachments",
            retry="safe",
            query={"shipment_id": shipment_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        shipment_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Shipment General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            shipment_id: The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments
        """
        return pages(lambda offset: self.list(shipment_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        shipment_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Shipment General File Attachments.

        Args:
            shipment_id: The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/shipments/attachments",
            retry="safe_with_idempotency_key",
            form={"shipment_id": shipment_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a Shipment General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/shipments/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download a Shipment General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/shipments/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class EventsSponsorshipsInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        sponsorship_id: int,
    ) -> DownloadedFile:
        """Download Sponsorship Invoice Attachment.

        Args:
            sponsorship_id: The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/sponsorships/invoice_attachment/download",
            retry="safe",
            query={"sponsorship_id": sponsorship_id},
            binary=True)

    def upload(
        self,
        *,
        sponsorship_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Sponsorship Invoice Attachment.

        Args:
            sponsorship_id: The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/sponsorships/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"sponsorship_id": sponsorship_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        sponsorship_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Sponsorship Invoice Attachment.

        Args:
            sponsorship_id: The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#patch-v1-events-sponsorships-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/sponsorships/invoice_attachment",
            retry="safe",
            form={"sponsorship_id": sponsorship_id, "file": file})

    def delete(
        self,
        sponsorship_id: int,
    ) -> StatusResponse:
        """Remove Sponsorship Invoice Attachment.

        Args:
            sponsorship_id: The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/sponsorships/invoice_attachment",
            retry="safe",
            query={"sponsorship_id": sponsorship_id})


class EventsSponsorshipsAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        sponsorship_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Sponsorship General File Attachments.

        Args:
            sponsorship_id: The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/sponsorships/attachments",
            retry="safe",
            query={"sponsorship_id": sponsorship_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        sponsorship_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Sponsorship General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            sponsorship_id: The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments
        """
        return pages(lambda offset: self.list(sponsorship_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        sponsorship_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Sponsorship General File Attachments.

        Args:
            sponsorship_id: The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/sponsorships/attachments",
            retry="safe_with_idempotency_key",
            form={"sponsorship_id": sponsorship_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a Sponsorship General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/sponsorships/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download a Sponsorship General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/sponsorships/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class EventsPlaybookActivitiesAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        playbook_activity_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Playbook Activity General File Attachments.

        Args:
            playbook_activity_id: The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/playbook_activities/attachments",
            retry="safe",
            query={"playbook_activity_id": playbook_activity_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        playbook_activity_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Playbook Activity General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            playbook_activity_id: The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments
        """
        return pages(lambda offset: self.list(playbook_activity_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        playbook_activity_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Playbook Activity General File Attachments.

        Args:
            playbook_activity_id: The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activities-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/playbook_activities/attachments",
            retry="safe_with_idempotency_key",
            form={"playbook_activity_id": playbook_activity_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a Playbook Activity General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activities-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/playbook_activities/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download a Playbook Activity General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/playbook_activities/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class EventsPlaybookActivityCostsInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        playbook_activity_cost_id: int,
    ) -> DownloadedFile:
        """Download Playbook Cost Invoice Attachment.

        Args:
            playbook_activity_cost_id: The ID of the Playbook cost entry.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/playbook_activity_costs/invoice_attachment/download",
            retry="safe",
            query={"playbook_activity_cost_id": playbook_activity_cost_id},
            binary=True)

    def upload(
        self,
        *,
        playbook_activity_cost_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Playbook Cost Invoice Attachment.

        Args:
            playbook_activity_cost_id: The ID of the Playbook cost entry.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activity_costs-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/playbook_activity_costs/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"playbook_activity_cost_id": playbook_activity_cost_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        playbook_activity_cost_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Playbook Cost Invoice Attachment.

        Args:
            playbook_activity_cost_id: The ID of the Playbook cost entry.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activity_costs-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/playbook_activity_costs/invoice_attachment",
            retry="safe",
            form={"playbook_activity_cost_id": playbook_activity_cost_id, "file": file})

    def delete(
        self,
        playbook_activity_cost_id: int,
    ) -> StatusResponse:
        """Remove Playbook Cost Invoice Attachment.

        Args:
            playbook_activity_cost_id: The ID of the Playbook cost entry.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activity_costs-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/playbook_activity_costs/invoice_attachment",
            retry="safe",
            query={"playbook_activity_cost_id": playbook_activity_cost_id})


class EventsMiscExpensesCreditsInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        misc_expense_credit_id: int,
    ) -> DownloadedFile:
        """Download Misc. Expense / Credit Invoice Attachment.

        Args:
            misc_expense_credit_id: The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.

        https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/misc_expenses_credits/invoice_attachment/download",
            retry="safe",
            query={"misc_expense_credit_id": misc_expense_credit_id},
            binary=True)

    def upload(
        self,
        *,
        misc_expense_credit_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Misc. Expense / Credit Invoice Attachment.

        Args:
            misc_expense_credit_id: The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/misc_expenses_credits/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"misc_expense_credit_id": misc_expense_credit_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        misc_expense_credit_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Misc. Expense / Credit Invoice Attachment.

        Args:
            misc_expense_credit_id: The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=100#patch-v1-events-misc_expenses_credits-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/misc_expenses_credits/invoice_attachment",
            retry="safe",
            form={"misc_expense_credit_id": misc_expense_credit_id, "file": file})

    def delete(
        self,
        misc_expense_credit_id: int,
    ) -> StatusResponse:
        """Remove Misc. Expense / Credit Invoice Attachment.

        Args:
            misc_expense_credit_id: The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.

        https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/misc_expenses_credits/invoice_attachment",
            retry="safe",
            query={"misc_expense_credit_id": misc_expense_credit_id})


class EventsMiscExpensesCreditsAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        misc_expense_credit_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Misc. Expense / Credit General File Attachments.

        Args:
            misc_expense_credit_id: The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/misc_expenses_credits/attachments",
            retry="safe",
            query={"misc_expense_credit_id": misc_expense_credit_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        misc_expense_credit_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Misc. Expense / Credit General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            misc_expense_credit_id: The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments
        """
        return pages(lambda offset: self.list(misc_expense_credit_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        misc_expense_credit_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Misc. Expense / Credit General File Attachments.

        Args:
            misc_expense_credit_id: The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/misc_expenses_credits/attachments",
            retry="safe_with_idempotency_key",
            form={"misc_expense_credit_id": misc_expense_credit_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a Misc. Expense / Credit General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/misc_expenses_credits/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download a Misc. Expense / Credit General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/misc_expenses_credits/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class AssetsStorageLocationsCapitalAssetsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        storage_location_id: int,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[Asset]:
        """Retrieve Capital Assets at a Storage Location.

        Args:
            storage_location_id: The ID of the Storage Location you want to read.
            filter_by_asset_id: The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
            filter_by_asset_status_id: Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
            filter_by_asset_tag: The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
            filter_by_integration_metadata_field_1: The value to match in integration metadata field 1.
            filter_by_integration_metadata_field_2: The value to match in integration metadata field 2.
            filter_by_integration_metadata_field_3: The value to match in integration metadata field 3.
            filter_by_integration_metadata_field_4: The value to match in integration metadata field 4.
            filter_by_integration_metadata_field_5: The value to match in integration metadata field 5.
            filter_by_custom_field_value_setting_id: The ID of a visible Asset text or dropdown custom field in your workspace.
            filter_by_custom_field_value_setting_value: The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
            filter_by_reservation_date_greater_than_or_equal_to: The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
            filter_by_reservation_date_smaller_than_or_equal_to: The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
            filter_by_reservation_return_date_greater_than_or_equal_to: The earliest reservation return date. Capital Assets only.
            filter_by_reservation_return_date_smaller_than_or_equal_to: The latest reservation return date. Capital Assets only.
            filter_by_reservation_overlaps_start_date: The first day of the period you want to check. Send both overlap dates. Capital Assets only.
            filter_by_reservation_overlaps_end_date: The last day of the period you want to check. Send both overlap dates. Capital Assets only.
            result_sort: Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
            limit: Maximum number of Assets to return. Omit to return all remaining matches.
            offset: Number of matching Assets to skip.
            hydrate_reservations: Set to `true` to include all reservations you can access for each full Asset result.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/storage_locations/capital_assets",
            retry="safe",
            query={"storage_location_id": storage_location_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_asset_tag": filter_by_asset_tag, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "hydrate_reservations": hydrate_reservations}))

    def list_all(
        self,
        storage_location_id: int,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[Asset]:
        """Retrieve Capital Assets at a Storage Location. Reads every page for you, one page at a time as you loop.

        Args:
            storage_location_id: The ID of the Storage Location you want to read.
            filter_by_asset_id: The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
            filter_by_asset_status_id: Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
            filter_by_asset_tag: The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
            filter_by_integration_metadata_field_1: The value to match in integration metadata field 1.
            filter_by_integration_metadata_field_2: The value to match in integration metadata field 2.
            filter_by_integration_metadata_field_3: The value to match in integration metadata field 3.
            filter_by_integration_metadata_field_4: The value to match in integration metadata field 4.
            filter_by_integration_metadata_field_5: The value to match in integration metadata field 5.
            filter_by_custom_field_value_setting_id: The ID of a visible Asset text or dropdown custom field in your workspace.
            filter_by_custom_field_value_setting_value: The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
            filter_by_reservation_date_greater_than_or_equal_to: The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
            filter_by_reservation_date_smaller_than_or_equal_to: The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
            filter_by_reservation_return_date_greater_than_or_equal_to: The earliest reservation return date. Capital Assets only.
            filter_by_reservation_return_date_smaller_than_or_equal_to: The latest reservation return date. Capital Assets only.
            filter_by_reservation_overlaps_start_date: The first day of the period you want to check. Send both overlap dates. Capital Assets only.
            filter_by_reservation_overlaps_end_date: The last day of the period you want to check. Send both overlap dates. Capital Assets only.
            result_sort: Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
            hydrate_reservations: Set to `true` to include all reservations you can access for each full Asset result.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
        """
        return pages(lambda offset: self.list(storage_location_id, filter_by_asset_id=filter_by_asset_id, filter_by_asset_status_id=filter_by_asset_status_id, filter_by_asset_name_contains_text=filter_by_asset_name_contains_text, filter_by_asset_tag=filter_by_asset_tag, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, filter_by_custom_field_value_setting_id=filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value=filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match=filter_by_custom_field_value_setting_match, filter_by_reservation_date_greater_than_or_equal_to=filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to=filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to=filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to=filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date=filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date=filter_by_reservation_overlaps_end_date, result_sort=result_sort, hydrate_reservations=hydrate_reservations, limit=page_size, offset=offset), 0)

    def list_lites(
        self,
        storage_location_id: int,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[AssetLite]:
        """Retrieve Capital Assets at a Storage Location (shorter records).

        Args:
            storage_location_id: The ID of the Storage Location you want to read.
            filter_by_asset_id: The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
            filter_by_asset_status_id: Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
            filter_by_asset_tag: The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
            filter_by_integration_metadata_field_1: The value to match in integration metadata field 1.
            filter_by_integration_metadata_field_2: The value to match in integration metadata field 2.
            filter_by_integration_metadata_field_3: The value to match in integration metadata field 3.
            filter_by_integration_metadata_field_4: The value to match in integration metadata field 4.
            filter_by_integration_metadata_field_5: The value to match in integration metadata field 5.
            filter_by_custom_field_value_setting_id: The ID of a visible Asset text or dropdown custom field in your workspace.
            filter_by_custom_field_value_setting_value: The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
            filter_by_reservation_date_greater_than_or_equal_to: The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
            filter_by_reservation_date_smaller_than_or_equal_to: The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
            filter_by_reservation_return_date_greater_than_or_equal_to: The earliest reservation return date. Capital Assets only.
            filter_by_reservation_return_date_smaller_than_or_equal_to: The latest reservation return date. Capital Assets only.
            filter_by_reservation_overlaps_start_date: The first day of the period you want to check. Send both overlap dates. Capital Assets only.
            filter_by_reservation_overlaps_end_date: The last day of the period you want to check. Send both overlap dates. Capital Assets only.
            result_sort: Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
            limit: Maximum number of Assets to return. Omit to return all remaining matches.
            offset: Number of matching Assets to skip.
            hydrate_reservations: Set to `true` to include all reservations you can access for each full Asset result.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/storage_locations/capital_assets",
            retry="safe",
            query={"storage_location_id": storage_location_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_asset_tag": filter_by_asset_tag, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "hydrate_reservations": hydrate_reservations, "$return_asset_lites": True}))

    def list_all_lites(
        self,
        storage_location_id: int,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[AssetLite]:
        """Retrieve Capital Assets at a Storage Location (shorter records). Reads every page for you, one page at a time as you loop.

        Args:
            storage_location_id: The ID of the Storage Location you want to read.
            filter_by_asset_id: The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
            filter_by_asset_status_id: Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
            filter_by_asset_tag: The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
            filter_by_integration_metadata_field_1: The value to match in integration metadata field 1.
            filter_by_integration_metadata_field_2: The value to match in integration metadata field 2.
            filter_by_integration_metadata_field_3: The value to match in integration metadata field 3.
            filter_by_integration_metadata_field_4: The value to match in integration metadata field 4.
            filter_by_integration_metadata_field_5: The value to match in integration metadata field 5.
            filter_by_custom_field_value_setting_id: The ID of a visible Asset text or dropdown custom field in your workspace.
            filter_by_custom_field_value_setting_value: The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
            filter_by_reservation_date_greater_than_or_equal_to: The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
            filter_by_reservation_date_smaller_than_or_equal_to: The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
            filter_by_reservation_return_date_greater_than_or_equal_to: The earliest reservation return date. Capital Assets only.
            filter_by_reservation_return_date_smaller_than_or_equal_to: The latest reservation return date. Capital Assets only.
            filter_by_reservation_overlaps_start_date: The first day of the period you want to check. Send both overlap dates. Capital Assets only.
            filter_by_reservation_overlaps_end_date: The last day of the period you want to check. Send both overlap dates. Capital Assets only.
            result_sort: Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
            hydrate_reservations: Set to `true` to include all reservations you can access for each full Asset result.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
        """
        return pages(lambda offset: self.list_lites(storage_location_id, filter_by_asset_id=filter_by_asset_id, filter_by_asset_status_id=filter_by_asset_status_id, filter_by_asset_name_contains_text=filter_by_asset_name_contains_text, filter_by_asset_tag=filter_by_asset_tag, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, filter_by_custom_field_value_setting_id=filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value=filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match=filter_by_custom_field_value_setting_match, filter_by_reservation_date_greater_than_or_equal_to=filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to=filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to=filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to=filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date=filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date=filter_by_reservation_overlaps_end_date, result_sort=result_sort, hydrate_reservations=hydrate_reservations, limit=page_size, offset=offset), 0)


class AssetsStorageLocationsCollateralTransactionsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        storage_location_id: int,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_reservations_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_effective_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_effective_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[StorageCollateralTransaction]:
        """Retrieve Collateral Transactions at a Storage Location.

        Args:
            storage_location_id: The ID of the Storage Location you want to read.
            filter_by_asset_id: Only return transactions for this Collateral item.
            filter_by_asset_status_id: Only return transactions for Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Only return transactions for Assets whose names contain this text.
            filter_by_event_reservations_only: Choose Event reservations or manual inventory changes.
            filter_by_effective_date_greater_than_or_equal_to: Only return transactions effective on or after this date.
            filter_by_effective_date_smaller_than_or_equal_to: Only return transactions effective on or before this date.
            result_sort: Order transactions by effective date or ID. Omit for effective date descending. Date ties use ID in the same direction. Unsupported values are refused. Use the values exactly as shown (lowercase).
            limit: The maximum number of matching transactions to return.
            offset: The number of matching transactions to skip.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/storage_locations/collateral_transactions",
            retry="safe",
            query={"storage_location_id": storage_location_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_event_reservations_only": filter_by_event_reservations_only, "filter_by_effective_date_greater_than_or_equal_to": filter_by_effective_date_greater_than_or_equal_to, "filter_by_effective_date_smaller_than_or_equal_to": filter_by_effective_date_smaller_than_or_equal_to, "$result_sort": result_sort, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        storage_location_id: int,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_reservations_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_effective_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_effective_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[StorageCollateralTransaction]:
        """Retrieve Collateral Transactions at a Storage Location. Reads every page for you, one page at a time as you loop.

        Args:
            storage_location_id: The ID of the Storage Location you want to read.
            filter_by_asset_id: Only return transactions for this Collateral item.
            filter_by_asset_status_id: Only return transactions for Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Only return transactions for Assets whose names contain this text.
            filter_by_event_reservations_only: Choose Event reservations or manual inventory changes.
            filter_by_effective_date_greater_than_or_equal_to: Only return transactions effective on or after this date.
            filter_by_effective_date_smaller_than_or_equal_to: Only return transactions effective on or before this date.
            result_sort: Order transactions by effective date or ID. Omit for effective date descending. Date ties use ID in the same direction. Unsupported values are refused. Use the values exactly as shown (lowercase).
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions
        """
        return pages(lambda offset: self.list(storage_location_id, filter_by_asset_id=filter_by_asset_id, filter_by_asset_status_id=filter_by_asset_status_id, filter_by_asset_name_contains_text=filter_by_asset_name_contains_text, filter_by_event_reservations_only=filter_by_event_reservations_only, filter_by_effective_date_greater_than_or_equal_to=filter_by_effective_date_greater_than_or_equal_to, filter_by_effective_date_smaller_than_or_equal_to=filter_by_effective_date_smaller_than_or_equal_to, result_sort=result_sort, limit=page_size, offset=offset), 0)


class AssetsStorageLocationsLogsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        storage_location_id: int,
        *,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceLog]:
        """Retrieve a Storage Location's Logs.

        Args:
            storage_location_id: The ID of the Storage Location whose history you want to read.
            filter_by_actor_user_id: Only return entries written by this user.
            filter_by_log_entry_contains_text: Only return entries containing this text.
            filter_by_create_timestamp_greater_than_or_equal_to: Only return entries at or after this timestamp.
            filter_by_create_timestamp_smaller_than_or_equal_to: Only return entries at or before this timestamp.
            filter_by_event_id: Only return entries filed under this Event ID in your workspace’s history.
            filter_by_event_tab_id: Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            limit: The maximum number of matching entries to return.
            offset: The number of matching entries to skip.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-logs
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/storage_locations/logs",
            retry="safe",
            query={"storage_location_id": storage_location_id, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type, "$result_sort": result_sort, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        storage_location_id: int,
        *,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceLog]:
        """Retrieve a Storage Location's Logs. Reads every page for you, one page at a time as you loop.

        Args:
            storage_location_id: The ID of the Storage Location whose history you want to read.
            filter_by_actor_user_id: Only return entries written by this user.
            filter_by_log_entry_contains_text: Only return entries containing this text.
            filter_by_create_timestamp_greater_than_or_equal_to: Only return entries at or after this timestamp.
            filter_by_create_timestamp_smaller_than_or_equal_to: Only return entries at or before this timestamp.
            filter_by_event_id: Only return entries filed under this Event ID in your workspace’s history.
            filter_by_event_tab_id: Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-logs
        """
        return pages(lambda offset: self.list(storage_location_id, filter_by_actor_user_id=filter_by_actor_user_id, filter_by_log_entry_contains_text=filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to=filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to=filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id=filter_by_event_id, filter_by_event_tab_id=filter_by_event_tab_id, filter_by_context_type=filter_by_context_type, result_sort=result_sort, limit=page_size, offset=offset), 0)


class AssetsReservationsAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        asset_type_id: int,
        reservation_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Asset Reservation General File Attachments.

        Args:
            asset_type_id: The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities.
            reservation_id: The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/reservations/attachments",
            retry="safe",
            query={"asset_type_id": asset_type_id, "reservation_id": reservation_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        asset_type_id: int,
        reservation_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Asset Reservation General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            asset_type_id: The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities.
            reservation_id: The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments
        """
        return pages(lambda offset: self.list(asset_type_id, reservation_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        asset_type_id: int,
        reservation_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Asset Reservation General File Attachments.

        Args:
            asset_type_id: The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities.
            reservation_id: The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-reservations-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/assets/reservations/attachments",
            retry="safe_with_idempotency_key",
            form={"asset_type_id": asset_type_id, "reservation_id": reservation_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove an Asset Reservation General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#delete-v1-assets-reservations-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/assets/reservations/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download an Asset Reservation General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/assets/reservations/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class AssetsReservationsLogisticalRecordsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        id: int,
    ) -> AssetReservationLogisticalRecord:
        """Retrieve a Single Reservation Logistical Record by ID.

        Args:
            id: The ID of the Logistical Record you want to retrieve. It must belong to this reservation.

        https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records-info
        """
        return self._transport.request(
            "GET", "/v1/assets/reservation_logistical_records/info",
            retry="safe",
            query={"id": id})

    def list(
        self,
        asset_type_id: int,
        reservation_id: int,
        *,
        filter_by_logistical_record_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_record_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_record_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_record_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[AssetReservationLogisticalRecord]:
        """Retrieve Reservation Logistical Records.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            reservation_id: The ID of the reservation for the selected Asset type.
            filter_by_logistical_record_id: Only return the record with this ID on the selected reservation.
            filter_by_record_type_id: Only return records with this Record Type ID.
            filter_by_record_date_greater_than_or_equal_to: Only return records dated on or after this date.
            filter_by_record_date_smaller_than_or_equal_to: Only return records dated on or before this date.
            result_sort: Order records by record date, creation time or ID. Omit for record date ascending. Date and time ties use ID ascending. Unsupported values are refused.
            limit: The maximum number of matching records to return.
            offset: The number of matching records to skip.

        https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/reservation_logistical_records",
            retry="safe",
            query={"asset_type_id": asset_type_id, "reservation_id": reservation_id, "filter_by_logistical_record_id": filter_by_logistical_record_id, "filter_by_record_type_id": filter_by_record_type_id, "filter_by_record_date_greater_than_or_equal_to": filter_by_record_date_greater_than_or_equal_to, "filter_by_record_date_smaller_than_or_equal_to": filter_by_record_date_smaller_than_or_equal_to, "$result_sort": result_sort, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        asset_type_id: int,
        reservation_id: int,
        *,
        filter_by_logistical_record_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_record_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_record_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_record_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[AssetReservationLogisticalRecord]:
        """Retrieve Reservation Logistical Records. Reads every page for you, one page at a time as you loop.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            reservation_id: The ID of the reservation for the selected Asset type.
            filter_by_logistical_record_id: Only return the record with this ID on the selected reservation.
            filter_by_record_type_id: Only return records with this Record Type ID.
            filter_by_record_date_greater_than_or_equal_to: Only return records dated on or after this date.
            filter_by_record_date_smaller_than_or_equal_to: Only return records dated on or before this date.
            result_sort: Order records by record date, creation time or ID. Omit for record date ascending. Date and time ties use ID ascending. Unsupported values are refused.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records
        """
        return pages(lambda offset: self.list(asset_type_id, reservation_id, filter_by_logistical_record_id=filter_by_logistical_record_id, filter_by_record_type_id=filter_by_record_type_id, filter_by_record_date_greater_than_or_equal_to=filter_by_record_date_greater_than_or_equal_to, filter_by_record_date_smaller_than_or_equal_to=filter_by_record_date_smaller_than_or_equal_to, result_sort=result_sort, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        asset_type_id: int,
        reservation_id: int,
        record_type_id: int,
        record_date: Date,
        description: Union[str, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> AssetReservationLogisticalRecord:
        """Add a Reservation Logistical Record.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            reservation_id: The ID of the reservation for the selected Asset type.
            record_type_id: The current Record Type ID for this Logistical Record.
            record_date: The date when this logistical action took place.
            description: A short description of the Logistical Record.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#post-v1-assets-reservation_logistical_records
        """
        return self._transport.request(
            "POST", "/v1/assets/reservation_logistical_records",
            retry="safe_with_idempotency_key",
            body={"asset_type_id": asset_type_id, "reservation_id": reservation_id, "record_type_id": record_type_id, "record_date": record_date, "description": description},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        record_type_id: Union[int, NotGiven] = NOT_GIVEN,
        record_date: Union[Date, NotGiven] = NOT_GIVEN,
        description: Union[Optional[str], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Reservation Logistical Record.

        Args:
            id: The ID of the Logistical Record.
            record_type_id: The current Record Type ID for this Logistical Record.
            record_date: The date when this logistical action took place.
            description: A short description of the Logistical Record.
            expected_revision: The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#patch-v1-assets-reservation_logistical_records
        """
        return self._transport.request(
            "PATCH", "/v1/assets/reservation_logistical_records",
            retry="safe",
            body={"id": id, "record_type_id": record_type_id, "record_date": record_date, "description": description, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
        *,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Delete a Reservation Logistical Record.

        Args:
            id: The ID of the Logistical Record.
            expected_revision: The record_revision from the reservation's Info response. Include it to delete the record only if that reservation and its Logistical Records are unchanged since your read. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#delete-v1-assets-reservation_logistical_records
        """
        return self._transport.request(
            "DELETE", "/v1/assets/reservation_logistical_records",
            retry="safe",
            query={"id": id, "expected_revision": expected_revision})


class WorkspaceSettingsUsersInvolvementsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        user_id: str,
        *,
        filter_by_involvement: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_date_category: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceMemberInvolvement]:
        """Retrieve a User's Event Involvements.

        Args:
            user_id: The user id of the active user or Resource in this workspace. Use the value from /v1/workspace_settings/users and treat it as text.
            filter_by_involvement: Only return Events where the member has this involvement. Leave it out to match any involvement. Use the exact lower-case value.
            filter_by_event_date_category: Only include Events that have ended, or Events that are upcoming or in progress. Leave it out for both. This uses the full Event date range and your workspace time zone. Surrounding spaces and letter case are ignored. Sending JSON null is the same as leaving this filter out.
            limit: The most matching records to return (a whole number of 1 or more). Leave it out to return all remaining matching records.
            offset: How many matching records to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
            result_sort: Sort by Event start date. If you omit this option, past Events sort newest first and other results sort oldest first. Event ID breaks ties in the same direction.

        https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-involvements
        """
        return Page(self._transport.request(
            "GET", "/v1/workspace_settings/users/involvements",
            retry="safe",
            query={"user_id": user_id, "filter_by_involvement": filter_by_involvement, "filter_by_event_date_category": filter_by_event_date_category, "$limit": limit, "$offset": offset, "$result_sort": result_sort}))

    def list_all(
        self,
        user_id: str,
        *,
        filter_by_involvement: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_date_category: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceMemberInvolvement]:
        """Retrieve a User's Event Involvements. Reads every page for you, one page at a time as you loop.

        Args:
            user_id: The user id of the active user or Resource in this workspace. Use the value from /v1/workspace_settings/users and treat it as text.
            filter_by_involvement: Only return Events where the member has this involvement. Leave it out to match any involvement. Use the exact lower-case value.
            filter_by_event_date_category: Only include Events that have ended, or Events that are upcoming or in progress. Leave it out for both. This uses the full Event date range and your workspace time zone. Surrounding spaces and letter case are ignored. Sending JSON null is the same as leaving this filter out.
            result_sort: Sort by Event start date. If you omit this option, past Events sort newest first and other results sort oldest first. Event ID breaks ties in the same direction.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-involvements
        """
        return pages(lambda offset: self.list(user_id, filter_by_involvement=filter_by_involvement, filter_by_event_date_category=filter_by_event_date_category, result_sort=result_sort, limit=page_size, offset=offset), 0)


class WorkspaceSettingsUsersLogsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        user_id: str,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceLog]:
        """Retrieve a User's Workspace Logs.

        Args:
            user_id: The user id of the active workspace member whose authored entries you would like to retrieve. Treat it as text. Non-login Resources do not author this activity.
            limit: The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries.
            offset: How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            filter_by_actor_user_id: Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
            filter_by_log_entry_contains_text: Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
            filter_by_create_timestamp_greater_than_or_equal_to: Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
            filter_by_create_timestamp_smaller_than_or_equal_to: Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
            filter_by_event_id: Only include entries filed under this Event id in your workspace history.
            filter_by_event_tab_id: Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.

        https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-logs
        """
        return Page(self._transport.request(
            "GET", "/v1/workspace_settings/users/logs",
            retry="safe",
            query={"user_id": user_id, "$limit": limit, "$offset": offset, "$result_sort": result_sort, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type}))

    def list_all(
        self,
        user_id: str,
        *,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceLog]:
        """Retrieve a User's Workspace Logs. Reads every page for you, one page at a time as you loop.

        Args:
            user_id: The user id of the active workspace member whose authored entries you would like to retrieve. Treat it as text. Non-login Resources do not author this activity.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            filter_by_actor_user_id: Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
            filter_by_log_entry_contains_text: Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
            filter_by_create_timestamp_greater_than_or_equal_to: Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
            filter_by_create_timestamp_smaller_than_or_equal_to: Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
            filter_by_event_id: Only include entries filed under this Event id in your workspace history.
            filter_by_event_tab_id: Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-logs
        """
        return pages(lambda offset: self.list(user_id, result_sort=result_sort, filter_by_actor_user_id=filter_by_actor_user_id, filter_by_log_entry_contains_text=filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to=filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to=filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id=filter_by_event_id, filter_by_event_tab_id=filter_by_event_tab_id, filter_by_context_type=filter_by_context_type, limit=page_size, offset=offset), 0)


class WorkspaceSettingsUsersInvitationsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> WorkspaceInvitationInfo:
        """Retrieve a Single Open Workspace Invitation by ID.

        Args:
            id: The invitation ID from the open invitation list, Info response or creation receipt.
            include_record_revision: Set to true to include record_revision. Use that value as expected_revision when revoking or re-sending this invitation.

        https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations-info
        """
        return self._transport.request(
            "GET", "/v1/workspace_settings/users/invitations/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_status: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_email: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceInvitation]:
        """Retrieve Open Workspace Invitations.

        Args:
            filter_by_status: Select one open status. Leave it out for both. Accepted means the person accepted the invitation but has not yet joined.
            filter_by_email: Only include invitations sent to this email address, for example to check whether someone already has an open invitation before you invite them. The whole address must match; letter case, accents and surrounding spaces are ignored.
            limit: The most invitations to return, as a positive whole number. Omit it for all remaining matching invitations.
            offset: How many matching invitations to skip: 0 or more. The default is 0.
            result_sort: Order invitations by their IDs. Omit for oldest first; request descending order for newest first. Unsupported choices are refused.

        https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations
        """
        return Page(self._transport.request(
            "GET", "/v1/workspace_settings/users/invitations",
            retry="safe",
            query={"filter_by_status": filter_by_status, "filter_by_email": filter_by_email, "$limit": limit, "$offset": offset, "$result_sort": result_sort}))

    def list_all(
        self,
        *,
        filter_by_status: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_email: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceInvitation]:
        """Retrieve Open Workspace Invitations. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_status: Select one open status. Leave it out for both. Accepted means the person accepted the invitation but has not yet joined.
            filter_by_email: Only include invitations sent to this email address, for example to check whether someone already has an open invitation before you invite them. The whole address must match; letter case, accents and surrounding spaces are ignored.
            result_sort: Order invitations by their IDs. Omit for oldest first; request descending order for newest first. Unsupported choices are refused.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations
        """
        return pages(lambda offset: self.list(filter_by_status=filter_by_status, filter_by_email=filter_by_email, result_sort=result_sort, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        email: str,
        workspace_role_id: int,
        send_invitation_email: Union[bool, NotGiven] = NOT_GIVEN,
        permission_denial_ids: Union[Sequence[int], NotGiven] = NOT_GIVEN,
        content_restrictions: Union[WorkspaceSettingsUsersInvitationsContentRestrictionsInput, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> WorkspaceInvitationCreated:
        """Invite a User to Your Workspace.

        Args:
            email: The email address of the person to invite.
            workspace_role_id: Choose the intended workspace role. This choice is required.
            send_invitation_email: Whether to email the invitation right away and send the automatic reminder. Default: true. Set it to false to save the invitation without those emails. You can still send it whenever you choose with Resend, through the API or in the web app; that sends the email without changing this preference.
            permission_denial_ids: Team Member or Guest only. A JSON array of the permission IDs to deny. Get the IDs, each role's defaults and the rules from GET /v1/references/permissions_and_content_restrictions. Omit it to use the role's defaults. [] denies nothing the role can choose
            content_restrictions: Team Member or Guest only. An object with any of only_my_events, only_my_travel, only_my_playbook, only_my_activity and only_accessible_related_items, each true or false. Leave a setting out for false. only_my_events, only_my_travel and only_my_playbook also turn on only_my_activity.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#post-v1-workspace_settings-users-invitations
        """
        return self._transport.request(
            "POST", "/v1/workspace_settings/users/invitations",
            retry="safe_with_idempotency_key",
            body={"email": email, "workspace_role_id": workspace_role_id, "send_invitation_email": send_invitation_email, "permission_denial_ids": permission_denial_ids, "content_restrictions": content_restrictions},
            idempotency_key=idempotency_key)

    def delete(
        self,
        id: int,
        *,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Revoke a Pending Workspace Invitation.

        Args:
            id: The invitation ID from the open invitation list, Info response or creation receipt.
            expected_revision: The record_revision from this invitation's Info response. Include it to revoke only if its recipient, intended access, status and notification preference still match that read. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#delete-v1-workspace_settings-users-invitations
        """
        return self._transport.request(
            "DELETE", "/v1/workspace_settings/users/invitations",
            retry="safe",
            query={"id": id, "expected_revision": expected_revision})

    def resend(
        self,
        *,
        id: int,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> WorkspaceInvitationInfo:
        """Re-send a Workspace Invitation.

        Args:
            id: The invitation ID from the open invitation list, Info response or creation receipt.
            expected_revision: The record_revision from this invitation's Info response. Include it to re-send the invitation only if its recipient, intended access, status and notification preference still match that read. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#post-v1-workspace_settings-users-invitations-resend
        """
        return self._transport.request(
            "POST", "/v1/workspace_settings/users/invitations/resend",
            retry="not_safe",
            body={"id": id, "expected_revision": expected_revision})


class EventsDatesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        event_id: int,
        *,
        filter_by_date_type_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[EventDateGroup]:
        """Retrieve Event Dates and Hours.

        Args:
            event_id: The ID of the Event whose dates you want to retrieve.
            filter_by_date_type_id: The Dates and Hours group to retrieve. Omit or leave blank to return every group, including empty groups.
            limit: The most Dates and Hours groups to return.
            offset: How many matching groups to skip.
            include_record_revision: Set to true to include a record_revision on each returned group.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates
        """
        return Page(self._transport.request(
            "GET", "/v1/events/dates",
            retry="safe",
            query={"event_id": event_id, "filter_by_date_type_id": filter_by_date_type_id, "$limit": limit, "$offset": offset, "$include_record_revision": include_record_revision}))

    def list_all(
        self,
        event_id: int,
        *,
        filter_by_date_type_id: Union[int, NotGiven] = NOT_GIVEN,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[EventDateGroup]:
        """Retrieve Event Dates and Hours. Reads every page for you, one page at a time as you loop.

        Args:
            event_id: The ID of the Event whose dates you want to retrieve.
            filter_by_date_type_id: The Dates and Hours group to retrieve. Omit or leave blank to return every group, including empty groups.
            include_record_revision: Set to true to include a record_revision on each returned group.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates
        """
        return pages(lambda offset: self.list(event_id, filter_by_date_type_id=filter_by_date_type_id, include_record_revision=include_record_revision, limit=page_size, offset=offset), 0)

    def update(
        self,
        *,
        event_id: int,
        date_type_id: int,
        dates: Union[Optional[Sequence[EventsDatesDatesInputItem]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update Event Dates and Hours.

        Args:
            event_id: The ID of the Event whose dates you want to update.
            date_type_id: The Dates and Hours group whose schedule is replaced. Other groups stay unchanged.
            dates: The complete list of dates and hours to keep in this group.
            expected_revision: The record_revision from your last read. Send it to avoid overwriting a later change.

        https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-dates
        """
        return self._transport.request(
            "PATCH", "/v1/events/dates",
            retry="safe",
            body={"event_id": event_id, "date_type_id": date_type_id, "dates": dates, "expected_revision": expected_revision})


class EventsBinderResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def export(
        self,
        event_id: int,
        *,
        format: Union[str, NotGiven] = NOT_GIVEN,
        include_cover_page: Union[bool, NotGiven] = NOT_GIVEN,
        include_info: Union[bool, NotGiven] = NOT_GIVEN,
        include_special_tab: Union[bool, NotGiven] = NOT_GIVEN,
        include_booth: Union[bool, NotGiven] = NOT_GIVEN,
        include_booth_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_booth_services: Union[bool, NotGiven] = NOT_GIVEN,
        include_booth_services_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_staff: Union[bool, NotGiven] = NOT_GIVEN,
        include_staff_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_travel: Union[bool, NotGiven] = NOT_GIVEN,
        include_travel_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_asset_reservations: Union[bool, NotGiven] = NOT_GIVEN,
        include_giveaways: Union[bool, NotGiven] = NOT_GIVEN,
        include_giveaways_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_shipments: Union[bool, NotGiven] = NOT_GIVEN,
        include_shipments_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_sponsorships: Union[bool, NotGiven] = NOT_GIVEN,
        include_sponsorships_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_tasks: Union[bool, NotGiven] = NOT_GIVEN,
        include_playbook: Union[bool, NotGiven] = NOT_GIVEN,
        include_playbook_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_misc_expenses_credits: Union[bool, NotGiven] = NOT_GIVEN,
        include_misc_expenses_credits_costs: Union[bool, NotGiven] = NOT_GIVEN,
        include_budget: Union[bool, NotGiven] = NOT_GIVEN,
        include_roi: Union[bool, NotGiven] = NOT_GIVEN,
        include_roo: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> DownloadedFile:
        """Export an Event Binder.

        Args:
            event_id: The ID of the Event whose Binder you want to download.
            format: The document format. Leave it out to get a PDF. Word requires a plan that includes Event Binders. Values are not case-sensitive. A blank value is refused unless $ignore_params_with_empty_values is true.
            include_cover_page: Include the cover page.
            include_info: Include Event Information.
            include_special_tab: Include the workspace's Special tab.
            include_booth: Include the Booth section.
            include_booth_costs: Include permitted Booth cost and payment details.
            include_booth_services: Include Booth Services.
            include_booth_services_costs: Include permitted Booth Service cost and payment details.
            include_staff: Include Staff.
            include_staff_costs: Include permitted Staff cost and payment details.
            include_travel: Include Travel Reservations.
            include_travel_costs: Include permitted Travel cost and payment details.
            include_asset_reservations: Include Asset Reservations and their Optional Accessories.
            include_giveaways: Include Giveaways.
            include_giveaways_costs: Include permitted Giveaway cost and payment details.
            include_shipments: Include Shipments.
            include_shipments_costs: Include permitted Shipment cost and payment details.
            include_sponsorships: Include Sponsorships.
            include_sponsorships_costs: Include permitted Sponsorship cost and payment details.
            include_tasks: Include Tasks in the Event's section order.
            include_playbook: Include Playbook Activities.
            include_playbook_costs: Include permitted Playbook cost and payment details.
            include_misc_expenses_credits: Include Miscellaneous Expenses and Credits.
            include_misc_expenses_credits_costs: Include permitted Miscellaneous Expense and Credit amounts and payment details.
            include_budget: Include the Event Budget summary when available.
            include_roi: Include the Event's ROI summary when available.
            include_roo: Include the Event's Objectives and ROO summary when available.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-binder-export
        """
        return self._transport.request(
            "GET", "/v1/events/binder/export",
            retry="safe",
            query={"event_id": event_id, "format": format, "include_cover_page": include_cover_page, "include_info": include_info, "include_special_tab": include_special_tab, "include_booth": include_booth, "include_booth_costs": include_booth_costs, "include_booth_services": include_booth_services, "include_booth_services_costs": include_booth_services_costs, "include_staff": include_staff, "include_staff_costs": include_staff_costs, "include_travel": include_travel, "include_travel_costs": include_travel_costs, "include_asset_reservations": include_asset_reservations, "include_giveaways": include_giveaways, "include_giveaways_costs": include_giveaways_costs, "include_shipments": include_shipments, "include_shipments_costs": include_shipments_costs, "include_sponsorships": include_sponsorships, "include_sponsorships_costs": include_sponsorships_costs, "include_tasks": include_tasks, "include_playbook": include_playbook, "include_playbook_costs": include_playbook_costs, "include_misc_expenses_credits": include_misc_expenses_credits, "include_misc_expenses_credits_costs": include_misc_expenses_credits_costs, "include_budget": include_budget, "include_roi": include_roi, "include_roo": include_roo},
            binary=True)


class EventsAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        event_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_is_invoice: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[EventCollectionAttachment]:
        """Retrieve General File Attachments for an Event.

        Args:
            event_id: The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace.
            limit: The most files to return (a whole number of 1 or more). Leave this out to return all matching files.
            offset: How many files to skip before the first result (a whole number of 0 or more). Use this with $limit to read the next page.
            filter_by_is_invoice: Send true to include only files marked as invoices, or false to include only the other general files. Omit this option or leave it blank to include both kinds. Files marked as invoices need financial access; without it they are left out before paging and counts.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/attachments",
            retry="safe",
            query={"event_id": event_id, "$limit": limit, "$offset": offset, "filter_by_is_invoice": filter_by_is_invoice}))

    def list_all(
        self,
        event_id: int,
        *,
        filter_by_is_invoice: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[EventCollectionAttachment]:
        """Retrieve General File Attachments for an Event. Reads every page for you, one page at a time as you loop.

        Args:
            event_id: The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace.
            filter_by_is_invoice: Send true to include only files marked as invoices, or false to include only the other general files. Omit this option or leave it blank to include both kinds. Files marked as invoices need financial access; without it they are left out before paging and counts.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments
        """
        return pages(lambda offset: self.list(event_id, filter_by_is_invoice=filter_by_is_invoice, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        event_id: int,
        file: FileInput,
        description: str,
        is_invoice: Union[bool, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> Page[EventCollectionAttachment]:
        """Add a General File Attachment to an Event.

        Args:
            event_id: The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace.
            file: The file to attach. Send exactly one complete multipart/form-data part named file. The file size, extension and complete request limits shown here apply.
            description: A description of this attachment, just like the required Description field in the Event's Attachments tab. Surrounding spaces are ignored. The description must contain 1 to 70 characters; a missing, blank or longer description is refused without adding a file.
            is_invoice: Send true to mark this file as an invoice, or false to upload it as an ordinary file. The default is false when omitted or blank. Current financial invoice access is required for an invoice file. This does not attach a file to any individual cost or change payment details.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/events/attachments",
            retry="safe_with_idempotency_key",
            form={"event_id": event_id, "file": file, "description": description, "is_invoice": is_invoice},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a General File Attachment From an Event.

        Args:
            id: The id of the file, from an Event's Attachments tab list. The API finds the Event it belongs to. A file from another file field is not accepted.

        https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/events/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download an Event's General File Attachment.

        Args:
            id: The id of the file, from an Event's Attachments tab list. The API finds the Event it belongs to. A file from another file field is not accepted.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/events/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class EventsCustomFieldFilesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        event_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[CustomFieldFileAttachment]:
        """Retrieve Custom File Attachments for an Event.

        Args:
            event_id: The ID of the Event.
            limit: The most populated fields to return. Use a positive whole number; omit this parameter to return all readable matching fields.
            offset: How many results to skip. The default is zero. Use a nonnegative whole number.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment
        """
        return Page(self._transport.request(
            "GET", "/v1/events/custom_fields/file_attachment",
            retry="safe",
            query={"event_id": event_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        event_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[CustomFieldFileAttachment]:
        """Retrieve Custom File Attachments for an Event. Reads every page for you, one page at a time as you loop.

        Args:
            event_id: The ID of the Event.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment
        """
        return pages(lambda offset: self.list(event_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        event_id: int,
        field_name: str,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> CustomFieldFileAttachment:
        """Add a Custom File Attachment to an Event.

        Args:
            event_id: The ID of the Event.
            field_name: The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields.
            file: One complete multipart/form-data file part named file. The supported extensions, 25 MiB file limit and complete-request limit apply. A website link is not accepted.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-custom_fields-file_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/custom_fields/file_attachment",
            retry="safe_with_idempotency_key",
            form={"event_id": event_id, "field_name": field_name, "file": file},
            idempotency_key=idempotency_key)

    def delete(
        self,
        event_id: int,
        field_name: str,
    ) -> StatusResponse:
        """Remove a Custom File Attachment From an Event.

        Args:
            event_id: The ID of the Event.
            field_name: The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields.

        https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-custom_fields-file_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/custom_fields/file_attachment",
            retry="safe",
            query={"event_id": event_id, "field_name": field_name})

    def download(
        self,
        event_id: int,
        field_name: str,
    ) -> DownloadedFile:
        """Download a Custom File Attachment of an Event.

        Args:
            event_id: The ID of the Event.
            field_name: The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/custom_fields/file_attachment/download",
            retry="safe",
            query={"event_id": event_id, "field_name": field_name},
            binary=True)


class EventsInformationFilesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        event_id: int,
        field_name: str,
    ) -> InformationDocument:
        """Retrieve an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.

        Args:
            event_id: The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
            field_name: The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-information-file_attachment
        """
        return self._transport.request(
            "GET", "/v1/events/information/file_attachment",
            retry="safe",
            query={"event_id": event_id, "field_name": field_name})

    def upload(
        self,
        *,
        event_id: int,
        field_name: str,
        file: Union[FileInput, NotGiven] = NOT_GIVEN,
        url: Union[str, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> InformationDocument:
        """Add an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.

        Args:
            event_id: The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
            field_name: The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.
            file: Send one complete file, or use url with no file part. The same supported file types and size limit as the Web app apply, including documents, images, email files and ZIP files; these fields are not limited to PDF and images. The full extension list and size limit are shown below.
            url: An HTTP(S) link in multipart form data, with no file part. http:// is added if omitted. The link must fit within 2,000 characters. Use DELETE to clear the field; null or empty url is invalid here. The server does not open the link.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-information-file_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/information/file_attachment",
            retry="safe_with_idempotency_key",
            form={"event_id": event_id, "field_name": field_name, "file": file, "url": url},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        event_id: int,
        field_name: str,
        file: Union[FileInput, NotGiven] = NOT_GIVEN,
        url: Union[str, NotGiven] = NOT_GIVEN,
    ) -> InformationDocument:
        """Replace an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.

        Args:
            event_id: The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
            field_name: The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.
            file: Send one complete file, or use url with no file part. The same supported file types and size limit as the Web app apply, including documents, images, email files and ZIP files; these fields are not limited to PDF and images. The full extension list and size limit are shown below.
            url: An HTTP(S) link in multipart form data, with no file part. http:// is added if omitted. The link must fit within 2,000 characters. Use DELETE to clear the field; null or empty url is invalid here. The server does not open the link.

        https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-information-file_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/information/file_attachment",
            retry="safe",
            form={"event_id": event_id, "field_name": field_name, "file": file, "url": url})

    def delete(
        self,
        event_id: int,
        field_name: str,
    ) -> StatusResponse:
        """Remove an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.

        Args:
            event_id: The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
            field_name: The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.

        https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-information-file_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/information/file_attachment",
            retry="safe",
            query={"event_id": event_id, "field_name": field_name})

    def download(
        self,
        event_id: int,
        field_name: str,
    ) -> DownloadedFile:
        """Download an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.

        Args:
            event_id: The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace.
            field_name: The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-information-file_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/information/file_attachment/download",
            retry="safe",
            query={"event_id": event_id, "field_name": field_name},
            binary=True)


class EventsBoothInvoiceResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def download(
        self,
        event_id: int,
    ) -> DownloadedFile:
        """Download Booth Reservation Invoice Attachment.

        Args:
            event_id: The ID of the Event.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-booth-invoice_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/events/booth/invoice_attachment/download",
            retry="safe",
            query={"event_id": event_id},
            binary=True)

    def upload(
        self,
        *,
        event_id: int,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> ScopedInvoiceAttachment:
        """Add Booth Reservation Invoice Attachment.

        Args:
            event_id: The ID of the Event.
            file: The Invoice Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-booth-invoice_attachment
        """
        return self._transport.request(
            "POST", "/v1/events/booth/invoice_attachment",
            retry="safe_with_idempotency_key",
            form={"event_id": event_id, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        event_id: int,
        file: FileInput,
    ) -> ScopedInvoiceAttachment:
        """Replace Booth Reservation Invoice Attachment.

        Args:
            event_id: The ID of the Event.
            file: The Invoice Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-booth-invoice_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/events/booth/invoice_attachment",
            retry="safe",
            form={"event_id": event_id, "file": file})

    def delete(
        self,
        event_id: int,
    ) -> StatusResponse:
        """Remove Booth Reservation Invoice Attachment.

        Args:
            event_id: The ID of the Event.

        https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-booth-invoice_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/events/booth/invoice_attachment",
            retry="safe",
            query={"event_id": event_id})


class EventsBoothServicesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.invoice = EventsBoothServicesInvoiceResource(transport)
        self.attachments = EventsBoothServicesAttachmentsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> BoothService:
        """Retrieve a Single Booth Service by ID.

        Args:
            id: The ID of the Booth Service.
            include_record_revision: Whether to include record_revision in the response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-info
        """
        return self._transport.request(
            "GET", "/v1/events/booth_services/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[BoothService]:
        """Retrieve Booth Services.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            limit: The most services to return, as a whole number of 1 or more. Omit it to return all remaining matching services.
            offset: How many services to skip, as a whole number of 0 or more; 0 by default.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services
        """
        return Page(self._transport.request(
            "GET", "/v1/events/booth_services",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[BoothService]:
        """Retrieve Booth Services. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, hydrate_related_items=hydrate_related_items, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        booth_service_type_id: int,
        acquisition_status_id: int,
        description: Union[str, NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        reserve_by_date: Union[str, NotGiven] = NOT_GIVEN,
        order_date: Union[str, NotGiven] = NOT_GIVEN,
        order_confirmation_number: Union[str, NotGiven] = NOT_GIVEN,
        vendor_name: Union[str, NotGiven] = NOT_GIVEN,
        vendor_point_of_contact: Union[str, NotGiven] = NOT_GIVEN,
        vendor_phone: Union[str, NotGiven] = NOT_GIVEN,
        vendor_email: Union[str, NotGiven] = NOT_GIVEN,
        vendor_website_url: Union[str, NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[str, NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        payment_notes: Union[str, NotGiven] = NOT_GIVEN,
        audio_video: Union[Optional[EventsBoothServicesAudioVideoInput], NotGiven] = NOT_GIVEN,
        signage: Union[Optional[EventsBoothServicesSignageInput], NotGiven] = NOT_GIVEN,
        flooring: Union[Optional[EventsBoothServicesFlooringInput], NotGiven] = NOT_GIVEN,
        floral: Union[Optional[EventsBoothServicesFloralInput], NotGiven] = NOT_GIVEN,
        furniture: Union[Optional[EventsBoothServicesFurnitureInput], NotGiven] = NOT_GIVEN,
        lead_retrieval: Union[Optional[EventsBoothServicesLeadRetrievalInput], NotGiven] = NOT_GIVEN,
        utility: Union[Optional[EventsBoothServicesUtilityInput], NotGiven] = NOT_GIVEN,
        material_handling: Union[Optional[EventsBoothServicesMaterialHandlingInput], NotGiven] = NOT_GIVEN,
        labor: Union[Optional[EventsBoothServicesLaborInput], NotGiven] = NOT_GIVEN,
        meeting_space: Union[Optional[EventsBoothServicesMeetingSpaceInput], NotGiven] = NOT_GIVEN,
        catering: Union[Optional[EventsBoothServicesCateringInput], NotGiven] = NOT_GIVEN,
        booth_structure: Union[Optional[EventsBoothServicesBoothStructureInput], NotGiven] = NOT_GIVEN,
        media: Union[Optional[EventsBoothServicesMediaInput], NotGiven] = NOT_GIVEN,
        refrigeration: Union[Optional[EventsBoothServicesRefrigerationInput], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> BoothService:
        """Add a Booth Service.

        Args:
            event_id: The ID of the Event.
            booth_service_type_id: The type of Booth Service. Choose an ID from this supported set that is also present in the current GET /v1/references/booth_service_types lookup; use that lookup for the current names. The selected type determines which service-detail object and members apply. Required when adding a service.
            acquisition_status_id: Whether the service still needs to be reserved. Required when adding a service; blank or null is refused as missing. Order date and confirmation number apply only to Already Reserved.
            description: A description of this service.
            notes: Notes about this Booth Service.
            reserve_by_date: The date by which this service should be reserved or ordered.
            order_date: The date the service was ordered.
            order_confirmation_number: The order confirmation or reference number.
            vendor_name: The service vendor's name.
            vendor_point_of_contact: The vendor contact's name.
            vendor_phone: The vendor contact's phone number.
            vendor_email: The vendor contact's email address.
            vendor_website_url: The vendor's website or portal link.
            payment_status_id: The service's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The service payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the service payment.
            audio_video: The service's audio video details.
            signage: The service's signage details.
            flooring: The service's flooring details.
            floral: The service's floral details.
            furniture: The service's furniture details.
            lead_retrieval: The service's lead retrieval details.
            utility: The service's utility details.
            material_handling: The service's material handling details.
            labor: The service's labor details.
            meeting_space: The service's meeting space details.
            catering: The service's catering details.
            booth_structure: The service's booth structure details.
            media: The service's media details.
            refrigeration: The service's refrigeration details.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services
        """
        return self._transport.request(
            "POST", "/v1/events/booth_services",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "booth_service_type_id": booth_service_type_id, "acquisition_status_id": acquisition_status_id, "description": description, "notes": notes, "reserve_by_date": reserve_by_date, "order_date": order_date, "order_confirmation_number": order_confirmation_number, "vendor_name": vendor_name, "vendor_point_of_contact": vendor_point_of_contact, "vendor_phone": vendor_phone, "vendor_email": vendor_email, "vendor_website_url": vendor_website_url, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "audio_video": audio_video, "signage": signage, "flooring": flooring, "floral": floral, "furniture": furniture, "lead_retrieval": lead_retrieval, "utility": utility, "material_handling": material_handling, "labor": labor, "meeting_space": meeting_space, "catering": catering, "booth_structure": booth_structure, "media": media, "refrigeration": refrigeration, "cost": cost},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        booth_service_type_id: Union[int, NotGiven] = NOT_GIVEN,
        acquisition_status_id: Union[int, NotGiven] = NOT_GIVEN,
        description: Union[Optional[str], NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        reserve_by_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        order_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        order_confirmation_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        vendor_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        vendor_point_of_contact: Union[Optional[str], NotGiven] = NOT_GIVEN,
        vendor_phone: Union[Optional[str], NotGiven] = NOT_GIVEN,
        vendor_email: Union[Optional[str], NotGiven] = NOT_GIVEN,
        vendor_website_url: Union[Optional[str], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        audio_video: Union[Optional[EventsBoothServicesAudioVideoInput], NotGiven] = NOT_GIVEN,
        signage: Union[Optional[EventsBoothServicesSignageInput], NotGiven] = NOT_GIVEN,
        flooring: Union[Optional[EventsBoothServicesFlooringInput], NotGiven] = NOT_GIVEN,
        floral: Union[Optional[EventsBoothServicesFloralInput], NotGiven] = NOT_GIVEN,
        furniture: Union[Optional[EventsBoothServicesFurnitureInput], NotGiven] = NOT_GIVEN,
        lead_retrieval: Union[Optional[EventsBoothServicesLeadRetrievalInput], NotGiven] = NOT_GIVEN,
        utility: Union[Optional[EventsBoothServicesUtilityInput], NotGiven] = NOT_GIVEN,
        material_handling: Union[Optional[EventsBoothServicesMaterialHandlingInput], NotGiven] = NOT_GIVEN,
        labor: Union[Optional[EventsBoothServicesLaborInput], NotGiven] = NOT_GIVEN,
        meeting_space: Union[Optional[EventsBoothServicesMeetingSpaceInput], NotGiven] = NOT_GIVEN,
        catering: Union[Optional[EventsBoothServicesCateringInput], NotGiven] = NOT_GIVEN,
        booth_structure: Union[Optional[EventsBoothServicesBoothStructureInput], NotGiven] = NOT_GIVEN,
        media: Union[Optional[EventsBoothServicesMediaInput], NotGiven] = NOT_GIVEN,
        refrigeration: Union[Optional[EventsBoothServicesRefrigerationInput], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Booth Service.

        Args:
            id: The ID of the Booth Service.
            booth_service_type_id: The type of Booth Service. Choose an ID from this supported set that is also present in the current GET /v1/references/booth_service_types lookup; use that lookup for the current names. The selected type determines which service-detail object and members apply. Omit or leave blank to keep it; `null` cannot clear it.
            acquisition_status_id: Whether the service still needs to be reserved. Omit or leave blank to keep it; null cannot clear it. Choosing Need to Reserve clears the order date and confirmation number.
            description: A description of this service.
            notes: Notes about this Booth Service.
            reserve_by_date: The date by which this service should be reserved or ordered.
            order_date: The date the service was ordered.
            order_confirmation_number: The order confirmation or reference number.
            vendor_name: The service vendor's name.
            vendor_point_of_contact: The vendor contact's name.
            vendor_phone: The vendor contact's phone number.
            vendor_email: The vendor contact's email address.
            vendor_website_url: The vendor's website or portal link.
            payment_status_id: The service's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The service payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the service payment.
            audio_video: The service's audio video details.
            signage: The service's signage details.
            flooring: The service's flooring details.
            floral: The service's floral details.
            furniture: The service's furniture details.
            lead_retrieval: The service's lead retrieval details.
            utility: The service's utility details.
            material_handling: The service's material handling details.
            labor: The service's labor details.
            meeting_space: The service's meeting space details.
            catering: The service's catering details.
            booth_structure: The service's booth structure details.
            media: The service's media details.
            refrigeration: The service's refrigeration details.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            expected_revision: The record_revision from an earlier read of this Booth Service.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#patch-v1-events-booth_services
        """
        return self._transport.request(
            "PATCH", "/v1/events/booth_services",
            retry="safe",
            body={"id": id, "booth_service_type_id": booth_service_type_id, "acquisition_status_id": acquisition_status_id, "description": description, "notes": notes, "reserve_by_date": reserve_by_date, "order_date": order_date, "order_confirmation_number": order_confirmation_number, "vendor_name": vendor_name, "vendor_point_of_contact": vendor_point_of_contact, "vendor_phone": vendor_phone, "vendor_email": vendor_email, "vendor_website_url": vendor_website_url, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "audio_video": audio_video, "signage": signage, "flooring": flooring, "floral": floral, "furniture": furniture, "lead_retrieval": lead_retrieval, "utility": utility, "material_handling": material_handling, "labor": labor, "meeting_space": meeting_space, "catering": catering, "booth_structure": booth_structure, "media": media, "refrigeration": refrigeration, "cost": cost, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Booth Service.

        Args:
            id: The ID of the Booth Service.

        https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services
        """
        return self._transport.request(
            "DELETE", "/v1/events/booth_services",
            retry="safe",
            query={"id": id})


class EventsStaffResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.invoice = EventsStaffInvoiceResource(transport)
        self.attachments = EventsStaffAttachmentsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> StaffEntry:
        """Retrieve a Single Attendee / Registration by ID.

        Args:
            id: The ID of the attendee / registration record.
            include_record_revision: Whether to include record_revision in the response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-info
        """
        return self._transport.request(
            "GET", "/v1/events/staff/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_attendee_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[StaffEntry]:
        """Retrieve Attendees / Registrations.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            filter_by_attendee_user_ids: Return entries assigned to any of these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no user filter. Duplicate IDs collapse.
            limit: The most registrations to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead.
            offset: How many matching registrations to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff
        """
        return Page(self._transport.request(
            "GET", "/v1/events/staff",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_attendee_user_ids": filter_by_attendee_user_ids, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_attendee_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[StaffEntry]:
        """Retrieve Attendees / Registrations. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            filter_by_attendee_user_ids: Return entries assigned to any of these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no user filter. Duplicate IDs collapse.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, filter_by_attendee_user_ids=filter_by_attendee_user_ids, hydrate_related_items=hydrate_related_items, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        attendee_user_id: Union[str, NotGiven] = NOT_GIVEN,
        attendee_role_id: Union[int, NotGiven] = NOT_GIVEN,
        attendance_format_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        registration_url: Union[str, NotGiven] = NOT_GIVEN,
        registration_type: Union[str, NotGiven] = NOT_GIVEN,
        registration_confirmation_number: Union[str, NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[str, NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        payment_notes: Union[str, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        notify_attendee: Union[bool, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> StaffEntry:
        """Add an Attendee / Registration.

        Args:
            event_id: The ID of the Event.
            attendee_user_id: The person or resource assigned to this registration.
            attendee_role_id: The assigned person's attendee role.
            attendance_format_id: Whether the assigned person attends onsite or remotely. Null means Not Specified. For an assigned person, omission uses the workspace's default. An unassigned entry always has no attendance format; a value sent for one is ignored, and the response includes a warning saying so.
            notes: Notes about this attendee or registration.
            registration_url: The registration or ticket link.
            registration_type: The registration or ticket type.
            registration_confirmation_number: The registration confirmation or reference number.
            payment_status_id: The registration's payment status. Omit or send null for N/A. A status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The registration payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the registration payment.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            notify_attendee: Whether to send the usual assignment email to a newly assigned person.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff
        """
        return self._transport.request(
            "POST", "/v1/events/staff",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "attendee_user_id": attendee_user_id, "attendee_role_id": attendee_role_id, "attendance_format_id": attendance_format_id, "notes": notes, "registration_url": registration_url, "registration_type": registration_type, "registration_confirmation_number": registration_confirmation_number, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "cost": cost, "notify_attendee": notify_attendee},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        attendee_user_id: Union[Optional[str], NotGiven] = NOT_GIVEN,
        attendee_role_id: Union[int, NotGiven] = NOT_GIVEN,
        attendance_format_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        registration_url: Union[Optional[str], NotGiven] = NOT_GIVEN,
        registration_type: Union[Optional[str], NotGiven] = NOT_GIVEN,
        registration_confirmation_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        notify_attendee: Union[bool, NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update an Attendee / Registration.

        Args:
            id: The ID of the attendee / registration record.
            attendee_user_id: The person or resource assigned to this registration.
            attendee_role_id: The assigned person's attendee role.
            attendance_format_id: Whether the assigned person attends onsite or remotely. Omit or leave blank to keep it; null means Not Specified. An unassigned entry always has no attendance format; a value sent for one is ignored, and the response includes a warning saying so.
            notes: Notes about this attendee or registration.
            registration_url: The registration or ticket link.
            registration_type: The registration or ticket type.
            registration_confirmation_number: The registration confirmation or reference number.
            payment_status_id: The registration's payment status. Omit or leave blank to keep it; null cannot clear it. A status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The registration payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the registration payment.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            notify_attendee: Whether to send the usual assignment email to a newly assigned person.
            expected_revision: The record_revision from an earlier read of this registration.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#patch-v1-events-staff
        """
        return self._transport.request(
            "PATCH", "/v1/events/staff",
            retry="not_safe",
            body={"id": id, "attendee_user_id": attendee_user_id, "attendee_role_id": attendee_role_id, "attendance_format_id": attendance_format_id, "notes": notes, "registration_url": registration_url, "registration_type": registration_type, "registration_confirmation_number": registration_confirmation_number, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "cost": cost, "notify_attendee": notify_attendee, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete an Attendee / Registration.

        Args:
            id: The ID of the attendee / registration record.

        https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff
        """
        return self._transport.request(
            "DELETE", "/v1/events/staff",
            retry="safe",
            query={"id": id})


class EventsTravelReservationsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.invoice = EventsTravelReservationsInvoiceResource(transport)
        self.attachments = EventsTravelReservationsAttachmentsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> TravelReservation:
        """Retrieve a Single Travel Reservation by ID.

        Args:
            id: The ID of the Travel Reservation.
            include_record_revision: Whether to include record_revision in the response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-info
        """
        return self._transport.request(
            "GET", "/v1/events/travel_reservations/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[TravelReservation]:
        """Retrieve Travel Reservations.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            filter_by_tagged_user_ids: Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
            filter_by_tagged_user_ids_match_type: How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
            limit: The most Travel Reservations to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead.
            offset: How many matching Travel Reservations to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations
        """
        return Page(self._transport.request(
            "GET", "/v1/events/travel_reservations",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_tagged_user_ids": filter_by_tagged_user_ids, "filter_by_tagged_user_ids_match_type": filter_by_tagged_user_ids_match_type, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[TravelReservation]:
        """Retrieve Travel Reservations. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            filter_by_tagged_user_ids: Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
            filter_by_tagged_user_ids_match_type: How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, filter_by_tagged_user_ids=filter_by_tagged_user_ids, filter_by_tagged_user_ids_match_type=filter_by_tagged_user_ids_match_type, hydrate_related_items=hydrate_related_items, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        reservation_type_id: int,
        booking_status_id: Union[int, NotGiven] = NOT_GIVEN,
        book_by_date: Union[str, NotGiven] = NOT_GIVEN,
        date_booked: Union[str, NotGiven] = NOT_GIVEN,
        booking_url: Union[str, NotGiven] = NOT_GIVEN,
        cancellation_instructions: Union[str, NotGiven] = NOT_GIVEN,
        vehicle_drop_off_location: Union[str, NotGiven] = NOT_GIVEN,
        reservation_number: Union[str, NotGiven] = NOT_GIVEN,
        origin_vendor_name: Union[str, NotGiven] = NOT_GIVEN,
        origin_flight_number: Union[str, NotGiven] = NOT_GIVEN,
        origin_reservation_item_info: Union[str, NotGiven] = NOT_GIVEN,
        origin_checkin_location: Union[str, NotGiven] = NOT_GIVEN,
        origin_checkin_date: Union[str, NotGiven] = NOT_GIVEN,
        origin_checkin_time: Union[str, NotGiven] = NOT_GIVEN,
        origin_reservation_details: Union[str, NotGiven] = NOT_GIVEN,
        origin_destination_location: Union[str, NotGiven] = NOT_GIVEN,
        origin_destination_date: Union[str, NotGiven] = NOT_GIVEN,
        origin_destination_time: Union[str, NotGiven] = NOT_GIVEN,
        origin_reservation_final_details: Union[str, NotGiven] = NOT_GIVEN,
        return_vendor_name: Union[str, NotGiven] = NOT_GIVEN,
        return_flight_number: Union[str, NotGiven] = NOT_GIVEN,
        return_reservation_item_info: Union[str, NotGiven] = NOT_GIVEN,
        return_checkin_location: Union[str, NotGiven] = NOT_GIVEN,
        return_checkin_date: Union[str, NotGiven] = NOT_GIVEN,
        return_checkin_time: Union[str, NotGiven] = NOT_GIVEN,
        return_reservation_details: Union[str, NotGiven] = NOT_GIVEN,
        return_destination_location: Union[str, NotGiven] = NOT_GIVEN,
        return_destination_date: Union[str, NotGiven] = NOT_GIVEN,
        return_destination_time: Union[str, NotGiven] = NOT_GIVEN,
        return_reservation_final_details: Union[str, NotGiven] = NOT_GIVEN,
        origin_vendor_address: Union[str, NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[str, NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        payment_notes: Union[str, NotGiven] = NOT_GIVEN,
        tagged_user_ids: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        notify_tagged_users: Union[bool, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> TravelReservation:
        """Add a Travel Reservation.

        Args:
            event_id: The ID of the Event.
            reservation_type_id: The transportation or lodging type. Required when adding a reservation. Choose a type currently returned by GET /v1/references/travel_reservation_types. The selected type determines which travel-detail fields apply; blank or null is refused as missing.
            booking_status_id: The reservation's booking status. Omit or send null for Not Specified.
            book_by_date: The date by which you want to book the reservation.
            date_booked: The date the reservation was booked.
            booking_url: A link to book or manage the reservation.
            cancellation_instructions: Instructions for canceling the reservation.
            vehicle_drop_off_location: The drop-off location for Automobile or Other Transportation.
            reservation_number: The confirmation or reservation number.
            origin_vendor_name: The outbound airline, transport operator, rental company or lodging name.
            origin_flight_number: The outbound flight number.
            origin_reservation_item_info: The outbound class or seat information, vehicle type or lodging room information.
            origin_checkin_location: The outbound departure airport or station.
            origin_checkin_date: The outbound departure, vehicle pickup or lodging check-in date.
            origin_checkin_time: The local outbound departure, vehicle pickup or lodging check-in time.
            origin_reservation_details: Outbound layover or connection information.
            origin_destination_location: The outbound arrival airport or station.
            origin_destination_date: The outbound arrival date.
            origin_destination_time: The local outbound arrival time.
            origin_reservation_final_details: Outbound arrival information, pickup notes or lodging check-in information.
            return_vendor_name: The return airline or transport operator.
            return_flight_number: The return flight number.
            return_reservation_item_info: The return class, cabin or seat information.
            return_checkin_location: The return departure airport or station.
            return_checkin_date: The return departure, vehicle drop-off or lodging check-out date.
            return_checkin_time: The local return departure, vehicle drop-off or lodging check-out time.
            return_reservation_details: Return layover or connection information.
            return_destination_location: The return arrival airport or station.
            return_destination_date: The return arrival date.
            return_destination_time: The local return arrival time.
            return_reservation_final_details: Return arrival information, drop-off notes or lodging check-out information.
            origin_vendor_address: The pickup or lodging address.
            notes: Notes about this Travel Reservation.
            payment_status_id: The reservation's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The reservation payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the reservation payment.
            tagged_user_ids: The people associated with this reservation.
            notify_tagged_users: Whether to notify newly tagged people.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations
        """
        return self._transport.request(
            "POST", "/v1/events/travel_reservations",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "reservation_type_id": reservation_type_id, "booking_status_id": booking_status_id, "book_by_date": book_by_date, "date_booked": date_booked, "booking_url": booking_url, "cancellation_instructions": cancellation_instructions, "vehicle_drop_off_location": vehicle_drop_off_location, "reservation_number": reservation_number, "origin_vendor_name": origin_vendor_name, "origin_flight_number": origin_flight_number, "origin_reservation_item_info": origin_reservation_item_info, "origin_checkin_location": origin_checkin_location, "origin_checkin_date": origin_checkin_date, "origin_checkin_time": origin_checkin_time, "origin_reservation_details": origin_reservation_details, "origin_destination_location": origin_destination_location, "origin_destination_date": origin_destination_date, "origin_destination_time": origin_destination_time, "origin_reservation_final_details": origin_reservation_final_details, "return_vendor_name": return_vendor_name, "return_flight_number": return_flight_number, "return_reservation_item_info": return_reservation_item_info, "return_checkin_location": return_checkin_location, "return_checkin_date": return_checkin_date, "return_checkin_time": return_checkin_time, "return_reservation_details": return_reservation_details, "return_destination_location": return_destination_location, "return_destination_date": return_destination_date, "return_destination_time": return_destination_time, "return_reservation_final_details": return_reservation_final_details, "origin_vendor_address": origin_vendor_address, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "cost": cost},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        reservation_type_id: Union[int, NotGiven] = NOT_GIVEN,
        booking_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        book_by_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        date_booked: Union[Optional[str], NotGiven] = NOT_GIVEN,
        booking_url: Union[Optional[str], NotGiven] = NOT_GIVEN,
        cancellation_instructions: Union[Optional[str], NotGiven] = NOT_GIVEN,
        vehicle_drop_off_location: Union[Optional[str], NotGiven] = NOT_GIVEN,
        reservation_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_vendor_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_flight_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_reservation_item_info: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_checkin_location: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_checkin_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_checkin_time: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_reservation_details: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_destination_location: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_destination_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_destination_time: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_reservation_final_details: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_vendor_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_flight_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_reservation_item_info: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_checkin_location: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_checkin_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_checkin_time: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_reservation_details: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_destination_location: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_destination_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_destination_time: Union[Optional[str], NotGiven] = NOT_GIVEN,
        return_reservation_final_details: Union[Optional[str], NotGiven] = NOT_GIVEN,
        origin_vendor_address: Union[Optional[str], NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        tagged_user_ids: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        notify_tagged_users: Union[bool, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Travel Reservation.

        Args:
            id: The ID of the Travel Reservation.
            reservation_type_id: The transportation or lodging type. Choose a type currently returned by GET /v1/references/travel_reservation_types. Omit or leave blank to keep it; null cannot clear it. Changing type clears details not used by the new type.
            booking_status_id: The reservation's booking status. Omit or leave blank to keep it; null means Not Specified.
            book_by_date: The date by which you want to book the reservation.
            date_booked: The date the reservation was booked.
            booking_url: A link to book or manage the reservation.
            cancellation_instructions: Instructions for canceling the reservation.
            vehicle_drop_off_location: The drop-off location for Automobile or Other Transportation.
            reservation_number: The confirmation or reservation number.
            origin_vendor_name: The outbound airline, transport operator, rental company or lodging name.
            origin_flight_number: The outbound flight number.
            origin_reservation_item_info: The outbound class or seat information, vehicle type or lodging room information.
            origin_checkin_location: The outbound departure airport or station.
            origin_checkin_date: The outbound departure, vehicle pickup or lodging check-in date.
            origin_checkin_time: The local outbound departure, vehicle pickup or lodging check-in time.
            origin_reservation_details: Outbound layover or connection information.
            origin_destination_location: The outbound arrival airport or station.
            origin_destination_date: The outbound arrival date.
            origin_destination_time: The local outbound arrival time.
            origin_reservation_final_details: Outbound arrival information, pickup notes or lodging check-in information.
            return_vendor_name: The return airline or transport operator.
            return_flight_number: The return flight number.
            return_reservation_item_info: The return class, cabin or seat information.
            return_checkin_location: The return departure airport or station.
            return_checkin_date: The return departure, vehicle drop-off or lodging check-out date.
            return_checkin_time: The local return departure, vehicle drop-off or lodging check-out time.
            return_reservation_details: Return layover or connection information.
            return_destination_location: The return arrival airport or station.
            return_destination_date: The return arrival date.
            return_destination_time: The local return arrival time.
            return_reservation_final_details: Return arrival information, drop-off notes or lodging check-out information.
            origin_vendor_address: The pickup or lodging address.
            notes: Notes about this Travel Reservation.
            payment_status_id: The reservation's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The reservation payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the reservation payment.
            tagged_user_ids: The people associated with this reservation.
            notify_tagged_users: Whether to notify newly tagged people.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            expected_revision: The record_revision from an earlier read of this Travel Reservation.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#patch-v1-events-travel_reservations
        """
        return self._transport.request(
            "PATCH", "/v1/events/travel_reservations",
            retry="not_safe",
            body={"id": id, "reservation_type_id": reservation_type_id, "booking_status_id": booking_status_id, "book_by_date": book_by_date, "date_booked": date_booked, "booking_url": booking_url, "cancellation_instructions": cancellation_instructions, "vehicle_drop_off_location": vehicle_drop_off_location, "reservation_number": reservation_number, "origin_vendor_name": origin_vendor_name, "origin_flight_number": origin_flight_number, "origin_reservation_item_info": origin_reservation_item_info, "origin_checkin_location": origin_checkin_location, "origin_checkin_date": origin_checkin_date, "origin_checkin_time": origin_checkin_time, "origin_reservation_details": origin_reservation_details, "origin_destination_location": origin_destination_location, "origin_destination_date": origin_destination_date, "origin_destination_time": origin_destination_time, "origin_reservation_final_details": origin_reservation_final_details, "return_vendor_name": return_vendor_name, "return_flight_number": return_flight_number, "return_reservation_item_info": return_reservation_item_info, "return_checkin_location": return_checkin_location, "return_checkin_date": return_checkin_date, "return_checkin_time": return_checkin_time, "return_reservation_details": return_reservation_details, "return_destination_location": return_destination_location, "return_destination_date": return_destination_date, "return_destination_time": return_destination_time, "return_reservation_final_details": return_reservation_final_details, "origin_vendor_address": origin_vendor_address, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "cost": cost, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Travel Reservation.

        Args:
            id: The ID of the Travel Reservation.

        https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations
        """
        return self._transport.request(
            "DELETE", "/v1/events/travel_reservations",
            retry="safe",
            query={"id": id})


class EventsGiveawaysResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.invoice = EventsGiveawaysInvoiceResource(transport)
        self.attachments = EventsGiveawaysAttachmentsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Giveaway:
        """Retrieve a Single Giveaway by ID.

        Args:
            id: The ID of the Giveaway.
            include_record_revision: Whether to include record_revision in the response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-info
        """
        return self._transport.request(
            "GET", "/v1/events/giveaways/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[Giveaway]:
        """Retrieve Giveaways.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            limit: The most Giveaways to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead.
            offset: How many matching Giveaways to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways
        """
        return Page(self._transport.request(
            "GET", "/v1/events/giveaways",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[Giveaway]:
        """Retrieve Giveaways. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, hydrate_related_items=hydrate_related_items, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        name: str,
        item_source_id: Union[int, NotGiven] = NOT_GIVEN,
        acquisition_status_id: Union[int, NotGiven] = NOT_GIVEN,
        acquire_by_date: Union[str, NotGiven] = NOT_GIVEN,
        supplier_source: Union[str, NotGiven] = NOT_GIVEN,
        contact_name: Union[str, NotGiven] = NOT_GIVEN,
        contact_email: Union[str, NotGiven] = NOT_GIVEN,
        contact_phone: Union[str, NotGiven] = NOT_GIVEN,
        product_order_url: Union[str, NotGiven] = NOT_GIVEN,
        acquired_date: Union[str, NotGiven] = NOT_GIVEN,
        order_reference_number: Union[str, NotGiven] = NOT_GIVEN,
        planned_quantity: Union[str, NotGiven] = NOT_GIVEN,
        entry_method_id: Union[int, NotGiven] = NOT_GIVEN,
        entry_rules_url: Union[str, NotGiven] = NOT_GIVEN,
        selection_distribution_method_id: Union[int, NotGiven] = NOT_GIVEN,
        number_of_winners_recipients: Union[str, NotGiven] = NOT_GIVEN,
        must_be_present_to_win: Union[bool, NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[str, NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        payment_notes: Union[str, NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        item_package_details: Union[str, NotGiven] = NOT_GIVEN,
        branding_customization: Union[str, NotGiven] = NOT_GIVEN,
        preparation_requirements: Union[str, NotGiven] = NOT_GIVEN,
        handling_storage_requirements: Union[str, NotGiven] = NOT_GIVEN,
        intended_use_recipients: Union[str, NotGiven] = NOT_GIVEN,
        eligibility_restrictions: Union[str, NotGiven] = NOT_GIVEN,
        fulfillment_instructions: Union[str, NotGiven] = NOT_GIVEN,
        results_follow_up: Union[str, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> Giveaway:
        """Add a Giveaway.

        Args:
            event_id: The ID of the Event.
            name: A name for the Giveaway, such as Welcome kits.
            item_source_id: Where the giveaway items will come from. Omit to use From a Supplier / Vendor. See Choosing a source below for supplier fields and linked inventory.
            acquisition_status_id: Whether the supplier items have been acquired. This applies only when Source includes a supplier. Omit for Need to Acquire. Null resets supplier items to Need to Acquire. Existing Inventory clears this status.
            acquire_by_date: The deadline to purchase or secure the supplier items.
            supplier_source: The supplier or source of purchased items.
            contact_name: The supplier contact's name.
            contact_email: The supplier contact's email address.
            contact_phone: The supplier contact's phone number.
            product_order_url: A link to order the items or manage the purchase.
            acquired_date: The date the supplier purchase or arrangement was confirmed.
            order_reference_number: The supplier's order or reference number.
            planned_quantity: How many items or packages you plan to use.
            entry_method_id: What someone needs to do to enter or qualify. Omit or send null for Not Specified.
            entry_rules_url: A link to the giveaway's entry rules.
            selection_distribution_method_id: How winners are chosen or the items are distributed. Omit or send null for Not Specified. See Distribution rules below.
            number_of_winners_recipients: How many people will win or receive the giveaway.
            must_be_present_to_win: Whether a winner must be present when selected.
            payment_status_id: The Giveaway's payment status. Omit for N/A. Choosing a status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The Giveaway payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the giveaway payment.
            notes: General notes about this Giveaway.
            item_package_details: What is included in each item or package.
            branding_customization: How the items should be branded or customized.
            preparation_requirements: What needs to be prepared before the giveaway.
            handling_storage_requirements: How the items should be handled or stored.
            intended_use_recipients: Who the giveaway is intended for and how they will use it.
            eligibility_restrictions: Who is eligible to enter or receive the giveaway.
            fulfillment_instructions: How the items should be delivered or handed out.
            results_follow_up: Results to record and follow-up work after the giveaway.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways
        """
        return self._transport.request(
            "POST", "/v1/events/giveaways",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "name": name, "item_source_id": item_source_id, "acquisition_status_id": acquisition_status_id, "acquire_by_date": acquire_by_date, "supplier_source": supplier_source, "contact_name": contact_name, "contact_email": contact_email, "contact_phone": contact_phone, "product_order_url": product_order_url, "acquired_date": acquired_date, "order_reference_number": order_reference_number, "planned_quantity": planned_quantity, "entry_method_id": entry_method_id, "entry_rules_url": entry_rules_url, "selection_distribution_method_id": selection_distribution_method_id, "number_of_winners_recipients": number_of_winners_recipients, "must_be_present_to_win": must_be_present_to_win, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "notes": notes, "item_package_details": item_package_details, "branding_customization": branding_customization, "preparation_requirements": preparation_requirements, "handling_storage_requirements": handling_storage_requirements, "intended_use_recipients": intended_use_recipients, "eligibility_restrictions": eligibility_restrictions, "fulfillment_instructions": fulfillment_instructions, "results_follow_up": results_follow_up, "cost": cost},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        item_source_id: Union[int, NotGiven] = NOT_GIVEN,
        acquisition_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        acquire_by_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        supplier_source: Union[Optional[str], NotGiven] = NOT_GIVEN,
        contact_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        contact_email: Union[Optional[str], NotGiven] = NOT_GIVEN,
        contact_phone: Union[Optional[str], NotGiven] = NOT_GIVEN,
        product_order_url: Union[Optional[str], NotGiven] = NOT_GIVEN,
        acquired_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        order_reference_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        planned_quantity: Union[Optional[str], NotGiven] = NOT_GIVEN,
        entry_method_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        entry_rules_url: Union[Optional[str], NotGiven] = NOT_GIVEN,
        selection_distribution_method_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        number_of_winners_recipients: Union[Optional[str], NotGiven] = NOT_GIVEN,
        must_be_present_to_win: Union[Optional[bool], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        item_package_details: Union[Optional[str], NotGiven] = NOT_GIVEN,
        branding_customization: Union[Optional[str], NotGiven] = NOT_GIVEN,
        preparation_requirements: Union[Optional[str], NotGiven] = NOT_GIVEN,
        handling_storage_requirements: Union[Optional[str], NotGiven] = NOT_GIVEN,
        intended_use_recipients: Union[Optional[str], NotGiven] = NOT_GIVEN,
        eligibility_restrictions: Union[Optional[str], NotGiven] = NOT_GIVEN,
        fulfillment_instructions: Union[Optional[str], NotGiven] = NOT_GIVEN,
        results_follow_up: Union[Optional[str], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Giveaway.

        Args:
            id: The ID of the Giveaway.
            name: A name for the Giveaway, such as Welcome kits.
            item_source_id: Where the giveaway items will come from. Omit or leave blank to keep it; null cannot clear it. Older unspecified Sources can remain unchanged. See Choosing a source below for supplier fields and linked inventory.
            acquisition_status_id: Whether the supplier items have been acquired. This applies only when Source includes a supplier. Omit or leave blank to keep it unless its source group changes. Null resets supplier items to Need to Acquire. Existing Inventory clears this status.
            acquire_by_date: The deadline to purchase or secure the supplier items.
            supplier_source: The supplier or source of purchased items.
            contact_name: The supplier contact's name.
            contact_email: The supplier contact's email address.
            contact_phone: The supplier contact's phone number.
            product_order_url: A link to order the items or manage the purchase.
            acquired_date: The date the supplier purchase or arrangement was confirmed.
            order_reference_number: The supplier's order or reference number.
            planned_quantity: How many items or packages you plan to use.
            entry_method_id: What someone needs to do to enter or qualify. Null means Not Specified. Omit or leave blank to keep it.
            entry_rules_url: A link to the giveaway's entry rules.
            selection_distribution_method_id: How winners are chosen or the items are distributed. Null means Not Specified. Omit or leave blank to keep it. See Distribution rules below.
            number_of_winners_recipients: How many people will win or receive the giveaway.
            must_be_present_to_win: Whether a winner must be present when selected.
            payment_status_id: The Giveaway's payment status. Omit or leave blank to keep it; null resets it to N/A. Choosing a status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The Giveaway payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the giveaway payment.
            notes: General notes about this Giveaway.
            item_package_details: What is included in each item or package.
            branding_customization: How the items should be branded or customized.
            preparation_requirements: What needs to be prepared before the giveaway.
            handling_storage_requirements: How the items should be handled or stored.
            intended_use_recipients: Who the giveaway is intended for and how they will use it.
            eligibility_restrictions: Who is eligible to enter or receive the giveaway.
            fulfillment_instructions: How the items should be delivered or handed out.
            results_follow_up: Results to record and follow-up work after the giveaway.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            expected_revision: The record_revision from an earlier read of this Giveaway.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#patch-v1-events-giveaways
        """
        return self._transport.request(
            "PATCH", "/v1/events/giveaways",
            retry="safe",
            body={"id": id, "name": name, "item_source_id": item_source_id, "acquisition_status_id": acquisition_status_id, "acquire_by_date": acquire_by_date, "supplier_source": supplier_source, "contact_name": contact_name, "contact_email": contact_email, "contact_phone": contact_phone, "product_order_url": product_order_url, "acquired_date": acquired_date, "order_reference_number": order_reference_number, "planned_quantity": planned_quantity, "entry_method_id": entry_method_id, "entry_rules_url": entry_rules_url, "selection_distribution_method_id": selection_distribution_method_id, "number_of_winners_recipients": number_of_winners_recipients, "must_be_present_to_win": must_be_present_to_win, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "notes": notes, "item_package_details": item_package_details, "branding_customization": branding_customization, "preparation_requirements": preparation_requirements, "handling_storage_requirements": handling_storage_requirements, "intended_use_recipients": intended_use_recipients, "eligibility_restrictions": eligibility_restrictions, "fulfillment_instructions": fulfillment_instructions, "results_follow_up": results_follow_up, "cost": cost, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Giveaway.

        Args:
            id: The ID of the Giveaway.

        https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways
        """
        return self._transport.request(
            "DELETE", "/v1/events/giveaways",
            retry="safe",
            query={"id": id})


class EventsShipmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.invoice = EventsShipmentsInvoiceResource(transport)
        self.attachments = EventsShipmentsAttachmentsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Shipment:
        """Retrieve a Single Shipment by ID.

        Args:
            id: The ID of the Shipment.
            include_record_revision: Whether to include record_revision in the response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-info
        """
        return self._transport.request(
            "GET", "/v1/events/shipments/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[Shipment]:
        """Retrieve Shipments.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            limit: The most Shipments to return, as a whole number of 1 or more. Omit it to return all remaining matching Shipments.
            offset: How many Shipments to skip, as a whole number of 0 or more; 0 by default.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments
        """
        return Page(self._transport.request(
            "GET", "/v1/events/shipments",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[Shipment]:
        """Retrieve Shipments. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, hydrate_related_items=hydrate_related_items, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        name: str,
        tracking_number: Union[str, NotGiven] = NOT_GIVEN,
        carrier_id: Union[int, NotGiven] = NOT_GIVEN,
        other_carrier_name: Union[str, NotGiven] = NOT_GIVEN,
        pickup_date: Union[str, NotGiven] = NOT_GIVEN,
        delivery_date: Union[str, NotGiven] = NOT_GIVEN,
        pickup_location: Union[str, NotGiven] = NOT_GIVEN,
        delivery_location: Union[str, NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[str, NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        payment_notes: Union[str, NotGiven] = NOT_GIVEN,
        shipment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        service_level: Union[str, NotGiven] = NOT_GIVEN,
        shipment_reference_number: Union[str, NotGiven] = NOT_GIVEN,
        pickup_contact_name: Union[str, NotGiven] = NOT_GIVEN,
        pickup_contact_email: Union[str, NotGiven] = NOT_GIVEN,
        pickup_contact_phone: Union[str, NotGiven] = NOT_GIVEN,
        pickup_instructions: Union[str, NotGiven] = NOT_GIVEN,
        delivery_contact_name: Union[str, NotGiven] = NOT_GIVEN,
        delivery_contact_email: Union[str, NotGiven] = NOT_GIVEN,
        delivery_contact_phone: Union[str, NotGiven] = NOT_GIVEN,
        delivery_instructions: Union[str, NotGiven] = NOT_GIVEN,
        packing_handling_requirements: Union[str, NotGiven] = NOT_GIVEN,
        received_by: Union[str, NotGiven] = NOT_GIVEN,
        delivery_exception_notes: Union[str, NotGiven] = NOT_GIVEN,
        components: Union[Optional[Sequence[EventsShipmentsComponentsInputItem]], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> Shipment:
        """Add a Shipment.

        Args:
            event_id: The ID of the Event.
            name: A name describing what is being sent.
            tracking_number: The carrier's tracking number for the Shipment.
            carrier_id: The carrier handling the Shipment.
            other_carrier_name: The carrier's name when carrier_id is Other (1).
            pickup_date: The planned or recorded pickup date.
            delivery_date: The planned or recorded delivery date.
            pickup_location: Where the Shipment will be picked up.
            delivery_location: Where the Shipment should be delivered.
            notes: General notes about this Shipment.
            payment_status_id: The Shipment's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The Shipment payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the Shipment payment.
            shipment_status_id: The Shipment's current status. Omit or send null for Not Specified. Pickup/delivery dates, costs and tracking do not automatically change this status.
            service_level: The carrier service or delivery speed, such as overnight.
            shipment_reference_number: Your reference number for the Shipment.
            pickup_contact_name: The name of the person arranging pickup.
            pickup_contact_email: The pickup contact's email address.
            pickup_contact_phone: The pickup contact's phone number.
            pickup_instructions: Instructions for collecting the Shipment.
            delivery_contact_name: The name of the person receiving delivery.
            delivery_contact_email: The delivery contact's email address.
            delivery_contact_phone: The delivery contact's phone number.
            delivery_instructions: Instructions for delivering the Shipment.
            packing_handling_requirements: Packing, handling, temperature, equipment or documentation requirements.
            received_by: The name of the person who received the Shipment.
            delivery_exception_notes: Problems or exceptions to record about the delivery.
            components: The complete list of Shipment Components: the individual packages or pieces that make up your shipment.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments
        """
        return self._transport.request(
            "POST", "/v1/events/shipments",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "name": name, "tracking_number": tracking_number, "carrier_id": carrier_id, "other_carrier_name": other_carrier_name, "pickup_date": pickup_date, "delivery_date": delivery_date, "pickup_location": pickup_location, "delivery_location": delivery_location, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "shipment_status_id": shipment_status_id, "service_level": service_level, "shipment_reference_number": shipment_reference_number, "pickup_contact_name": pickup_contact_name, "pickup_contact_email": pickup_contact_email, "pickup_contact_phone": pickup_contact_phone, "pickup_instructions": pickup_instructions, "delivery_contact_name": delivery_contact_name, "delivery_contact_email": delivery_contact_email, "delivery_contact_phone": delivery_contact_phone, "delivery_instructions": delivery_instructions, "packing_handling_requirements": packing_handling_requirements, "received_by": received_by, "delivery_exception_notes": delivery_exception_notes, "components": components, "cost": cost},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        tracking_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        carrier_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        other_carrier_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        pickup_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        delivery_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        pickup_location: Union[Optional[str], NotGiven] = NOT_GIVEN,
        delivery_location: Union[Optional[str], NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        shipment_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        service_level: Union[Optional[str], NotGiven] = NOT_GIVEN,
        shipment_reference_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        pickup_contact_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        pickup_contact_email: Union[Optional[str], NotGiven] = NOT_GIVEN,
        pickup_contact_phone: Union[Optional[str], NotGiven] = NOT_GIVEN,
        pickup_instructions: Union[Optional[str], NotGiven] = NOT_GIVEN,
        delivery_contact_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        delivery_contact_email: Union[Optional[str], NotGiven] = NOT_GIVEN,
        delivery_contact_phone: Union[Optional[str], NotGiven] = NOT_GIVEN,
        delivery_instructions: Union[Optional[str], NotGiven] = NOT_GIVEN,
        packing_handling_requirements: Union[Optional[str], NotGiven] = NOT_GIVEN,
        received_by: Union[Optional[str], NotGiven] = NOT_GIVEN,
        delivery_exception_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        components: Union[Optional[Sequence[EventsShipmentsComponentsInputItem]], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Shipment.

        Args:
            id: The ID of the Shipment.
            name: A name describing what is being sent.
            tracking_number: The carrier's tracking number for the Shipment.
            carrier_id: The carrier handling the Shipment.
            other_carrier_name: The carrier's name when carrier_id is Other (1).
            pickup_date: The planned or recorded pickup date.
            delivery_date: The planned or recorded delivery date.
            pickup_location: Where the Shipment will be picked up.
            delivery_location: Where the Shipment should be delivered.
            notes: General notes about this Shipment.
            payment_status_id: The Shipment's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date.
            payment_due_date: The Shipment payment due date.
            next_payment_due_date: The next partial payment due date.
            payment_notes: Notes about the Shipment payment.
            shipment_status_id: The Shipment's current status. Omit or leave blank to keep it; null means Not Specified. Pickup/delivery dates, costs and tracking do not automatically change this status.
            service_level: The carrier service or delivery speed, such as overnight.
            shipment_reference_number: Your reference number for the Shipment.
            pickup_contact_name: The name of the person arranging pickup.
            pickup_contact_email: The pickup contact's email address.
            pickup_contact_phone: The pickup contact's phone number.
            pickup_instructions: Instructions for collecting the Shipment.
            delivery_contact_name: The name of the person receiving delivery.
            delivery_contact_email: The delivery contact's email address.
            delivery_contact_phone: The delivery contact's phone number.
            delivery_instructions: Instructions for delivering the Shipment.
            packing_handling_requirements: Packing, handling, temperature, equipment or documentation requirements.
            received_by: The name of the person who received the Shipment.
            delivery_exception_notes: Problems or exceptions to record about the delivery.
            components: The complete list of Shipment Components: the individual packages or pieces that make up your shipment.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            expected_revision: The record_revision from an earlier read of this Shipment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#patch-v1-events-shipments
        """
        return self._transport.request(
            "PATCH", "/v1/events/shipments",
            retry="safe",
            body={"id": id, "name": name, "tracking_number": tracking_number, "carrier_id": carrier_id, "other_carrier_name": other_carrier_name, "pickup_date": pickup_date, "delivery_date": delivery_date, "pickup_location": pickup_location, "delivery_location": delivery_location, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "shipment_status_id": shipment_status_id, "service_level": service_level, "shipment_reference_number": shipment_reference_number, "pickup_contact_name": pickup_contact_name, "pickup_contact_email": pickup_contact_email, "pickup_contact_phone": pickup_contact_phone, "pickup_instructions": pickup_instructions, "delivery_contact_name": delivery_contact_name, "delivery_contact_email": delivery_contact_email, "delivery_contact_phone": delivery_contact_phone, "delivery_instructions": delivery_instructions, "packing_handling_requirements": packing_handling_requirements, "received_by": received_by, "delivery_exception_notes": delivery_exception_notes, "components": components, "cost": cost, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Shipment.

        Args:
            id: The ID of the Shipment.

        https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments
        """
        return self._transport.request(
            "DELETE", "/v1/events/shipments",
            retry="safe",
            query={"id": id})


class EventsSponsorshipsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.invoice = EventsSponsorshipsInvoiceResource(transport)
        self.attachments = EventsSponsorshipsAttachmentsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Sponsorship:
        """Retrieve a Single Sponsorship by ID.

        Args:
            id: The ID of the Sponsorship. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response; you don't send the Event ID.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-info
        """
        return self._transport.request(
            "GET", "/v1/events/sponsorships/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[Sponsorship]:
        """Retrieve Sponsorships.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            limit: The most Sponsorships to return (a whole number of 1 or more). Leave it out to return all remaining matching records.
            offset: How many matching Sponsorships to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships
        """
        return Page(self._transport.request(
            "GET", "/v1/events/sponsorships",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset, "hydrate_related_items": hydrate_related_items}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[Sponsorship]:
        """Retrieve Sponsorships. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, hydrate_related_items=hydrate_related_items, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        name: str,
        acquisition_status_id: Union[int, NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        acquire_by_date: Union[str, NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[str, NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        payment_notes: Union[str, NotGiven] = NOT_GIVEN,
        acquired_date: Union[str, NotGiven] = NOT_GIVEN,
        agreement_confirmation_number: Union[str, NotGiven] = NOT_GIVEN,
        organizer_provider: Union[str, NotGiven] = NOT_GIVEN,
        contact_name: Union[str, NotGiven] = NOT_GIVEN,
        contact_email: Union[str, NotGiven] = NOT_GIVEN,
        contact_phone: Union[str, NotGiven] = NOT_GIVEN,
        portal_url: Union[str, NotGiven] = NOT_GIVEN,
        benefits_inclusions: Union[str, NotGiven] = NOT_GIVEN,
        coverage_placement_details: Union[str, NotGiven] = NOT_GIVEN,
        conditions_restrictions: Union[str, NotGiven] = NOT_GIVEN,
        materials_contributions_required: Union[str, NotGiven] = NOT_GIVEN,
        submission_delivery_instructions: Union[str, NotGiven] = NOT_GIVEN,
        key_dates_deadlines: Union[str, NotGiven] = NOT_GIVEN,
        benefits_received_outstanding: Union[str, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> Sponsorship:
        """Add a Sponsorship.

        Args:
            event_id: The id of the Event in your workspace to add the Sponsorship to.
            name: The Sponsorship name, up to 300 characters. It can't be blank.
            acquisition_status_id: Whether the Sponsorship still needs to be acquired. Optional when adding a Sponsorship: omitted, blank or null means Need to Acquire. Choosing Need to Acquire clears the acquisition date and agreement or confirmation number, while keeping financial details.
            notes: Send plain text for notes; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            acquire_by_date: A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status.
            payment_status_id: The Sponsorship's payment status. Omit for N/A; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. Payment status can be recorded for either acquisition status.
            payment_due_date: A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status.
            next_payment_due_date: A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date.
            payment_notes: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            acquired_date: A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the acquisition status is Already Acquired (`acquisition_status_id=2`).
            agreement_confirmation_number: The agreement or confirmation number, up to 200 characters. This applies only to Already Acquired (acquisition_status_id=2); otherwise it is cleared when the acquisition status, date or agreement information is supplied. On PATCH, an omitted or blank value keeps it; null clears it.
            organizer_provider: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            contact_name: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            contact_email: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            contact_phone: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            portal_url: Up to 2000 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            benefits_inclusions: Send plain text for benefits inclusions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            coverage_placement_details: Send plain text for coverage placement details; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            conditions_restrictions: Send plain text for conditions restrictions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            materials_contributions_required: Send plain text for materials contributions required; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            submission_delivery_instructions: Send plain text for submission delivery instructions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            key_dates_deadlines: Send plain text for key dates deadlines; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            benefits_received_outstanding: Send plain text for benefits received outstanding; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships
        """
        return self._transport.request(
            "POST", "/v1/events/sponsorships",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "name": name, "acquisition_status_id": acquisition_status_id, "notes": notes, "acquire_by_date": acquire_by_date, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "acquired_date": acquired_date, "agreement_confirmation_number": agreement_confirmation_number, "organizer_provider": organizer_provider, "contact_name": contact_name, "contact_email": contact_email, "contact_phone": contact_phone, "portal_url": portal_url, "benefits_inclusions": benefits_inclusions, "coverage_placement_details": coverage_placement_details, "conditions_restrictions": conditions_restrictions, "materials_contributions_required": materials_contributions_required, "submission_delivery_instructions": submission_delivery_instructions, "key_dates_deadlines": key_dates_deadlines, "benefits_received_outstanding": benefits_received_outstanding, "cost": cost},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        acquisition_status_id: Union[int, NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        acquire_by_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        acquired_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        agreement_confirmation_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        organizer_provider: Union[Optional[str], NotGiven] = NOT_GIVEN,
        contact_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        contact_email: Union[Optional[str], NotGiven] = NOT_GIVEN,
        contact_phone: Union[Optional[str], NotGiven] = NOT_GIVEN,
        portal_url: Union[Optional[str], NotGiven] = NOT_GIVEN,
        benefits_inclusions: Union[Optional[str], NotGiven] = NOT_GIVEN,
        coverage_placement_details: Union[Optional[str], NotGiven] = NOT_GIVEN,
        conditions_restrictions: Union[Optional[str], NotGiven] = NOT_GIVEN,
        materials_contributions_required: Union[Optional[str], NotGiven] = NOT_GIVEN,
        submission_delivery_instructions: Union[Optional[str], NotGiven] = NOT_GIVEN,
        key_dates_deadlines: Union[Optional[str], NotGiven] = NOT_GIVEN,
        benefits_received_outstanding: Union[Optional[str], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Sponsorship.

        Args:
            id: The ID of the Sponsorship to update. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response.
            name: The Sponsorship name, up to 300 characters. Omit or leave blank to keep the current name. The name can't be cleared.
            acquisition_status_id: Whether the Sponsorship still needs to be acquired. Omit or leave blank to keep it; null is refused. Choosing Need to Acquire clears the acquisition date and agreement or confirmation number, while keeping financial details.
            notes: Send plain text for notes; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            acquire_by_date: A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status.
            payment_status_id: The Sponsorship's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. Payment status can be recorded for either acquisition status.
            payment_due_date: A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status.
            next_payment_due_date: A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date.
            payment_notes: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            acquired_date: A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the acquisition status is Already Acquired (`acquisition_status_id=2`).
            agreement_confirmation_number: The agreement or confirmation number, up to 200 characters. This applies only to Already Acquired (acquisition_status_id=2); otherwise it is cleared when the acquisition status, date or agreement information is supplied. On PATCH, an omitted or blank value keeps it; null clears it.
            organizer_provider: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            contact_name: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            contact_email: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            contact_phone: Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            portal_url: Up to 2000 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status.
            benefits_inclusions: Send plain text for benefits inclusions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            coverage_placement_details: Send plain text for coverage placement details; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            conditions_restrictions: Send plain text for conditions restrictions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            materials_contributions_required: Send plain text for materials contributions required; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            submission_delivery_instructions: Send plain text for submission delivery instructions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            key_dates_deadlines: Send plain text for key dates deadlines; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            benefits_received_outstanding: Send plain text for benefits received outstanding; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#patch-v1-events-sponsorships
        """
        return self._transport.request(
            "PATCH", "/v1/events/sponsorships",
            retry="safe",
            body={"id": id, "name": name, "acquisition_status_id": acquisition_status_id, "notes": notes, "acquire_by_date": acquire_by_date, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "acquired_date": acquired_date, "agreement_confirmation_number": agreement_confirmation_number, "organizer_provider": organizer_provider, "contact_name": contact_name, "contact_email": contact_email, "contact_phone": contact_phone, "portal_url": portal_url, "benefits_inclusions": benefits_inclusions, "coverage_placement_details": coverage_placement_details, "conditions_restrictions": conditions_restrictions, "materials_contributions_required": materials_contributions_required, "submission_delivery_instructions": submission_delivery_instructions, "key_dates_deadlines": key_dates_deadlines, "benefits_received_outstanding": benefits_received_outstanding, "cost": cost, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Sponsorship.

        Args:
            id: The ID of the Sponsorship to delete. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships
        """
        return self._transport.request(
            "DELETE", "/v1/events/sponsorships",
            retry="safe",
            query={"id": id})


class EventsPlaybookActivitiesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.attachments = EventsPlaybookActivitiesAttachmentsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> PlaybookActivity:
        """Retrieve a Single Playbook Activity by ID.

        Args:
            id: The ID of the Playbook activity.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-info
        """
        return self._transport.request(
            "GET", "/v1/events/playbook_activities/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[PlaybookActivity]:
        """Retrieve Playbook Activities.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            filter_by_tagged_user_ids: Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
            filter_by_tagged_user_ids_match_type: How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
            limit: The most records to return, as a positive whole number. Omit for all remaining records.
            offset: How many records to skip: a whole number of 0 or more; 0 by default.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities
        """
        return Page(self._transport.request(
            "GET", "/v1/events/playbook_activities",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_tagged_user_ids": filter_by_tagged_user_ids, "filter_by_tagged_user_ids_match_type": filter_by_tagged_user_ids_match_type, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[PlaybookActivity]:
        """Retrieve Playbook Activities. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            filter_by_tagged_user_ids: Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
            filter_by_tagged_user_ids_match_type: How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, filter_by_tagged_user_ids=filter_by_tagged_user_ids, filter_by_tagged_user_ids_match_type=filter_by_tagged_user_ids_match_type, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        title: str,
        day_type_id: int,
        day_number: float,
        description: Union[str, NotGiven] = NOT_GIVEN,
        location: Union[str, NotGiven] = NOT_GIVEN,
        timezone: Union[str, NotGiven] = NOT_GIVEN,
        activity_type_id: Union[int, NotGiven] = NOT_GIVEN,
        activity_status_id: Union[int, NotGiven] = NOT_GIVEN,
        our_role_id: Union[int, NotGiven] = NOT_GIVEN,
        is_all_day: Union[bool, NotGiven] = NOT_GIVEN,
        start_time: Union[str, NotGiven] = NOT_GIVEN,
        end_time: Union[str, NotGiven] = NOT_GIVEN,
        booth_operations: Union[Optional[EventsPlaybookActivitiesBoothOperationsInput], NotGiven] = NOT_GIVEN,
        meeting: Union[Optional[EventsPlaybookActivitiesMeetingInput], NotGiven] = NOT_GIVEN,
        presentation: Union[Optional[EventsPlaybookActivitiesPresentationInput], NotGiven] = NOT_GIVEN,
        networking: Union[Optional[EventsPlaybookActivitiesNetworkingInput], NotGiven] = NOT_GIVEN,
        meal_break: Union[Optional[EventsPlaybookActivitiesMealBreakInput], NotGiven] = NOT_GIVEN,
        registration: Union[Optional[EventsPlaybookActivitiesRegistrationInput], NotGiven] = NOT_GIVEN,
        special_event: Union[Optional[EventsPlaybookActivitiesSpecialEventInput], NotGiven] = NOT_GIVEN,
        planning: Union[Optional[EventsPlaybookActivitiesPlanningInput], NotGiven] = NOT_GIVEN,
        tagged_user_ids: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        notify_tagged_users: Union[bool, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> PlaybookActivity:
        """Add a Playbook Activity.

        Args:
            event_id: The ID of the Event in your workspace.
            title: A short title for the scheduled activity, up to 500 characters. This is required on create and cannot be cleared.
            day_type_id: Where the scheduled day falls relative to the Event. Required when adding an activity; combine it with day_number and choose a day currently available in the Event's Playbook. All Pages is a display choice and cannot be saved.
            day_number: The positive day number within the selected day type. New activities and day changes must use a day available in this event's Playbook. An existing activity may keep its own older unresolved day while you edit other fields.
            description: Accepts plain text; line breaks are retained. The saved text and its representation in the ExhibitDay editor must each fit within 30,000 characters, including formatting and encoded characters. Older text over the limit may be kept or shortened, but cannot grow.
            location: The activity location, up to 200 characters.
            timezone: The time-zone label displayed beside the activity's times, up to 20 characters. This does not convert the clock readings. All-day activities clear this label.
            activity_type_id: Use an id from GET /v1/references/playbook_activity_types. The default on create is General — Other (1).
            activity_status_id: Whether the activity is Confirmed (1), Tentative (2) or Canceled (3). The default on create is Confirmed. This is independent of proposal, registration and payment statuses.
            our_role_id: Your team's role in the activity. The available choices depend on the activity type. Omit to use that type's default. A supplied role that does not apply, including null, becomes the type's default; types with no role store no role.
            is_all_day: Use true for an all-day activity, or false for a specific start and end time. The default on create is true. All-day activities have no start time, end time or time zone.
            start_time: A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity.
            end_time: A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity.
            booth_operations: The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            meeting: The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            presentation: The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            networking: The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            meal_break: The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            registration: The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            special_event: The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            planning: The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            tagged_user_ids: The full list of people tagged in this activity, as an array of unique user IDs from your workspace's active users and resources. Omit it to keep the current people; null or [] removes all tags. Existing tags keep their notification state.
            notify_tagged_users: Whether newly tagged people may receive the usual assignment email. Omit this option or leave it blank for true. Send false to suppress the new notifications from this request. Existing tags keep their notification state; this option does not resend or cancel earlier notifications.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activities
        """
        return self._transport.request(
            "POST", "/v1/events/playbook_activities",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "title": title, "day_type_id": day_type_id, "day_number": day_number, "description": description, "location": location, "timezone": timezone, "activity_type_id": activity_type_id, "activity_status_id": activity_status_id, "our_role_id": our_role_id, "is_all_day": is_all_day, "start_time": start_time, "end_time": end_time, "booth_operations": booth_operations, "meeting": meeting, "presentation": presentation, "networking": networking, "meal_break": meal_break, "registration": registration, "special_event": special_event, "planning": planning, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        title: Union[str, NotGiven] = NOT_GIVEN,
        description: Union[Optional[str], NotGiven] = NOT_GIVEN,
        location: Union[Optional[str], NotGiven] = NOT_GIVEN,
        timezone: Union[Optional[str], NotGiven] = NOT_GIVEN,
        activity_type_id: Union[int, NotGiven] = NOT_GIVEN,
        activity_status_id: Union[int, NotGiven] = NOT_GIVEN,
        our_role_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        day_type_id: Union[int, NotGiven] = NOT_GIVEN,
        day_number: Union[float, NotGiven] = NOT_GIVEN,
        is_all_day: Union[bool, NotGiven] = NOT_GIVEN,
        start_time: Union[Optional[str], NotGiven] = NOT_GIVEN,
        end_time: Union[Optional[str], NotGiven] = NOT_GIVEN,
        booth_operations: Union[Optional[EventsPlaybookActivitiesBoothOperationsInput], NotGiven] = NOT_GIVEN,
        meeting: Union[Optional[EventsPlaybookActivitiesMeetingInput], NotGiven] = NOT_GIVEN,
        presentation: Union[Optional[EventsPlaybookActivitiesPresentationInput], NotGiven] = NOT_GIVEN,
        networking: Union[Optional[EventsPlaybookActivitiesNetworkingInput], NotGiven] = NOT_GIVEN,
        meal_break: Union[Optional[EventsPlaybookActivitiesMealBreakInput], NotGiven] = NOT_GIVEN,
        registration: Union[Optional[EventsPlaybookActivitiesRegistrationInput], NotGiven] = NOT_GIVEN,
        special_event: Union[Optional[EventsPlaybookActivitiesSpecialEventInput], NotGiven] = NOT_GIVEN,
        planning: Union[Optional[EventsPlaybookActivitiesPlanningInput], NotGiven] = NOT_GIVEN,
        tagged_user_ids: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        notify_tagged_users: Union[bool, NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Playbook Activity.

        Args:
            id: The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response.
            title: A short title for the scheduled activity, up to 500 characters. This is required on create and cannot be cleared.
            description: Accepts plain text; line breaks are retained. The saved text and its representation in the ExhibitDay editor must each fit within 30,000 characters, including formatting and encoded characters. Older text over the limit may be kept or shortened, but cannot grow.
            location: The activity location, up to 200 characters.
            timezone: The time-zone label displayed beside the activity's times, up to 20 characters. This does not convert the clock readings. All-day activities clear this label.
            activity_type_id: Use an id from GET /v1/references/playbook_activity_types. The default on create is General — Other (1).
            activity_status_id: Whether the activity is Confirmed (1), Tentative (2) or Canceled (3). The default on create is Confirmed. This is independent of proposal, registration and payment statuses.
            our_role_id: Your team's role in the activity. The available choices depend on the activity type. Omit or leave blank to keep it unless the activity type changes. A supplied role that does not apply, including null, becomes the type's default; types with no role store no role.
            day_type_id: Where the scheduled day falls relative to the Event. Combine it with day_number and choose a day currently available in the Event's Playbook. Omit or leave blank to keep it; null cannot clear it. An unchanged older unresolved day may remain while editing other fields. All Pages is a display choice and cannot be saved.
            day_number: The positive day number within the selected day type. New activities and day changes must use a day available in this event's Playbook. An existing activity may keep its own older unresolved day while you edit other fields.
            is_all_day: Use true for an all-day activity, or false for a specific start and end time. The default on create is true. All-day activities have no start time, end time or time zone.
            start_time: A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity.
            end_time: A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity.
            booth_operations: The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            meeting: The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            presentation: The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            networking: The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            meal_break: The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            registration: The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            special_event: The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            planning: The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text.
            tagged_user_ids: The full list of people tagged in this activity, as an array of unique user IDs from your workspace's active users and resources. Omit it to keep the current people; null or [] removes all tags. Existing tags keep their notification state.
            notify_tagged_users: Whether newly tagged people may receive the usual assignment email. Omit this option or leave it blank for true. Send false to suppress the new notifications from this request. Existing tags keep their notification state; this option does not resend or cancel earlier notifications.
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activities
        """
        return self._transport.request(
            "PATCH", "/v1/events/playbook_activities",
            retry="not_safe",
            body={"id": id, "title": title, "description": description, "location": location, "timezone": timezone, "activity_type_id": activity_type_id, "activity_status_id": activity_status_id, "our_role_id": our_role_id, "day_type_id": day_type_id, "day_number": day_number, "is_all_day": is_all_day, "start_time": start_time, "end_time": end_time, "booth_operations": booth_operations, "meeting": meeting, "presentation": presentation, "networking": networking, "meal_break": meal_break, "registration": registration, "special_event": special_event, "planning": planning, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Playbook Activity.

        Args:
            id: The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activities
        """
        return self._transport.request(
            "DELETE", "/v1/events/playbook_activities",
            retry="safe",
            query={"id": id})


class EventsPlaybookActivityCostsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.invoice = EventsPlaybookActivityCostsInvoiceResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> PlaybookActivityCost:
        """Retrieve a Single Playbook Cost by ID.

        Args:
            id: The ID of the Playbook cost.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs-info
        """
        return self._transport.request(
            "GET", "/v1/events/playbook_activity_costs/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        filter_by_event_id: int,
        *,
        filter_by_playbook_activity_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[PlaybookActivityCost]:
        """Retrieve Playbook Costs.

        Args:
            filter_by_event_id: The ID of the Event whose Playbook costs to list. Every cost of every activity in that Event is returned unless filter_by_playbook_activity_id is also sent.
            filter_by_playbook_activity_id: Optional: only list the costs of this Playbook activity in that Event.
            limit: The most records to return, as a positive whole number. Omit for all remaining records.
            offset: How many records to skip: a whole number of 0 or more; 0 by default.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs
        """
        return Page(self._transport.request(
            "GET", "/v1/events/playbook_activity_costs",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_playbook_activity_id": filter_by_playbook_activity_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        filter_by_event_id: int,
        *,
        filter_by_playbook_activity_id: Union[int, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[PlaybookActivityCost]:
        """Retrieve Playbook Costs. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: The ID of the Event whose Playbook costs to list. Every cost of every activity in that Event is returned unless filter_by_playbook_activity_id is also sent.
            filter_by_playbook_activity_id: Optional: only list the costs of this Playbook activity in that Event.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs
        """
        return pages(lambda offset: self.list(filter_by_event_id, filter_by_playbook_activity_id=filter_by_playbook_activity_id, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        playbook_activity_id: int,
        description: str,
        vendor_payee: Union[str, NotGiven] = NOT_GIVEN,
        reference_number: Union[str, NotGiven] = NOT_GIVEN,
        expense_date: Union[str, NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[str, NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        payment_notes: Union[str, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> PlaybookActivityCost:
        """Add a Playbook Cost.

        Args:
            playbook_activity_id: The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response.
            description: A description for this cost, up to 400 characters. This is required on create and cannot be cleared.
            vendor_payee: Vendor Payee, up to 200 characters.
            reference_number: Reference Number, up to 200 characters.
            expense_date: A calendar date in YYYY-MM-DD format, without a time or time zone.
            notes: Plain-text Notes, up to 80,000 characters as saved, including formatting and encoded characters. Line breaks are retained. An over-limit value is refused, never shortened. On PATCH, an omitted or blank value keeps the current Notes; null clears them.
            payment_status_id: The cost's payment status. Omit or send null for N/A. This does not change the recorded amount or attach an invoice.
            payment_due_date: A calendar date in YYYY-MM-DD format, without a time or time zone.
            next_payment_due_date: A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date.
            payment_notes: Payment Notes, up to 200 characters.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activity_costs
        """
        return self._transport.request(
            "POST", "/v1/events/playbook_activity_costs",
            retry="safe_with_idempotency_key",
            body={"playbook_activity_id": playbook_activity_id, "description": description, "vendor_payee": vendor_payee, "reference_number": reference_number, "expense_date": expense_date, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "cost": cost},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        description: Union[str, NotGiven] = NOT_GIVEN,
        vendor_payee: Union[Optional[str], NotGiven] = NOT_GIVEN,
        reference_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        expense_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Optional[str], NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Playbook Cost.

        Args:
            id: The ID of the cost in that activity. Use its ID from the cost list, Info or Create response; this is not an invoice or cost-allocation ID.
            description: A description for this cost, up to 400 characters. This is required on create and cannot be cleared.
            vendor_payee: Vendor Payee, up to 200 characters.
            reference_number: Reference Number, up to 200 characters.
            expense_date: A calendar date in YYYY-MM-DD format, without a time or time zone.
            notes: Plain-text Notes, up to 80,000 characters as saved, including formatting and encoded characters. Line breaks are retained. An over-limit value is refused, never shortened. On PATCH, an omitted or blank value keeps the current Notes; null clears them.
            payment_status_id: The cost's payment status. Omit or leave blank to keep it; null cannot clear it. This does not change the recorded amount or attach an invoice.
            payment_due_date: A calendar date in YYYY-MM-DD format, without a time or time zone.
            next_payment_due_date: A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date.
            payment_notes: Payment Notes, up to 200 characters.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activity_costs
        """
        return self._transport.request(
            "PATCH", "/v1/events/playbook_activity_costs",
            retry="safe",
            body={"id": id, "description": description, "vendor_payee": vendor_payee, "reference_number": reference_number, "expense_date": expense_date, "notes": notes, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "cost": cost, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Playbook Cost.

        Args:
            id: The ID of the cost in that activity. Use its ID from the cost list, Info or Create response; this is not an invoice or cost-allocation ID.

        https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activity_costs
        """
        return self._transport.request(
            "DELETE", "/v1/events/playbook_activity_costs",
            retry="safe",
            query={"id": id})


class EventsMiscExpensesCreditsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.invoice = EventsMiscExpensesCreditsInvoiceResource(transport)
        self.attachments = EventsMiscExpensesCreditsAttachmentsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> EventMiscExpenseCredit:
        """Retrieve a Single Misc. Expense / Credit by ID.

        Args:
            id: Id of the specific event miscellaneous expense/credit that you would like to retrieve.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-info
        """
        return self._transport.request(
            "GET", "/v1/events/misc_expenses_credits/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[EventMiscExpenseCredit]:
        """Retrieve Misc. Expenses & Credits.

        Args:
            filter_by_event_id: Only include miscellaneous expenses/credits for a given event.
            filter_by_integration_metadata_field_1: Only include event miscellaneous expenses/credits that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_2: Only include event miscellaneous expenses/credits that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_3: Only include event miscellaneous expenses/credits that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_4: Only include event miscellaneous expenses/credits that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_5: Only include event miscellaneous expenses/credits that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include miscellaneous expenses/credits that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give event_misc_expense_credit_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
            limit: The most miscellaneous expenses/credits to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching miscellaneous expense/credit and has_more is true while more pages follow (the X-Total-Count header carries the total too).
            offset: How many miscellaneous expenses/credits to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of miscellaneous expenses/credits you received to $offset.
            filter_by_tagged_user_ids: Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
            filter_by_tagged_user_ids_match_type: How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.

        https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits
        """
        return Page(self._transport.request(
            "GET", "/v1/events/misc_expenses_credits",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset, "filter_by_tagged_user_ids": filter_by_tagged_user_ids, "filter_by_tagged_user_ids_match_type": filter_by_tagged_user_ids_match_type, "hydrate_related_items": hydrate_related_items}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_tagged_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[EventMiscExpenseCredit]:
        """Retrieve Misc. Expenses & Credits. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Only include miscellaneous expenses/credits for a given event.
            filter_by_integration_metadata_field_1: Only include event miscellaneous expenses/credits that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_2: Only include event miscellaneous expenses/credits that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_3: Only include event miscellaneous expenses/credits that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_4: Only include event miscellaneous expenses/credits that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_5: Only include event miscellaneous expenses/credits that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include miscellaneous expenses/credits that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give event_misc_expense_credit_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
            filter_by_tagged_user_ids: Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse.
            filter_by_tagged_user_ids_match_type: How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, filter_by_last_update_timestamp_greater_than_or_equal_to=filter_by_last_update_timestamp_greater_than_or_equal_to, filter_by_tagged_user_ids=filter_by_tagged_user_ids, filter_by_tagged_user_ids_match_type=filter_by_tagged_user_ids_match_type, hydrate_related_items=hydrate_related_items, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        description: str,
        is_credit: Union[bool, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[int, NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Date, NotGiven] = NOT_GIVEN,
        payment_notes: Union[str, NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        expense_date: Union[Date, NotGiven] = NOT_GIVEN,
        vendor_payee: Union[str, NotGiven] = NOT_GIVEN,
        reference_number: Union[str, NotGiven] = NOT_GIVEN,
        tagged_user_ids: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        notify_tagged_users: Union[bool, NotGiven] = NOT_GIVEN,
        expected_credit_date: Union[Date, NotGiven] = NOT_GIVEN,
        credit_status_id: Union[int, NotGiven] = NOT_GIVEN,
        credit_notes: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> EventMiscExpenseCredit:
        """Add a Misc. Expense / Credit.

        Args:
            event_id: The id of the event you would like to add the miscellaneous expense/credit to.
            description: A short description of the miscellaneous expense or credit, up to 400 characters. A longer description is refused, and the entry isn't added.
            is_credit: The is_credit flag indicates whether or not the miscellaneous expense/credit you’re adding is a credit. For example, if you’re adding a partial credit the event organizer issued for a booth service, set the is_credit flag to true. Use true or false. If omitted or blank, the default is false.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            payment_status_id: The Payment Status Id for the miscellaneous expense/credit. Note: Payment status only applies to miscellaneous expenses. If you pass in a payment_status_id for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
            payment_due_date: Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
            next_payment_due_date: The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error.
            payment_notes: Notes about the payment for the expense. Note: Payment notes only apply to miscellaneous expenses. If you pass in a payment_notes for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
            notes: Notes about the miscellaneous expense/credit. Only accepts plain text. Any html tags in the value you pass in will be stripped. New line characters will get replaced with a <br/> tag, and the text is stored HTML-encoded, so it is returned as HTML (a < b comes back as a &lt; b).
            expense_date: The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date).
            vendor_payee: Who was paid, up to 200 characters. On a credit this is who the credit is from (the website shows it as Credit From). Line breaks become spaces. A longer value is refused.
            reference_number: A reference such as an invoice, order or receipt number, up to 200 characters. A longer value is refused.
            tagged_user_ids: The full list of people tagged on this expense or credit, as a JSON array of unique user or Resource IDs from your workspace's active users and Resources. Omit it to tag nobody. Existing tags keep their notification state.
            notify_tagged_users: Whether people newly tagged by this request receive the usual tagging email, subject to their email settings. True when omitted or blank. False suppresses the email only for tags added by this request; existing tags are unchanged. This option is not stored on the record. JSON null is refused.
            expected_credit_date: Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning.
            credit_status_id: Credits only: the credit status. One of 1 (Not Credited Yet), 2 (Partially Credited), 3 (Credited in Full). Sent for an expense, it is ignored with a warning.
            credit_notes: Credits only: notes about the credit, up to 200 characters. Line breaks become spaces. A longer value is refused. Sent for an expense, it is ignored with a warning.
            integration_metadata_field_1: The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            integration_metadata_field_2: The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            integration_metadata_field_3: The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            integration_metadata_field_4: The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            integration_metadata_field_5: The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits
        """
        return self._transport.request(
            "POST", "/v1/events/misc_expenses_credits",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "description": description, "is_credit": is_credit, "cost": cost, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "notes": notes, "expense_date": expense_date, "vendor_payee": vendor_payee, "reference_number": reference_number, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "expected_credit_date": expected_credit_date, "credit_status_id": credit_status_id, "credit_notes": credit_notes, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        description: Union[str, NotGiven] = NOT_GIVEN,
        is_credit: Union[bool, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        payment_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        expense_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        vendor_payee: Union[Optional[str], NotGiven] = NOT_GIVEN,
        reference_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        tagged_user_ids: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        notify_tagged_users: Union[bool, NotGiven] = NOT_GIVEN,
        expected_credit_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        credit_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        credit_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_1: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_2: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_3: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_4: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_5: Union[Optional[str], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Misc. Expense / Credit.

        Args:
            id: The id of the event miscellaneous expense/credit you would like to update.
            description: A short description of the miscellaneous expense or credit, up to 400 characters. A longer description is refused, and nothing is changed. If a saved description is already over the limit, an update can keep or shorten it but can't make it longer.
            is_credit: Whether this record is a credit. Use true or false. Blank leaves the current type unchanged. An actual expense/credit conversion clears financial details belonging to the previous type while preserving amount, allocations, description and other applicable fields.
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            payment_status_id: The Payment Status Id for the miscellaneous expense/credit. Note: Payment status only applies to miscellaneous expenses. If you pass in a payment_status_id for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
            payment_due_date: Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
            next_payment_due_date: The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error.
            payment_notes: Notes about the payment for the expense. Note: Payment notes only apply to miscellaneous expenses. If you pass in a payment_notes for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so.
            notes: Notes about the miscellaneous expense/credit. Only accepts plain text. Any html tags in the value you pass in will be stripped. New line characters will get replaced with a <br/> tag, and the text is stored HTML-encoded, so it is returned as HTML (a < b comes back as a &lt; b).
            expense_date: The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date). An empty value leaves it unchanged; null clears it.
            vendor_payee: Who was paid, up to 200 characters. On a credit this is who the credit is from (the website shows it as Credit From). Line breaks become spaces. A longer value is refused. An empty value leaves it unchanged; null clears it.
            reference_number: A reference such as an invoice, order or receipt number, up to 200 characters. A longer value is refused. An empty value leaves it unchanged; null clears it.
            tagged_user_ids: The full list of people tagged on this expense or credit, as a JSON array of unique user or Resource IDs from your workspace's active users and Resources. Omit it (or send an empty value) to keep the current people; null or [] removes all tags. Existing tags keep their notification state.
            notify_tagged_users: Whether people newly tagged by this request receive the usual tagging email, subject to their email settings. True when omitted or blank. False suppresses the email only for tags added by this request; existing tags are unchanged. This option is not stored on the record. JSON null is refused.
            expected_credit_date: Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it.
            credit_status_id: Credits only: the credit status. One of 1 (Not Credited Yet), 2 (Partially Credited), 3 (Credited in Full). Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it.
            credit_notes: Credits only: notes about the credit, up to 200 characters. Line breaks become spaces. A longer value is refused. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it.
            integration_metadata_field_1: The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            integration_metadata_field_2: The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            integration_metadata_field_3: The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            integration_metadata_field_4: The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            integration_metadata_field_5: The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with).
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=100#patch-v1-events-misc_expenses_credits
        """
        return self._transport.request(
            "PATCH", "/v1/events/misc_expenses_credits",
            retry="safe",
            body={"id": id, "description": description, "is_credit": is_credit, "cost": cost, "payment_status_id": payment_status_id, "payment_due_date": payment_due_date, "next_payment_due_date": next_payment_due_date, "payment_notes": payment_notes, "notes": notes, "expense_date": expense_date, "vendor_payee": vendor_payee, "reference_number": reference_number, "tagged_user_ids": tagged_user_ids, "notify_tagged_users": notify_tagged_users, "expected_credit_date": expected_credit_date, "credit_status_id": credit_status_id, "credit_notes": credit_notes, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Misc. Expense / Credit.

        Args:
            id: The id of the event miscellaneous expense/credit you would like to delete.

        https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits
        """
        return self._transport.request(
            "DELETE", "/v1/events/misc_expenses_credits",
            retry="safe",
            query={"id": id})


class EventsObjectivesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> ObjectiveEntry:
        """Retrieve a Single Event Objective by ID.

        Args:
            id: The ID of the Event Objective.
            include_record_revision: Whether to include a record_revision for a later update.

        https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives-info
        """
        return self._transport.request(
            "GET", "/v1/events/objectives/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ObjectiveEntry]:
        """Retrieve Event Objectives.

        Args:
            filter_by_event_id: Only include Objectives from this Event.
            limit: The most Objectives to return.
            offset: The number of Objectives to skip.

        https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives
        """
        return Page(self._transport.request(
            "GET", "/v1/events/objectives",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[ObjectiveEntry]:
        """Retrieve Event Objectives. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Only include Objectives from this Event.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        objective_type_id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        importance_id: Union[int, NotGiven] = NOT_GIVEN,
        achievement_rating: Union[Optional[float], NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> ObjectiveEntry:
        """Add an Event Objective.

        Args:
            event_id: The ID of the Event.
            objective_type_id: The type of Objective to add.
            name: The name of an Other Objective.
            importance_id: How important this Objective is. Omit or send null for Medium. Choose an importance currently available in the workspace.
            achievement_rating: How well this Objective was achieved.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#post-v1-events-objectives
        """
        return self._transport.request(
            "POST", "/v1/events/objectives",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "objective_type_id": objective_type_id, "name": name, "importance_id": importance_id, "achievement_rating": achievement_rating},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        importance_id: Union[int, NotGiven] = NOT_GIVEN,
        achievement_rating: Union[Optional[float], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update an Event Objective.

        Args:
            id: The ID of the Event Objective.
            importance_id: How important this Objective is. Omit or leave blank to keep it; null cannot clear it. Choose an importance currently available in the workspace.
            achievement_rating: How well this Objective was achieved.
            expected_revision: The record_revision from a previous read of this Objective.

        https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#patch-v1-events-objectives
        """
        return self._transport.request(
            "PATCH", "/v1/events/objectives",
            retry="safe",
            body={"id": id, "importance_id": importance_id, "achievement_rating": achievement_rating, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete an Event Objective.

        Args:
            id: The ID of the Event Objective.

        https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#delete-v1-events-objectives
        """
        return self._transport.request(
            "DELETE", "/v1/events/objectives",
            retry="safe",
            query={"id": id})


class EventsLogsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        event_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceLog]:
        """Retrieve an Event's Logs.

        Args:
            event_id: The ID of the Event whose activity history you want to retrieve.
            limit: The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries.
            offset: How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            filter_by_actor_user_id: Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
            filter_by_log_entry_contains_text: Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
            filter_by_create_timestamp_greater_than_or_equal_to: Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
            filter_by_create_timestamp_smaller_than_or_equal_to: Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
            filter_by_event_id: Only include entries filed under this Event id in your workspace history.
            filter_by_event_tab_id: Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.

        https://api.exhibitday.com/Help/V1?epf=1&topic=logs#get-v1-events-logs
        """
        return Page(self._transport.request(
            "GET", "/v1/events/logs",
            retry="safe",
            query={"event_id": event_id, "$limit": limit, "$offset": offset, "$result_sort": result_sort, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type}))

    def list_all(
        self,
        event_id: int,
        *,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceLog]:
        """Retrieve an Event's Logs. Reads every page for you, one page at a time as you loop.

        Args:
            event_id: The ID of the Event whose activity history you want to retrieve.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            filter_by_actor_user_id: Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
            filter_by_log_entry_contains_text: Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
            filter_by_create_timestamp_greater_than_or_equal_to: Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
            filter_by_create_timestamp_smaller_than_or_equal_to: Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
            filter_by_event_id: Only include entries filed under this Event id in your workspace history.
            filter_by_event_tab_id: Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=logs#get-v1-events-logs
        """
        return pages(lambda offset: self.list(event_id, result_sort=result_sort, filter_by_actor_user_id=filter_by_actor_user_id, filter_by_log_entry_contains_text=filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to=filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to=filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id=filter_by_event_id, filter_by_event_tab_id=filter_by_event_tab_id, filter_by_context_type=filter_by_context_type, limit=page_size, offset=offset), 0)


class TasksSectionsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> TaskSectionDetail:
        """Retrieve a Single Task Section by ID.

        Args:
            id: The section ID from Task Sections, its Info response or the Create response. Its Event is determined from that section; do not send another Event ID.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections-info
        """
        return self._transport.request(
            "GET", "/v1/tasks/sections/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[TaskSectionDetail]:
        """Retrieve Task Sections.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            limit: The most sections to return, as a positive whole number. Leave this out for all remaining sections.
            offset: How many sections to skip: 0 or more, with 0 as the default.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections
        """
        return Page(self._transport.request(
            "GET", "/v1/tasks/sections",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[TaskSectionDetail]:
        """Retrieve Task Sections. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        event_id: int,
        name: str,
        idempotency_key: Optional[str] = None,
    ) -> TaskSectionDetail:
        """Add a Task Section.

        Args:
            event_id: The existing Event in your workspace whose task sections you want to use.
            name: The section name, up to 100 UTF-16 characters. It can't be blank. Uncategorized and its reserved variants represent tasks without a saved section. Duplicate section names are allowed.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-sections
        """
        return self._transport.request(
            "POST", "/v1/tasks/sections",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "name": name},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Task Section.

        Args:
            id: The ID of the Task Section you want to update.
            name: The new name, such as High Priority or In Progress. Omit it to keep the current name.
            expected_revision: The `record_revision` returned when you last retrieved this Task Section. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=2#patch-v1-tasks-sections
        """
        return self._transport.request(
            "PATCH", "/v1/tasks/sections",
            retry="safe",
            body={"id": id, "name": name, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
        *,
        keep_tasks: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Delete a Task Section.

        Args:
            id: The section ID from Task Sections, its Info response or the Create response. Its Event is determined from that section; do not send another Event ID.
            keep_tasks: Omit this option, leave it blank, or send true to keep this section's tasks and move them to Uncategorized after its current tasks. Send false only to permanently delete the section's tasks, comments, attachments and related-item links. This does not send assignment emails. JSON null is refused.

        https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks-sections
        """
        return self._transport.request(
            "DELETE", "/v1/tasks/sections",
            retry="not_safe",
            query={"id": id, "keep_tasks": keep_tasks})


class TasksAttachmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        task_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[ScopedAttachment]:
        """Retrieve Task General File Attachments.

        Args:
            task_id: The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response.
            limit: The most File Attachments to return.
            offset: The number of matching File Attachments to skip.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments
        """
        return Page(self._transport.request(
            "GET", "/v1/tasks/attachments",
            retry="safe",
            query={"task_id": task_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        task_id: int,
        *,
        page_size: int = 100,
    ) -> Iterator[ScopedAttachment]:
        """Retrieve Task General File Attachments. Reads every page for you, one page at a time as you loop.

        Args:
            task_id: The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments
        """
        return pages(lambda offset: self.list(task_id, limit=page_size, offset=offset), 0)

    def upload(
        self,
        *,
        task_id: int,
        file: Union[FileInput, Sequence[FileInput]],
        idempotency_key: Optional[str] = None,
    ) -> Page[ScopedAttachment]:
        """Add Task General File Attachments.

        Args:
            task_id: The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response.
            file: The File Attachments to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-attachments
        """
        return Page(self._transport.request(
            "POST", "/v1/tasks/attachments",
            retry="safe_with_idempotency_key",
            form={"task_id": task_id, "file": file},
            idempotency_key=idempotency_key))

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Remove a Task General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks-attachments
        """
        return self._transport.request(
            "DELETE", "/v1/tasks/attachments",
            retry="safe",
            query={"id": id})

    def download(
        self,
        id: int,
    ) -> DownloadedFile:
        """Download a Task General File Attachment.

        Args:
            id: The ID of the File Attachment.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments-download
        """
        return self._transport.request(
            "GET", "/v1/tasks/attachments/download",
            retry="safe",
            query={"id": id},
            binary=True)


class TasksCommentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> TaskComment:
        """Retrieve a Single Task Comment by ID.

        Args:
            id: Id of the specific task comment that you would like to retrieve.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments-info
        """
        return self._transport.request(
            "GET", "/v1/tasks/comments/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_task_id: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_task: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_commenter_user_id: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[TaskComment]:
        """Retrieve Task Comments.

        Args:
            filter_by_event_id: Only include task comments for tasks from this given event.
            filter_by_task_id: Only include task comments for this specific task.
            hydrate_task: Set to `true` to include the Task object with each comment. This increases response size and can slow the request.
            filter_by_commenter_user_id: Only include the comments made by this user. Use the user's id from /v1/references/users_and_resources.
            result_sort: Sorts comments by when they were created or last updated. Omit, or use an unrecognized value, to group comments by Task in the Retrieve Tasks order, oldest first within each Task.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include task comments that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give comment_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
            limit: The most task comments to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task comment and has_more is true while more pages follow (the X-Total-Count header carries the total too).
            offset: How many task comments to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of task comments you received to $offset.

        https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments
        """
        return Page(self._transport.request(
            "GET", "/v1/tasks/comments",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_task_id": filter_by_task_id, "hydrate_task": hydrate_task, "filter_by_commenter_user_id": filter_by_commenter_user_id, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_task_id: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_task: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_commenter_user_id: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[TaskComment]:
        """Retrieve Task Comments. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Only include task comments for tasks from this given event.
            filter_by_task_id: Only include task comments for this specific task.
            hydrate_task: Set to `true` to include the Task object with each comment. This increases response size and can slow the request.
            filter_by_commenter_user_id: Only include the comments made by this user. Use the user's id from /v1/references/users_and_resources.
            result_sort: Sorts comments by when they were created or last updated. Omit, or use an unrecognized value, to group comments by Task in the Retrieve Tasks order, oldest first within each Task.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include task comments that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give comment_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, filter_by_task_id=filter_by_task_id, hydrate_task=hydrate_task, filter_by_commenter_user_id=filter_by_commenter_user_id, result_sort=result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to=filter_by_last_update_timestamp_greater_than_or_equal_to, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        task_id: int,
        comment: str,
        idempotency_key: Optional[str] = None,
    ) -> TaskComment:
        """Add a Comment to a Task.

        Args:
            task_id: The id of the task you would like to add the comment to.
            comment: The text of the comment you would like to add. Only accepts plain text. Any HTML tags will be stripped. Newline characters are displayed as line breaks in ExhibitDay and remain newline characters in API responses. Accepts up to 15,000 characters (some symbols count as two characters).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=2&topic=comments#post-v1-tasks-comments
        """
        return self._transport.request(
            "POST", "/v1/tasks/comments",
            retry="safe_with_idempotency_key",
            body={"task_id": task_id, "comment": comment},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        comment: str,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Task Comment.

        Args:
            id: The Id of the task comment you would like to update.
            comment: The text that will replace the existing comment, including any formatting previously applied in ExhibitDay. Only accepts plain text. Any HTML tags will be stripped. Newline characters are displayed as line breaks in ExhibitDay and remain newline characters in API responses.
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=2&topic=comments#patch-v1-tasks-comments
        """
        return self._transport.request(
            "PATCH", "/v1/tasks/comments",
            retry="not_safe",
            body={"id": id, "comment": comment, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Task Comment.

        Args:
            id: The Id of the task comment you would like to delete.

        https://api.exhibitday.com/Help/V1?epf=2&topic=comments#delete-v1-tasks-comments
        """
        return self._transport.request(
            "DELETE", "/v1/tasks/comments",
            retry="safe",
            query={"id": id})


class TasksHistoryResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        task_id: int,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceLog]:
        """Retrieve a Task's Logs.

        Args:
            task_id: The ID of the Task whose history you want to retrieve. Use an ID from GET /v1/tasks.
            limit: The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries.
            offset: How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            filter_by_actor_user_id: Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
            filter_by_log_entry_contains_text: Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
            filter_by_create_timestamp_greater_than_or_equal_to: Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
            filter_by_create_timestamp_smaller_than_or_equal_to: Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
            filter_by_event_id: Only include entries recorded under this Event ID. Useful when the Task has moved between Events.
            filter_by_event_tab_id: Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.

        https://api.exhibitday.com/Help/V1?epf=2&topic=logs#get-v1-tasks-history
        """
        return Page(self._transport.request(
            "GET", "/v1/tasks/history",
            retry="safe",
            query={"task_id": task_id, "$limit": limit, "$offset": offset, "$result_sort": result_sort, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id}))

    def list_all(
        self,
        task_id: int,
        *,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceLog]:
        """Retrieve a Task's Logs. Reads every page for you, one page at a time as you loop.

        Args:
            task_id: The ID of the Task whose history you want to retrieve. Use an ID from GET /v1/tasks.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            filter_by_actor_user_id: Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
            filter_by_log_entry_contains_text: Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
            filter_by_create_timestamp_greater_than_or_equal_to: Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
            filter_by_create_timestamp_smaller_than_or_equal_to: Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
            filter_by_event_id: Only include entries recorded under this Event ID. Useful when the Task has moved between Events.
            filter_by_event_tab_id: Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=2&topic=logs#get-v1-tasks-history
        """
        return pages(lambda offset: self.list(task_id, result_sort=result_sort, filter_by_actor_user_id=filter_by_actor_user_id, filter_by_log_entry_contains_text=filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to=filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to=filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id=filter_by_event_id, filter_by_event_tab_id=filter_by_event_tab_id, limit=page_size, offset=offset), 0)


class AssetsCustomFieldFilesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        asset_id: int,
        field_name: str,
    ) -> CustomFieldFileAttachment:
        """Retrieve an Asset Custom File Attachment.

        Args:
            asset_id: The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
            field_name: The custom File field to retrieve or change.

        https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-custom_fields-file_attachment
        """
        return self._transport.request(
            "GET", "/v1/assets/custom_fields/file_attachment",
            retry="safe",
            query={"asset_id": asset_id, "field_name": field_name})

    def upload(
        self,
        *,
        asset_id: int,
        field_name: str,
        file: FileInput,
        idempotency_key: Optional[str] = None,
    ) -> CustomFieldFileAttachment:
        """Add an Asset Custom File Attachment.

        Args:
            asset_id: The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
            field_name: The custom File field to retrieve or change.
            file: The Asset Custom File Attachment to upload.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-custom_fields-file_attachment
        """
        return self._transport.request(
            "POST", "/v1/assets/custom_fields/file_attachment",
            retry="safe_with_idempotency_key",
            form={"asset_id": asset_id, "field_name": field_name, "file": file},
            idempotency_key=idempotency_key)

    def replace(
        self,
        *,
        asset_id: int,
        field_name: str,
        file: FileInput,
    ) -> CustomFieldFileAttachment:
        """Replace an Asset Custom File Attachment.

        Args:
            asset_id: The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
            field_name: The custom File field to retrieve or change.
            file: The Asset Custom File Attachment to upload.

        https://api.exhibitday.com/Help/V1?epf=5#patch-v1-assets-custom_fields-file_attachment
        """
        return self._transport.request(
            "PATCH", "/v1/assets/custom_fields/file_attachment",
            retry="safe",
            form={"asset_id": asset_id, "field_name": field_name, "file": file})

    def delete(
        self,
        asset_id: int,
        field_name: str,
    ) -> StatusResponse:
        """Remove an Asset Custom File Attachment.

        Args:
            asset_id: The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
            field_name: The custom File field to retrieve or change.

        https://api.exhibitday.com/Help/V1?epf=5#delete-v1-assets-custom_fields-file_attachment
        """
        return self._transport.request(
            "DELETE", "/v1/assets/custom_fields/file_attachment",
            retry="safe",
            query={"asset_id": asset_id, "field_name": field_name})

    def download(
        self,
        asset_id: int,
        field_name: str,
    ) -> DownloadedFile:
        """Download an Asset Custom File Attachment.

        Args:
            asset_id: The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response.
            field_name: The custom File field to retrieve or change.

        https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-custom_fields-file_attachment-download
        """
        return self._transport.request(
            "GET", "/v1/assets/custom_fields/file_attachment/download",
            retry="safe",
            query={"asset_id": asset_id, "field_name": field_name},
            binary=True)


class AssetsStorageLocationsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.capital_assets = AssetsStorageLocationsCapitalAssetsResource(transport)
        self.collateral_transactions = AssetsStorageLocationsCollateralTransactionsResource(transport)
        self.logs = AssetsStorageLocationsLogsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> StorageLocationDetails:
        """Retrieve a Single Storage Location by ID.

        Args:
            id: The ID of the Storage Location you want to retrieve.
            include_record_revision: Set to `true` to include a `record_revision` for checking later updates.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-info
        """
        return self._transport.request(
            "GET", "/v1/assets/storage_locations/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[StorageLocationDetails]:
        """Retrieve Storage Locations.

        Args:
            filter_by_storage_location_id: Only return this Storage Location.
            result_sort: Order locations by name, ID or creation time. Omit for name ascending. Name ties use ID descending; creation-time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase).
            limit: The maximum number of locations to return.
            offset: The number of matching locations to skip.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/storage_locations",
            retry="safe",
            query={"filter_by_storage_location_id": filter_by_storage_location_id, "$result_sort": result_sort, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[StorageLocationDetails]:
        """Retrieve Storage Locations. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_storage_location_id: Only return this Storage Location.
            result_sort: Order locations by name, ID or creation time. Omit for name ascending. Name ties use ID descending; creation-time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase).
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations
        """
        return pages(lambda offset: self.list(filter_by_storage_location_id=filter_by_storage_location_id, result_sort=result_sort, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        name: str,
        address: str,
        point_of_contact_name: Union[str, NotGiven] = NOT_GIVEN,
        point_of_contact_phone: Union[str, NotGiven] = NOT_GIVEN,
        point_of_contact_email: Union[str, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> StorageLocationDetails:
        """Add a Storage Location.

        Args:
            name: The name of the Storage Location.
            address: The full street address of the Storage Location.
            point_of_contact_name: The name of the contact for this location.
            point_of_contact_phone: The contact phone number for this location.
            point_of_contact_email: The contact email text for this location.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#post-v1-assets-storage_locations
        """
        return self._transport.request(
            "POST", "/v1/assets/storage_locations",
            retry="safe_with_idempotency_key",
            body={"name": name, "address": address, "point_of_contact_name": point_of_contact_name, "point_of_contact_phone": point_of_contact_phone, "point_of_contact_email": point_of_contact_email},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        address: Union[str, NotGiven] = NOT_GIVEN,
        point_of_contact_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        point_of_contact_phone: Union[Optional[str], NotGiven] = NOT_GIVEN,
        point_of_contact_email: Union[Optional[str], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Storage Location.

        Args:
            id: The ID of the Storage Location you want to update.
            name: The name of the Storage Location.
            address: The full street address of the Storage Location.
            point_of_contact_name: The name of the contact for this location.
            point_of_contact_phone: The contact phone number for this location.
            point_of_contact_email: The contact email text for this location.
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#patch-v1-assets-storage_locations
        """
        return self._transport.request(
            "PATCH", "/v1/assets/storage_locations",
            retry="not_safe",
            body={"id": id, "name": name, "address": address, "point_of_contact_name": point_of_contact_name, "point_of_contact_phone": point_of_contact_phone, "point_of_contact_email": point_of_contact_email, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
        *,
        transfer_to_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        new_storage_location_name: Union[str, NotGiven] = NOT_GIVEN,
        new_storage_location_address: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Delete a Storage Location.

        Args:
            id: The ID of the Storage Location you want to delete.
            transfer_to_storage_location_id: The ID of the Storage Location that will receive the Assets and inventory records. It must be a different location in your workspace.
            new_storage_location_name: The name of the Storage Location you want to create.
            new_storage_location_address: The full street address of the new Storage Location.

        https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#delete-v1-assets-storage_locations
        """
        return self._transport.request(
            "DELETE", "/v1/assets/storage_locations",
            retry="not_safe",
            query={"id": id, "transfer_to_storage_location_id": transfer_to_storage_location_id, "new_storage_location_name": new_storage_location_name, "new_storage_location_address": new_storage_location_address})


class AssetsInventoryAdjustmentsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> InventoryAdjustmentDetails:
        """Retrieve a Single Inventory Adjustment by ID.

        Args:
            id: The ID of the manual inventory adjustment.
            include_record_revision: Set to `true` to include a `record_revision` for checking a later update.

        https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments-info
        """
        return self._transport.request(
            "GET", "/v1/assets/inventory_adjustments/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_inventory_adjustment_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_effective_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_effective_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[InventoryAdjustmentDetails]:
        """Retrieve Inventory Adjustments.

        Args:
            filter_by_inventory_adjustment_id: Only return this manual inventory adjustment.
            filter_by_asset_id: Only return adjustments for this Collateral item.
            filter_by_storage_location_id: Only return adjustments at this Storage Location.
            filter_by_effective_date_greater_than_or_equal_to: Only return adjustments effective on or after this date.
            filter_by_effective_date_smaller_than_or_equal_to: Only return adjustments effective on or before this date.
            result_sort: Order adjustments by effective date, creation time or ID. Omit for effective date ascending. Date and time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase).
            limit: The maximum number of matching adjustments to return.
            offset: The number of matching adjustments to skip.

        https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/inventory_adjustments",
            retry="safe",
            query={"filter_by_inventory_adjustment_id": filter_by_inventory_adjustment_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_storage_location_id": filter_by_storage_location_id, "filter_by_effective_date_greater_than_or_equal_to": filter_by_effective_date_greater_than_or_equal_to, "filter_by_effective_date_smaller_than_or_equal_to": filter_by_effective_date_smaller_than_or_equal_to, "$result_sort": result_sort, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_inventory_adjustment_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_effective_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_effective_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[InventoryAdjustmentDetails]:
        """Retrieve Inventory Adjustments. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_inventory_adjustment_id: Only return this manual inventory adjustment.
            filter_by_asset_id: Only return adjustments for this Collateral item.
            filter_by_storage_location_id: Only return adjustments at this Storage Location.
            filter_by_effective_date_greater_than_or_equal_to: Only return adjustments effective on or after this date.
            filter_by_effective_date_smaller_than_or_equal_to: Only return adjustments effective on or before this date.
            result_sort: Order adjustments by effective date, creation time or ID. Omit for effective date ascending. Date and time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase).
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments
        """
        return pages(lambda offset: self.list(filter_by_inventory_adjustment_id=filter_by_inventory_adjustment_id, filter_by_asset_id=filter_by_asset_id, filter_by_storage_location_id=filter_by_storage_location_id, filter_by_effective_date_greater_than_or_equal_to=filter_by_effective_date_greater_than_or_equal_to, filter_by_effective_date_smaller_than_or_equal_to=filter_by_effective_date_smaller_than_or_equal_to, result_sort=result_sort, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        asset_id: int,
        quantity: float,
        is_increase: bool,
        description: str,
        is_effective_immediately: Union[bool, NotGiven] = NOT_GIVEN,
        effective_date: Union[Date, NotGiven] = NOT_GIVEN,
        storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        new_storage_location_name: Union[str, NotGiven] = NOT_GIVEN,
        new_storage_location_address: Union[str, NotGiven] = NOT_GIVEN,
        shipping_logistics_id: Union[int, NotGiven] = NOT_GIVEN,
        is_flagged: Union[bool, NotGiven] = NOT_GIVEN,
        is_starred: Union[bool, NotGiven] = NOT_GIVEN,
        is_checked: Union[bool, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> InventoryAdjustmentDetails:
        """Add an Inventory Adjustment.

        Args:
            asset_id: The ID of the Active Collateral/Multi-quantity item whose inventory you want to adjust. Capital Assets are not accepted.
            quantity: The size of the increase or decrease.
            is_increase: Set to `true` to add stock, or `false` to remove stock.
            description: The description explaining this inventory change.
            is_effective_immediately: Set to `true` to use today, or `false` when choosing an Effective Date.
            effective_date: The date when this inventory change should take effect.
            storage_location_id: The Storage Location for this inventory change.
            new_storage_location_name: The name of a new Storage Location for this increase.
            new_storage_location_address: The full street address of the new Storage Location.
            shipping_logistics_id: The Shipping Logistics choice to record for this adjustment. Omit for Unspecified.
            is_flagged: Whether to flag this inventory entry.
            is_starred: Whether to star this inventory entry.
            is_checked: Whether to mark this inventory entry as checked.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#post-v1-assets-inventory_adjustments
        """
        return self._transport.request(
            "POST", "/v1/assets/inventory_adjustments",
            retry="safe_with_idempotency_key",
            body={"asset_id": asset_id, "quantity": quantity, "is_increase": is_increase, "description": description, "is_effective_immediately": is_effective_immediately, "effective_date": effective_date, "storage_location_id": storage_location_id, "new_storage_location_name": new_storage_location_name, "new_storage_location_address": new_storage_location_address, "shipping_logistics_id": shipping_logistics_id, "is_flagged": is_flagged, "is_starred": is_starred, "is_checked": is_checked},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        effective_date: Union[Date, NotGiven] = NOT_GIVEN,
        storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        quantity: Union[float, NotGiven] = NOT_GIVEN,
        is_increase: Union[bool, NotGiven] = NOT_GIVEN,
        description: Union[str, NotGiven] = NOT_GIVEN,
        shipping_logistics_id: Union[int, NotGiven] = NOT_GIVEN,
        is_flagged: Union[bool, NotGiven] = NOT_GIVEN,
        is_starred: Union[bool, NotGiven] = NOT_GIVEN,
        is_checked: Union[bool, NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update an Inventory Adjustment.

        Args:
            id: The ID of the manual inventory adjustment you want to update.
            effective_date: The date the adjustment affects inventory. Omit to keep the saved date and any previously stored time of day.
            storage_location_id: The ID of the Storage Location for the adjustment. To move the adjustment, choose another Storage Location in your workspace.
            quantity: The corrected number of units for this adjustment. Use `is_increase` to set the direction.
            is_increase: Set to `true` for an inventory increase or `false` for a decrease. Omit to keep the saved direction.
            description: The reason for the adjustment, in plain text. An older description that exceeds a limit can retain its existing length.
            shipping_logistics_id: The Shipping Logistics choice. Omit to keep the current choice.
            is_flagged: Set to `true` to flag the adjustment or `false` to remove the flag.
            is_starred: Set to `true` to star the adjustment or `false` to remove the star.
            is_checked: Set to `true` to mark the adjustment as checked or `false` to uncheck it.
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#patch-v1-assets-inventory_adjustments
        """
        return self._transport.request(
            "PATCH", "/v1/assets/inventory_adjustments",
            retry="safe",
            body={"id": id, "effective_date": effective_date, "storage_location_id": storage_location_id, "quantity": quantity, "is_increase": is_increase, "description": description, "shipping_logistics_id": shipping_logistics_id, "is_flagged": is_flagged, "is_starred": is_starred, "is_checked": is_checked, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
        *,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Delete an Inventory Adjustment.

        Args:
            id: The ID of the manual adjustment to remove.
            expected_revision: The record_revision returned when you retrieved this adjustment. Include it to delete the adjustment only if it is unchanged since that read. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#delete-v1-assets-inventory_adjustments
        """
        return self._transport.request(
            "DELETE", "/v1/assets/inventory_adjustments",
            retry="not_safe",
            query={"id": id, "expected_revision": expected_revision})


class AssetsReservationsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.attachments = AssetsReservationsAttachmentsResource(transport)
        self.logistical_records = AssetsReservationsLogisticalRecordsResource(transport)

    def get(
        self,
        asset_type_id: int,
        id: int,
        *,
        hydrate_optional_accessories: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_logistical_records: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_attachment_metadata: Union[bool, NotGiven] = NOT_GIVEN,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> AssetReservationDetails:
        """Retrieve a Single Asset Reservation.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            id: The reservation ID for the selected Asset type.
            hydrate_optional_accessories: Set to `false` to skip the Capital reservation’s Optional Accessories and quantities.
            hydrate_logistical_records: Set to `false` to skip the reservation’s Logistical Records.
            hydrate_attachment_metadata: Set to `false` to skip the attachment metadata.
            include_record_revision: Set to `true` to include a `record_revision` for checking a later update.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-info
        """
        return self._transport.request(
            "GET", "/v1/assets/reservations/info",
            retry="safe",
            query={"asset_type_id": asset_type_id, "id": id, "hydrate_optional_accessories": hydrate_optional_accessories, "hydrate_logistical_records": hydrate_logistical_records, "hydrate_attachment_metadata": hydrate_attachment_metadata, "$include_record_revision": include_record_revision})

    def list(
        self,
        asset_type_id: int,
        *,
        filter_by_reservation_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_optional_accessories: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_logistical_records: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_attachment_metadata: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_shipping_logistics_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_is_flagged: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_is_starred: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_is_checked: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[AssetReservationDetails]:
        """Retrieve Asset Reservations.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            filter_by_reservation_id: Only return this reservation for the selected type.
            filter_by_asset_id: Only return reservations for this Asset.
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            hydrate_optional_accessories: Set to `true` to load Optional Accessories and quantities for each Capital reservation.
            hydrate_logistical_records: Set to `true` to load Logistical Records for each returned reservation.
            hydrate_attachment_metadata: Set to `true` to load attachment metadata you can read for each returned reservation.
            filter_by_shipping_logistics_id: Only return reservations with this Shipping Logistics ID.
            filter_by_is_flagged: Only return reservations matching this flag status.
            filter_by_is_starred: Only return reservations matching this star status.
            filter_by_is_checked: Only return reservations matching this checked status.
            filter_by_reservation_date_greater_than_or_equal_to: Only return reservations dated on or after this date.
            filter_by_reservation_date_smaller_than_or_equal_to: Only return reservations dated on or before this date.
            filter_by_reservation_return_date_greater_than_or_equal_to: Only return Capital reservations with a saved Return Date on or after this date.
            filter_by_reservation_return_date_smaller_than_or_equal_to: Only return Capital reservations with a saved Return Date on or before this date.
            filter_by_reservation_overlaps_start_date: The first date of a period that a Capital reservation must overlap.
            filter_by_reservation_overlaps_end_date: The last date of the overlap period.
            limit: The maximum number of matching reservations to return.
            offset: The number of matching reservations to skip.
            result_sort: Order reservations by reservation date, creation time or ID. Omit for reservation date ascending. Date and time ties use ID ascending. Unsupported values are refused.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/reservations",
            retry="safe",
            query={"asset_type_id": asset_type_id, "filter_by_reservation_id": filter_by_reservation_id, "filter_by_asset_id": filter_by_asset_id, "filter_by_event_id": filter_by_event_id, "hydrate_optional_accessories": hydrate_optional_accessories, "hydrate_logistical_records": hydrate_logistical_records, "hydrate_attachment_metadata": hydrate_attachment_metadata, "filter_by_shipping_logistics_id": filter_by_shipping_logistics_id, "filter_by_is_flagged": filter_by_is_flagged, "filter_by_is_starred": filter_by_is_starred, "filter_by_is_checked": filter_by_is_checked, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$limit": limit, "$offset": offset, "$result_sort": result_sort, "hydrate_related_items": hydrate_related_items}))

    def list_all(
        self,
        asset_type_id: int,
        *,
        filter_by_reservation_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_optional_accessories: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_logistical_records: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_attachment_metadata: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_shipping_logistics_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_is_flagged: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_is_starred: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_is_checked: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[AssetReservationDetails]:
        """Retrieve Asset Reservations. Reads every page for you, one page at a time as you loop.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            filter_by_reservation_id: Only return this reservation for the selected type.
            filter_by_asset_id: Only return reservations for this Asset.
            filter_by_event_id: Return records for this Event only. Omit for all readable Events in your workspace.
            hydrate_optional_accessories: Set to `true` to load Optional Accessories and quantities for each Capital reservation.
            hydrate_logistical_records: Set to `true` to load Logistical Records for each returned reservation.
            hydrate_attachment_metadata: Set to `true` to load attachment metadata you can read for each returned reservation.
            filter_by_shipping_logistics_id: Only return reservations with this Shipping Logistics ID.
            filter_by_is_flagged: Only return reservations matching this flag status.
            filter_by_is_starred: Only return reservations matching this star status.
            filter_by_is_checked: Only return reservations matching this checked status.
            filter_by_reservation_date_greater_than_or_equal_to: Only return reservations dated on or after this date.
            filter_by_reservation_date_smaller_than_or_equal_to: Only return reservations dated on or before this date.
            filter_by_reservation_return_date_greater_than_or_equal_to: Only return Capital reservations with a saved Return Date on or after this date.
            filter_by_reservation_return_date_smaller_than_or_equal_to: Only return Capital reservations with a saved Return Date on or before this date.
            filter_by_reservation_overlaps_start_date: The first date of a period that a Capital reservation must overlap.
            filter_by_reservation_overlaps_end_date: The last date of the overlap period.
            result_sort: Order reservations by reservation date, creation time or ID. Omit for reservation date ascending. Date and time ties use ID ascending. Unsupported values are refused.
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations
        """
        return pages(lambda offset: self.list(asset_type_id, filter_by_reservation_id=filter_by_reservation_id, filter_by_asset_id=filter_by_asset_id, filter_by_event_id=filter_by_event_id, hydrate_optional_accessories=hydrate_optional_accessories, hydrate_logistical_records=hydrate_logistical_records, hydrate_attachment_metadata=hydrate_attachment_metadata, filter_by_shipping_logistics_id=filter_by_shipping_logistics_id, filter_by_is_flagged=filter_by_is_flagged, filter_by_is_starred=filter_by_is_starred, filter_by_is_checked=filter_by_is_checked, filter_by_reservation_date_greater_than_or_equal_to=filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to=filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to=filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to=filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date=filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date=filter_by_reservation_overlaps_end_date, result_sort=result_sort, hydrate_related_items=hydrate_related_items, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        asset_type_id: int,
        asset_id: int,
        reservation_date: Date,
        event_id: Union[int, NotGiven] = NOT_GIVEN,
        return_date: Union[Date, NotGiven] = NOT_GIVEN,
        storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        quantity: Union[float, NotGiven] = NOT_GIVEN,
        shipping_logistics_id: Union[int, NotGiven] = NOT_GIVEN,
        notes: Union[str, NotGiven] = NOT_GIVEN,
        is_flagged: Union[bool, NotGiven] = NOT_GIVEN,
        is_starred: Union[bool, NotGiven] = NOT_GIVEN,
        is_checked: Union[bool, NotGiven] = NOT_GIVEN,
        optional_accessories: Union[Sequence[AssetsReservationsOptionalAccessoriesInputItem], NotGiven] = NOT_GIVEN,
        notify_new_reservation: Union[bool, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> AssetReservationDetails:
        """Add an Asset Reservation.

        Args:
            asset_type_id: The type of Asset to reserve. Capital tracks one item; Collateral tracks quantities. Supply this with the Asset ID.
            asset_id: The ID of the Asset to reserve.
            reservation_date: The checkout date.
            event_id: The Event for the new reservation.
            return_date: The reservation’s return date.
            storage_location_id: The Storage Location from which to reserve Collateral.
            quantity: The quantity of Collateral to reserve.
            shipping_logistics_id: The Shipping Logistics choice. Omit for Unspecified.
            notes: Reservation Notes, or the description of an Other Purpose reservation.
            is_flagged: Whether to flag this reservation.
            is_starred: Whether to star this reservation.
            is_checked: Whether to mark this reservation as checked.
            optional_accessories: The complete Optional Accessory selection for a Capital reservation.
            notify_new_reservation: Whether to notify eligible Storage Location followers.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-reservations
        """
        return self._transport.request(
            "POST", "/v1/assets/reservations",
            retry="safe_with_idempotency_key",
            body={"asset_type_id": asset_type_id, "asset_id": asset_id, "reservation_date": reservation_date, "event_id": event_id, "return_date": return_date, "storage_location_id": storage_location_id, "quantity": quantity, "shipping_logistics_id": shipping_logistics_id, "notes": notes, "is_flagged": is_flagged, "is_starred": is_starred, "is_checked": is_checked, "optional_accessories": optional_accessories, "notify_new_reservation": notify_new_reservation},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        asset_type_id: int,
        id: int,
        new_event_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        reservation_date: Union[Date, NotGiven] = NOT_GIVEN,
        return_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        quantity: Union[float, NotGiven] = NOT_GIVEN,
        shipping_logistics_id: Union[int, NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        is_flagged: Union[bool, NotGiven] = NOT_GIVEN,
        is_starred: Union[bool, NotGiven] = NOT_GIVEN,
        is_checked: Union[bool, NotGiven] = NOT_GIVEN,
        optional_accessories: Union[Sequence[AssetsReservationsOptionalAccessoriesInputItem], NotGiven] = NOT_GIVEN,
        notify_reservation_update: Union[bool, NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update an Asset Reservation.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            id: The reservation’s ID.
            new_event_id: A new Event for this reservation, or null for Other Purpose.
            reservation_date: A replacement checkout date.
            return_date: The reservation’s return date.
            storage_location_id: The Storage Location from which to reserve Collateral.
            quantity: The quantity of Collateral to reserve.
            shipping_logistics_id: The Shipping Logistics choice. Omit to keep the current choice.
            notes: Reservation Notes, or the description of an Other Purpose reservation.
            is_flagged: Whether to flag this reservation.
            is_starred: Whether to star this reservation.
            is_checked: Whether to mark this reservation as checked.
            optional_accessories: The complete Optional Accessory selection for a Capital reservation.
            notify_reservation_update: Whether to notify eligible followers about a meaningful reservation change.
            expected_revision: The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#patch-v1-assets-reservations
        """
        return self._transport.request(
            "PATCH", "/v1/assets/reservations",
            retry="not_safe",
            body={"asset_type_id": asset_type_id, "id": id, "new_event_id": new_event_id, "reservation_date": reservation_date, "return_date": return_date, "storage_location_id": storage_location_id, "quantity": quantity, "shipping_logistics_id": shipping_logistics_id, "notes": notes, "is_flagged": is_flagged, "is_starred": is_starred, "is_checked": is_checked, "optional_accessories": optional_accessories, "notify_reservation_update": notify_reservation_update, "expected_revision": expected_revision})

    def cancellation_inventory_options(
        self,
        asset_type_id: int,
        id: int,
    ) -> AssetReservationCancellationOptionsResponse:
        """Retrieve Reservation Cancellation Options.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            id: The reservation’s ID.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservation_cancellation_inventory_options
        """
        return self._transport.request(
            "GET", "/v1/assets/reservation_cancellation_inventory_options",
            retry="safe",
            query={"asset_type_id": asset_type_id, "id": id})

    def cancel(
        self,
        *,
        asset_type_id: int,
        id: int,
        inventory_outcome: Union[str, NotGiven] = NOT_GIVEN,
        return_quantity: Union[float, NotGiven] = NOT_GIVEN,
        return_date: Union[Date, NotGiven] = NOT_GIVEN,
        receiving_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        notify_reservation_cancellation: Union[bool, NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Cancel an Asset Reservation.

        Args:
            asset_type_id: The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
            id: The reservation’s ID.
            inventory_outcome: The exact outcome value to apply from the current options response.
            return_quantity: The quantity actually returned.
            return_date: The actual return date.
            receiving_storage_location_id: The Storage Location receiving the return.
            notify_reservation_cancellation: Whether to notify eligible followers of the affected locations.
            expected_revision: The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-cancel_reservation
        """
        return self._transport.request(
            "POST", "/v1/assets/cancel_reservation",
            retry="not_safe",
            body={"asset_type_id": asset_type_id, "id": id, "inventory_outcome": inventory_outcome, "return_quantity": return_quantity, "return_date": return_date, "receiving_storage_location_id": receiving_storage_location_id, "notify_reservation_cancellation": notify_reservation_cancellation, "expected_revision": expected_revision})


class AssetsPullSheetResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def export(
        self,
        event_id: int,
        *,
        file_format: Union[str, NotGiven] = NOT_GIVEN,
        title: Union[str, NotGiven] = NOT_GIVEN,
        instructions: Union[str, NotGiven] = NOT_GIVEN,
        include_internal_identifier: Union[bool, NotGiven] = NOT_GIVEN,
        include_make_or_model: Union[bool, NotGiven] = NOT_GIVEN,
        include_weight: Union[bool, NotGiven] = NOT_GIVEN,
        include_packaged_weight: Union[bool, NotGiven] = NOT_GIVEN,
        include_dimensions: Union[bool, NotGiven] = NOT_GIVEN,
        include_packaged_dimensions: Union[bool, NotGiven] = NOT_GIVEN,
        include_storage_location: Union[bool, NotGiven] = NOT_GIVEN,
        include_storage_area: Union[bool, NotGiven] = NOT_GIVEN,
        include_pull_notes: Union[bool, NotGiven] = NOT_GIVEN,
        include_shipping_logistics: Union[bool, NotGiven] = NOT_GIVEN,
        include_reservation_date: Union[bool, NotGiven] = NOT_GIVEN,
        include_reservation_notes: Union[bool, NotGiven] = NOT_GIVEN,
        include_pulled_checkboxes: Union[bool, NotGiven] = NOT_GIVEN,
        include_returned_checkboxes: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_asset_type_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_shipping_logistics_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_storage_location_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        flags: Union[str, NotGiven] = NOT_GIVEN,
    ) -> DownloadedFile:
        """Export an Asset Pull Sheet.

        Args:
            event_id: The ID of the Event whose Pull Sheet you want to create.
            file_format: Choose a printable Pull Sheet or an editable Word document. Omit for a PDF. Values are case-insensitive; a supplied blank, null or unsupported value is refused.
            title: An optional heading for this Pull Sheet.
            instructions: Optional special instructions printed at the top.
            include_internal_identifier: Whether to include the Asset’s internal identifier.
            include_make_or_model: Whether to include the type, make or model.
            include_weight: Whether to include item weight.
            include_packaged_weight: Whether to include packaged weight.
            include_dimensions: Whether to include item dimensions.
            include_packaged_dimensions: Whether to include packaged dimensions.
            include_storage_location: Whether to include the Storage Location.
            include_storage_area: Whether to include the storage area.
            include_pull_notes: Whether to include pull notes.
            include_shipping_logistics: Whether to include Shipping Logistics.
            include_reservation_date: Whether to include reservation and return dates.
            include_reservation_notes: Whether to include reservation notes.
            include_pulled_checkboxes: Whether to print a Pulled checkbox for each reservation and Optional Accessory.
            include_returned_checkboxes: Whether to print a Returned checkbox for each reservation and Optional Accessory.
            filter_by_asset_type_ids: Only include selected Asset types. Send a comma-separated string or a JSON array of the IDs; omit it for both types. A supplied list must be nonempty and contain no duplicates.
            filter_by_shipping_logistics_ids: Only include these Shipping Logistics choices.
            filter_by_storage_location_ids: Only include selected reservations associated with these Storage Location IDs.
            flags: Only include reservations matching any selected marker. Send comma-separated choices or a JSON array of them; omit this filter to include all markers. Values are case-insensitive; a supplied list must be nonempty and contain no duplicates.

        https://api.exhibitday.com/Help/V1?epf=5&topic=pull-sheet#get-v1-assets-pull_sheet-export
        """
        return self._transport.request(
            "GET", "/v1/assets/pull_sheet/export",
            retry="safe",
            query={"event_id": event_id, "file_format": file_format, "title": title, "instructions": instructions, "include_internal_identifier": include_internal_identifier, "include_make_or_model": include_make_or_model, "include_weight": include_weight, "include_packaged_weight": include_packaged_weight, "include_dimensions": include_dimensions, "include_packaged_dimensions": include_packaged_dimensions, "include_storage_location": include_storage_location, "include_storage_area": include_storage_area, "include_pull_notes": include_pull_notes, "include_shipping_logistics": include_shipping_logistics, "include_reservation_date": include_reservation_date, "include_reservation_notes": include_reservation_notes, "include_pulled_checkboxes": include_pulled_checkboxes, "include_returned_checkboxes": include_returned_checkboxes, "filter_by_asset_type_ids": filter_by_asset_type_ids, "filter_by_shipping_logistics_ids": filter_by_shipping_logistics_ids, "filter_by_storage_location_ids": filter_by_storage_location_ids, "flags": flags},
            binary=True)


class AssetsImagesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        asset_id: int,
    ) -> List[AssetImageInfo]:
        """Retrieve All Asset Images.

        Args:
            asset_id: The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.

        https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images
        """
        return self._transport.request(
            "GET", "/v1/assets/images",
            retry="safe",
            query={"asset_id": asset_id})

    def get_gallery(
        self,
        asset_id: int,
    ) -> AssetImageGalleryWithRecordRevision:
        """Retrieve an Asset's images with the revision needed to reorder them safely.

        Args:
            asset_id: The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.

        https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images
        """
        return self._transport.request(
            "GET", "/v1/assets/images",
            retry="safe",
            query={"asset_id": asset_id, "$include_record_revision": True})

    def upload(
        self,
        *,
        asset_id: int,
        file: FileInput,
        crop: Union[str, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> AssetImageInfo:
        """Add an Asset Image.

        Args:
            asset_id: The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
            file: One PNG, JPEG or GIF image.
            crop: An optional crop rectangle in the uploaded image's raw pixels.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=5&topic=images#post-v1-assets-images
        """
        return self._transport.request(
            "POST", "/v1/assets/images",
            retry="safe_with_idempotency_key",
            form={"asset_id": asset_id, "file": file, "crop": crop},
            idempotency_key=idempotency_key)

    def delete(
        self,
        asset_id: int,
        image_filename: str,
        *,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Delete an Asset Image.

        Args:
            asset_id: The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
            image_filename: The image_filename from this Asset's image list.
            expected_revision: The record_revision returned by GET /v1/assets/images with $include_record_revision=true. Include it to avoid overwriting changes to its image gallery. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=images#delete-v1-assets-images
        """
        return self._transport.request(
            "DELETE", "/v1/assets/images",
            retry="safe",
            query={"asset_id": asset_id, "image_filename": image_filename, "expected_revision": expected_revision})

    def reorder(
        self,
        *,
        asset_id: int,
        image_filenames: Sequence[str],
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Reorder Asset Images.

        Args:
            asset_id: The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
            image_filenames: Every current image filename, once each, in the desired order.
            expected_revision: The record_revision returned by GET /v1/assets/images with $include_record_revision=true. Include it to avoid overwriting changes to its image gallery. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=images#patch-v1-assets-images-order
        """
        return self._transport.request(
            "PATCH", "/v1/assets/images/order",
            retry="safe",
            body={"asset_id": asset_id, "image_filenames": image_filenames, "expected_revision": expected_revision})

    def download(
        self,
        asset_id: int,
        image_filename: str,
    ) -> DownloadedFile:
        """Download an Asset Image.

        Args:
            asset_id: The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
            image_filename: The image_filename from this Asset's image list.

        https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images-download
        """
        return self._transport.request(
            "GET", "/v1/assets/images/download",
            retry="safe",
            query={"asset_id": asset_id, "image_filename": image_filename},
            binary=True)


class AssetsLogsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        asset_id: int,
        *,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceLog]:
        """Retrieve an Asset's Logs.

        Args:
            asset_id: The ID of the Asset whose history you want to read.
            filter_by_actor_user_id: Only return entries written by this user.
            filter_by_log_entry_contains_text: Only return entries containing this text.
            filter_by_create_timestamp_greater_than_or_equal_to: Only return entries at or after this timestamp.
            filter_by_create_timestamp_smaller_than_or_equal_to: Only return entries at or before this timestamp.
            filter_by_event_id: Only return entries filed under this Event ID in your workspace’s history.
            filter_by_event_tab_id: Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            limit: The maximum number of matching entries to return.
            offset: The number of matching entries to skip.

        https://api.exhibitday.com/Help/V1?epf=5&topic=logs#get-v1-assets-logs
        """
        return Page(self._transport.request(
            "GET", "/v1/assets/logs",
            retry="safe",
            query={"asset_id": asset_id, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type, "$result_sort": result_sort, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        asset_id: int,
        *,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceLog]:
        """Retrieve an Asset's Logs. Reads every page for you, one page at a time as you loop.

        Args:
            asset_id: The ID of the Asset whose history you want to read.
            filter_by_actor_user_id: Only return entries written by this user.
            filter_by_log_entry_contains_text: Only return entries containing this text.
            filter_by_create_timestamp_greater_than_or_equal_to: Only return entries at or after this timestamp.
            filter_by_create_timestamp_smaller_than_or_equal_to: Only return entries at or before this timestamp.
            filter_by_event_id: Only return entries filed under this Event ID in your workspace’s history.
            filter_by_event_tab_id: Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5&topic=logs#get-v1-assets-logs
        """
        return pages(lambda offset: self.list(asset_id, filter_by_actor_user_id=filter_by_actor_user_id, filter_by_log_entry_contains_text=filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to=filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to=filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id=filter_by_event_id, filter_by_event_tab_id=filter_by_event_tab_id, filter_by_context_type=filter_by_context_type, result_sort=result_sort, limit=page_size, offset=offset), 0)


class FinancialsAnnualBudgetsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        *,
        filter_by_budget_year: Union[float, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[AnnualBudget]:
        """Retrieve Annual Budgets.

        Args:
            filter_by_budget_year: Return only the saved budget for this year. Omit to list all saved budget years. A year that hasn't been set up returns an empty list.
            limit: The maximum number of rows to return. Omit to return all remaining matching rows.
            offset: How many matching rows to skip.
            include_record_revision: Set to `true` to include each year's `record_revision`. Send that value as `expected_revision` when you update the same year to check for conflicting changes. Changes to formatting saved in ExhibitDay can change the revision even when the Notes look the same.

        https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets
        """
        return Page(self._transport.request(
            "GET", "/v1/financials/annual_budgets",
            retry="safe",
            query={"filter_by_budget_year": filter_by_budget_year, "$limit": limit, "$offset": offset, "$include_record_revision": include_record_revision}))

    def list_all(
        self,
        *,
        filter_by_budget_year: Union[float, NotGiven] = NOT_GIVEN,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[AnnualBudget]:
        """Retrieve Annual Budgets. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_budget_year: Return only the saved budget for this year. Omit to list all saved budget years. A year that hasn't been set up returns an empty list.
            include_record_revision: Set to `true` to include each year's `record_revision`. Send that value as `expected_revision` when you update the same year to check for conflicting changes. Changes to formatting saved in ExhibitDay can change the revision even when the Notes look the same.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets
        """
        return pages(lambda offset: self.list(filter_by_budget_year=filter_by_budget_year, include_record_revision=include_record_revision, limit=page_size, offset=offset), 0)

    def update(
        self,
        *,
        budget_year: float,
        planned_num_events: Union[float, NotGiven] = NOT_GIVEN,
        planned_exhibit_amount: Union[Optional[float], NotGiven] = NOT_GIVEN,
        planned_sponsorship_amount: Union[Optional[float], NotGiven] = NOT_GIVEN,
        notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update an Annual Budget.

        Args:
            budget_year: The budget year to update. To set up an eligible year, supply at least one budget field and omit `expected_revision`. A saved budget cannot be moved to a different year.
            planned_num_events: The planned number of Events, as a whole number from 0 through 2,147,483,647. Omit or leave blank to keep the current number. This field cannot be cleared.
            planned_exhibit_amount: The planned Exhibit amount in your workspace currency, from 0 through 999,999,999,999,999.99. Send a number without currency symbols or grouping commas. Values are rounded to two decimal places with midpoint values away from zero, matching the budget editor. Omit or leave blank to keep the current amount
            planned_sponsorship_amount: The planned Sponsorship amount in your workspace currency, from 0 through 999,999,999,999,999.99. Send a number without currency symbols or grouping commas. Values are rounded to two decimal places with midpoint values away from zero, matching the budget editor. Omit or leave blank to keep the current amount
            notes: Send Budget Notes as plain text with line breaks. Omit or leave blank to keep the current Notes. Send `null` to clear them. When saved Notes already exceed a limit, an update can keep or shorten them.
            expected_revision: The revision from the same Annual Budget year. Omit it to initialize an available missing year or save without a revision check.

        https://api.exhibitday.com/Help/V1?epf=4#patch-v1-financials-annual_budgets
        """
        return self._transport.request(
            "PATCH", "/v1/financials/annual_budgets",
            retry="safe",
            body={"budget_year": budget_year, "planned_num_events": planned_num_events, "planned_exhibit_amount": planned_exhibit_amount, "planned_sponsorship_amount": planned_sponsorship_amount, "notes": notes, "expected_revision": expected_revision})


class FinancialsCostCenterBreakdownResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        filter_by_budget_year: float,
        *,
        filter_by_cost_center_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[CostCenterReportRow]:
        """Retrieve Costs by Cost Center.

        Args:
            filter_by_budget_year: The saved budget year to report on. See `GET /v1/references/budget_years` for available years.
            filter_by_cost_center_id: Omit for all cost centers, use `0` for costs marked Not Specified, or use a cost center ID from your workspace.
            limit: The maximum number of rows to return. Omit to return all remaining matching rows.
            offset: How many matching rows to skip.

        https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown
        """
        return Page(self._transport.request(
            "GET", "/v1/financials/cost_center_breakdown",
            retry="safe",
            query={"filter_by_budget_year": filter_by_budget_year, "filter_by_cost_center_id": filter_by_cost_center_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        filter_by_budget_year: float,
        *,
        filter_by_cost_center_id: Union[int, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[CostCenterReportRow]:
        """Retrieve Costs by Cost Center. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_budget_year: The saved budget year to report on. See `GET /v1/references/budget_years` for available years.
            filter_by_cost_center_id: Omit for all cost centers, use `0` for costs marked Not Specified, or use a cost center ID from your workspace.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown
        """
        return pages(lambda offset: self.list(filter_by_budget_year, filter_by_cost_center_id=filter_by_cost_center_id, limit=page_size, offset=offset), 0)


class FinancialsBudgetsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def export(
        self,
        budget_year: float,
    ) -> DownloadedFile:
        """Export Annual Budget Allocation Breakdown.

        Args:
            budget_year: The saved Annual Budget year to export.

        https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-budgets-export
        """
        return self._transport.request(
            "GET", "/v1/financials/budgets/export",
            retry="safe",
            query={"budget_year": budget_year},
            binary=True)


class FinancialsEventCostsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_end_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_end_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_category: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_budget_year: Union[float, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[EventCost]:
        """Retrieve Event Costs.

        Args:
            filter_by_event_id: Return costs for this Event only. Omit to return costs for all Events that match the other filters.
            filter_by_event_start_date_greater_than_or_equal_to: Include Events that start on or after this date.
            filter_by_event_start_date_smaller_than_or_equal_to: Include Events that start on or before this date.
            filter_by_event_end_date_greater_than_or_equal_to: Include Events that end on or after this date.
            filter_by_event_end_date_smaller_than_or_equal_to: Include Events that end on or before this date.
            filter_by_event_start_date_category: Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
            filter_by_budget_year: Include Events that start in this fiscal year, using the same fiscal-year start month as Annual Budgets. Events must also match any start or end date filters you supply. Use either this filter or `filter_by_event_start_date_category`. If the date bounds don't overlap, the response contains an empty list and a warning.
            limit: The maximum number of cost records to return. Omit to return all remaining matches. Use `$offset` for paging. `total_records` and the `X-Total-Count` header give the full count. `has_more` tells you whether more records are available.
            offset: How many cost records to skip. For the next page, add the number of records you received to the current offset.

        https://api.exhibitday.com/Help/V1?epf=4&topic=event-costs#get-v1-financials-event_costs
        """
        return Page(self._transport.request(
            "GET", "/v1/financials/event_costs",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_event_start_date_greater_than_or_equal_to": filter_by_event_start_date_greater_than_or_equal_to, "filter_by_event_start_date_smaller_than_or_equal_to": filter_by_event_start_date_smaller_than_or_equal_to, "filter_by_event_end_date_greater_than_or_equal_to": filter_by_event_end_date_greater_than_or_equal_to, "filter_by_event_end_date_smaller_than_or_equal_to": filter_by_event_end_date_smaller_than_or_equal_to, "filter_by_event_start_date_category": filter_by_event_start_date_category, "filter_by_budget_year": filter_by_budget_year, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_end_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_end_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_category: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_budget_year: Union[float, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[EventCost]:
        """Retrieve Event Costs. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Return costs for this Event only. Omit to return costs for all Events that match the other filters.
            filter_by_event_start_date_greater_than_or_equal_to: Include Events that start on or after this date.
            filter_by_event_start_date_smaller_than_or_equal_to: Include Events that start on or before this date.
            filter_by_event_end_date_greater_than_or_equal_to: Include Events that end on or after this date.
            filter_by_event_end_date_smaller_than_or_equal_to: Include Events that end on or before this date.
            filter_by_event_start_date_category: Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
            filter_by_budget_year: Include Events that start in this fiscal year, using the same fiscal-year start month as Annual Budgets. Events must also match any start or end date filters you supply. Use either this filter or `filter_by_event_start_date_category`. If the date bounds don't overlap, the response contains an empty list and a warning.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=4&topic=event-costs#get-v1-financials-event_costs
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, filter_by_event_start_date_greater_than_or_equal_to=filter_by_event_start_date_greater_than_or_equal_to, filter_by_event_start_date_smaller_than_or_equal_to=filter_by_event_start_date_smaller_than_or_equal_to, filter_by_event_end_date_greater_than_or_equal_to=filter_by_event_end_date_greater_than_or_equal_to, filter_by_event_end_date_smaller_than_or_equal_to=filter_by_event_end_date_smaller_than_or_equal_to, filter_by_event_start_date_category=filter_by_event_start_date_category, filter_by_budget_year=filter_by_budget_year, limit=page_size, offset=offset), 0)


class FinancialsMiscAnnualExpensesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> AnnualExpense:
        """Retrieve a Single Annual Miscellaneous Expense by ID.

        Args:
            id: The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses-info
        """
        return self._transport.request(
            "GET", "/v1/financials/misc_annual_expenses/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_budget_year: Union[float, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[AnnualExpense]:
        """List Annual Miscellaneous Expenses.

        Args:
            filter_by_budget_year: Only list the expenses of this budget year, for example 2030. Omit it for every year. GET /v1/references/budget_years lists the years you can choose, with or without a saved budget.
            limit: The most expenses to return, as a whole number of 1 or more. Omit it for all remaining expenses.
            offset: How many expenses to skip before the first one returned (0 by default).

        https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses
        """
        return Page(self._transport.request(
            "GET", "/v1/financials/misc_annual_expenses",
            retry="safe",
            query={"filter_by_budget_year": filter_by_budget_year, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_budget_year: Union[float, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[AnnualExpense]:
        """List Annual Miscellaneous Expenses. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_budget_year: Only list the expenses of this budget year, for example 2030. Omit it for every year. GET /v1/references/budget_years lists the years you can choose, with or without a saved budget.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses
        """
        return pages(lambda offset: self.list(filter_by_budget_year=filter_by_budget_year, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        budget_year: float,
        description: Union[str, NotGiven] = NOT_GIVEN,
        planned_amount: Union[float, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> AnnualExpense:
        """Create an Annual Miscellaneous Expense.

        Args:
            budget_year: The budget year to add the expense to, such as 2026. Choose a year from GET /v1/references/budget_years. If that year does not have an annual budget yet, ExhibitDay creates it with zero planned budgets, the same way the Annual Budgets page does.
            description: The description shown under Annual Budgets, up to 500 characters. Omit it or leave it blank to use Misc. Expense.
            planned_amount: The amount you plan to spend on this annual expense. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#post-v1-financials-misc_annual_expenses
        """
        return self._transport.request(
            "POST", "/v1/financials/misc_annual_expenses",
            retry="safe_with_idempotency_key",
            body={"budget_year": budget_year, "description": description, "planned_amount": planned_amount, "cost": cost},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        budget_year: Union[float, NotGiven] = NOT_GIVEN,
        description: Union[Optional[str], NotGiven] = NOT_GIVEN,
        planned_amount: Union[Optional[float], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update an Annual Miscellaneous Expense.

        Args:
            id: The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense.
            budget_year: Optionally confirm the budget year for this expense. If supplied, it must match the current year; an existing expense cannot be moved to another budget year.
            description: The description shown under Annual Budgets, up to 500 characters. Omit it or send a blank value to keep the current description. Send `null` to use Misc. Expense.
            planned_amount: The amount you plan to spend on this annual expense. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            cost: The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#patch-v1-financials-misc_annual_expenses
        """
        return self._transport.request(
            "PATCH", "/v1/financials/misc_annual_expenses",
            retry="safe",
            body={"id": id, "budget_year": budget_year, "description": description, "planned_amount": planned_amount, "cost": cost, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete an Annual Miscellaneous Expense.

        Args:
            id: The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense.

        https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#delete-v1-financials-misc_annual_expenses
        """
        return self._transport.request(
            "DELETE", "/v1/financials/misc_annual_expenses",
            retry="safe",
            query={"id": id})


class FinancialsMiscAnnualExpenseCostsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        *,
        filter_by_budget_year: Union[float, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        budget_year: Union[float, NotGiven] = NOT_GIVEN,
    ) -> Page[MiscAnnualExpenseCost]:
        """Retrieve Miscellaneous Annual Expense Costs.

        Args:
            filter_by_budget_year: Only return the miscellaneous annual expense costs of this budget year, for example 2030. Omit it (or send all) for every year. budget_year is an older name for this parameter and is still accepted; send one of them.
            limit: The most cost records to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching cost record and has_more is true while more pages follow (the X-Total-Count header carries the total too).
            offset: How many cost records to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of cost records you received to $offset.
            budget_year: Older name for filter_by_budget_year, still accepted. The specific budget year that you would like to retrieve miscellaneous annual expense costs for (e.g., 2026).

        https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs
        """
        return Page(self._transport.request(
            "GET", "/v1/financials/misc_annual_expense_costs",
            retry="safe",
            query={"filter_by_budget_year": filter_by_budget_year, "$limit": limit, "$offset": offset, "budget_year": budget_year}))

    def list_all(
        self,
        *,
        filter_by_budget_year: Union[float, NotGiven] = NOT_GIVEN,
        budget_year: Union[float, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[MiscAnnualExpenseCost]:
        """Retrieve Miscellaneous Annual Expense Costs. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_budget_year: Only return the miscellaneous annual expense costs of this budget year, for example 2030. Omit it (or send all) for every year. budget_year is an older name for this parameter and is still accepted; send one of them.
            budget_year: Older name for filter_by_budget_year, still accepted. The specific budget year that you would like to retrieve miscellaneous annual expense costs for (e.g., 2026).
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs
        """
        return pages(lambda offset: self.list(filter_by_budget_year=filter_by_budget_year, budget_year=budget_year, limit=page_size, offset=offset), 0)


class WorkspaceSettingsUsersResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.involvements = WorkspaceSettingsUsersInvolvementsResource(transport)
        self.logs = WorkspaceSettingsUsersLogsResource(transport)
        self.invitations = WorkspaceSettingsUsersInvitationsResource(transport)

    def get(
        self,
        id: str,
    ) -> WorkspaceMemberInfo:
        """Retrieve a Single Workspace User or Resource by ID.

        Args:
            id: The user id of the active user or Resource in this workspace. Use the value from /v1/workspace_settings/users and treat it as text.

        https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-info
        """
        return self._transport.request(
            "GET", "/v1/workspace_settings/users/info",
            retry="safe",
            query={"id": id})

    def list(
        self,
        *,
        filter_by_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_email: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_workspace_role_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_is_resource: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_permissions: Union[bool, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceMember]:
        """Retrieve Workspace Users and Resources.

        Args:
            filter_by_user_ids: Only return the matching active users or Resources. Send one ID or an array of IDs from this workspace's Users list. Omit or send [] for no ID filter. Each ID allows up to 128 characters. IDs are case-sensitive text, not numbers. No matches returns an empty list.
            filter_by_name_contains_text: Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched.
            filter_by_email: Only include the user or Resource with this email address (a Resource's recorded contact email). The whole address must match; letter case, accents and surrounding spaces are ignored.
            filter_by_workspace_role_id: Only include members with this workspace role: 1 (Admin), 2 (Team Member), 3 (Guest) or 4 (Resource). Leave it out for every role.
            filter_by_is_resource: Pass true to return only Resources, or false to return only users who can sign in. Leave it out to include both.
            hydrate_permissions: Pass true to include each user's current effective permissions and all five content restrictions. The default is false, which leaves permissions=null for users. Resources always have permissions=null.
            limit: The most matching records to return (a whole number of 1 or more). Leave it out to return all remaining matching records.
            offset: How many matching records to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
            result_sort: Order workspace members by their opaque user IDs (the default, ascending; membership ID breaks ties), or by display name as ExhibitDay shows it in your workspace's name format, such as `Jane Smith` or `Smith, Jane` (user ID breaks ties). Unsupported values are refused. Use the values exactly as shown (lowercase).

        https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users
        """
        return Page(self._transport.request(
            "GET", "/v1/workspace_settings/users",
            retry="safe",
            query={"filter_by_user_ids": filter_by_user_ids, "filter_by_name_contains_text": filter_by_name_contains_text, "filter_by_email": filter_by_email, "filter_by_workspace_role_id": filter_by_workspace_role_id, "filter_by_is_resource": filter_by_is_resource, "hydrate_permissions": hydrate_permissions, "$limit": limit, "$offset": offset, "$result_sort": result_sort}))

    def list_all(
        self,
        *,
        filter_by_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_email: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_workspace_role_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_is_resource: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_permissions: Union[bool, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceMember]:
        """Retrieve Workspace Users and Resources. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_user_ids: Only return the matching active users or Resources. Send one ID or an array of IDs from this workspace's Users list. Omit or send [] for no ID filter. Each ID allows up to 128 characters. IDs are case-sensitive text, not numbers. No matches returns an empty list.
            filter_by_name_contains_text: Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched.
            filter_by_email: Only include the user or Resource with this email address (a Resource's recorded contact email). The whole address must match; letter case, accents and surrounding spaces are ignored.
            filter_by_workspace_role_id: Only include members with this workspace role: 1 (Admin), 2 (Team Member), 3 (Guest) or 4 (Resource). Leave it out for every role.
            filter_by_is_resource: Pass true to return only Resources, or false to return only users who can sign in. Leave it out to include both.
            hydrate_permissions: Pass true to include each user's current effective permissions and all five content restrictions. The default is false, which leaves permissions=null for users. Resources always have permissions=null.
            result_sort: Order workspace members by their opaque user IDs (the default, ascending; membership ID breaks ties), or by display name as ExhibitDay shows it in your workspace's name format, such as `Jane Smith` or `Smith, Jane` (user ID breaks ties). Unsupported values are refused. Use the values exactly as shown (lowercase).
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users
        """
        return pages(lambda offset: self.list(filter_by_user_ids=filter_by_user_ids, filter_by_name_contains_text=filter_by_name_contains_text, filter_by_email=filter_by_email, filter_by_workspace_role_id=filter_by_workspace_role_id, filter_by_is_resource=filter_by_is_resource, hydrate_permissions=hydrate_permissions, result_sort=result_sort, limit=page_size, offset=offset), 0)


class WorkspaceSettingsLogsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def list(
        self,
        *,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_task_id: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceLog]:
        """Retrieve Workspace Logs.

        Args:
            limit: The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries.
            offset: How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page.
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            filter_by_actor_user_id: Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
            filter_by_log_entry_contains_text: Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
            filter_by_create_timestamp_greater_than_or_equal_to: Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
            filter_by_create_timestamp_smaller_than_or_equal_to: Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
            filter_by_event_id: Only include entries filed under this Event id in your workspace history.
            filter_by_event_tab_id: Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
            filter_by_asset_id: Only include entries filed under this Asset id. Supply a positive whole number.
            filter_by_storage_location_id: Only include entries filed under this Storage Location id. Supply a positive whole number.
            filter_by_task_id: Only include entries filed under this Task id. Supply a positive whole number.

        https://api.exhibitday.com/Help/V1?epf=6&topic=logs#get-v1-workspace_settings-logs
        """
        return Page(self._transport.request(
            "GET", "/v1/workspace_settings/logs",
            retry="safe",
            query={"$limit": limit, "$offset": offset, "$result_sort": result_sort, "filter_by_actor_user_id": filter_by_actor_user_id, "filter_by_log_entry_contains_text": filter_by_log_entry_contains_text, "filter_by_create_timestamp_greater_than_or_equal_to": filter_by_create_timestamp_greater_than_or_equal_to, "filter_by_create_timestamp_smaller_than_or_equal_to": filter_by_create_timestamp_smaller_than_or_equal_to, "filter_by_event_id": filter_by_event_id, "filter_by_event_tab_id": filter_by_event_tab_id, "filter_by_context_type": filter_by_context_type, "filter_by_asset_id": filter_by_asset_id, "filter_by_storage_location_id": filter_by_storage_location_id, "filter_by_task_id": filter_by_task_id}))

    def list_all(
        self,
        *,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_actor_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_log_entry_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_create_timestamp_smaller_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_tab_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_context_type: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_task_id: Union[int, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[WorkspaceLog]:
        """Retrieve Workspace Logs. Reads every page for you, one page at a time as you loop.

        Args:
            result_sort: Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase).
            filter_by_actor_user_id: Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information.
            filter_by_log_entry_contains_text: Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards.
            filter_by_create_timestamp_greater_than_or_equal_to: Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second.
            filter_by_create_timestamp_smaller_than_or_equal_to: Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound.
            filter_by_event_id: Only include entries filed under this Event id in your workspace history.
            filter_by_event_tab_id: Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs.
            filter_by_context_type: Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive.
            filter_by_asset_id: Only include entries filed under this Asset id. Supply a positive whole number.
            filter_by_storage_location_id: Only include entries filed under this Storage Location id. Supply a positive whole number.
            filter_by_task_id: Only include entries filed under this Task id. Supply a positive whole number.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=6&topic=logs#get-v1-workspace_settings-logs
        """
        return pages(lambda offset: self.list(result_sort=result_sort, filter_by_actor_user_id=filter_by_actor_user_id, filter_by_log_entry_contains_text=filter_by_log_entry_contains_text, filter_by_create_timestamp_greater_than_or_equal_to=filter_by_create_timestamp_greater_than_or_equal_to, filter_by_create_timestamp_smaller_than_or_equal_to=filter_by_create_timestamp_smaller_than_or_equal_to, filter_by_event_id=filter_by_event_id, filter_by_event_tab_id=filter_by_event_tab_id, filter_by_context_type=filter_by_context_type, filter_by_asset_id=filter_by_asset_id, filter_by_storage_location_id=filter_by_storage_location_id, filter_by_task_id=filter_by_task_id, limit=page_size, offset=offset), 0)


class EventsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.dates = EventsDatesResource(transport)
        self.binder = EventsBinderResource(transport)
        self.attachments = EventsAttachmentsResource(transport)
        self.custom_field_files = EventsCustomFieldFilesResource(transport)
        self.information_files = EventsInformationFilesResource(transport)
        self.booth_invoice = EventsBoothInvoiceResource(transport)
        self.booth_services = EventsBoothServicesResource(transport)
        self.staff = EventsStaffResource(transport)
        self.travel_reservations = EventsTravelReservationsResource(transport)
        self.giveaways = EventsGiveawaysResource(transport)
        self.shipments = EventsShipmentsResource(transport)
        self.sponsorships = EventsSponsorshipsResource(transport)
        self.playbook_activities = EventsPlaybookActivitiesResource(transport)
        self.playbook_activity_costs = EventsPlaybookActivityCostsResource(transport)
        self.misc_expenses_credits = EventsMiscExpensesCreditsResource(transport)
        self.objectives = EventsObjectivesResource(transport)
        self.logs = EventsLogsResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Event:
        """Retrieve a Single Event by ID.

        Args:
            id: The ID of the Event you want to retrieve.
            include_record_revision: Set to true to include record_revision for a later Event update.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-info
        """
        return self._transport.request(
            "GET", "/v1/events/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_start_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_start_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_end_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_end_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_participation_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_format_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_star_rating: Union[float, NotGiven] = NOT_GIVEN,
        filter_by_event_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_tasks: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_task_sections_list: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_event_misc_expenses_and_credits: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_roo_score: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_custom_fields: Union[bool, NotGiven] = NOT_GIVEN,
        event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_category: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[Event]:
        """Retrieve Events.

        Args:
            filter_by_event_name_contains_text: Text to find anywhere in the Event name.
            filter_by_start_date_greater_than_or_equal_to: Include Events that start on or after this date.
            filter_by_start_date_smaller_than_or_equal_to: Include Events that start on or before this date.
            filter_by_end_date_greater_than_or_equal_to: Include Events that end on or after this date.
            filter_by_end_date_smaller_than_or_equal_to: Include Events that end on or before this date.
            filter_by_event_participation_type_id: Only include Events with this Participation Status ID.
            filter_by_event_format_id: Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored.
            filter_by_event_star_rating: Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error.
            filter_by_event_tag: Only include Events with this tag.
            filter_by_integration_metadata_field_1: Only include Events whose integration metadata field 1 matches this value.
            filter_by_integration_metadata_field_2: Only include Events whose integration metadata field 2 matches this value.
            filter_by_integration_metadata_field_3: Only include Events whose integration metadata field 3 matches this value.
            filter_by_integration_metadata_field_4: Only include Events whose integration metadata field 4 matches this value.
            filter_by_integration_metadata_field_5: Only include Events whose integration metadata field 5 matches this value.
            hydrate_tasks: Set to true to include each Event's Tasks.
            hydrate_task_sections_list: Set to true to include each Event's Task Sections.
            hydrate_event_misc_expenses_and_credits: Set to true to include each Event's Misc. Expenses & Credits.
            hydrate_roo_score: Set to true to include the ROO score for each full Event.
            hydrate_custom_fields: Set to true to include each Event's custom-field values.
            event_id: Only include the Event with this ID.
            filter_by_event_start_date_category: Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
            filter_by_custom_field_value_setting_id: The ID of the custom text or dropdown field to filter.
            filter_by_custom_field_value_setting_value: The value to match in the selected custom field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form.
            result_sort: How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include Events added or updated at or after this date and time.
            limit: The maximum number of Events to return. Omit to return all remaining matches.
            offset: How many matching Events to skip. To get the next page, add the number of Events you received to the current offset.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
        """
        return Page(self._transport.request(
            "GET", "/v1/events",
            retry="safe",
            query={"filter_by_event_name_contains_text": filter_by_event_name_contains_text, "filter_by_start_date_greater_than_or_equal_to": filter_by_start_date_greater_than_or_equal_to, "filter_by_start_date_smaller_than_or_equal_to": filter_by_start_date_smaller_than_or_equal_to, "filter_by_end_date_greater_than_or_equal_to": filter_by_end_date_greater_than_or_equal_to, "filter_by_end_date_smaller_than_or_equal_to": filter_by_end_date_smaller_than_or_equal_to, "filter_by_event_participation_type_id": filter_by_event_participation_type_id, "filter_by_event_format_id": filter_by_event_format_id, "filter_by_event_star_rating": filter_by_event_star_rating, "filter_by_event_tag": filter_by_event_tag, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "hydrate_tasks": hydrate_tasks, "hydrate_task_sections_list": hydrate_task_sections_list, "hydrate_event_misc_expenses_and_credits": hydrate_event_misc_expenses_and_credits, "hydrate_roo_score": hydrate_roo_score, "hydrate_custom_fields": hydrate_custom_fields, "event_id": event_id, "filter_by_event_start_date_category": filter_by_event_start_date_category, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_event_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_start_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_start_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_end_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_end_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_participation_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_format_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_star_rating: Union[float, NotGiven] = NOT_GIVEN,
        filter_by_event_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_tasks: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_task_sections_list: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_event_misc_expenses_and_credits: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_roo_score: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_custom_fields: Union[bool, NotGiven] = NOT_GIVEN,
        event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_category: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[Event]:
        """Retrieve Events. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_name_contains_text: Text to find anywhere in the Event name.
            filter_by_start_date_greater_than_or_equal_to: Include Events that start on or after this date.
            filter_by_start_date_smaller_than_or_equal_to: Include Events that start on or before this date.
            filter_by_end_date_greater_than_or_equal_to: Include Events that end on or after this date.
            filter_by_end_date_smaller_than_or_equal_to: Include Events that end on or before this date.
            filter_by_event_participation_type_id: Only include Events with this Participation Status ID.
            filter_by_event_format_id: Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored.
            filter_by_event_star_rating: Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error.
            filter_by_event_tag: Only include Events with this tag.
            filter_by_integration_metadata_field_1: Only include Events whose integration metadata field 1 matches this value.
            filter_by_integration_metadata_field_2: Only include Events whose integration metadata field 2 matches this value.
            filter_by_integration_metadata_field_3: Only include Events whose integration metadata field 3 matches this value.
            filter_by_integration_metadata_field_4: Only include Events whose integration metadata field 4 matches this value.
            filter_by_integration_metadata_field_5: Only include Events whose integration metadata field 5 matches this value.
            hydrate_tasks: Set to true to include each Event's Tasks.
            hydrate_task_sections_list: Set to true to include each Event's Task Sections.
            hydrate_event_misc_expenses_and_credits: Set to true to include each Event's Misc. Expenses & Credits.
            hydrate_roo_score: Set to true to include the ROO score for each full Event.
            hydrate_custom_fields: Set to true to include each Event's custom-field values.
            event_id: Only include the Event with this ID.
            filter_by_event_start_date_category: Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
            filter_by_custom_field_value_setting_id: The ID of the custom text or dropdown field to filter.
            filter_by_custom_field_value_setting_value: The value to match in the selected custom field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form.
            result_sort: How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include Events added or updated at or after this date and time.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
        """
        return pages(lambda offset: self.list(filter_by_event_name_contains_text=filter_by_event_name_contains_text, filter_by_start_date_greater_than_or_equal_to=filter_by_start_date_greater_than_or_equal_to, filter_by_start_date_smaller_than_or_equal_to=filter_by_start_date_smaller_than_or_equal_to, filter_by_end_date_greater_than_or_equal_to=filter_by_end_date_greater_than_or_equal_to, filter_by_end_date_smaller_than_or_equal_to=filter_by_end_date_smaller_than_or_equal_to, filter_by_event_participation_type_id=filter_by_event_participation_type_id, filter_by_event_format_id=filter_by_event_format_id, filter_by_event_star_rating=filter_by_event_star_rating, filter_by_event_tag=filter_by_event_tag, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, hydrate_tasks=hydrate_tasks, hydrate_task_sections_list=hydrate_task_sections_list, hydrate_event_misc_expenses_and_credits=hydrate_event_misc_expenses_and_credits, hydrate_roo_score=hydrate_roo_score, hydrate_custom_fields=hydrate_custom_fields, event_id=event_id, filter_by_event_start_date_category=filter_by_event_start_date_category, filter_by_custom_field_value_setting_id=filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value=filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match=filter_by_custom_field_value_setting_match, result_sort=result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to=filter_by_last_update_timestamp_greater_than_or_equal_to, limit=page_size, offset=offset), 0)

    def list_lites(
        self,
        *,
        filter_by_event_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_start_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_start_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_end_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_end_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_participation_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_format_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_star_rating: Union[float, NotGiven] = NOT_GIVEN,
        filter_by_event_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_tasks: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_task_sections_list: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_event_misc_expenses_and_credits: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_roo_score: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_custom_fields: Union[bool, NotGiven] = NOT_GIVEN,
        event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_category: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[EventLite]:
        """Retrieve Events (shorter records).

        Args:
            filter_by_event_name_contains_text: Text to find anywhere in the Event name.
            filter_by_start_date_greater_than_or_equal_to: Include Events that start on or after this date.
            filter_by_start_date_smaller_than_or_equal_to: Include Events that start on or before this date.
            filter_by_end_date_greater_than_or_equal_to: Include Events that end on or after this date.
            filter_by_end_date_smaller_than_or_equal_to: Include Events that end on or before this date.
            filter_by_event_participation_type_id: Only include Events with this Participation Status ID.
            filter_by_event_format_id: Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored.
            filter_by_event_star_rating: Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error.
            filter_by_event_tag: Only include Events with this tag.
            filter_by_integration_metadata_field_1: Only include Events whose integration metadata field 1 matches this value.
            filter_by_integration_metadata_field_2: Only include Events whose integration metadata field 2 matches this value.
            filter_by_integration_metadata_field_3: Only include Events whose integration metadata field 3 matches this value.
            filter_by_integration_metadata_field_4: Only include Events whose integration metadata field 4 matches this value.
            filter_by_integration_metadata_field_5: Only include Events whose integration metadata field 5 matches this value.
            hydrate_tasks: Set to true to include each Event's Tasks.
            hydrate_task_sections_list: Set to true to include each Event's Task Sections.
            hydrate_event_misc_expenses_and_credits: Set to true to include each Event's Misc. Expenses & Credits.
            hydrate_roo_score: Set to true to include the ROO score for each full Event.
            hydrate_custom_fields: Set to true to include each Event's custom-field values.
            event_id: Only include the Event with this ID.
            filter_by_event_start_date_category: Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
            filter_by_custom_field_value_setting_id: The ID of the custom text or dropdown field to filter.
            filter_by_custom_field_value_setting_value: The value to match in the selected custom field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form.
            result_sort: How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include Events added or updated at or after this date and time.
            limit: The maximum number of Events to return. Omit to return all remaining matches.
            offset: How many matching Events to skip. To get the next page, add the number of Events you received to the current offset.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
        """
        return Page(self._transport.request(
            "GET", "/v1/events",
            retry="safe",
            query={"filter_by_event_name_contains_text": filter_by_event_name_contains_text, "filter_by_start_date_greater_than_or_equal_to": filter_by_start_date_greater_than_or_equal_to, "filter_by_start_date_smaller_than_or_equal_to": filter_by_start_date_smaller_than_or_equal_to, "filter_by_end_date_greater_than_or_equal_to": filter_by_end_date_greater_than_or_equal_to, "filter_by_end_date_smaller_than_or_equal_to": filter_by_end_date_smaller_than_or_equal_to, "filter_by_event_participation_type_id": filter_by_event_participation_type_id, "filter_by_event_format_id": filter_by_event_format_id, "filter_by_event_star_rating": filter_by_event_star_rating, "filter_by_event_tag": filter_by_event_tag, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "hydrate_tasks": hydrate_tasks, "hydrate_task_sections_list": hydrate_task_sections_list, "hydrate_event_misc_expenses_and_credits": hydrate_event_misc_expenses_and_credits, "hydrate_roo_score": hydrate_roo_score, "hydrate_custom_fields": hydrate_custom_fields, "event_id": event_id, "filter_by_event_start_date_category": filter_by_event_start_date_category, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset, "$return_event_lites": True}))

    def list_all_lites(
        self,
        *,
        filter_by_event_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_start_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_start_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_end_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_end_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_event_participation_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_format_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_star_rating: Union[float, NotGiven] = NOT_GIVEN,
        filter_by_event_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_tasks: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_task_sections_list: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_event_misc_expenses_and_credits: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_roo_score: Union[bool, NotGiven] = NOT_GIVEN,
        hydrate_custom_fields: Union[bool, NotGiven] = NOT_GIVEN,
        event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_event_start_date_category: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[EventLite]:
        """Retrieve Events (shorter records). Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_name_contains_text: Text to find anywhere in the Event name.
            filter_by_start_date_greater_than_or_equal_to: Include Events that start on or after this date.
            filter_by_start_date_smaller_than_or_equal_to: Include Events that start on or before this date.
            filter_by_end_date_greater_than_or_equal_to: Include Events that end on or after this date.
            filter_by_end_date_smaller_than_or_equal_to: Include Events that end on or before this date.
            filter_by_event_participation_type_id: Only include Events with this Participation Status ID.
            filter_by_event_format_id: Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored.
            filter_by_event_star_rating: Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error.
            filter_by_event_tag: Only include Events with this tag.
            filter_by_integration_metadata_field_1: Only include Events whose integration metadata field 1 matches this value.
            filter_by_integration_metadata_field_2: Only include Events whose integration metadata field 2 matches this value.
            filter_by_integration_metadata_field_3: Only include Events whose integration metadata field 3 matches this value.
            filter_by_integration_metadata_field_4: Only include Events whose integration metadata field 4 matches this value.
            filter_by_integration_metadata_field_5: Only include Events whose integration metadata field 5 matches this value.
            hydrate_tasks: Set to true to include each Event's Tasks.
            hydrate_task_sections_list: Set to true to include each Event's Task Sections.
            hydrate_event_misc_expenses_and_credits: Set to true to include each Event's Misc. Expenses & Credits.
            hydrate_roo_score: Set to true to include the ROO score for each full Event.
            hydrate_custom_fields: Set to true to include each Event's custom-field values.
            event_id: Only include the Event with this ID.
            filter_by_event_start_date_category: Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored.
            filter_by_custom_field_value_setting_id: The ID of the custom text or dropdown field to filter.
            filter_by_custom_field_value_setting_value: The value to match in the selected custom field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form.
            result_sort: How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include Events added or updated at or after this date and time.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
        """
        return pages(lambda offset: self.list_lites(filter_by_event_name_contains_text=filter_by_event_name_contains_text, filter_by_start_date_greater_than_or_equal_to=filter_by_start_date_greater_than_or_equal_to, filter_by_start_date_smaller_than_or_equal_to=filter_by_start_date_smaller_than_or_equal_to, filter_by_end_date_greater_than_or_equal_to=filter_by_end_date_greater_than_or_equal_to, filter_by_end_date_smaller_than_or_equal_to=filter_by_end_date_smaller_than_or_equal_to, filter_by_event_participation_type_id=filter_by_event_participation_type_id, filter_by_event_format_id=filter_by_event_format_id, filter_by_event_star_rating=filter_by_event_star_rating, filter_by_event_tag=filter_by_event_tag, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, hydrate_tasks=hydrate_tasks, hydrate_task_sections_list=hydrate_task_sections_list, hydrate_event_misc_expenses_and_credits=hydrate_event_misc_expenses_and_credits, hydrate_roo_score=hydrate_roo_score, hydrate_custom_fields=hydrate_custom_fields, event_id=event_id, filter_by_event_start_date_category=filter_by_event_start_date_category, filter_by_custom_field_value_setting_id=filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value=filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match=filter_by_custom_field_value_setting_match, result_sort=result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to=filter_by_last_update_timestamp_greater_than_or_equal_to, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        name: str,
        start_date: Date,
        end_date: Date,
        format_id: Union[int, NotGiven] = NOT_GIVEN,
        participation_type_id: Union[int, NotGiven] = NOT_GIVEN,
        star_rating: Union[float, NotGiven] = NOT_GIVEN,
        tags: Union[str, NotGiven] = NOT_GIVEN,
        booth_reservation_status_id: Union[int, NotGiven] = NOT_GIVEN,
        booth_reserve_by_date: Union[Date, NotGiven] = NOT_GIVEN,
        booth_date_reserved: Union[Date, NotGiven] = NOT_GIVEN,
        integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> Event:
        """Add an Event.

        Args:
            name: The name of the new Event.
            start_date: The Event's start date.
            end_date: The Event's end date.
            format_id: The Event format. Omit, leave blank or send JSON `null` to use In-Person. Named formats are also accepted; spaces, hyphens and underscores in a name are ignored.
            participation_type_id: The Event's Participation Status ID.
            star_rating: The Event's star rating. Omit, leave blank or send JSON `null` to create it with no stars. Forms such as `3 stars`, `3-star` or `3_star` are also accepted.
            tags: The new Event's tags, as a comma-separated list or a JSON array of names.
            booth_reservation_status_id: The Booth tab reservation status.
            booth_reserve_by_date: The Booth tab reserve-by date.
            booth_date_reserved: The Booth tab date reserved.
            integration_metadata_field_1: Your integration's own text about this Event.
            integration_metadata_field_2: Your integration's own text about this Event.
            integration_metadata_field_3: Your integration's own text about this Event.
            integration_metadata_field_4: Your integration's own text about this Event.
            integration_metadata_field_5: Your integration's own text about this Event.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1#post-v1-events
        """
        return self._transport.request(
            "POST", "/v1/events",
            retry="safe_with_idempotency_key",
            body={"name": name, "start_date": start_date, "end_date": end_date, "format_id": format_id, "participation_type_id": participation_type_id, "star_rating": star_rating, "tags": tags, "booth_reservation_status_id": booth_reservation_status_id, "booth_reserve_by_date": booth_reserve_by_date, "booth_date_reserved": booth_date_reserved, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        start_date: Union[Date, NotGiven] = NOT_GIVEN,
        end_date: Union[Date, NotGiven] = NOT_GIVEN,
        participation_type_id: Union[int, NotGiven] = NOT_GIVEN,
        format_id: Union[int, NotGiven] = NOT_GIVEN,
        star_rating: Union[Optional[float], NotGiven] = NOT_GIVEN,
        tags: Union[Optional[str], NotGiven] = NOT_GIVEN,
        website_url: Union[Optional[str], NotGiven] = NOT_GIVEN,
        venue_name: Union[Optional[str], NotGiven] = NOT_GIVEN,
        venue_address: Union[Optional[str], NotGiven] = NOT_GIVEN,
        booth_size: Union[Optional[str], NotGiven] = NOT_GIVEN,
        booth_number: Union[Optional[str], NotGiven] = NOT_GIVEN,
        event_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        booth_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        budget_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        roi_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        booth_reservation_cost: Union[Optional[Union[float, Decimal, CostInput]], NotGiven] = NOT_GIVEN,
        booth_reservation_payment_status_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        booth_reservation_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        booth_reservation_next_payment_due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        booth_reservation_payment_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        booth_reservation_status_id: Union[int, NotGiven] = NOT_GIVEN,
        booth_reserve_by_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        booth_date_reserved: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        budget_booth_reservation: Union[Optional[float], NotGiven] = NOT_GIVEN,
        budget_booth_services: Union[Optional[float], NotGiven] = NOT_GIVEN,
        budget_attendee_registrations: Union[Optional[float], NotGiven] = NOT_GIVEN,
        budget_travel: Union[Optional[float], NotGiven] = NOT_GIVEN,
        budget_giveaways: Union[Optional[float], NotGiven] = NOT_GIVEN,
        budget_shipments: Union[Optional[float], NotGiven] = NOT_GIVEN,
        budget_event_activities: Union[Optional[float], NotGiven] = NOT_GIVEN,
        budget_misc_expenses: Union[Optional[float], NotGiven] = NOT_GIVEN,
        budget_sponsorships: Union[Optional[float], NotGiven] = NOT_GIVEN,
        roi_num_leads: Union[Optional[float], NotGiven] = NOT_GIVEN,
        roi_num_impressions_booth: Union[Optional[float], NotGiven] = NOT_GIVEN,
        roi_num_impressions_sponsorships: Union[Optional[float], NotGiven] = NOT_GIVEN,
        roi_num_impressions_media: Union[Optional[float], NotGiven] = NOT_GIVEN,
        roi_num_meetings_existing_customers: Union[Optional[float], NotGiven] = NOT_GIVEN,
        roi_num_meetings_new_customers: Union[Optional[float], NotGiven] = NOT_GIVEN,
        roi_amount_actual_sales: Union[Optional[float], NotGiven] = NOT_GIVEN,
        roi_amount_potential_sales: Union[Optional[float], NotGiven] = NOT_GIVEN,
        integration_metadata_field_1: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_2: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_3: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_4: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_5: Union[Optional[str], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update an Event.

        Args:
            id: The ID of the Event you want to update.
            name: The new Event name.
            start_date: The Event's new start date.
            end_date: The Event's new end date.
            participation_type_id: The new Participation Status ID.
            format_id: The new Event format. Omit or leave blank to keep it. JSON `null` is refused because an Event must have a format. Named formats are also accepted; spaces, hyphens and underscores in a name are ignored.
            star_rating: The new star rating. Omit or leave blank to keep it; `null` removes all stars. Forms such as `3 stars`, `3-star` or `3_star` are also accepted.
            tags: The complete list of Event tags, as a comma-separated list or a JSON array of names.
            website_url: The Event website URL.
            venue_name: The venue name.
            venue_address: The venue address.
            booth_size: Your booth dimensions or size.
            booth_number: Your booth number.
            event_notes: The notes shown on the Event's Information tab.
            booth_notes: The notes shown on the Event's Booth tab.
            budget_notes: The notes shown on the Event's Budget tab.
            roi_notes: The notes shown on the Event's ROI tab.
            booth_reservation_cost: The Booth Reservation cost, as a number or cost object. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            booth_reservation_payment_status_id: The Booth Reservation payment status. Omit or leave blank to keep it; null resets it to N/A. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            booth_reservation_payment_due_date: The Booth Reservation payment due date. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            booth_reservation_next_payment_due_date: The next partial payment date for the Booth Reservation. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            booth_reservation_payment_notes: Notes about the Booth Reservation payment. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            booth_reservation_status_id: The Booth tab reservation status.
            booth_reserve_by_date: The Booth tab reserve-by date.
            booth_date_reserved: The Booth tab date reserved.
            budget_booth_reservation: The Booth Reservation budget for this Event.
            budget_booth_services: The Booth Services budget for this Event.
            budget_attendee_registrations: The Attendee / Registration budget for this Event.
            budget_travel: The Travel budget for this Event.
            budget_giveaways: The Giveaways budget for this Event.
            budget_shipments: The Shipments budget for this Event.
            budget_event_activities: The Event Activities budget (costs on the Playbook tab) for this Event.
            budget_misc_expenses: The Misc. Expenses budget for this Event.
            budget_sponsorships: The Sponsorships budget for this Event.
            roi_num_leads: The number of leads generated attributable to this Event.
            roi_num_impressions_booth: The number of Booth impressions or walk-bys attributable to this Event.
            roi_num_impressions_sponsorships: The number of Sponsorship impressions attributable to this Event.
            roi_num_impressions_media: The number of social or traditional media impressions attributable to this Event.
            roi_num_meetings_existing_customers: The number of meetings with existing customers attributable to this Event.
            roi_num_meetings_new_customers: The number of meetings with new or potential customers attributable to this Event.
            roi_amount_actual_sales: The sales amount already closed and attributable to this Event.
            roi_amount_potential_sales: The additional potential sales amount attributable to this Event.
            integration_metadata_field_1: Your integration's own text about this Event.
            integration_metadata_field_2: Your integration's own text about this Event.
            integration_metadata_field_3: Your integration's own text about this Event.
            integration_metadata_field_4: Your integration's own text about this Event.
            integration_metadata_field_5: Your integration's own text about this Event.
            expected_revision: The record_revision from your last read. Send it to avoid overwriting a later change.

        https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events
        """
        return self._transport.request(
            "PATCH", "/v1/events",
            retry="not_safe",
            body={"id": id, "name": name, "start_date": start_date, "end_date": end_date, "participation_type_id": participation_type_id, "format_id": format_id, "star_rating": star_rating, "tags": tags, "website_url": website_url, "venue_name": venue_name, "venue_address": venue_address, "booth_size": booth_size, "booth_number": booth_number, "event_notes": event_notes, "booth_notes": booth_notes, "budget_notes": budget_notes, "roi_notes": roi_notes, "booth_reservation_cost": booth_reservation_cost, "booth_reservation_payment_status_id": booth_reservation_payment_status_id, "booth_reservation_payment_due_date": booth_reservation_payment_due_date, "booth_reservation_next_payment_due_date": booth_reservation_next_payment_due_date, "booth_reservation_payment_notes": booth_reservation_payment_notes, "booth_reservation_status_id": booth_reservation_status_id, "booth_reserve_by_date": booth_reserve_by_date, "booth_date_reserved": booth_date_reserved, "budget_booth_reservation": budget_booth_reservation, "budget_booth_services": budget_booth_services, "budget_attendee_registrations": budget_attendee_registrations, "budget_travel": budget_travel, "budget_giveaways": budget_giveaways, "budget_shipments": budget_shipments, "budget_event_activities": budget_event_activities, "budget_misc_expenses": budget_misc_expenses, "budget_sponsorships": budget_sponsorships, "roi_num_leads": roi_num_leads, "roi_num_impressions_booth": roi_num_impressions_booth, "roi_num_impressions_sponsorships": roi_num_impressions_sponsorships, "roi_num_impressions_media": roi_num_impressions_media, "roi_num_meetings_existing_customers": roi_num_meetings_existing_customers, "roi_num_meetings_new_customers": roi_num_meetings_new_customers, "roi_amount_actual_sales": roi_amount_actual_sales, "roi_amount_potential_sales": roi_amount_potential_sales, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete an Event.

        Args:
            id: The ID of the Event you want to delete.

        https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events
        """
        return self._transport.request(
            "DELETE", "/v1/events",
            retry="not_safe",
            query={"id": id})

    def copy(
        self,
        *,
        event_id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        start_date: Union[str, NotGiven] = NOT_GIVEN,
        end_date: Union[str, NotGiven] = NOT_GIVEN,
        participation_type_id: Union[int, NotGiven] = NOT_GIVEN,
        copy_info: Union[bool, NotGiven] = NOT_GIVEN,
        copy_tasks: Union[bool, NotGiven] = NOT_GIVEN,
        copy_booth: Union[bool, NotGiven] = NOT_GIVEN,
        copy_staff: Union[bool, NotGiven] = NOT_GIVEN,
        copy_travel: Union[bool, NotGiven] = NOT_GIVEN,
        copy_shipments: Union[bool, NotGiven] = NOT_GIVEN,
        copy_giveaways: Union[bool, NotGiven] = NOT_GIVEN,
        copy_sponsorships: Union[bool, NotGiven] = NOT_GIVEN,
        copy_playbook: Union[bool, NotGiven] = NOT_GIVEN,
        copy_misc_expenses_credits: Union[bool, NotGiven] = NOT_GIVEN,
        copy_budget: Union[bool, NotGiven] = NOT_GIVEN,
        copy_special_tab: Union[bool, NotGiven] = NOT_GIVEN,
        copy_objectives: Union[bool, NotGiven] = NOT_GIVEN,
        copy_booth_costs: Union[bool, NotGiven] = NOT_GIVEN,
        copy_staff_costs: Union[bool, NotGiven] = NOT_GIVEN,
        copy_travel_costs: Union[bool, NotGiven] = NOT_GIVEN,
        copy_shipments_costs: Union[bool, NotGiven] = NOT_GIVEN,
        copy_giveaways_costs: Union[bool, NotGiven] = NOT_GIVEN,
        copy_sponsorships_costs: Union[bool, NotGiven] = NOT_GIVEN,
        copy_misc_expenses_credits_costs: Union[bool, NotGiven] = NOT_GIVEN,
        copy_playbook_costs: Union[bool, NotGiven] = NOT_GIVEN,
        copy_info_dates: Union[bool, NotGiven] = NOT_GIVEN,
        keep_task_assignees: Union[bool, NotGiven] = NOT_GIVEN,
        copy_objective_scores: Union[bool, NotGiven] = NOT_GIVEN,
        notify: Union[bool, NotGiven] = NOT_GIVEN,
        task_due_date_mode: Union[str, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> EventCopyResult:
        """Copy an Event.

        Args:
            event_id: The ID of the existing Event to copy in your workspace. Get a current ID from GET /v1/events.
            name: The new Event's name. Omit it to use Copy of followed by the source Event's name, shortened to fit if necessary. An explicitly blank or null name is refused unless $ignore_params_with_empty_values is enabled.
            start_date: The new start date in yyyy-MM-dd format. Supply both dates or omit both to keep the source Event's dates.
            end_date: The new end date in yyyy-MM-dd format, on or after start_date. Supply both dates or omit both.
            participation_type_id: An available Event participation status ID. Omit it to keep the source status if it is still available, or use Considering when it is no longer available.
            copy_info: Copy the Information fields and their saved documents and custom fields. Omitted, blank or null uses the documented default.
            copy_tasks: Copy Tasks, their named sections and saved attachments. Omitted, blank or null uses the documented default.
            copy_booth: Copy Booth details, Booth Services and their saved file attachments. Omitted, blank or null uses the documented default.
            copy_staff: Copy Attendee / Registration records and their saved file attachments. Omitted, blank or null uses the documented default.
            copy_travel: Copy Travel Reservations and their saved file attachments. Omitted, blank or null uses the documented default.
            copy_shipments: Copy Shipments, their Shipment Components and their saved file attachments. Omitted, blank or null uses the documented default.
            copy_giveaways: Copy Giveaways and their saved file attachments. Omitted, blank or null uses the documented default.
            copy_sponsorships: Copy Sponsorships and their saved file attachments. Omitted, blank or null uses the documented default.
            copy_playbook: Copy Playbook Activities and their saved file attachments. Omitted, blank or null uses the documented default.
            copy_misc_expenses_credits: Copy Misc. Expenses & Credits and their saved file attachments. Omitted, blank or null uses the documented default.
            copy_budget: Copy the Event's budget amounts and budget notes. Omitted, blank or null uses the documented default.
            copy_special_tab: Copy the Special tab's custom fields. Omitted, blank or null uses the documented default.
            copy_objectives: Copy the Event Objectives and their priorities. Omitted, blank or null uses the documented default.
            copy_booth_costs: Also copy Booth Reservation and Booth Service costs, payment information and invoice attachments when copy_booth is true. Omitted, blank or null uses the documented default.
            copy_staff_costs: Also copy Attendee / Registration costs, payment information and invoice attachments when copy_staff is true. Omitted, blank or null uses the documented default.
            copy_travel_costs: Also copy Travel costs, payment information and invoice attachments when copy_travel is true. Omitted, blank or null uses the documented default.
            copy_shipments_costs: Also copy Shipment costs, payment information and invoice attachments when copy_shipments is true. Omitted, blank or null uses the documented default.
            copy_giveaways_costs: Also copy Giveaway costs, payment information and invoice attachments when copy_giveaways is true. Omitted, blank or null uses the documented default.
            copy_sponsorships_costs: Also copy Sponsorship costs, payment information and invoice attachments when copy_sponsorships is true. Omitted, blank or null uses the documented default.
            copy_misc_expenses_credits_costs: Also copy Misc. Expense / Credit amounts, payment information and invoice attachments when copy_misc_expenses_credits is true. Omitted, blank or null uses the documented default.
            copy_playbook_costs: Also copy Playbook Activity Costs and their invoice attachments when copy_playbook is true. Omitted, blank or null uses the documented default.
            copy_info_dates: Keep saved Information dates when copy_info is true. Omitted, blank or null uses the documented default.
            keep_task_assignees: Keep the source Tasks' stored assignee and tagged-people associations when copy_tasks is true. The default creates unassigned Tasks without tagged people. Omitted, blank or null uses the documented default.
            copy_objective_scores: Keep Objective achievement scores and return-on-objectives notes when copy_objectives is true. Omitted, blank or null uses the documented default.
            notify: Allow the usual copied-Event notifications for eligible copied people. Send false to suppress that copied batch; due-date reminders remain a separate behavior. Omitted, blank or null uses the documented default.
            task_due_date_mode: How copied Tasks get due dates when copy_tasks is true. none leaves them empty; same_date keeps the stored dates; same_offset keeps each Task's calendar-day offset from the Event start date, applied to the new start date. Default: none.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-copy
        """
        return self._transport.request(
            "POST", "/v1/events/copy",
            retry="safe_with_idempotency_key",
            body={"event_id": event_id, "name": name, "start_date": start_date, "end_date": end_date, "participation_type_id": participation_type_id, "copy_info": copy_info, "copy_tasks": copy_tasks, "copy_booth": copy_booth, "copy_staff": copy_staff, "copy_travel": copy_travel, "copy_shipments": copy_shipments, "copy_giveaways": copy_giveaways, "copy_sponsorships": copy_sponsorships, "copy_playbook": copy_playbook, "copy_misc_expenses_credits": copy_misc_expenses_credits, "copy_budget": copy_budget, "copy_special_tab": copy_special_tab, "copy_objectives": copy_objectives, "copy_booth_costs": copy_booth_costs, "copy_staff_costs": copy_staff_costs, "copy_travel_costs": copy_travel_costs, "copy_shipments_costs": copy_shipments_costs, "copy_giveaways_costs": copy_giveaways_costs, "copy_sponsorships_costs": copy_sponsorships_costs, "copy_misc_expenses_credits_costs": copy_misc_expenses_credits_costs, "copy_playbook_costs": copy_playbook_costs, "copy_info_dates": copy_info_dates, "keep_task_assignees": keep_task_assignees, "copy_objective_scores": copy_objective_scores, "notify": notify, "task_due_date_mode": task_due_date_mode},
            idempotency_key=idempotency_key)


class RelatedItemsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def get(
        self,
        id: int,
    ) -> RelatedItemLinkDetail:
        """Retrieve a Related Item Link.

        Args:
            id: The link's ID, from the record's links or GET /v1/related_items.

        https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items-info
        """
        return self._transport.request(
            "GET", "/v1/related_items/info",
            retry="safe",
            query={"id": id})

    def list(
        self,
        source_item_type_id: int,
        source_item_id: int,
        *,
        source_item_asset_type_id: Union[int, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[RelatedItemLink]:
        """Retrieve Related Items.

        Args:
            source_item_type_id: The type of the record whose links you want: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration.
            source_item_id: The ID of the record whose links you want, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services)
            source_item_asset_type_id: Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type.
            limit: The most links to return: a positive whole number. Leave it out to return all remaining links.
            offset: How many links to skip: zero or a positive whole number; zero by default.

        https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items
        """
        return Page(self._transport.request(
            "GET", "/v1/related_items",
            retry="safe",
            query={"source_item_type_id": source_item_type_id, "source_item_id": source_item_id, "source_item_asset_type_id": source_item_asset_type_id, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        source_item_type_id: int,
        source_item_id: int,
        *,
        source_item_asset_type_id: Union[int, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[RelatedItemLink]:
        """Retrieve Related Items. Reads every page for you, one page at a time as you loop.

        Args:
            source_item_type_id: The type of the record whose links you want: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration.
            source_item_id: The ID of the record whose links you want, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services)
            source_item_asset_type_id: Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items
        """
        return pages(lambda offset: self.list(source_item_type_id, source_item_id, source_item_asset_type_id=source_item_asset_type_id, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        source_item_type_id: int,
        source_item_id: int,
        related_items: Sequence[RelatedItemsRelatedItemsInputItem],
        source_item_asset_type_id: Union[int, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> RelatedItemsLinkResult:
        """Link Related Items.

        Args:
            source_item_type_id: The type of the record you are linking from: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration.
            source_item_id: The ID of the record you are linking from, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services)
            related_items: The record or records to link: one JSON object or a JSON array of up to 100 objects, each with related_item_type_id, related_item_id and, for Asset Reservations only, related_item_asset_type_id (1 Capital, 2 Collateral).
            source_item_asset_type_id: Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#post-v1-related_items
        """
        return self._transport.request(
            "POST", "/v1/related_items",
            retry="safe_with_idempotency_key",
            body={"source_item_type_id": source_item_type_id, "source_item_id": source_item_id, "related_items": related_items, "source_item_asset_type_id": source_item_asset_type_id},
            idempotency_key=idempotency_key)

    def delete(
        self,
        ids: str,
    ) -> RelatedItemsUnlinkResult:
        """Unlink Related Items.

        Args:
            ids: The link ID to remove, or a JSON array of up to 100 link IDs, such as [5551,5552,5553]. Send it in the query string (?ids=[5551,5552]) or in a JSON request body ({"ids":[5551,5552]}). All links in one request must belong to the same record. All are removed, or none are.

        https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#delete-v1-related_items
        """
        return self._transport.request(
            "DELETE", "/v1/related_items",
            retry="safe",
            query={"ids": ids})


class TasksResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.sections = TasksSectionsResource(transport)
        self.attachments = TasksAttachmentsResource(transport)
        self.comments = TasksCommentsResource(transport)
        self.history = TasksHistoryResource(transport)

    def get(
        self,
        id: int,
        *,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Task:
        """Retrieve a Single Task by ID.

        Args:
            id: Id of the specific task that you would like to retrieve.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-info
        """
        return self._transport.request(
            "GET", "/v1/tasks/info",
            retry="safe",
            query={"id": id, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_general_tasks_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_incomplete_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_completed_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_completed_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_completed_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_no_due_date: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_due_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_due_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_has_assignee: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_assignee_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_task_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_task_details_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_task_comments: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_contributor_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_contributor_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_completer_user_id: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[Task]:
        """Retrieve Tasks.

        Args:
            filter_by_event_id: Only include tasks from this given event.
            filter_by_general_tasks_only: Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter.
            filter_by_incomplete_only: If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed.
            filter_by_completed_only: If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed.
            filter_by_completed_date_greater_than_or_equal_to: Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
            filter_by_completed_date_smaller_than_or_equal_to: Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
            filter_by_no_due_date: If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set.
            filter_by_due_date_greater_than_or_equal_to: Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
            filter_by_due_date_smaller_than_or_equal_to: Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
            filter_by_has_assignee: Only include tasks that have an assignee. Unassigned tasks will get excluded.
            filter_by_assignee_user_id: Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it.
            filter_by_task_name_contains_text: Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards).
            filter_by_task_details_contains_text: Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            filter_by_integration_metadata_field_1: Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_2: Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_3: Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_4: Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_5: Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
            hydrate_task_comments: Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments.
            filter_by_contributor_user_ids: Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse.
            filter_by_contributor_user_ids_match_type: How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging.
            filter_by_completer_user_id: Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id.
            result_sort: Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
            limit: The most tasks to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task and has_more is true while more pages follow (the X-Total-Count header carries the total too). Without $limit, every matching task is returned.
            offset: How many tasks to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of tasks you received to $offset.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
        """
        return Page(self._transport.request(
            "GET", "/v1/tasks",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_general_tasks_only": filter_by_general_tasks_only, "filter_by_incomplete_only": filter_by_incomplete_only, "filter_by_completed_only": filter_by_completed_only, "filter_by_completed_date_greater_than_or_equal_to": filter_by_completed_date_greater_than_or_equal_to, "filter_by_completed_date_smaller_than_or_equal_to": filter_by_completed_date_smaller_than_or_equal_to, "filter_by_no_due_date": filter_by_no_due_date, "filter_by_due_date_greater_than_or_equal_to": filter_by_due_date_greater_than_or_equal_to, "filter_by_due_date_smaller_than_or_equal_to": filter_by_due_date_smaller_than_or_equal_to, "filter_by_has_assignee": filter_by_has_assignee, "filter_by_assignee_user_id": filter_by_assignee_user_id, "filter_by_task_name_contains_text": filter_by_task_name_contains_text, "filter_by_task_details_contains_text": filter_by_task_details_contains_text, "hydrate_related_items": hydrate_related_items, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "hydrate_task_comments": hydrate_task_comments, "filter_by_contributor_user_ids": filter_by_contributor_user_ids, "filter_by_contributor_user_ids_match_type": filter_by_contributor_user_ids_match_type, "filter_by_completer_user_id": filter_by_completer_user_id, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset}))

    def list_all(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_general_tasks_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_incomplete_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_completed_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_completed_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_completed_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_no_due_date: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_due_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_due_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_has_assignee: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_assignee_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_task_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_task_details_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_task_comments: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_contributor_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_contributor_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_completer_user_id: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[Task]:
        """Retrieve Tasks. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Only include tasks from this given event.
            filter_by_general_tasks_only: Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter.
            filter_by_incomplete_only: If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed.
            filter_by_completed_only: If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed.
            filter_by_completed_date_greater_than_or_equal_to: Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
            filter_by_completed_date_smaller_than_or_equal_to: Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
            filter_by_no_due_date: If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set.
            filter_by_due_date_greater_than_or_equal_to: Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
            filter_by_due_date_smaller_than_or_equal_to: Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
            filter_by_has_assignee: Only include tasks that have an assignee. Unassigned tasks will get excluded.
            filter_by_assignee_user_id: Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it.
            filter_by_task_name_contains_text: Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards).
            filter_by_task_details_contains_text: Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            filter_by_integration_metadata_field_1: Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_2: Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_3: Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_4: Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_5: Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
            hydrate_task_comments: Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments.
            filter_by_contributor_user_ids: Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse.
            filter_by_contributor_user_ids_match_type: How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging.
            filter_by_completer_user_id: Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id.
            result_sort: Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
        """
        return pages(lambda offset: self.list(filter_by_event_id=filter_by_event_id, filter_by_general_tasks_only=filter_by_general_tasks_only, filter_by_incomplete_only=filter_by_incomplete_only, filter_by_completed_only=filter_by_completed_only, filter_by_completed_date_greater_than_or_equal_to=filter_by_completed_date_greater_than_or_equal_to, filter_by_completed_date_smaller_than_or_equal_to=filter_by_completed_date_smaller_than_or_equal_to, filter_by_no_due_date=filter_by_no_due_date, filter_by_due_date_greater_than_or_equal_to=filter_by_due_date_greater_than_or_equal_to, filter_by_due_date_smaller_than_or_equal_to=filter_by_due_date_smaller_than_or_equal_to, filter_by_has_assignee=filter_by_has_assignee, filter_by_assignee_user_id=filter_by_assignee_user_id, filter_by_task_name_contains_text=filter_by_task_name_contains_text, filter_by_task_details_contains_text=filter_by_task_details_contains_text, hydrate_related_items=hydrate_related_items, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, hydrate_task_comments=hydrate_task_comments, filter_by_contributor_user_ids=filter_by_contributor_user_ids, filter_by_contributor_user_ids_match_type=filter_by_contributor_user_ids_match_type, filter_by_completer_user_id=filter_by_completer_user_id, result_sort=result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to=filter_by_last_update_timestamp_greater_than_or_equal_to, limit=page_size, offset=offset), 0)

    def list_lites(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_general_tasks_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_incomplete_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_completed_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_completed_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_completed_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_no_due_date: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_due_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_due_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_has_assignee: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_assignee_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_task_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_task_details_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_task_comments: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_contributor_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_contributor_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_completer_user_id: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[TaskLite]:
        """Retrieve Tasks (shorter records).

        Args:
            filter_by_event_id: Only include tasks from this given event.
            filter_by_general_tasks_only: Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter.
            filter_by_incomplete_only: If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed.
            filter_by_completed_only: If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed.
            filter_by_completed_date_greater_than_or_equal_to: Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
            filter_by_completed_date_smaller_than_or_equal_to: Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
            filter_by_no_due_date: If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set.
            filter_by_due_date_greater_than_or_equal_to: Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
            filter_by_due_date_smaller_than_or_equal_to: Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
            filter_by_has_assignee: Only include tasks that have an assignee. Unassigned tasks will get excluded.
            filter_by_assignee_user_id: Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it.
            filter_by_task_name_contains_text: Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards).
            filter_by_task_details_contains_text: Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            filter_by_integration_metadata_field_1: Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_2: Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_3: Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_4: Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_5: Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
            hydrate_task_comments: Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments.
            filter_by_contributor_user_ids: Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse.
            filter_by_contributor_user_ids_match_type: How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging.
            filter_by_completer_user_id: Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id.
            result_sort: Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
            limit: The most tasks to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task and has_more is true while more pages follow (the X-Total-Count header carries the total too). Without $limit, every matching task is returned.
            offset: How many tasks to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of tasks you received to $offset.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
        """
        return Page(self._transport.request(
            "GET", "/v1/tasks",
            retry="safe",
            query={"filter_by_event_id": filter_by_event_id, "filter_by_general_tasks_only": filter_by_general_tasks_only, "filter_by_incomplete_only": filter_by_incomplete_only, "filter_by_completed_only": filter_by_completed_only, "filter_by_completed_date_greater_than_or_equal_to": filter_by_completed_date_greater_than_or_equal_to, "filter_by_completed_date_smaller_than_or_equal_to": filter_by_completed_date_smaller_than_or_equal_to, "filter_by_no_due_date": filter_by_no_due_date, "filter_by_due_date_greater_than_or_equal_to": filter_by_due_date_greater_than_or_equal_to, "filter_by_due_date_smaller_than_or_equal_to": filter_by_due_date_smaller_than_or_equal_to, "filter_by_has_assignee": filter_by_has_assignee, "filter_by_assignee_user_id": filter_by_assignee_user_id, "filter_by_task_name_contains_text": filter_by_task_name_contains_text, "filter_by_task_details_contains_text": filter_by_task_details_contains_text, "hydrate_related_items": hydrate_related_items, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "hydrate_task_comments": hydrate_task_comments, "filter_by_contributor_user_ids": filter_by_contributor_user_ids, "filter_by_contributor_user_ids_match_type": filter_by_contributor_user_ids_match_type, "filter_by_completer_user_id": filter_by_completer_user_id, "$result_sort": result_sort, "filter_by_last_update_timestamp_greater_than_or_equal_to": filter_by_last_update_timestamp_greater_than_or_equal_to, "$limit": limit, "$offset": offset, "$return_task_lites": True}))

    def list_all_lites(
        self,
        *,
        filter_by_event_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_general_tasks_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_incomplete_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_completed_only: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_completed_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_completed_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_no_due_date: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_due_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_due_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_has_assignee: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_assignee_user_id: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_task_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_task_details_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_related_items: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_task_comments: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_contributor_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        filter_by_contributor_user_ids_match_type: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_completer_user_id: Union[str, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_last_update_timestamp_greater_than_or_equal_to: Union[str, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[TaskLite]:
        """Retrieve Tasks (shorter records). Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_event_id: Only include tasks from this given event.
            filter_by_general_tasks_only: Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter.
            filter_by_incomplete_only: If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed.
            filter_by_completed_only: If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed.
            filter_by_completed_date_greater_than_or_equal_to: Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
            filter_by_completed_date_smaller_than_or_equal_to: Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out.
            filter_by_no_due_date: If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set.
            filter_by_due_date_greater_than_or_equal_to: Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
            filter_by_due_date_smaller_than_or_equal_to: Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone).
            filter_by_has_assignee: Only include tasks that have an assignee. Unassigned tasks will get excluded.
            filter_by_assignee_user_id: Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it.
            filter_by_task_name_contains_text: Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards).
            filter_by_task_details_contains_text: Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp
            hydrate_related_items: Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items.
            filter_by_integration_metadata_field_1: Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_2: Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_3: Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_4: Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API.
            filter_by_integration_metadata_field_5: Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API.
            hydrate_task_comments: Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments.
            filter_by_contributor_user_ids: Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse.
            filter_by_contributor_user_ids_match_type: How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging.
            filter_by_completer_user_id: Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id.
            result_sort: Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event.
            filter_by_last_update_timestamp_greater_than_or_equal_to: Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
        """
        return pages(lambda offset: self.list_lites(filter_by_event_id=filter_by_event_id, filter_by_general_tasks_only=filter_by_general_tasks_only, filter_by_incomplete_only=filter_by_incomplete_only, filter_by_completed_only=filter_by_completed_only, filter_by_completed_date_greater_than_or_equal_to=filter_by_completed_date_greater_than_or_equal_to, filter_by_completed_date_smaller_than_or_equal_to=filter_by_completed_date_smaller_than_or_equal_to, filter_by_no_due_date=filter_by_no_due_date, filter_by_due_date_greater_than_or_equal_to=filter_by_due_date_greater_than_or_equal_to, filter_by_due_date_smaller_than_or_equal_to=filter_by_due_date_smaller_than_or_equal_to, filter_by_has_assignee=filter_by_has_assignee, filter_by_assignee_user_id=filter_by_assignee_user_id, filter_by_task_name_contains_text=filter_by_task_name_contains_text, filter_by_task_details_contains_text=filter_by_task_details_contains_text, hydrate_related_items=hydrate_related_items, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, hydrate_task_comments=hydrate_task_comments, filter_by_contributor_user_ids=filter_by_contributor_user_ids, filter_by_contributor_user_ids_match_type=filter_by_contributor_user_ids_match_type, filter_by_completer_user_id=filter_by_completer_user_id, result_sort=result_sort, filter_by_last_update_timestamp_greater_than_or_equal_to=filter_by_last_update_timestamp_greater_than_or_equal_to, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        name: str,
        event_id: Union[int, NotGiven] = NOT_GIVEN,
        task_section_id: Union[int, NotGiven] = NOT_GIVEN,
        is_completed: Union[bool, NotGiven] = NOT_GIVEN,
        due_date: Union[Date, NotGiven] = NOT_GIVEN,
        assignee_user_id: Union[str, NotGiven] = NOT_GIVEN,
        contributor_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        details: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> Task:
        """Add a Task.

        Args:
            name: The name/short description of the task.
            event_id: The id of the event you would like to add the task under. If this value is not provided, the task will be added as a general (non-event-specific) task in your workspace (under the main Task Board).
            task_section_id: The id of the event task section that the task should be placed under. Leave this value blank if you don't want to place/categorize the task under a specific event task section. Note: you can get a list of available Task Section Ids for a given event using the /v1/events/info endpoint.
            is_completed: Whether the task is complete. Use true or false. If omitted or blank, the default is false.
            due_date: Task due date (format: YYYY-MM-DD).
            assignee_user_id: The id of the user you would like to assign the task to. If you want the task to be unassigned, leave the value for this parameter blank. Use `GET /v1/references/users_and_resources` to find a workspace user ID. The `can_have_tasks_assigned` field is `true` for users eligible for assignment.
            contributor_user_ids: The contributors (tagged users) for this task: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. Each ID must be a user who can be assigned tasks.
            details: Task details as plain text, with line breaks. HTML tags are removed. GET returns the details as stored HTML. Convert `<br/>` to line breaks and decode HTML entities before comparing or resubmitting. Resubmitting rich text from the web app keeps its text but loses its formatting.
            integration_metadata_field_1: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            integration_metadata_field_2: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            integration_metadata_field_3: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            integration_metadata_field_4: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            integration_metadata_field_5: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks
        """
        return self._transport.request(
            "POST", "/v1/tasks",
            retry="safe_with_idempotency_key",
            body={"name": name, "event_id": event_id, "task_section_id": task_section_id, "is_completed": is_completed, "due_date": due_date, "assignee_user_id": assignee_user_id, "contributor_user_ids": contributor_user_ids, "details": details, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        event_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        task_section_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        is_completed: Union[bool, NotGiven] = NOT_GIVEN,
        due_date: Union[Optional[Date], NotGiven] = NOT_GIVEN,
        assignee_user_id: Union[Optional[str], NotGiven] = NOT_GIVEN,
        contributor_user_ids: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        add_contributor_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        remove_contributor_user_ids: Union[Sequence[str], NotGiven] = NOT_GIVEN,
        details: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_1: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_2: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_3: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_4: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_5: Union[Optional[str], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update a Task.

        Args:
            id: The Id of the task you would like to update.
            name: The name/short description of the task.
            event_id: The id of the event you would like to move the task to. To make it a general task (one that is not under any event), pass in null. A moved task is placed at the top of its new task list and taken out of its task section; to place it under one of the new event's task sections, also pass in task_section_id.
            task_section_id: The id of the event task section that the task should be placed under. If you don't want to place/categorize the task under a specific event task section, pass in the value "null" for this parameter. Note: you can get a list of available Task Section Ids for a given event using the /v1/events/info endpoint.
            is_completed: Whether the task is complete. Use true or false. Omission or a blank value leaves its completion status unchanged.
            due_date: Task due date in YYYY-MM-DD format. To remove the due date, pass in null (JSON null or the string "null"). Omit this parameter, or pass in an empty value, to leave the due date unchanged.
            assignee_user_id: The User Id of the user you would like to assign the task to. If you want the task to be unassigned, pass in the value "null" for this parameter. Use `GET /v1/references/users_and_resources` to find a workspace user ID. The `can_have_tasks_assigned` field is `true` for users eligible for assignment.
            contributor_user_ids: The complete list of contributors (tagged users) for this task: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. Sending it replaces the current contributors; [] or null removes them all.
            add_contributor_user_ids: People to add as contributors (tagged users) of this task, keeping its current contributors: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID (GET /v1/references/users_and_resources lists the user IDs). In form or query requests, send the array as text.
            remove_contributor_user_ids: Contributors (tagged users) to remove from this task, keeping the others: a JSON array of unique user IDs, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. The same ID twice, in any letter case, is refused.
            details: Task details as plain text, with line breaks. HTML tags are removed. GET returns the details as stored HTML. Convert `<br/>` to line breaks and decode HTML entities before comparing or resubmitting. Resubmitting rich text from the web app keeps its text but loses its formatting.
            integration_metadata_field_1: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            integration_metadata_field_2: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            integration_metadata_field_3: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            integration_metadata_field_4: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            integration_metadata_field_5: This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with).
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=2#patch-v1-tasks
        """
        return self._transport.request(
            "PATCH", "/v1/tasks",
            retry="not_safe",
            body={"id": id, "name": name, "event_id": event_id, "task_section_id": task_section_id, "is_completed": is_completed, "due_date": due_date, "assignee_user_id": assignee_user_id, "contributor_user_ids": contributor_user_ids, "add_contributor_user_ids": add_contributor_user_ids, "remove_contributor_user_ids": remove_contributor_user_ids, "details": details, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "expected_revision": expected_revision})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete a Task.

        Args:
            id: The id of the task you would like to delete.

        https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks
        """
        return self._transport.request(
            "DELETE", "/v1/tasks",
            retry="safe",
            query={"id": id})

    def import_from_event(
        self,
        *,
        source_event_id: int,
        event_id: int,
        task_ids: Union[Sequence[int], NotGiven] = NOT_GIVEN,
        task_section_id: Union[Optional[int], NotGiven] = NOT_GIVEN,
        keep_assignees: Union[bool, NotGiven] = NOT_GIVEN,
        due_date_mode: Union[str, NotGiven] = NOT_GIVEN,
        keep_attachments: Union[bool, NotGiven] = NOT_GIVEN,
        idempotency_key: Optional[str] = None,
    ) -> TaskImportResult:
        """Copy Tasks from Another Event.

        Args:
            source_event_id: The ID of the existing Event whose Tasks you want to copy. It must be a different Event in your workspace.
            event_id: The ID of the Event that will receive the copied Tasks.
            task_ids: An optional nonempty JSON array of distinct positive Task IDs from the source Event, or one Task ID on its own (a list of one). Omit this parameter to copy all its Tasks. An ID that is not (or no longer) a Task of the source Event is skipped: the other Tasks are copied and a warning names each skipped ID.
            task_section_id: An existing Task Section under the target Event. Omit it, or send JSON null or blank, to place the copied Tasks in Uncategorized. This does not copy the source section.
            keep_assignees: Send true to keep current eligible assignees and tagged people. The default false creates unassigned Tasks without tagged people. It sends no new assignment or tagging emails.
            due_date_mode: Choose how copied Tasks get due dates. Omit this field to leave them empty. You can keep the original dates or keep each Task's calendar-day offset from the source Event start date, measured from the target Event start date. If a resulting date is outside the supported range, no Tasks are copied.
            keep_attachments: Send true to copy each selected Task's saved attachments that your access allows. The default is false. The attachments are added to the new Tasks right away, and their files are copied in the background shortly after. Source files are never changed.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-import_from_event
        """
        return self._transport.request(
            "POST", "/v1/tasks/import_from_event",
            retry="safe_with_idempotency_key",
            body={"source_event_id": source_event_id, "event_id": event_id, "task_ids": task_ids, "task_section_id": task_section_id, "keep_assignees": keep_assignees, "due_date_mode": due_date_mode, "keep_attachments": keep_attachments},
            idempotency_key=idempotency_key)


class AssetsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.custom_field_files = AssetsCustomFieldFilesResource(transport)
        self.storage_locations = AssetsStorageLocationsResource(transport)
        self.inventory_adjustments = AssetsInventoryAdjustmentsResource(transport)
        self.reservations = AssetsReservationsResource(transport)
        self.pull_sheet = AssetsPullSheetResource(transport)
        self.images = AssetsImagesResource(transport)
        self.logs = AssetsLogsResource(transport)

    def get(
        self,
        id: int,
        *,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Asset:
        """Retrieve a Single Asset by ID.

        Args:
            id: The ID of the Asset to retrieve.
            hydrate_reservations: Whether to include the reservations you can read.
            include_record_revision: Whether to include record_revision for a later change.

        https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-info
        """
        return self._transport.request(
            "GET", "/v1/assets/info",
            retry="safe",
            query={"id": id, "hydrate_reservations": hydrate_reservations, "$include_record_revision": include_record_revision})

    def list(
        self,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_default_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[Asset]:
        """Retrieve Assets.

        Args:
            filter_by_asset_id: The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
            filter_by_asset_type_id: Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types.
            filter_by_asset_status_id: Include Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
            filter_by_asset_tag: The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
            filter_by_default_storage_location_id: Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`.
            filter_by_integration_metadata_field_1: The value to match in integration metadata field 1.
            filter_by_integration_metadata_field_2: The value to match in integration metadata field 2.
            filter_by_integration_metadata_field_3: The value to match in integration metadata field 3.
            filter_by_integration_metadata_field_4: The value to match in integration metadata field 4.
            filter_by_integration_metadata_field_5: The value to match in integration metadata field 5.
            filter_by_custom_field_value_setting_id: The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used.
            filter_by_custom_field_value_setting_value: The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
            filter_by_reservation_date_greater_than_or_equal_to: The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
            filter_by_reservation_date_smaller_than_or_equal_to: The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
            filter_by_reservation_return_date_greater_than_or_equal_to: The earliest reservation return date. Capital Assets only.
            filter_by_reservation_return_date_smaller_than_or_equal_to: The latest reservation return date. Capital Assets only.
            filter_by_reservation_overlaps_start_date: The first day of the period you want to check. Send both overlap dates. Capital Assets only.
            filter_by_reservation_overlaps_end_date: The last day of the period you want to check. Send both overlap dates. Capital Assets only.
            result_sort: Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
            limit: The maximum number of Assets to return. Omit to return all remaining matches.
            offset: How many matching Assets to skip. For the next page, add the number of Assets you received to the current offset.
            hydrate_reservations: Set to `true` to include all reservations you can access for each full Asset result.

        https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
        """
        return Page(self._transport.request(
            "GET", "/v1/assets",
            retry="safe",
            query={"filter_by_asset_id": filter_by_asset_id, "filter_by_asset_type_id": filter_by_asset_type_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_asset_tag": filter_by_asset_tag, "filter_by_default_storage_location_id": filter_by_default_storage_location_id, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "hydrate_reservations": hydrate_reservations}))

    def list_all(
        self,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_default_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[Asset]:
        """Retrieve Assets. Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_asset_id: The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
            filter_by_asset_type_id: Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types.
            filter_by_asset_status_id: Include Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
            filter_by_asset_tag: The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
            filter_by_default_storage_location_id: Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`.
            filter_by_integration_metadata_field_1: The value to match in integration metadata field 1.
            filter_by_integration_metadata_field_2: The value to match in integration metadata field 2.
            filter_by_integration_metadata_field_3: The value to match in integration metadata field 3.
            filter_by_integration_metadata_field_4: The value to match in integration metadata field 4.
            filter_by_integration_metadata_field_5: The value to match in integration metadata field 5.
            filter_by_custom_field_value_setting_id: The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used.
            filter_by_custom_field_value_setting_value: The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
            filter_by_reservation_date_greater_than_or_equal_to: The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
            filter_by_reservation_date_smaller_than_or_equal_to: The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
            filter_by_reservation_return_date_greater_than_or_equal_to: The earliest reservation return date. Capital Assets only.
            filter_by_reservation_return_date_smaller_than_or_equal_to: The latest reservation return date. Capital Assets only.
            filter_by_reservation_overlaps_start_date: The first day of the period you want to check. Send both overlap dates. Capital Assets only.
            filter_by_reservation_overlaps_end_date: The last day of the period you want to check. Send both overlap dates. Capital Assets only.
            result_sort: Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
            hydrate_reservations: Set to `true` to include all reservations you can access for each full Asset result.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
        """
        return pages(lambda offset: self.list(filter_by_asset_id=filter_by_asset_id, filter_by_asset_type_id=filter_by_asset_type_id, filter_by_asset_status_id=filter_by_asset_status_id, filter_by_asset_name_contains_text=filter_by_asset_name_contains_text, filter_by_asset_tag=filter_by_asset_tag, filter_by_default_storage_location_id=filter_by_default_storage_location_id, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, filter_by_custom_field_value_setting_id=filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value=filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match=filter_by_custom_field_value_setting_match, filter_by_reservation_date_greater_than_or_equal_to=filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to=filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to=filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to=filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date=filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date=filter_by_reservation_overlaps_end_date, result_sort=result_sort, hydrate_reservations=hydrate_reservations, limit=page_size, offset=offset), 0)

    def list_lites(
        self,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_default_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[AssetLite]:
        """Retrieve Assets (shorter records).

        Args:
            filter_by_asset_id: The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
            filter_by_asset_type_id: Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types.
            filter_by_asset_status_id: Include Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
            filter_by_asset_tag: The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
            filter_by_default_storage_location_id: Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`.
            filter_by_integration_metadata_field_1: The value to match in integration metadata field 1.
            filter_by_integration_metadata_field_2: The value to match in integration metadata field 2.
            filter_by_integration_metadata_field_3: The value to match in integration metadata field 3.
            filter_by_integration_metadata_field_4: The value to match in integration metadata field 4.
            filter_by_integration_metadata_field_5: The value to match in integration metadata field 5.
            filter_by_custom_field_value_setting_id: The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used.
            filter_by_custom_field_value_setting_value: The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
            filter_by_reservation_date_greater_than_or_equal_to: The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
            filter_by_reservation_date_smaller_than_or_equal_to: The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
            filter_by_reservation_return_date_greater_than_or_equal_to: The earliest reservation return date. Capital Assets only.
            filter_by_reservation_return_date_smaller_than_or_equal_to: The latest reservation return date. Capital Assets only.
            filter_by_reservation_overlaps_start_date: The first day of the period you want to check. Send both overlap dates. Capital Assets only.
            filter_by_reservation_overlaps_end_date: The last day of the period you want to check. Send both overlap dates. Capital Assets only.
            result_sort: Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
            limit: The maximum number of Assets to return. Omit to return all remaining matches.
            offset: How many matching Assets to skip. For the next page, add the number of Assets you received to the current offset.
            hydrate_reservations: Set to `true` to include all reservations you can access for each full Asset result.

        https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
        """
        return Page(self._transport.request(
            "GET", "/v1/assets",
            retry="safe",
            query={"filter_by_asset_id": filter_by_asset_id, "filter_by_asset_type_id": filter_by_asset_type_id, "filter_by_asset_status_id": filter_by_asset_status_id, "filter_by_asset_name_contains_text": filter_by_asset_name_contains_text, "filter_by_asset_tag": filter_by_asset_tag, "filter_by_default_storage_location_id": filter_by_default_storage_location_id, "filter_by_integration_metadata_field_1": filter_by_integration_metadata_field_1, "filter_by_integration_metadata_field_2": filter_by_integration_metadata_field_2, "filter_by_integration_metadata_field_3": filter_by_integration_metadata_field_3, "filter_by_integration_metadata_field_4": filter_by_integration_metadata_field_4, "filter_by_integration_metadata_field_5": filter_by_integration_metadata_field_5, "filter_by_custom_field_value_setting_id": filter_by_custom_field_value_setting_id, "filter_by_custom_field_value_setting_value": filter_by_custom_field_value_setting_value, "filter_by_custom_field_value_setting_match": filter_by_custom_field_value_setting_match, "filter_by_reservation_date_greater_than_or_equal_to": filter_by_reservation_date_greater_than_or_equal_to, "filter_by_reservation_date_smaller_than_or_equal_to": filter_by_reservation_date_smaller_than_or_equal_to, "filter_by_reservation_return_date_greater_than_or_equal_to": filter_by_reservation_return_date_greater_than_or_equal_to, "filter_by_reservation_return_date_smaller_than_or_equal_to": filter_by_reservation_return_date_smaller_than_or_equal_to, "filter_by_reservation_overlaps_start_date": filter_by_reservation_overlaps_start_date, "filter_by_reservation_overlaps_end_date": filter_by_reservation_overlaps_end_date, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "hydrate_reservations": hydrate_reservations, "$return_asset_lites": True}))

    def list_all_lites(
        self,
        *,
        filter_by_asset_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_type_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_status_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_asset_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_asset_tag: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_default_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_id: Union[int, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_value: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_custom_field_value_setting_match: Union[str, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_greater_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_return_date_smaller_than_or_equal_to: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_start_date: Union[Date, NotGiven] = NOT_GIVEN,
        filter_by_reservation_overlaps_end_date: Union[Date, NotGiven] = NOT_GIVEN,
        result_sort: Union[str, NotGiven] = NOT_GIVEN,
        hydrate_reservations: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[AssetLite]:
        """Retrieve Assets (shorter records). Reads every page for you, one page at a time as you loop.

        Args:
            filter_by_asset_id: The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`.
            filter_by_asset_type_id: Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types.
            filter_by_asset_status_id: Include Assets with the selected status. Omit to include both Active and Archived Assets.
            filter_by_asset_name_contains_text: Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters.
            filter_by_asset_tag: The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored.
            filter_by_default_storage_location_id: Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`.
            filter_by_integration_metadata_field_1: The value to match in integration metadata field 1.
            filter_by_integration_metadata_field_2: The value to match in integration metadata field 2.
            filter_by_integration_metadata_field_3: The value to match in integration metadata field 3.
            filter_by_integration_metadata_field_4: The value to match in integration metadata field 4.
            filter_by_integration_metadata_field_5: The value to match in integration metadata field 5.
            filter_by_custom_field_value_setting_id: The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used.
            filter_by_custom_field_value_setting_value: The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field.
            filter_by_custom_field_value_setting_match: How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`.
            filter_by_reservation_date_greater_than_or_equal_to: The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral.
            filter_by_reservation_date_smaller_than_or_equal_to: The latest checkout date for Capital Assets or the latest Reservation Date for Collateral.
            filter_by_reservation_return_date_greater_than_or_equal_to: The earliest reservation return date. Capital Assets only.
            filter_by_reservation_return_date_smaller_than_or_equal_to: The latest reservation return date. Capital Assets only.
            filter_by_reservation_overlaps_start_date: The first day of the period you want to check. Send both overlap dates. Capital Assets only.
            filter_by_reservation_overlaps_end_date: The last day of the period you want to check. Send both overlap dates. Capital Assets only.
            result_sort: Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused.
            hydrate_reservations: Set to `true` to include all reservations you can access for each full Asset result.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
        """
        return pages(lambda offset: self.list_lites(filter_by_asset_id=filter_by_asset_id, filter_by_asset_type_id=filter_by_asset_type_id, filter_by_asset_status_id=filter_by_asset_status_id, filter_by_asset_name_contains_text=filter_by_asset_name_contains_text, filter_by_asset_tag=filter_by_asset_tag, filter_by_default_storage_location_id=filter_by_default_storage_location_id, filter_by_integration_metadata_field_1=filter_by_integration_metadata_field_1, filter_by_integration_metadata_field_2=filter_by_integration_metadata_field_2, filter_by_integration_metadata_field_3=filter_by_integration_metadata_field_3, filter_by_integration_metadata_field_4=filter_by_integration_metadata_field_4, filter_by_integration_metadata_field_5=filter_by_integration_metadata_field_5, filter_by_custom_field_value_setting_id=filter_by_custom_field_value_setting_id, filter_by_custom_field_value_setting_value=filter_by_custom_field_value_setting_value, filter_by_custom_field_value_setting_match=filter_by_custom_field_value_setting_match, filter_by_reservation_date_greater_than_or_equal_to=filter_by_reservation_date_greater_than_or_equal_to, filter_by_reservation_date_smaller_than_or_equal_to=filter_by_reservation_date_smaller_than_or_equal_to, filter_by_reservation_return_date_greater_than_or_equal_to=filter_by_reservation_return_date_greater_than_or_equal_to, filter_by_reservation_return_date_smaller_than_or_equal_to=filter_by_reservation_return_date_smaller_than_or_equal_to, filter_by_reservation_overlaps_start_date=filter_by_reservation_overlaps_start_date, filter_by_reservation_overlaps_end_date=filter_by_reservation_overlaps_end_date, result_sort=result_sort, hydrate_reservations=hydrate_reservations, limit=page_size, offset=offset), 0)

    def create(
        self,
        *,
        asset_type_id: int,
        name: Union[str, NotGiven] = NOT_GIVEN,
        default_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        asset_reservation_policy_id: Union[int, NotGiven] = NOT_GIVEN,
        internal_identifier: Union[str, NotGiven] = NOT_GIVEN,
        make_or_model: Union[str, NotGiven] = NOT_GIVEN,
        description: Union[str, NotGiven] = NOT_GIVEN,
        storage_area: Union[str, NotGiven] = NOT_GIVEN,
        pull_notes: Union[str, NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, AssetCostInput]], NotGiven] = NOT_GIVEN,
        dimensions_length: Union[float, NotGiven] = NOT_GIVEN,
        dimensions_width: Union[float, NotGiven] = NOT_GIVEN,
        dimensions_height: Union[float, NotGiven] = NOT_GIVEN,
        dimensions_notes: Union[str, NotGiven] = NOT_GIVEN,
        dimensions_packaged_length: Union[float, NotGiven] = NOT_GIVEN,
        dimensions_packaged_width: Union[float, NotGiven] = NOT_GIVEN,
        dimensions_packaged_height: Union[float, NotGiven] = NOT_GIVEN,
        dimensions_packaged_notes: Union[str, NotGiven] = NOT_GIVEN,
        weight: Union[float, NotGiven] = NOT_GIVEN,
        weight_notes: Union[str, NotGiven] = NOT_GIVEN,
        weight_packaged: Union[float, NotGiven] = NOT_GIVEN,
        weight_packaged_notes: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_1: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_2: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_3: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_4: Union[str, NotGiven] = NOT_GIVEN,
        integration_metadata_field_5: Union[str, NotGiven] = NOT_GIVEN,
        tags: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        custom_fields: Optional[Mapping[int, Any]] = None,
        idempotency_key: Optional[str] = None,
    ) -> Asset:
        """Add an Asset.

        Args:
            asset_type_id: The type of Asset to create. Capital tracks one item; Collateral tracks quantities. The new Asset is Active, and its type cannot be changed later.
            name: The Asset name.
            default_storage_location_id: The default Storage Location for a Capital Asset. Collateral doesn't have one; a value sent for Collateral is refused.
            asset_reservation_policy_id: For Capital, Strict blocks every day of an existing reservation, including checkout and return; Moderate allows those first and last days; Liberal allows overlaps. Omit to use your workspace default for Capital. Collateral always uses Liberal; any other value is refused.
            internal_identifier: Your internal identifier for the Asset.
            make_or_model: The Asset’s type, make or model.
            description: The Asset description as plain text.
            storage_area: A more specific storage area, such as a shelf or bin.
            pull_notes: Plain-text instructions for preparing or pulling this Asset.
            cost: The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            dimensions_length: The unpackaged length.
            dimensions_width: The unpackaged width.
            dimensions_height: The unpackaged height.
            dimensions_notes: Notes about the unpackaged dimensions.
            dimensions_packaged_length: The packaged length.
            dimensions_packaged_width: The packaged width.
            dimensions_packaged_height: The packaged height.
            dimensions_packaged_notes: Notes about the packaged dimensions.
            weight: The unpackaged weight.
            weight_notes: Notes about the unpackaged weight.
            weight_packaged: The packaged weight.
            weight_packaged_notes: Notes about the packaged weight.
            integration_metadata_field_1: A text value for your integration, such as an ID from another system.
            integration_metadata_field_2: A text value for your integration, such as an ID from another system.
            integration_metadata_field_3: A text value for your integration, such as an ID from another system.
            integration_metadata_field_4: A text value for your integration, such as an ID from another system.
            integration_metadata_field_5: A text value for your integration, such as an ID from another system.
            tags: The complete list of tags for this Asset.
            custom_fields: Custom field values, keyed by custom field ID.
            idempotency_key: Your own key for this create. Send the same one if you repeat the call later. Leave it out and the library makes one.

        https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets
        """
        return self._transport.request(
            "POST", "/v1/assets",
            retry="safe_with_idempotency_key",
            body={"asset_type_id": asset_type_id, "name": name, "default_storage_location_id": default_storage_location_id, "asset_reservation_policy_id": asset_reservation_policy_id, "internal_identifier": internal_identifier, "make_or_model": make_or_model, "description": description, "storage_area": storage_area, "pull_notes": pull_notes, "cost": cost, "dimensions_length": dimensions_length, "dimensions_width": dimensions_width, "dimensions_height": dimensions_height, "dimensions_notes": dimensions_notes, "dimensions_packaged_length": dimensions_packaged_length, "dimensions_packaged_width": dimensions_packaged_width, "dimensions_packaged_height": dimensions_packaged_height, "dimensions_packaged_notes": dimensions_packaged_notes, "weight": weight, "weight_notes": weight_notes, "weight_packaged": weight_packaged, "weight_packaged_notes": weight_packaged_notes, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "tags": tags, **{f"custom_{k}": v for k, v in (custom_fields or {}).items()}},
            idempotency_key=idempotency_key)

    def update(
        self,
        *,
        id: int,
        asset_type_id: Union[int, NotGiven] = NOT_GIVEN,
        name: Union[str, NotGiven] = NOT_GIVEN,
        default_storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        asset_reservation_policy_id: Union[int, NotGiven] = NOT_GIVEN,
        internal_identifier: Union[Optional[str], NotGiven] = NOT_GIVEN,
        make_or_model: Union[Optional[str], NotGiven] = NOT_GIVEN,
        description: Union[Optional[str], NotGiven] = NOT_GIVEN,
        storage_area: Union[Optional[str], NotGiven] = NOT_GIVEN,
        pull_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        cost: Union[Optional[Union[float, Decimal, AssetCostInput]], NotGiven] = NOT_GIVEN,
        dimensions_length: Union[Optional[float], NotGiven] = NOT_GIVEN,
        dimensions_width: Union[Optional[float], NotGiven] = NOT_GIVEN,
        dimensions_height: Union[Optional[float], NotGiven] = NOT_GIVEN,
        dimensions_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        dimensions_packaged_length: Union[Optional[float], NotGiven] = NOT_GIVEN,
        dimensions_packaged_width: Union[Optional[float], NotGiven] = NOT_GIVEN,
        dimensions_packaged_height: Union[Optional[float], NotGiven] = NOT_GIVEN,
        dimensions_packaged_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        weight: Union[Optional[float], NotGiven] = NOT_GIVEN,
        weight_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        weight_packaged: Union[Optional[float], NotGiven] = NOT_GIVEN,
        weight_packaged_notes: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_1: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_2: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_3: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_4: Union[Optional[str], NotGiven] = NOT_GIVEN,
        integration_metadata_field_5: Union[Optional[str], NotGiven] = NOT_GIVEN,
        tags: Union[Optional[Sequence[str]], NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
        custom_fields: Optional[Mapping[int, Any]] = None,
    ) -> StatusResponse:
        """Update an Asset.

        Args:
            id: The ID of the Asset to update.
            asset_type_id: Optionally confirm the existing Asset type. Capital tracks one item; Collateral tracks quantities. If supplied, it must match; the type cannot be changed or cleared.
            name: The Asset name.
            default_storage_location_id: The default Storage Location for a Capital Asset. Collateral doesn't have one; a value sent for Collateral is refused.
            asset_reservation_policy_id: For Capital, Strict blocks every day of an existing reservation, including checkout and return; Moderate allows those first and last days; Liberal allows overlaps. Collateral only accepts Liberal. Omit to keep the current policy. It cannot be cleared.
            internal_identifier: Your internal identifier for the Asset.
            make_or_model: The Asset’s type, make or model.
            description: The Asset description as plain text.
            storage_area: A more specific storage area, such as a shelf or bin.
            pull_notes: Plain-text instructions for preparing or pulling this Asset.
            cost: The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs).
            dimensions_length: The unpackaged length.
            dimensions_width: The unpackaged width.
            dimensions_height: The unpackaged height.
            dimensions_notes: Notes about the unpackaged dimensions.
            dimensions_packaged_length: The packaged length.
            dimensions_packaged_width: The packaged width.
            dimensions_packaged_height: The packaged height.
            dimensions_packaged_notes: Notes about the packaged dimensions.
            weight: The unpackaged weight.
            weight_notes: Notes about the unpackaged weight.
            weight_packaged: The packaged weight.
            weight_packaged_notes: Notes about the packaged weight.
            integration_metadata_field_1: A text value for your integration, such as an ID from another system.
            integration_metadata_field_2: A text value for your integration, such as an ID from another system.
            integration_metadata_field_3: A text value for your integration, such as an ID from another system.
            integration_metadata_field_4: A text value for your integration, such as an ID from another system.
            integration_metadata_field_5: A text value for your integration, such as an ID from another system.
            tags: The complete list of tags for this Asset.
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.
            custom_fields: Custom field values, keyed by custom field ID.

        https://api.exhibitday.com/Help/V1?epf=5#patch-v1-assets
        """
        return self._transport.request(
            "PATCH", "/v1/assets",
            retry="safe",
            body={"id": id, "asset_type_id": asset_type_id, "name": name, "default_storage_location_id": default_storage_location_id, "asset_reservation_policy_id": asset_reservation_policy_id, "internal_identifier": internal_identifier, "make_or_model": make_or_model, "description": description, "storage_area": storage_area, "pull_notes": pull_notes, "cost": cost, "dimensions_length": dimensions_length, "dimensions_width": dimensions_width, "dimensions_height": dimensions_height, "dimensions_notes": dimensions_notes, "dimensions_packaged_length": dimensions_packaged_length, "dimensions_packaged_width": dimensions_packaged_width, "dimensions_packaged_height": dimensions_packaged_height, "dimensions_packaged_notes": dimensions_packaged_notes, "weight": weight, "weight_notes": weight_notes, "weight_packaged": weight_packaged, "weight_packaged_notes": weight_packaged_notes, "integration_metadata_field_1": integration_metadata_field_1, "integration_metadata_field_2": integration_metadata_field_2, "integration_metadata_field_3": integration_metadata_field_3, "integration_metadata_field_4": integration_metadata_field_4, "integration_metadata_field_5": integration_metadata_field_5, "tags": tags, "expected_revision": expected_revision, **{f"custom_{k}": v for k, v in (custom_fields or {}).items()}})

    def delete(
        self,
        id: int,
    ) -> StatusResponse:
        """Delete an Asset.

        Args:
            id: The ID of the Asset to delete permanently.

        https://api.exhibitday.com/Help/V1?epf=5#delete-v1-assets
        """
        return self._transport.request(
            "DELETE", "/v1/assets",
            retry="safe",
            query={"id": id})

    def archive(
        self,
        *,
        id: int,
        unshare_on_archive: Union[bool, NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Archive an Asset.

        Args:
            id: The ID of the Asset to archive.
            unshare_on_archive: Whether to remove the Asset’s sharing settings.
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-archive
        """
        return self._transport.request(
            "POST", "/v1/assets/archive",
            retry="not_safe",
            body={"id": id, "unshare_on_archive": unshare_on_archive, "expected_revision": expected_revision})

    def unarchive(
        self,
        *,
        id: int,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Restore an Archived Asset.

        Args:
            id: The ID of the Asset to restore.
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-unarchive
        """
        return self._transport.request(
            "POST", "/v1/assets/unarchive",
            retry="not_safe",
            body={"id": id, "expected_revision": expected_revision})

    def check_availability(
        self,
        asset_id: int,
        asset_type_id: int,
        *,
        start_date: Union[Date, NotGiven] = NOT_GIVEN,
        end_date: Union[Date, NotGiven] = NOT_GIVEN,
        as_of_date: Union[Date, NotGiven] = NOT_GIVEN,
        storage_location_id: Union[int, NotGiven] = NOT_GIVEN,
        excluded_reservation_id: Union[int, NotGiven] = NOT_GIVEN,
    ) -> AssetAvailability:
        """Retrieve Asset Reservation Availability.

        Args:
            asset_id: The ID of the Asset to check.
            asset_type_id: The type of Asset whose availability to check. Capital tracks one item; Collateral tracks quantities. Supply it even when you know the Asset ID.
            start_date: The first day of the proposed Capital reservation.
            end_date: The return date of the proposed Capital reservation.
            as_of_date: The date on which to check Collateral quantity.
            storage_location_id: A Storage Location to restrict the Collateral quantity check to.
            excluded_reservation_id: The existing reservation being edited, to exclude from this check.

        https://api.exhibitday.com/Help/V1?epf=5&topic=availability#get-v1-assets-availability
        """
        return self._transport.request(
            "GET", "/v1/assets/availability",
            retry="safe",
            query={"asset_id": asset_id, "asset_type_id": asset_type_id, "start_date": start_date, "end_date": end_date, "as_of_date": as_of_date, "storage_location_id": storage_location_id, "excluded_reservation_id": excluded_reservation_id})


class FinancialsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.annual_budgets = FinancialsAnnualBudgetsResource(transport)
        self.cost_center_breakdown = FinancialsCostCenterBreakdownResource(transport)
        self.budgets = FinancialsBudgetsResource(transport)
        self.event_costs = FinancialsEventCostsResource(transport)
        self.misc_annual_expenses = FinancialsMiscAnnualExpensesResource(transport)
        self.misc_annual_expense_costs = FinancialsMiscAnnualExpenseCostsResource(transport)


class ReferencesResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport

    def workspace_info(
        self,
    ) -> WorkspaceInfo:
        """Workspace Info.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-workspace_info
        """
        return self._transport.request(
            "GET", "/v1/references/workspace_info",
            retry="safe")

    def related_item_types(
        self,
    ) -> Page[RelatedItemTypeDefinition]:
        """Related Item Types.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-related_item_types
        """
        return Page(self._transport.request(
            "GET", "/v1/references/related_item_types",
            retry="safe"))

    def users_and_resources(
        self,
        *,
        filter_by_can_have_tasks_assigned: Union[bool, NotGiven] = NOT_GIVEN,
        filter_by_name_contains_text: Union[str, NotGiven] = NOT_GIVEN,
    ) -> Page[User]:
        """Users and Resources.

        Args:
            filter_by_can_have_tasks_assigned: Pass in true to only include the users who can have tasks assigned to them (resources, and users who can't be assigned tasks, are left out).
            filter_by_name_contains_text: Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-users_and_resources
        """
        return Page(self._transport.request(
            "GET", "/v1/references/users_and_resources",
            retry="safe",
            query={"filter_by_can_have_tasks_assigned": filter_by_can_have_tasks_assigned, "filter_by_name_contains_text": filter_by_name_contains_text}))

    def event_tags(
        self,
    ) -> Page[str]:
        """Event Tags.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_tags
        """
        return Page(self._transport.request(
            "GET", "/v1/references/event_tags",
            retry="safe"))

    def event_participation_types(
        self,
    ) -> Page[EventParticipationType]:
        """Event Participation Types.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_participation_types
        """
        return Page(self._transport.request(
            "GET", "/v1/references/event_participation_types",
            retry="safe"))

    def event_start_date_categories(
        self,
    ) -> List[IdValuePair]:
        """Event Start Date Categories.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_start_date_categories
        """
        return self._transport.request(
            "GET", "/v1/references/event_start_date_categories",
            retry="safe")

    def event_custom_fields(
        self,
        *,
        hydrate_file_fields: Union[bool, NotGiven] = NOT_GIVEN,
        include_hidden_fields: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[WorkspaceCustomEventFieldSetting]:
        """Event Custom Fields.

        Args:
            hydrate_file_fields: Set true to also include custom File fields and their field_name values. Omit this option or use false for the existing list. The option returns definitions only, without saved field values, attachment ids or file contents. Matching copies count once. Cookie-only options are refused.
            include_hidden_fields: Set to false to omit hidden custom fields.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_custom_fields
        """
        return Page(self._transport.request(
            "GET", "/v1/references/event_custom_fields",
            retry="safe",
            query={"hydrate_file_fields": hydrate_file_fields, "include_hidden_fields": include_hidden_fields}))

    def filterable_event_custom_fields(
        self,
    ) -> List[IdValuePair]:
        """Filterable Event Custom Fields.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-filterable_event_custom_fields
        """
        return self._transport.request(
            "GET", "/v1/references/filterable_event_custom_fields",
            retry="safe")

    def event_attendee_roles(
        self,
    ) -> Page[EventAttendeeRoleDefinition]:
        """Event Attendee Roles.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_attendee_roles
        """
        return Page(self._transport.request(
            "GET", "/v1/references/event_attendee_roles",
            retry="safe"))

    def booth_service_types(
        self,
    ) -> Page[BoothServiceTypeDefinition]:
        """Booth Service Types.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-booth_service_types
        """
        return Page(self._transport.request(
            "GET", "/v1/references/booth_service_types",
            retry="safe"))

    def playbook_activity_types(
        self,
    ) -> Page[PlaybookActivityTypeDefinition]:
        """Playbook Activity Types.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-playbook_activity_types
        """
        return Page(self._transport.request(
            "GET", "/v1/references/playbook_activity_types",
            retry="safe"))

    def travel_reservation_types(
        self,
    ) -> Page[TravelReservationTypeDefinition]:
        """Travel Reservation Types.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-travel_reservation_types
        """
        return Page(self._transport.request(
            "GET", "/v1/references/travel_reservation_types",
            retry="safe"))

    def shipment_carriers(
        self,
    ) -> Page[ShipmentCarrierDefinition]:
        """Shipment Carriers.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-shipment_carriers
        """
        return Page(self._transport.request(
            "GET", "/v1/references/shipment_carriers",
            retry="safe"))

    def shipment_component_types(
        self,
    ) -> Page[ShipmentComponentTypeDefinition]:
        """Shipment Component Types.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-shipment_component_types
        """
        return Page(self._transport.request(
            "GET", "/v1/references/shipment_component_types",
            retry="safe"))

    def event_tabs(
        self,
    ) -> Page[EventTabDefinition]:
        """Event Tabs.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_tabs
        """
        return Page(self._transport.request(
            "GET", "/v1/references/event_tabs",
            retry="safe"))

    def objective_types(
        self,
    ) -> Page[ObjectiveTypeDefinition]:
        """Objective Types.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-objective_types
        """
        return Page(self._transport.request(
            "GET", "/v1/references/objective_types",
            retry="safe"))

    def event_cost_types(
        self,
    ) -> Page[EventCostType]:
        """Event Cost Types.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_cost_types
        """
        return Page(self._transport.request(
            "GET", "/v1/references/event_cost_types",
            retry="safe"))

    def cost_centers(
        self,
    ) -> List[CostCenter]:
        """Cost Centers.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-cost_centers
        """
        return self._transport.request(
            "GET", "/v1/references/cost_centers",
            retry="safe")

    def budget_years(
        self,
    ) -> List[IdValuePair]:
        """Budget Years.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-budget_years
        """
        return self._transport.request(
            "GET", "/v1/references/budget_years",
            retry="safe")

    def payment_statuses(
        self,
    ) -> Page[PaymentStatusReference]:
        """Payment Statuses.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-payment_statuses
        """
        return Page(self._transport.request(
            "GET", "/v1/references/payment_statuses",
            retry="safe"))

    def asset_custom_fields(
        self,
        *,
        include_hidden_fields: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> Page[AssetCustomFieldDefinition]:
        """Asset Custom Fields.

        Args:
            include_hidden_fields: Set to false to omit hidden custom fields.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-asset_custom_fields
        """
        return Page(self._transport.request(
            "GET", "/v1/references/asset_custom_fields",
            retry="safe",
            query={"include_hidden_fields": include_hidden_fields}))

    def permissions_and_content_restrictions(
        self,
    ) -> Page[PermissionOrContentRestriction]:
        """Permissions and Content Restrictions.

        https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-permissions_and_content_restrictions
        """
        return Page(self._transport.request(
            "GET", "/v1/references/permissions_and_content_restrictions",
            retry="safe"))


class WorkspaceSettingsResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.users = WorkspaceSettingsUsersResource(transport)
        self.logs = WorkspaceSettingsLogsResource(transport)

    def get(
        self,
        *,
        include_available_options: Union[bool, NotGiven] = NOT_GIVEN,
        include_record_revision: Union[bool, NotGiven] = NOT_GIVEN,
    ) -> WorkspaceSettings:
        """Retrieve Workspace Settings.

        Args:
            include_available_options: Include the available currency, time-zone and fiscal-year start-month choices. The default is false; available_options is null unless requested.
            include_record_revision: Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes.

        https://api.exhibitday.com/Help/V1?epf=6#get-v1-workspace_settings
        """
        return self._transport.request(
            "GET", "/v1/workspace_settings",
            retry="safe",
            query={"include_available_options": include_available_options, "$include_record_revision": include_record_revision})

    def update(
        self,
        *,
        name: Union[str, NotGiven] = NOT_GIVEN,
        timezone_id: Union[str, NotGiven] = NOT_GIVEN,
        workspace_currency_id: Union[int, NotGiven] = NOT_GIVEN,
        user_display_name_format_id: Union[int, NotGiven] = NOT_GIVEN,
        attendee_double_book_warning_mode_id: Union[int, NotGiven] = NOT_GIVEN,
        is_activity_feed_enabled: Union[bool, NotGiven] = NOT_GIVEN,
        is_event_id_display_enabled: Union[bool, NotGiven] = NOT_GIVEN,
        event_cards_view_mode_id: Union[int, NotGiven] = NOT_GIVEN,
        user_permission_denial_behavior_type_id: Union[int, NotGiven] = NOT_GIVEN,
        related_items_summary_mode_id: Union[int, NotGiven] = NOT_GIVEN,
        asset_weight_unit_type_id: Union[int, NotGiven] = NOT_GIVEN,
        asset_dimensions_unit_type_id: Union[int, NotGiven] = NOT_GIVEN,
        workspace_fiscal_year_start_month: Union[float, NotGiven] = NOT_GIVEN,
        ai_chatbot_availability_type_id: Union[int, NotGiven] = NOT_GIVEN,
        mcp_server_availability_type_id: Union[int, NotGiven] = NOT_GIVEN,
        is_mcp_deletion_allowed: Union[bool, NotGiven] = NOT_GIVEN,
        expected_revision: Union[str, NotGiven] = NOT_GIVEN,
    ) -> StatusResponse:
        """Update Workspace Settings.

        Args:
            name: The workspace name. A changed name must have 1 to 30 characters, excluding surrounding spaces. Some emoji count as more than one character. A blank name keeps the current name and returns a warning; your other changes are still saved.
            timezone_id: The ID of a time zone in available_options.timezones. IDs are matched without regard to case or surrounding spaces and saved with the listed spelling.
            workspace_currency_id: The currency used to display workspace amounts. Choose an ID from available_options.currencies. Changing the currency changes the symbol shown on all amounts; the numbers are not converted.
            user_display_name_format_id: Choose First Last to show the given name before the family name, or Last, First to show the family name first.
            attendee_double_book_warning_mode_id: Smart considers each Event's Participation Status before warning about overlapping attendee bookings. Strict warns for all such overlaps. Disabled turns these warnings off.
            is_activity_feed_enabled: Whether the Recent Activity Feed is enabled.
            is_event_id_display_enabled: Whether Event IDs are displayed.
            event_cards_view_mode_id: Choose Compact for smaller Event cards or Expanded for larger cards.
            user_permission_denial_behavior_type_id: For Team Members and Guests, show an Access Denied message when an area is unavailable, or hide the unavailable area.
            related_items_summary_mode_id: Hide Summary Details keeps linked-item summaries hidden from users who cannot view the item. Show Limited Summaries lets them see a brief summary without granting access to the full item.
            asset_weight_unit_type_id: Choose Pounds or Kilograms for weight. Changing this preference does not rescale stored measurements.
            asset_dimensions_unit_type_id: Choose Inches / Cubic Feet or Centimeters / Cubic Meters for dimensions and volume. Changing this preference does not rescale stored measurements.
            workspace_fiscal_year_start_month: The month in which the budget year starts. Changing it changes which budget year each cost belongs to. This affects Annual Budget and Metrics reports and API results grouped or filtered by budget year.
            ai_chatbot_availability_type_id: This setting is for Planna (ExhibitDay's AI Assistant / Chatbot). Data-restricted answers questions about ExhibitDay features. Data-enabled can use workspace data. Disabled turns the AI Assistant off. Send a different value only when GET returns a number for this field.
            mcp_server_availability_type_id: MCP Access controls how users can work with ChatGPT, Claude, and other AI assistants in ExhibitDay. With Read-only (Allow viewing only), users can ask their AI assistants to find information and answer questions about workspace data.
            is_mcp_deletion_allowed: The "Allow deleting records" checkbox under MCP Access. true lets users ask their AI assistants to delete things, such as Events, Tasks, Assets, records, comments, attachments, Task sections and Storage Locations. false keeps adding and changing records but blocks deleting through AI assistants
            expected_revision: The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check.

        https://api.exhibitday.com/Help/V1?epf=6#patch-v1-workspace_settings
        """
        return self._transport.request(
            "PATCH", "/v1/workspace_settings",
            retry="not_safe",
            body={"name": name, "timezone_id": timezone_id, "workspace_currency_id": workspace_currency_id, "user_display_name_format_id": user_display_name_format_id, "attendee_double_book_warning_mode_id": attendee_double_book_warning_mode_id, "is_activity_feed_enabled": is_activity_feed_enabled, "is_event_id_display_enabled": is_event_id_display_enabled, "event_cards_view_mode_id": event_cards_view_mode_id, "user_permission_denial_behavior_type_id": user_permission_denial_behavior_type_id, "related_items_summary_mode_id": related_items_summary_mode_id, "asset_weight_unit_type_id": asset_weight_unit_type_id, "asset_dimensions_unit_type_id": asset_dimensions_unit_type_id, "workspace_fiscal_year_start_month": workspace_fiscal_year_start_month, "ai_chatbot_availability_type_id": ai_chatbot_availability_type_id, "mcp_server_availability_type_id": mcp_server_availability_type_id, "is_mcp_deletion_allowed": is_mcp_deletion_allowed, "expected_revision": expected_revision})


class RootResource:
    def __init__(self, transport: Transport) -> None:
        self._transport = transport
        self.events = EventsResource(transport)
        self.related_items = RelatedItemsResource(transport)
        self.tasks = TasksResource(transport)
        self.assets = AssetsResource(transport)
        self.financials = FinancialsResource(transport)
        self.references = ReferencesResource(transport)
        self.workspace_settings = WorkspaceSettingsResource(transport)

    def search(
        self,
        search_text: str,
        *,
        record_types: Union[str, NotGiven] = NOT_GIVEN,
        include_past_events: Union[bool, NotGiven] = NOT_GIVEN,
        include_completed_tasks: Union[bool, NotGiven] = NOT_GIVEN,
        include_archived_assets: Union[bool, NotGiven] = NOT_GIVEN,
        limit: Union[int, NotGiven] = NOT_GIVEN,
        offset: Union[int, NotGiven] = NOT_GIVEN,
    ) -> Page[SearchResult]:
        """Search Events, Tasks, Assets and People.

        Args:
            search_text: The text to search for.
            record_types: The kinds of records to search.
            include_past_events: Set to false to leave out past Events.
            include_completed_tasks: Set to false to leave out Completed Tasks.
            include_archived_assets: Set to false to leave out Archived Assets.
            limit: The most matches to return.
            offset: How many matches to skip.

        https://api.exhibitday.com/Help/V1?epf=3&topic=search#get-v1-search
        """
        return Page(self._transport.request(
            "GET", "/v1/search",
            retry="safe",
            query={"search_text": search_text, "record_types": record_types, "include_past_events": include_past_events, "include_completed_tasks": include_completed_tasks, "include_archived_assets": include_archived_assets, "$limit": limit, "$offset": offset}))

    def search_all(
        self,
        search_text: str,
        *,
        record_types: Union[str, NotGiven] = NOT_GIVEN,
        include_past_events: Union[bool, NotGiven] = NOT_GIVEN,
        include_completed_tasks: Union[bool, NotGiven] = NOT_GIVEN,
        include_archived_assets: Union[bool, NotGiven] = NOT_GIVEN,
        page_size: int = 100,
    ) -> Iterator[SearchResult]:
        """Search Events, Tasks, Assets and People. Reads every page for you, one page at a time as you loop.

        Args:
            search_text: The text to search for.
            record_types: The kinds of records to search.
            include_past_events: Set to false to leave out past Events.
            include_completed_tasks: Set to false to leave out Completed Tasks.
            include_archived_assets: Set to false to leave out Archived Assets.
            page_size: How many records to read at a time.

        https://api.exhibitday.com/Help/V1?epf=3&topic=search#get-v1-search
        """
        return pages(lambda offset: self.search(search_text, record_types=record_types, include_past_events=include_past_events, include_completed_tasks=include_completed_tasks, include_archived_assets=include_archived_assets, limit=page_size, offset=offset), 0)
