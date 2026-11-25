package com.mapbox.bindgen;

import defpackage.k530;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DataRef {
    private ByteBuffer buffer;
    private long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class DataRefPeerCleaner implements Runnable {
        private long peer;

        public DataRefPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            DataRef.cleanNativePeer(this.peer);
        }
    }

    public DataRef(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            this.buffer = byteBuffer;
        } else {
            k530.l("Buffer must be an instance of class java.nio.DirectByteBuffer(created by ByteBuffer#allocateDirect() or JNI#NewDirectByteBuffer()).");
            throw null;
        }
    }

    public static DataRef allocateNative(int i) {
        if (i >= 0) {
            return allocateNativeMemory(i);
        }
        k530.l("Buffer size must be a non-negative integer");
        return null;
    }

    public static native DataRef allocateNativeMemory(int i);

    public static native void cleanNativePeer(long j);

    private void setPeer(long j) {
        this.peer = j;
        CleanerService.register(this.buffer, new DataRefPeerCleaner(j));
    }

    public ByteBuffer getBuffer() {
        return this.buffer.duplicate();
    }

    private DataRef(long j, ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        setPeer(j);
    }
}
