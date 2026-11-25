package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class f0u {
    public static final e0u Companion = new e0u();
    public final Long a;
    public final long b;
    public final String c;
    public final String d;
    public final s17 e;

    public /* synthetic */ f0u(int i, Long l, long j, String str, String str2, s17 s17Var) {
        if (26 != (i & 26)) {
            waj.j0(i, 26, d0u.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        this.b = j;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        this.d = str2;
        this.e = s17Var;
    }

    public final azt a() {
        s17 s17Var = this.e;
        List list = s17Var.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((b07) it.next()).a());
        }
        List list2 = s17Var.b;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((b07) it2.next()).a());
        }
        return new azt(this.b, new p17(arrayList, arrayList2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0u)) {
            return false;
        }
        f0u f0uVar = (f0u) obj;
        return Intrinsics.f(this.a, f0uVar.a) && this.b == f0uVar.b && Intrinsics.f(this.c, f0uVar.c) && Intrinsics.f(this.d, f0uVar.d) && Intrinsics.f(this.e, f0uVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iB = u.b((l == null ? 0 : l.hashCode()) * 31, 31, this.b);
        String str = this.c;
        return this.e.hashCode() + fbu.a((iB + (str != null ? str.hashCode() : 0)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteDirectionsResponseApiModel(trailId=");
        sb.append(this.a);
        sb.append(", mapId=");
        sb.append(this.b);
        rr4.B(sb, ", routeType=", this.c, ", method=", this.d);
        sb.append(", cues=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
