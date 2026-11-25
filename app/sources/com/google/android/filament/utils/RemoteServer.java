package com.google.android.filament.utils;

import defpackage.k530;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class RemoteServer {
    private long mNativeObject;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class ReceivedMessage {
        public ByteBuffer buffer;
        public String label;
    }

    public RemoteServer(int i) {
        long jNCreate = nCreate(i);
        this.mNativeObject = jNCreate;
        if (jNCreate != 0) {
            return;
        }
        k530.f("Couldn't create RemoteServer");
        throw null;
    }

    public static boolean isBinary(String str) {
        return (str == null || str.endsWith(".json")) ? false : true;
    }

    public static boolean isJson(String str) {
        return str != null && str.endsWith(".json");
    }

    private static native void nAcquireReceivedMessage(long j, ByteBuffer byteBuffer, int i);

    private static native long nCreate(int i);

    private static native void nDestroy(long j);

    private static native String nPeekIncomingLabel(long j);

    private static native int nPeekReceivedBufferLength(long j);

    private static native String nPeekReceivedLabel(long j);

    public ReceivedMessage acquireReceivedMessage() {
        int iNPeekReceivedBufferLength = nPeekReceivedBufferLength(this.mNativeObject);
        if (iNPeekReceivedBufferLength == 0) {
            return null;
        }
        ReceivedMessage receivedMessage = new ReceivedMessage();
        receivedMessage.label = nPeekReceivedLabel(this.mNativeObject);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iNPeekReceivedBufferLength);
        receivedMessage.buffer = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        nAcquireReceivedMessage(this.mNativeObject, receivedMessage.buffer, iNPeekReceivedBufferLength);
        return receivedMessage;
    }

    public void close() {
        nDestroy(this.mNativeObject);
        this.mNativeObject = 0L;
    }

    public void finalize() throws Throwable {
        nDestroy(this.mNativeObject);
        super.finalize();
    }

    public String peekIncomingLabel() {
        return nPeekIncomingLabel(this.mNativeObject);
    }
}
