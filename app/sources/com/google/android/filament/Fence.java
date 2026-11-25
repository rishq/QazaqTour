package com.google.android.filament;

import defpackage.k530;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class Fence {
    public static final long WAIT_FOR_EVER = -1;
    private long mNativeObject;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum FenceStatus {
        ERROR,
        CONDITION_SATISFIED,
        TIMEOUT_EXPIRED
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum Mode {
        FLUSH,
        DONT_FLUSH
    }

    public Fence(long j) {
        this.mNativeObject = j;
    }

    private static native int nWait(long j, int i, long j2);

    private static native int nWaitAndDestroy(long j, int i);

    public static FenceStatus waitAndDestroy(Fence fence, Mode mode) {
        int iNWaitAndDestroy = nWaitAndDestroy(fence.getNativeObject(), mode.ordinal());
        if (iNWaitAndDestroy != -1) {
            return iNWaitAndDestroy != 0 ? FenceStatus.ERROR : FenceStatus.CONDITION_SATISFIED;
        }
        return FenceStatus.ERROR;
    }

    public void clearNativeObject() {
        this.mNativeObject = 0L;
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed Fence");
        return 0L;
    }

    public FenceStatus wait(Mode mode, long j) {
        int iNWait = nWait(getNativeObject(), mode.ordinal(), j);
        if (iNWait == -1) {
            return FenceStatus.ERROR;
        }
        if (iNWait != 0) {
            return iNWait != 1 ? FenceStatus.ERROR : FenceStatus.TIMEOUT_EXPIRED;
        }
        return FenceStatus.CONDITION_SATISFIED;
    }
}
