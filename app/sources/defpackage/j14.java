package defpackage;

import android.view.animation.PathInterpolator;
import com.mapbox.maps.MapboxMap;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j14 {
    public static final kbc d;
    public static final HashMap e;
    public final MapboxMap a;
    public final MapboxMap b;
    public final MapboxMap c;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.25f, 1.0f);
        d = new kbc((byte) 1);
        HashMap map = new HashMap();
        map.put(g14.ANCHOR, ja1.m);
        map.put(g14.BEARING, ja1.n);
        map.put(g14.PADDING, ja1.o);
        map.put(g14.PITCH, ja1.p);
        map.put(g14.CENTER, ja1.q);
        map.put(g14.ZOOM, ja1.r);
        e = map;
    }

    public j14(xs2 xs2Var) {
        xs2Var.getClass();
        this.a = (MapboxMap) xs2Var.e;
        this.b = (MapboxMap) xs2Var.d;
        this.c = (MapboxMap) xs2Var.c;
    }

    public static final double a(double d2, double d3, double d4, int i) {
        double d5 = (((double) (i == 0 ? 1 : -1)) * 2.0164d * 2.0164d * d4 * d4) + ((d2 * d2) - (d3 * d3));
        if (i == 0) {
            d2 = d3;
        }
        double d6 = d5 / (((2.0d * d2) * 2.0164d) * d4);
        return Math.log(Math.sqrt((d6 * d6) + 1.0d) - d6);
    }
}
