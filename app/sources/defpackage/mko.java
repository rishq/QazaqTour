package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mko {
    public final String a;
    public final double b;
    public final djo c;

    public mko(String str, double d, djo djoVar) {
        djoVar.getClass();
        this.a = str;
        this.b = d;
        this.c = djoVar;
    }

    public static mko a(mko mkoVar, double d, djo djoVar, int i) {
        String str = mkoVar.a;
        if ((i & 2) != 0) {
            d = mkoVar.b;
        }
        if ((i & 4) != 0) {
            djoVar = mkoVar.c;
        }
        mkoVar.getClass();
        djoVar.getClass();
        return new mko(str, d, djoVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mko) {
            mko mkoVar = (mko) obj;
            if (this.a.equals(mkoVar.a) && Double.compare(this.b, mkoVar.b) == 0 && Intrinsics.f(this.c, mkoVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("OverlayStackEntry(id=", iho.a(this.a), ", opacity=", qio.a(this.b), ", parameters=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
