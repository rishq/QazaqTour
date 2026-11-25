package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oa3 {
    public final cpy a;
    public final String b;
    public final boolean c;

    public oa3(int i, String str, boolean z) {
        this(dpy.e(i, new apy(str)), str, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oa3)) {
            return false;
        }
        oa3 oa3Var = (oa3) obj;
        return Intrinsics.f(this.a, oa3Var.a) && Intrinsics.f(this.b, oa3Var.b) && this.c == oa3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BillDate(billDateText=");
        sb.append(this.a);
        sb.append(", dateString=");
        sb.append(this.b);
        sb.append(", isExpiring=");
        return u.m(")", sb, this.c);
    }

    public oa3(cpy cpyVar, String str, boolean z) {
        this.a = cpyVar;
        this.b = str;
        this.c = z;
    }
}
