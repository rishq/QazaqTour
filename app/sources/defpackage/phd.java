package defpackage;

import com.alltrails.alltrails.ui.FullscreenActivity$Destination$CustomRouteFlyovers;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Polygon;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class phd {
    public static /* synthetic */ int A(Geometry geometry) {
        if (geometry == null) {
            return -1;
        }
        if (geometry instanceof Polygon) {
            return 0;
        }
        return geometry instanceof MultiPolygon ? 1 : -2;
    }

    public static /* synthetic */ int B(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof HomepageState.InputMode) {
            return 0;
        }
        if (obj instanceof HomepageState.Default) {
            return 1;
        }
        if (obj instanceof HomepageState.HybridMapResults) {
            return 2;
        }
        if (obj instanceof HomepageState.HybridListResults) {
            return 3;
        }
        return obj instanceof HomepageState.HybridSplitResults ? 4 : -2;
    }

    public static /* synthetic */ int C(rd rdVar) {
        if (rdVar == null) {
            return -1;
        }
        if (rdVar instanceof pd) {
            return 0;
        }
        return rdVar instanceof qd ? 1 : -2;
    }

    public static /* synthetic */ int D(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof hzf) {
            return 0;
        }
        if (obj instanceof jzf) {
            return 1;
        }
        if (obj instanceof kzf) {
            return 2;
        }
        if (obj instanceof lzf) {
            return 3;
        }
        if (obj instanceof mzf) {
            return 4;
        }
        if (obj instanceof nzf) {
            return 5;
        }
        if (obj instanceof ozf) {
            return 6;
        }
        if (obj instanceof izf) {
            return 7;
        }
        return obj instanceof pzf ? 8 : -2;
    }

    public static double a(double d, double d2, double d3, double d4) {
        return ((d - d2) * d3) + d4;
    }

    public static o7l b(float f, o7l o7lVar, boolean z) {
        return o7lVar.d(new uvh(f, z));
    }

    public static String c(char c, List list, StringBuilder sb) {
        sb.append(list);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder d(String str, Long l, String str2, Long l2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(l);
        sb.append(str2);
        sb.append(l2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder e(String str, boolean z, String str2, boolean z2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
        sb.append(str3);
        return sb;
    }

    public static void f(int i, int i2, int i3, int i4, int i5) {
        cd2.p(i);
        cd2.p(i2);
        cd2.p(i3);
        cd2.p(i4);
        cd2.p(i5);
    }

    public static void g(long j, ArrayList arrayList) {
        arrayList.add(new Long(j));
    }

    public static void h(t5g t5gVar, Throwable th) {
        t5gVar.b(new uxd((Object) t5gVar, (Object) th, (byte) 15));
    }

    public static /* synthetic */ void i(u7h u7hVar, Object obj, cig cigVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u7h.b;
        while (!atomicReferenceFieldUpdater.compareAndSet(u7hVar, obj, cigVar) && atomicReferenceFieldUpdater.get(u7hVar) == obj) {
        }
    }

    public static /* synthetic */ void j(Object obj) {
        throw new ClassCastException();
    }

    public static void k(String str, vfy vfyVar, eaz eazVar, ruw ruwVar) {
        vfyVar.y(eazVar, ruwVar, new hvw(str));
    }

    public static void l(String str, String str2, vfy vfyVar, eaz eazVar, ruw ruwVar) {
        str.getClass();
        vfyVar.y(eazVar, ruwVar, new hvw(str2));
    }

    public static void m(StringBuilder sb, Boolean bool, String str, String str2, String str3) {
        sb.append(bool);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void n(StringBuilder sb, Double d, String str, Double d2, String str2) {
        sb.append(d);
        sb.append(str);
        sb.append(d2);
        sb.append(str2);
    }

    public static void o(StringBuilder sb, String str, String str2, Double d, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(d);
        sb.append(str3);
    }

    public static /* synthetic */ boolean p(u7h u7hVar, m9a m9aVar, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u7h.b;
        while (!atomicReferenceFieldUpdater.compareAndSet(u7hVar, m9aVar, obj)) {
            if (atomicReferenceFieldUpdater.get(u7hVar) != m9aVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean q(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }

    public static void r(String str, vfy vfyVar, eaz eazVar, ruw ruwVar) {
        vfyVar.n(eazVar, ruwVar, new hvw(str));
    }

    public static /* synthetic */ int s(rd rdVar) {
        if (rdVar == null) {
            return -1;
        }
        if (rdVar instanceof pd) {
            return 0;
        }
        if (rdVar instanceof od) {
            return 1;
        }
        return rdVar instanceof qd ? 2 : -2;
    }

    public static /* synthetic */ int t(o9b o9bVar) {
        if (o9bVar == null) {
            return -1;
        }
        if (o9bVar instanceof n9b) {
            return 0;
        }
        return o9bVar instanceof m9b ? 1 : -2;
    }

    public static /* synthetic */ int u(sqb sqbVar) {
        if (sqbVar == null) {
            return -1;
        }
        if (sqbVar instanceof oqb) {
            return 0;
        }
        if (sqbVar instanceof lqb) {
            return 1;
        }
        if (sqbVar instanceof kqb) {
            return 2;
        }
        if (sqbVar instanceof jqb) {
            return 3;
        }
        if (sqbVar instanceof qqb) {
            return 4;
        }
        if (sqbVar instanceof rqb) {
            return 5;
        }
        return sqbVar instanceof mqb ? 6 : -2;
    }

    public static /* synthetic */ int v(f3e f3eVar) {
        if (f3eVar == null) {
            return -1;
        }
        if (f3eVar instanceof e3e) {
            return 0;
        }
        return f3eVar instanceof FullscreenActivity$Destination$CustomRouteFlyovers ? 1 : -2;
    }

    public static /* synthetic */ int w(k1h k1hVar) {
        if (k1hVar == null) {
            return -1;
        }
        if (k1hVar instanceof j1h) {
            return 0;
        }
        return k1hVar instanceof i1h ? 1 : -2;
    }

    public static /* synthetic */ int x(wtr wtrVar) {
        if (wtrVar == null) {
            return -1;
        }
        if (wtrVar instanceof vtr) {
            return 0;
        }
        if (wtrVar instanceof utr) {
            return 1;
        }
        return wtrVar instanceof ttr ? 2 : -2;
    }

    public static /* synthetic */ int y(ta20 ta20Var) {
        if (ta20Var instanceof yl6) {
            return 0;
        }
        return ta20Var instanceof zl6 ? 1 : -2;
    }

    public static /* synthetic */ int z(HomepageState homepageState) {
        if (homepageState == null) {
            return -1;
        }
        if (homepageState instanceof HomepageState.InputMode) {
            return 0;
        }
        return homepageState instanceof HomepageState.Default ? 1 : -2;
    }
}
