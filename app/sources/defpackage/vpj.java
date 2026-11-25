package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vpj implements wtj {
    public b40 b;
    public CoordinateBounds c;
    public CoordinateBounds d;

    public abstract ArrayList c();

    public CoordinateBounds e() {
        return this.d;
    }

    public final void f(b40 b40Var) {
        b40Var.getClass();
        this.b = b40Var;
        g();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    public void g() {
        CoordinateBounds coordinateBounds;
        String strA = tos.a.b(getClass()).A();
        if (strA != null) {
            y.a(strA, "updateBounds");
        }
        b40 b40Var = this.b;
        if (b40Var != null) {
            ArrayList arrayListC = c();
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListC) {
                if (obj instanceof nuj) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CoordinateBounds coordinateBoundsC = ((nuj) it.next()).c(b40Var, dgc.Undefined);
                if (coordinateBoundsC != null) {
                    arrayList2.add(coordinateBoundsC);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                Object objU = CollectionsKt.U(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    objU = ((CoordinateBounds) objU).extend((CoordinateBounds) it2.next());
                    objU.getClass();
                }
                coordinateBounds = (CoordinateBounds) objU;
            } else {
                coordinateBounds = null;
            }
        } else {
            coordinateBounds = null;
        }
        this.d = coordinateBounds;
        this.c = coordinateBounds;
        b40 b40Var2 = this.b;
        k8j location = b40Var2 != null ? b40Var2.getLocation() : null;
        Point pointB0 = location != null ? hzg.b0(location) : null;
        if (pointB0 != null) {
            this.c = hzg.Y(this.c, pointB0);
        }
    }
}
