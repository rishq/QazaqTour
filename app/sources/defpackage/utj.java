package defpackage;

import com.mapbox.maps.MapController;
import com.mapbox.maps.renderer.RendererSetupErrorListener;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class utj implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapController c;
    public final /* synthetic */ RendererSetupErrorListener d;

    public /* synthetic */ utj(MapController mapController, RendererSetupErrorListener rendererSetupErrorListener, byte b) {
        this.b = b;
        this.c = mapController;
        this.d = rendererSetupErrorListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        RendererSetupErrorListener rendererSetupErrorListener = this.d;
        MapController mapController = this.c;
        switch (b) {
            case 0:
                MapController.addRendererSetupErrorListener$lambda$10(mapController, rendererSetupErrorListener);
                break;
            default:
                MapController.removeRendererSetupErrorListener$lambda$11(mapController, rendererSetupErrorListener);
                break;
        }
    }
}
