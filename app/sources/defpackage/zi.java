package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zi {
    public final List a;
    public final tfg b;
    public final fj c;
    public final tfg d;
    public final Map e;
    public final zel f;

    public zi(List list, tfg tfgVar, fj fjVar, tfg tfgVar2, Map map, zel zelVar) {
        list.getClass();
        map.getClass();
        zelVar.getClass();
        this.a = list;
        this.b = tfgVar;
        this.c = fjVar;
        this.d = tfgVar2;
        this.e = map;
        this.f = zelVar;
    }

    public static zi a(zi ziVar, ArrayList arrayList, tfg tfgVar, fj fjVar, tfg tfgVar2, Map map, zel zelVar, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = ziVar.a;
        }
        List list2 = list;
        if ((i & 2) != 0) {
            tfgVar = ziVar.b;
        }
        tfg tfgVar3 = tfgVar;
        if ((i & 4) != 0) {
            fjVar = ziVar.c;
        }
        fj fjVar2 = fjVar;
        if ((i & 8) != 0) {
            tfgVar2 = ziVar.d;
        }
        tfg tfgVar4 = tfgVar2;
        if ((i & 16) != 0) {
            map = ziVar.e;
        }
        Map map2 = map;
        if ((i & 32) != 0) {
            zelVar = ziVar.f;
        }
        zel zelVar2 = zelVar;
        ziVar.getClass();
        list2.getClass();
        map2.getClass();
        zelVar2.getClass();
        return new zi(list2, tfgVar3, fjVar2, tfgVar4, map2, zelVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi)) {
            return false;
        }
        zi ziVar = (zi) obj;
        return Intrinsics.f(this.a, ziVar.a) && this.b.equals(ziVar.b) && Intrinsics.f(this.c, ziVar.c) && this.d.equals(ziVar.d) && Intrinsics.f(this.e, ziVar.e) && Intrinsics.f(this.f, ziVar.f);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b.b);
        fj fjVar = this.c;
        return this.f.hashCode() + yjx.a(fbu.b((iB + (fjVar == null ? 0 : fjVar.hashCode())) * 31, 31, this.d.b), 31, this.e);
    }

    public final String toString() {
        return "ActivityMapState(activityPins=" + this.a + ", activityMaps=" + this.b + ", selectedActivity=" + this.c + ", savedActivityMapIds=" + this.d + ", downloadIndicatorStates=" + this.e + ", allActivitiesPolylineViewState=" + this.f + ")";
    }
}
