package defpackage;

import com.mapbox.maps.renderer.MapboxRenderThread;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class wik implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapboxRenderThread c;

    public /* synthetic */ wik(MapboxRenderThread mapboxRenderThread, byte b) {
        this.b = b;
        this.c = mapboxRenderThread;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte b = this.b;
        MapboxRenderThread mapboxRenderThread = this.c;
        switch (b) {
            case 0:
                MapboxRenderThread.destroy$lambda$29$lambda$28$lambda$27(mapboxRenderThread);
                break;
            case 1:
                MapboxRenderThread.onSurfaceDestroyed$lambda$14$lambda$13$lambda$12(mapboxRenderThread);
                break;
            default:
                MapboxRenderThread.scheduleThreadServiceTypeReset$lambda$24(mapboxRenderThread);
                break;
        }
    }
}
