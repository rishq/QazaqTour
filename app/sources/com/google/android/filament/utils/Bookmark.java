package com.google.android.filament.utils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class Bookmark {
    private long mNativeObject;

    public Bookmark(long j) {
        this.mNativeObject = j;
    }

    private static native void nDestroyBookmark(long j);

    public void finalize() throws Throwable {
        nDestroyBookmark(this.mNativeObject);
        super.finalize();
    }

    public long getNativeObject() {
        return this.mNativeObject;
    }
}
