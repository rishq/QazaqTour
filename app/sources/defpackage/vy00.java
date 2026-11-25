package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class vy00 {
    public static final uy00 Companion = new uy00();
    public static final xvh[] f;
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        f = new xvh[]{null, null, null, myh.a(f2iVar, new ux00((byte) 2)), myh.a(f2iVar, new ux00((byte) 3))};
    }

    public vy00(int i, String str, String str2, String str3, List list, List list2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = y9a.b;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = y9a.b;
        } else {
            this.e = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy00)) {
            return false;
        }
        vy00 vy00Var = (vy00) obj;
        return Intrinsics.f(this.a, vy00Var.a) && Intrinsics.f(this.b, vy00Var.b) && Intrinsics.f(this.c, vy00Var.c) && Intrinsics.f(this.d, vy00Var.d) && Intrinsics.f(this.e, vy00Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return this.e.hashCode() + fbu.b((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Result(tripName=", this.a, ", location=", this.b, ", summary=");
        yjx.w(sbW, this.c, ", days=", this.d, ", tips=");
        return u.l(")", sbW, this.e);
    }
}
