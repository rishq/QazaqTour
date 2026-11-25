package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class iw20 {
    public static final hw20 Companion = new hw20();
    public static final xvh[] m = {null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new wx10(HttpConstants.CR)), null, null, null, null};
    public final String a;
    public final lw20 b;
    public final hx20 c;
    public final bx20 d;
    public final ex20 e;
    public final Double f;
    public final kx20 g;
    public final List h;
    public final Double i;
    public final boolean j;
    public final boolean k;
    public final cw20 l;

    public /* synthetic */ iw20(int i, String str, lw20 lw20Var, hx20 hx20Var, bx20 bx20Var, ex20 ex20Var, Double d, kx20 kx20Var, List list, Double d2, boolean z, boolean z2, cw20 cw20Var) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, gw20.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = lw20Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = hx20Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bx20Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = ex20Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = d;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = kx20Var;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = list;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d2;
        }
        if ((i & 512) == 0) {
            this.j = false;
        } else {
            this.j = z;
        }
        if ((i & 1024) == 0) {
            this.k = false;
        } else {
            this.k = z2;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = cw20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iw20)) {
            return false;
        }
        iw20 iw20Var = (iw20) obj;
        return Intrinsics.f(this.a, iw20Var.a) && Intrinsics.f(this.b, iw20Var.b) && Intrinsics.f(this.c, iw20Var.c) && Intrinsics.f(this.d, iw20Var.d) && Intrinsics.f(this.e, iw20Var.e) && Intrinsics.f(this.f, iw20Var.f) && Intrinsics.f(this.g, iw20Var.g) && Intrinsics.f(this.h, iw20Var.h) && Intrinsics.f(this.i, iw20Var.i) && this.j == iw20Var.j && this.k == iw20Var.k && Intrinsics.f(this.l, iw20Var.l);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        lw20 lw20Var = this.b;
        int iHashCode2 = (iHashCode + (lw20Var == null ? 0 : lw20Var.hashCode())) * 31;
        hx20 hx20Var = this.c;
        int iHashCode3 = (iHashCode2 + (hx20Var == null ? 0 : hx20Var.hashCode())) * 31;
        bx20 bx20Var = this.d;
        int iHashCode4 = (iHashCode3 + (bx20Var == null ? 0 : bx20Var.hashCode())) * 31;
        ex20 ex20Var = this.e;
        int iHashCode5 = (iHashCode4 + (ex20Var == null ? 0 : ex20Var.hashCode())) * 31;
        Double d = this.f;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        kx20 kx20Var = this.g;
        int iHashCode7 = (iHashCode6 + (kx20Var == null ? 0 : kx20Var.hashCode())) * 31;
        List list = this.h;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Double d2 = this.i;
        int iB = jg3.b(jg3.b((iHashCode8 + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.j), 31, this.k);
        cw20 cw20Var = this.l;
        return iB + (cw20Var != null ? cw20Var.hashCode() : 0);
    }

    public final String toString() {
        return "WearSchemaImpl(trackRecorderStatus=" + this.a + ", map=" + this.b + ", trail=" + this.c + ", stats=" + this.d + ", location=" + this.e + ", estimatedDistanceRemaining=" + this.f + ", activityType=" + this.g + ", encodedPolylines=" + this.h + ", userProgress=" + this.i + ", offRoute=" + this.j + ", offRouteAlert=" + this.k + ", elapsedTimeInfo=" + this.l + ")";
    }

    public iw20(String str, lw20 lw20Var, hx20 hx20Var, bx20 bx20Var, ex20 ex20Var, Double d, kx20 kx20Var, List list, Double d2, boolean z, boolean z2, cw20 cw20Var) {
        str.getClass();
        this.a = str;
        this.b = lw20Var;
        this.c = hx20Var;
        this.d = bx20Var;
        this.e = ex20Var;
        this.f = d;
        this.g = kx20Var;
        this.h = list;
        this.i = d2;
        this.j = z;
        this.k = z2;
        this.l = cw20Var;
    }
}
