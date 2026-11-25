package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eli {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final boolean f;
    public final boolean g;
    public final y0k h;

    public eli(List list, List list2, List list3, List list4, Map map, boolean z, boolean z2, y0k y0kVar) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        map.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = map;
        this.f = z;
        this.g = z2;
        this.h = y0kVar;
    }

    public static eli a(eli eliVar, List list, ArrayList arrayList, ArrayList arrayList2, List list2, Map map, y0k y0kVar, int i) {
        if ((i & 1) != 0) {
            list = eliVar.a;
        }
        List list3 = list;
        List list4 = arrayList;
        if ((i & 2) != 0) {
            list4 = eliVar.b;
        }
        List list5 = list4;
        List list6 = arrayList2;
        if ((i & 4) != 0) {
            list6 = eliVar.c;
        }
        List list7 = list6;
        if ((i & 8) != 0) {
            list2 = eliVar.d;
        }
        List list8 = list2;
        Map map2 = (i & 16) != 0 ? eliVar.e : map;
        boolean z = eliVar.f;
        boolean z2 = eliVar.g;
        y0k y0kVar2 = (i & 128) != 0 ? eliVar.h : y0kVar;
        eliVar.getClass();
        list3.getClass();
        list5.getClass();
        list7.getClass();
        list8.getClass();
        map2.getClass();
        return new eli(list3, list5, list7, list8, map2, z, z2, y0kVar2);
    }

    public final ArrayList b() {
        List list = this.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new v30(((t60) it.next()).f.b));
        }
        return arrayList;
    }

    public final ArrayList c() {
        List list = this.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(nh60.z((t60) it.next(), b(), d()));
        }
        return arrayList;
    }

    public final ArrayList d() {
        List list = this.c;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new v30(((t60) it.next()).f.b));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eli)) {
            return false;
        }
        eli eliVar = (eli) obj;
        return Intrinsics.f(this.a, eliVar.a) && Intrinsics.f(this.b, eliVar.b) && Intrinsics.f(this.c, eliVar.c) && Intrinsics.f(this.d, eliVar.d) && Intrinsics.f(this.e, eliVar.e) && this.f == eliVar.f && this.g == eliVar.g && Intrinsics.f(this.h, eliVar.h);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(yjx.a(fbu.b(fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        y0k y0kVar = this.h;
        return iB + (y0kVar == null ? 0 : y0kVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("ListMapViewState(trails=", ", completedTrails=", ", savedTrails=", this.a, this.b);
        rr4.C(sbX, this.c, ", selectedTrails=", this.d, ", userTrailStatus=");
        sbX.append(this.e);
        sbX.append(", isMetric=");
        sbX.append(this.f);
        sbX.append(", isActivityMaps=");
        sbX.append(this.g);
        sbX.append(", mapDownloadDialogState=");
        sbX.append(this.h);
        sbX.append(")");
        return sbX.toString();
    }
}
