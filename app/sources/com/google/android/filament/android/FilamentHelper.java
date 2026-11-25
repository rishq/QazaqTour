package com.google.android.filament.android;

import com.google.android.filament.Engine;
import com.google.android.filament.Fence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class FilamentHelper {
    public static void synchronizePendingFrames(Engine engine) {
        Fence fenceCreateFence = engine.createFence();
        fenceCreateFence.wait(Fence.Mode.FLUSH, -1L);
        engine.destroyFence(fenceCreateFence);
    }
}
