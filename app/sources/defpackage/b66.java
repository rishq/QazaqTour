package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b66 {
    public final List a;
    public final qyi b;
    public final qyi c;
    public final qyi d;
    public final qyi e;
    public final boolean f;
    public final boolean g;

    public b66(List list, qyi qyiVar, qyi qyiVar2, qyi qyiVar3, qyi qyiVar4, boolean z, boolean z2) {
        list.getClass();
        this.a = list;
        this.b = qyiVar;
        this.c = qyiVar2;
        this.d = qyiVar3;
        this.e = qyiVar4;
        this.f = z;
        this.g = z2;
    }

    public static b66 a(b66 b66Var, List list, qyi qyiVar, qyi qyiVar2, qyi qyiVar3, qyi qyiVar4, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            list = b66Var.a;
        }
        List list2 = list;
        if ((i & 2) != 0) {
            qyiVar = b66Var.b;
        }
        qyi qyiVar5 = qyiVar;
        if ((i & 4) != 0) {
            qyiVar2 = b66Var.c;
        }
        qyi qyiVar6 = qyiVar2;
        if ((i & 8) != 0) {
            qyiVar3 = b66Var.d;
        }
        qyi qyiVar7 = qyiVar3;
        if ((i & 16) != 0) {
            qyiVar4 = b66Var.e;
        }
        qyi qyiVar8 = qyiVar4;
        if ((i & 32) != 0) {
            z = b66Var.f;
        }
        boolean z3 = z;
        if ((i & 64) != 0) {
            z2 = b66Var.g;
        }
        b66Var.getClass();
        list2.getClass();
        return new b66(list2, qyiVar5, qyiVar6, qyiVar7, qyiVar8, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b66)) {
            return false;
        }
        b66 b66Var = (b66) obj;
        return Intrinsics.f(this.a, b66Var.a) && this.b.equals(b66Var.b) && this.c.equals(b66Var.c) && this.d.equals(b66Var.d) && this.e.equals(b66Var.e) && this.f == b66Var.f && this.g == b66Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + jg3.b((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectionsViewState(connectionsIntegrations=");
        sb.append(this.a);
        sb.append(", friendsOnQazaqTourResult=");
        sb.append(this.b);
        sb.append(", requestsResult=");
        sb.append(this.c);
        sb.append(", suggestionsResult=");
        sb.append(this.d);
        sb.append(", newFollowersResult=");
        sb.append(this.e);
        sb.append(", showSearchList=");
        sb.append(this.f);
        sb.append(", offline=");
        return u.m(")", sb, this.g);
    }
}
