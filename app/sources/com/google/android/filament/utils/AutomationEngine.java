package com.google.android.filament.utils;

import com.google.android.filament.ColorGrading;
import com.google.android.filament.Engine;
import com.google.android.filament.IndirectLight;
import com.google.android.filament.LightManager;
import com.google.android.filament.MaterialInstance;
import com.google.android.filament.Renderer;
import com.google.android.filament.Scene;
import com.google.android.filament.View;
import defpackage.k530;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class AutomationEngine {
    private ColorGrading mColorGrading;
    private final long mNativeObject;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Options {
        public float sleepDuration = 0.2f;
        public int minFrameCount = 2;
        public boolean verbose = true;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class ViewerContent {
        public int[] assetLights;
        public IndirectLight indirectLight;
        public LightManager lightManager;
        public MaterialInstance[] materials;
        public Renderer renderer;
        public Scene scene;
        public int sunlight;
        public View view;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class ViewerOptions {
        public float cameraAperture = 16.0f;
        public float cameraSpeed = 125.0f;
        public float cameraISO = 100.0f;
        public float cameraNear = 0.1f;
        public float cameraFar = 100.0f;
        public float groundShadowStrength = 0.75f;
        public boolean groundPlaneEnabled = false;
        public boolean skyboxEnabled = true;
        public float cameraFocalLength = 28.0f;
        public float cameraFocusDistance = 0.0f;
        public boolean autoScaleEnabled = true;
        public boolean autoInstancingEnabled = false;
    }

    public AutomationEngine(String str) {
        long jNCreateAutomationEngine = nCreateAutomationEngine(str);
        this.mNativeObject = jNCreateAutomationEngine;
        if (jNCreateAutomationEngine != 0) {
            return;
        }
        k530.f("Couldn't create AutomationEngine");
        throw null;
    }

    private static native void nApplySettings(long j, long j2, String str, long j3, long[] jArr, long j4, int i, int[] iArr, long j5, long j6, long j7);

    private static native long nCreateAutomationEngine(String str);

    private static native long nCreateDefaultAutomationEngine();

    private static native void nDestroy(long j);

    private static native long nGetColorGrading(long j, long j2);

    private static native void nGetViewerOptions(long j, Object obj);

    private static native void nSetOptions(long j, float f, int i, boolean z);

    private static native boolean nShouldClose(long j);

    private static native void nSignalBatchMode(long j);

    private static native void nStartBatchMode(long j);

    private static native void nStartRunning(long j);

    private static native void nStopRunning(long j);

    private static native void nTick(long j, long j2, long j3, long[] jArr, long j4, float f);

    public void applySettings(Engine engine, String str, ViewerContent viewerContent) {
        long[] jArr;
        if (viewerContent.view == null || viewerContent.renderer == null) {
            k530.f("Must provide a View and Renderer");
            return;
        }
        if (viewerContent.lightManager == null || viewerContent.scene == null) {
            k530.f("Must provide a LightManager and Scene");
            return;
        }
        MaterialInstance[] materialInstanceArr = viewerContent.materials;
        if (materialInstanceArr != null) {
            int length = materialInstanceArr.length;
            jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = viewerContent.materials[i].getNativeObject();
            }
        } else {
            jArr = null;
        }
        long[] jArr2 = jArr;
        long nativeObject = viewerContent.view.getNativeObject();
        IndirectLight indirectLight = viewerContent.indirectLight;
        nApplySettings(this.mNativeObject, engine.getNativeObject(), str, nativeObject, jArr2, indirectLight == null ? 0L : indirectLight.getNativeObject(), viewerContent.sunlight, viewerContent.assetLights, viewerContent.lightManager.getNativeObject(), viewerContent.scene.getNativeObject(), viewerContent.renderer.getNativeObject());
    }

    public void finalize() throws Throwable {
        nDestroy(this.mNativeObject);
        super.finalize();
    }

    public ColorGrading getColorGrading(Engine engine) {
        long jNGetColorGrading = nGetColorGrading(this.mNativeObject, engine.getNativeObject());
        ColorGrading colorGrading = this.mColorGrading;
        if (colorGrading == null || colorGrading.getNativeObject() != jNGetColorGrading) {
            this.mColorGrading = jNGetColorGrading == 0 ? null : new ColorGrading(jNGetColorGrading);
        }
        return this.mColorGrading;
    }

    public ViewerOptions getViewerOptions() {
        ViewerOptions viewerOptions = new ViewerOptions();
        nGetViewerOptions(this.mNativeObject, viewerOptions);
        return viewerOptions;
    }

    public void setOptions(Options options) {
        nSetOptions(this.mNativeObject, options.sleepDuration, options.minFrameCount, options.verbose);
    }

    public boolean shouldClose() {
        return nShouldClose(this.mNativeObject);
    }

    public void signalBatchMode() {
        nSignalBatchMode(this.mNativeObject);
    }

    public void startBatchMode() {
        nStartBatchMode(this.mNativeObject);
    }

    public void startRunning() {
        nStartRunning(this.mNativeObject);
    }

    public void stopRunning() {
        nStopRunning(this.mNativeObject);
    }

    public void tick(Engine engine, ViewerContent viewerContent, float f) {
        long[] jArr;
        if (viewerContent.view == null || viewerContent.renderer == null) {
            k530.f("Must provide a View and Renderer");
            return;
        }
        MaterialInstance[] materialInstanceArr = viewerContent.materials;
        if (materialInstanceArr != null) {
            int length = materialInstanceArr.length;
            jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = viewerContent.materials[i].getNativeObject();
            }
        } else {
            jArr = null;
        }
        long[] jArr2 = jArr;
        nTick(this.mNativeObject, engine.getNativeObject(), viewerContent.view.getNativeObject(), jArr2, viewerContent.renderer.getNativeObject(), f);
    }

    public AutomationEngine() {
        long jNCreateDefaultAutomationEngine = nCreateDefaultAutomationEngine();
        this.mNativeObject = jNCreateDefaultAutomationEngine;
        if (jNCreateDefaultAutomationEngine != 0) {
            return;
        }
        k530.f("Couldn't create AutomationEngine");
        throw null;
    }
}
