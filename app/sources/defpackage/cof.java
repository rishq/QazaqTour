package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cof {
    public final long a;
    public final long b;
    public final int c;
    public final String d;

    public cof(t60 t60Var, Context context) {
        t60Var.getClass();
        context.getClass();
        y60 y60Var = t60Var.f;
        long j = y60Var.b;
        long j2 = y60Var.a;
        int i = t60Var.k.b;
        Long lValueOf = Long.valueOf(j);
        ydg ydgVar = obq.c;
        ri1.a.getClass();
        String strG = obq.g(lValueOf, ydgVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = strG;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cof) {
            cof cofVar = (cof) obj;
            if (v30.b(this.a, cofVar.a) && this.b == cofVar.b && this.c == cofVar.c && this.d.equals(cofVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("HeroImageCarouselWrapper(remoteId=", v30.d(this.a), ", localId=", d6e.j(this.b, "RowId(id=", ")"), ", photosSize=");
        sbW.append(this.c);
        sbW.append(", mapInsetUrl=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
