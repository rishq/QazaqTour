package com.google.android.filament;

import defpackage.k530;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class SwapChain {
    private long mNativeObject;
    private final Object mSurface;

    public SwapChain(long j, Object obj) {
        this.mNativeObject = j;
        this.mSurface = obj;
    }

    public static boolean isProtectedContentSupported(Engine engine) {
        return nIsProtectedContentSupported(engine.getNativeObject());
    }

    public static boolean isSRGBSwapChainSupported(Engine engine) {
        return nIsSRGBSwapChainSupported(engine.getNativeObject());
    }

    private static native boolean nIsProtectedContentSupported(long j);

    private static native boolean nIsSRGBSwapChainSupported(long j);

    private static native void nSetFrameCompletedCallback(long j, Object obj, Runnable runnable);

    public void clearNativeObject() {
        this.mNativeObject = 0L;
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed SwapChain");
        return 0L;
    }

    public Object getNativeWindow() {
        return this.mSurface;
    }

    public void setFrameCompletedCallback(Object obj, Runnable runnable) {
        nSetFrameCompletedCallback(getNativeObject(), obj, runnable);
    }
}
