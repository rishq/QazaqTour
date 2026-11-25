package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i9k {
    public final xs2 a;
    public Pair c;
    public bhk i;
    public g9k b = g9k.STOPPED;
    public final LinkedHashMap d = new LinkedHashMap();
    public final CopyOnWriteArraySet e = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet f = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet g = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet h = new CopyOnWriteArraySet();

    public i9k(xs2 xs2Var) {
        this.a = xs2Var;
    }

    public final void a(CameraState cameraState) {
        cameraState.getClass();
        for (grj grjVar : this.e) {
            Point center = cameraState.getCenter();
            center.getClass();
            double zoom = cameraState.getZoom();
            double pitch = cameraState.getPitch();
            double bearing = cameraState.getBearing();
            EdgeInsets padding = cameraState.getPadding();
            padding.getClass();
            grjVar.f(center, padding, zoom, pitch, bearing);
        }
    }

    public final void b(g9k g9kVar) {
        if (g9kVar != this.b) {
            this.b = g9kVar;
            int i = h9k.a[g9kVar.ordinal()];
            LinkedHashMap linkedHashMap = this.d;
            if (i == 1) {
                for (d9k d9kVar : linkedHashMap.values()) {
                    if (d9kVar instanceof n8i) {
                        ((n8i) d9kVar).onStart();
                    }
                }
                return;
            }
            if (i != 2) {
                return;
            }
            for (d9k d9kVar2 : linkedHashMap.values()) {
                if (d9kVar2 instanceof n8i) {
                    ((n8i) d9kVar2).onStop();
                }
            }
        }
    }
}
