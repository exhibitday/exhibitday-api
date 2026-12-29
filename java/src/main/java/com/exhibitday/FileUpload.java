package com.exhibitday;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

/** A file to send. */
public final class FileUpload {
    private final String fileName;
    private final byte[] content;

    public FileUpload(String fileName, byte[] content) {
        this.fileName = Objects.requireNonNull(fileName, "fileName");
        this.content = Objects.requireNonNull(content, "content");
    }

    /** Reads a file from this computer. */
    public static FileUpload fromPath(Path path) throws IOException {
        return new FileUpload(path.getFileName().toString(), Files.readAllBytes(path));
    }

    public String getFileName() { return fileName; }

    public byte[] getContent() { return content; }
}
