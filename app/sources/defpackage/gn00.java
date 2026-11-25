package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gn00 {
    public static final fn00 Companion = new fn00();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new wi00(7)), null, null};
    public final en00 a;
    public final Integer b;
    public final String c;

    public /* synthetic */ gn00(int i, en00 en00Var, Integer num, String str) {
        if (4 != (i & 4)) {
            waj.j0(i, 4, dn00.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = en00Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn00)) {
            return false;
        }
        gn00 gn00Var = (gn00) obj;
        return this.a == gn00Var.a && Intrinsics.f(this.b, gn00Var.b) && Intrinsics.f(this.c, gn00Var.c);
    }

    public final int hashCode() {
        en00 en00Var = this.a;
        int iHashCode = (en00Var == null ? 0 : en00Var.hashCode()) * 31;
        Integer num = this.b;
        return this.c.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Alert(alertType=");
        sb.append(this.a);
        sb.append(", iconCode=");
        sb.append(this.b);
        sb.append(", text=");
        return u.p(sb, this.c, ")");
    }
}
