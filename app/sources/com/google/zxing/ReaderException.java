package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ReaderException extends Exception {
    public static final boolean b;
    public static final StackTraceElement[] c;

    static {
        b = System.getProperty("surefire.test.class.path") != null;
        c = new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
