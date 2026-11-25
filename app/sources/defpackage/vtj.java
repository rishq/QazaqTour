package defpackage;

import com.mapbox.maps.MapController;
import com.mapbox.maps.renderer.MapboxRenderThread;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vtj implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vtj(Object obj, int i, int i2, byte b) {
        this.b = b;
        this.e = obj;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        int i = this.d;
        int i2 = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                MapController.onSizeChanged$lambda$9((MapController) obj, i2, i);
                break;
            default:
                MapboxRenderThread.onSurfaceSizeChanged$lambda$10((MapboxRenderThread) obj, i2, i);
                break;
        }
    }
}
