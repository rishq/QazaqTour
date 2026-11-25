package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hyn implements s63 {
    public final List a;
    public final List b;
    public final i1r c;
    public final int d;
    public final int e;
    public final int f;
    public final wra g;

    public hyn(List list, List list2, i1r i1rVar) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
        this.c = i1rVar;
        int size = list.size();
        this.d = size;
        int size2 = list2.size();
        this.e = size2;
        this.f = size + size2;
        this.g = gyn.getEntries();
    }

    public static hyn a(hyn hynVar, List list, List list2, i1r i1rVar, int i) {
        if ((i & 1) != 0) {
            list = hynVar.a;
        }
        if ((i & 2) != 0) {
            list2 = hynVar.b;
        }
        if ((i & 4) != 0) {
            i1rVar = hynVar.c;
        }
        hynVar.getClass();
        list.getClass();
        list2.getClass();
        return new hyn(list, list2, i1rVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hyn)) {
            return false;
        }
        hyn hynVar = (hyn) obj;
        return Intrinsics.f(this.a, hynVar.a) && Intrinsics.f(this.b, hynVar.b) && this.c == hynVar.c;
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b);
        i1r i1rVar = this.c;
        return iB + (i1rVar == null ? 0 : i1rVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("ObservationToolboxState(localObservations=", ", remoteObservations=", ", userTierBadge=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(")");
        return sbX.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hyn() {
        y9a y9aVar = y9a.b;
        this(y9aVar, y9aVar, null);
    }
}
