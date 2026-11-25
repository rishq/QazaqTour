package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ScreenCoordinate;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u04 extends vin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u04(z04 z04Var, byte b) {
        super(null);
        this.b = b;
        this.c = z04Var;
    }

    @Override // defpackage.vin
    public void afterChange(dgh dghVar, Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                dghVar.getClass();
                Point point = (Point) obj2;
                Point point2 = (Point) obj;
                if (point == null || Intrinsics.f(point2, point)) {
                    return;
                }
                Iterator it = ((z04) obj3).e.iterator();
                while (it.hasNext()) {
                    ((uke) it.next()).a(point);
                }
                return;
            case 1:
                dghVar.getClass();
                Double d = (Double) obj2;
                Double d2 = (Double) obj;
                if (d != null) {
                    double dDoubleValue = d.doubleValue();
                    if (Intrinsics.a(dDoubleValue, d2)) {
                        return;
                    }
                    Iterator it2 = ((z04) obj3).f.iterator();
                    while (it2.hasNext()) {
                        ((uke) it2.next()).a(Double.valueOf(dDoubleValue));
                    }
                    return;
                }
                return;
            case 2:
                dghVar.getClass();
                EdgeInsets edgeInsets = (EdgeInsets) obj2;
                EdgeInsets edgeInsets2 = (EdgeInsets) obj;
                if (edgeInsets == null || Intrinsics.f(edgeInsets2, edgeInsets)) {
                    return;
                }
                Iterator it3 = ((z04) obj3).g.iterator();
                while (it3.hasNext()) {
                    ((uke) it3.next()).a(edgeInsets);
                }
                return;
            case 3:
                dghVar.getClass();
                if (Intrinsics.f((ScreenCoordinate) obj, (ScreenCoordinate) obj2)) {
                    return;
                }
                Iterator it4 = ((z04) obj3).h.iterator();
                if (it4.hasNext()) {
                    fbu.u(it4.next());
                    throw null;
                }
                return;
            case 4:
                dghVar.getClass();
                Double d3 = (Double) obj2;
                Double d4 = (Double) obj;
                if (d3 != null) {
                    double dDoubleValue2 = d3.doubleValue();
                    if (Intrinsics.a(dDoubleValue2, d4)) {
                        return;
                    }
                    Iterator it5 = ((z04) obj3).i.iterator();
                    while (it5.hasNext()) {
                        ((uke) it5.next()).a(Double.valueOf(dDoubleValue2));
                    }
                    return;
                }
                return;
            case 5:
                dghVar.getClass();
                Double d5 = (Double) obj2;
                Double d6 = (Double) obj;
                if (d5 != null) {
                    double dDoubleValue3 = d5.doubleValue();
                    if (Intrinsics.a(dDoubleValue3, d6)) {
                        return;
                    }
                    Iterator it6 = ((z04) obj3).j.iterator();
                    while (it6.hasNext()) {
                        ((uke) it6.next()).a(Double.valueOf(dDoubleValue3));
                    }
                    return;
                }
                return;
            default:
                super.afterChange(dghVar, obj, obj2);
                return;
        }
    }

    @Override // defpackage.vin
    public boolean beforeChange(dgh dghVar, Object obj, Object obj2) {
        switch (this.b) {
            case 6:
                dghVar.getClass();
                if (!((t69) this.c).a) {
                    return true;
                }
                k530.f("Cannot modify readonly DescriptorRendererOptions");
                return false;
            default:
                return super.beforeChange(dghVar, obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(Object obj, t69 t69Var) {
        super(obj);
        this.b = (byte) 6;
        this.c = t69Var;
    }
}
