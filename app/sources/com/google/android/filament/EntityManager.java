package com.google.android.filament;

import defpackage.pt3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class EntityManager {
    private long mNativeObject;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Holder {
        static final EntityManager INSTANCE = new EntityManager(0);

        private Holder() {
        }
    }

    private EntityManager() {
        this.mNativeObject = nGetEntityManager();
    }

    public static EntityManager get() {
        return Holder.INSTANCE;
    }

    private static native int nCreate(long j);

    private static native void nCreateArray(long j, int i, int[] iArr);

    private static native void nDestroy(long j, int i);

    private static native void nDestroyArray(long j, int i, int[] iArr);

    private static native long nGetEntityManager();

    private static native boolean nIsAlive(long j, int i);

    public int[] create(int i) {
        if (i < 1) {
            pt3.v("n must be at least 1");
            return null;
        }
        int[] iArr = new int[i];
        nCreateArray(this.mNativeObject, i, iArr);
        return iArr;
    }

    public void destroy(int[] iArr) {
        nDestroyArray(this.mNativeObject, iArr.length, iArr);
    }

    public long getNativeObject() {
        return this.mNativeObject;
    }

    public boolean isAlive(int i) {
        return nIsAlive(this.mNativeObject, i);
    }

    public void destroy(int i) {
        nDestroy(this.mNativeObject, i);
    }

    public /* synthetic */ EntityManager(int i) {
        this();
    }

    public EntityManager(long j) {
        nGetEntityManager();
        this.mNativeObject = j;
    }

    public int create() {
        return nCreate(this.mNativeObject);
    }

    public int[] create(int[] iArr) {
        nCreateArray(this.mNativeObject, iArr.length, iArr);
        return iArr;
    }
}
