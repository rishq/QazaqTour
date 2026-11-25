package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class nb7 extends yb7 {
    public static final mb7 Companion = new mb7();
    public static final xvh[] g = {null, myh.a(f2i.PUBLICATION, new b97(7)), null, null};
    public final String c;
    public final List d;
    public final boolean e;
    public final boolean f;

    public /* synthetic */ nb7(int i, String str, List list, boolean z, boolean z2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, lb7.a.getDescriptor());
            throw null;
        }
        this.c = str;
        this.d = list;
        if ((i & 4) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 8) == 0) {
            this.f = false;
        } else {
            this.f = z2;
        }
    }

    @Override // defpackage.yb7
    public final boolean a() {
        return this.e;
    }

    @Override // defpackage.yb7
    public final boolean b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb7)) {
            return false;
        }
        nb7 nb7Var = (nb7) obj;
        return Intrinsics.f(this.c, nb7Var.c) && Intrinsics.f(this.d, nb7Var.d) && this.e == nb7Var.e && this.f == nb7Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + jg3.b(fbu.b(this.c.hashCode() * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiDayRoute(parentTitle=");
        sb.append(this.c);
        sb.append(", segmentRemoteIds=");
        sb.append(this.d);
        sb.append(", openRouteAssistantMenu=");
        return rr4.m(", withRouteAssistantGtmModal=", ")", sb, this.e, this.f);
    }

    public nb7(String str, ArrayList arrayList, boolean z) {
        str.getClass();
        this.c = str;
        this.d = arrayList;
        this.e = z;
        this.f = false;
    }
}
