package defpackage;

import android.view.animation.PathInterpolator;
import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapController;
import com.mapbox.maps.MapboxMap;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kjk {
    public static final PathInterpolator c;
    public final MapboxMap a;
    public final m04 b;

    static {
        new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f);
        c = new PathInterpolator(0.4f, 0.0f, 0.4f, 1.0f);
    }

    public kjk(xs2 xs2Var) {
        this.a = (MapboxMap) xs2Var.c;
        this.b = isg.D((MapController) xs2Var.g);
    }

    public static k14 a(kjk kjkVar, double d, long j, long j2) {
        m04 m04Var = kjkVar.b;
        Object[] objArrCopyOf = Arrays.copyOf(new Double[]{Double.valueOf(d)}, 1);
        return bb20.A(m04Var, new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), null, "VIEWPORT_CAMERA_OWNER"), new ijk(j, j2, c, (byte) 0));
    }

    public static f24 b(kjk kjkVar, Point point, long j, int i) {
        long j2 = (i & 2) != 0 ? 0L : 800L;
        Object[] objArrCopyOf = Arrays.copyOf(new Point[]{point}, 1);
        return new f24(new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), null, "VIEWPORT_CAMERA_OWNER"), new jjk(j2, j, c, (byte) 0));
    }

    public static g44 c(kjk kjkVar, EdgeInsets edgeInsets, long j, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        Object[] objArrCopyOf = Arrays.copyOf(new EdgeInsets[]{edgeInsets}, 1);
        return new g44(new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), null, "VIEWPORT_CAMERA_OWNER"), new mc1(j, c));
    }

    public static i44 d(kjk kjkVar, double d, long j, long j2, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        Object[] objArrCopyOf = Arrays.copyOf(new Double[]{Double.valueOf(d)}, 1);
        return new i44(new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), null, "VIEWPORT_CAMERA_OWNER"), new ijk(j, j2, c, (byte) 1));
    }

    public static r54 e(kjk kjkVar, double d, long j, long j2, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        Object[] objArrCopyOf = Arrays.copyOf(new Double[]{Double.valueOf(d)}, 1);
        return new r54(new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), null, "VIEWPORT_CAMERA_OWNER"), new jjk(j, j2, c, (byte) 1));
    }
}
