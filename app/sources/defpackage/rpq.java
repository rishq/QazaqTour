package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rpq implements tpq {
    public final List a;
    public final pmq b;
    public final boolean c;

    public rpq(List list, pmq pmqVar, boolean z) {
        list.getClass();
        this.a = list;
        this.b = pmqVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rpq)) {
            return false;
        }
        rpq rpqVar = (rpq) obj;
        return Intrinsics.f(this.a, rpqVar.a) && Intrinsics.f(this.b, rpqVar.b) && this.c == rpqVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        pmq pmqVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (pmqVar == null ? 0 : pmqVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Available(pois=");
        sb.append(this.a);
        sb.append(", displayHints=");
        sb.append(this.b);
        sb.append(", isStale=");
        return u.m(")", sb, this.c);
    }
}
