package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class FormatException extends ReaderException {
    public static final FormatException d;

    static {
        FormatException formatException = new FormatException();
        d = formatException;
        formatException.setStackTrace(ReaderException.c);
    }

    private FormatException() {
    }

    public static FormatException a() {
        return ReaderException.b ? new FormatException() : d;
    }
}
