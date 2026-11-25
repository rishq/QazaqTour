package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import ch.qos.logback.classic.Level;
import com.mapbox.maps.renderer.MapboxRenderThread;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vik implements Choreographer.FrameCallback {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Object c;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                MapboxRenderThread.swapBuffersFunc$lambda$6((MapboxRenderThread) obj, j);
                break;
            default:
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new idr((Context) obj, (byte) 0), new Random().nextInt(Math.max(1000, 1)) + Level.TRACE_INT);
                break;
        }
    }

    public /* synthetic */ vik(MapboxRenderThread mapboxRenderThread) {
        this.c = mapboxRenderThread;
    }
}
