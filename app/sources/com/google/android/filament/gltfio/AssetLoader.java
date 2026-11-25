package com.google.android.filament.gltfio;

import com.google.android.filament.Engine;
import com.google.android.filament.EntityManager;
import defpackage.k530;
import java.nio.Buffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class AssetLoader {
    private Engine mEngine;
    private MaterialProvider mMaterialCache;
    private long mNativeObject;

    public AssetLoader(Engine engine, MaterialProvider materialProvider, EntityManager entityManager) {
        long jNCreateAssetLoader = nCreateAssetLoader(engine.getNativeObject(), materialProvider, entityManager.getNativeObject());
        this.mNativeObject = jNCreateAssetLoader;
        if (jNCreateAssetLoader == 0) {
            k530.f("Unable to parse glTF asset.");
            throw null;
        }
        this.mEngine = engine;
        this.mMaterialCache = materialProvider;
    }

    private static native long nCreateAsset(long j, Buffer buffer, int i);

    private static native long nCreateAssetLoader(long j, Object obj, long j2);

    private static native long nCreateInstance(long j, long j2);

    private static native long nCreateInstancedAsset(long j, Buffer buffer, int i, long[] jArr);

    private static native void nDestroyAsset(long j, long j2);

    private static native void nDestroyAssetLoader(long j);

    private static native void nEnableDiagnostics(long j, boolean z);

    public FilamentAsset createAsset(Buffer buffer) {
        long jNCreateAsset = nCreateAsset(this.mNativeObject, buffer, buffer.remaining());
        if (jNCreateAsset != 0) {
            return new FilamentAsset(this.mEngine, jNCreateAsset);
        }
        return null;
    }

    public FilamentInstance createInstance(FilamentAsset filamentAsset) {
        long jNCreateInstance = nCreateInstance(this.mNativeObject, filamentAsset.getNativeObject());
        if (jNCreateInstance == 0) {
            return null;
        }
        return new FilamentInstance(filamentAsset, jNCreateInstance);
    }

    public FilamentAsset createInstancedAsset(Buffer buffer, FilamentInstance[] filamentInstanceArr) {
        int length = filamentInstanceArr.length;
        long[] jArr = new long[length];
        long jNCreateInstancedAsset = nCreateInstancedAsset(this.mNativeObject, buffer, buffer.remaining(), jArr);
        if (jNCreateInstancedAsset == 0) {
            return null;
        }
        FilamentAsset filamentAsset = new FilamentAsset(this.mEngine, jNCreateInstancedAsset);
        for (int i = 0; i < length; i++) {
            filamentInstanceArr[i] = new FilamentInstance(filamentAsset, jArr[i]);
        }
        return filamentAsset;
    }

    public void destroy() {
        nDestroyAssetLoader(this.mNativeObject);
        this.mNativeObject = 0L;
    }

    public void destroyAsset(FilamentAsset filamentAsset) {
        nDestroyAsset(this.mNativeObject, filamentAsset.getNativeObject());
        filamentAsset.clearNativeObject();
    }

    public void enableDiagnostics(boolean z) {
        nEnableDiagnostics(this.mNativeObject, z);
    }
}
