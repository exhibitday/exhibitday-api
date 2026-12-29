package com.exhibitday;

/** A file from ExhibitDay. */
public final class DownloadedFile {
    private final byte[] content;
    private final String fileName;
    private final String contentType;

    DownloadedFile(byte[] content, String fileName, String contentType) {
        this.content = content;
        this.fileName = fileName;
        this.contentType = contentType;
    }

    public byte[] getContent() { return content; }

    /** The file's name, or null when the API does not say. */
    public String getFileName() { return fileName; }

    public String getContentType() { return contentType; }
}
