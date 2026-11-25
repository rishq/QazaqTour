package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i1p implements k1p {
    public final String a;
    public final String b;
    public final s8q c;
    public final ha00 d;
    public final q6z e;

    public i1p(String str, String str2, s8q s8qVar, ha00 ha00Var, q6z q6zVar) {
        ha00Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = s8qVar;
        this.d = ha00Var;
        this.e = q6zVar;
    }

    @Override // defpackage.k1p
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1p)) {
            return false;
        }
        i1p i1pVar = (i1p) obj;
        return this.a.equals(i1pVar.a) && this.b.equals(i1pVar.b) && this.c.equals(i1pVar.c) && Intrinsics.f(this.d, i1pVar.d) && this.e.equals(i1pVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Park(photoCursor=", this.a, ", groupName=", this.b, ", photo=");
        sbW.append(this.c);
        sbW.append(", trail=");
        sbW.append(this.d);
        sbW.append(", topSight=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
