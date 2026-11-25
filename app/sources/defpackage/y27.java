package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class y27 {
    public static final r27 Companion = new r27();
    public static final xvh[] u;
    public final smx a;
    public final String b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final double h;
    public final double i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final t27 o;
    public final long p;
    public final mi1 q;
    public final String r;
    public final w27 s;
    public final String t;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        u = new xvh[]{myh.a(f2iVar, new nj5((byte) 24)), null, null, null, null, null, null, null, null, null, null, null, null, null, myh.a(f2iVar, new nj5((byte) 25)), null, null, null, null, null};
    }

    public /* synthetic */ y27(int i, smx smxVar, String str, boolean z, String str2, boolean z2, boolean z3, boolean z4, double d, double d2, String str3, String str4, String str5, String str6, String str7, t27 t27Var, long j, mi1 mi1Var, String str8, w27 w27Var, String str9) {
        if (851967 != (i & 851967)) {
            waj.j0(i, 851967, q27.a.getDescriptor());
            throw null;
        }
        this.a = smxVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = d;
        this.i = d2;
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.m = str6;
        this.n = str7;
        this.o = t27Var;
        this.p = j;
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = mi1Var;
        }
        if ((i & 131072) == 0) {
            this.r = null;
        } else {
            this.r = str8;
        }
        this.s = w27Var;
        this.t = str9;
    }

    public static a20 a(t27 t27Var, long j) {
        int i = x27.a[t27Var.ordinal()];
        if (i == 1) {
            return new t10((int) j);
        }
        if (i == 2) {
            return new z10((int) j);
        }
        if (i == 3) {
            return null;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0104  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    /* JADX WARN: Code duplicated, block: B:84:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e8  */
    public final j920 b() {
        qkx kkxVar;
        ZonedDateTime zonedDateTime;
        Double d;
        Double dValueOf;
        Long l;
        boolean z;
        String str;
        dkx dkxVarA;
        rkx rkxVar;
        mi1 mi1Var;
        rkx rkxVar2;
        rkx rkxVar3;
        mi1 mi1Var2;
        String str2;
        String str3;
        String str4;
        a20 a20VarA = a(this.o, this.p);
        String str5 = this.d;
        if (Intrinsics.f(str5, "past_due") || Intrinsics.f(str5, "on_hold")) {
            return new i920(this.a);
        }
        if (!this.c || a20VarA == null) {
            return f920.INSTANCE;
        }
        nnx nnxVar = (nnx) inx.b(onx.Companion, this.b);
        boolean z2 = false;
        w27 w27Var = this.s;
        dkx dkxVarA2 = null;
        nnx nnxVar2 = (nnx) ((w27Var == null || (str4 = w27Var.d) == null) ? null : inx.a(str4, false));
        a20 a20VarA2 = w27Var != null ? a(w27Var.f, w27Var.g) : null;
        boolean z3 = (nnxVar2 == null || a20VarA2 == null) ? false : true;
        boolean z4 = this.g;
        if (z4 && z3 && !nnxVar.equals(nnxVar2)) {
            z2 = true;
        }
        if (Intrinsics.f(str5, "expired")) {
            kkxVar = mkx.INSTANCE;
        } else {
            boolean z5 = this.e;
            if (z2) {
                kkxVar = new kkx(z5);
            } else if (z4 && z5) {
                kkxVar = pkx.INSTANCE;
            } else {
                kkxVar = z4 ? okx.INSTANCE : new kkx(z5);
            }
        }
        qkx qkxVar = kkxVar;
        if (Intrinsics.f(str5, "expired")) {
            String str6 = this.t;
            if (str6 == null) {
                str6 = this.m;
            }
            zonedDateTime = ZonedDateTime.parse(str6);
        } else {
            w27Var.getClass();
            zonedDateTime = ZonedDateTime.parse(w27Var.e);
        }
        boolean z6 = this.f;
        mi1 mi1Var3 = this.q;
        if (!z6) {
            if (mi1Var3 != null) {
                dValueOf = mi1Var3.d;
            } else {
                d = null;
            }
            zonedDateTime.getClass();
            if (mi1Var3 != null) {
                l = mi1Var3.b;
            } else {
                l = null;
            }
            double d2 = this.h;
            z = z2;
            hkx hkxVar = new hkx(d2, this.j, d2, a20VarA, l, d);
            if (mi1Var3 != null) {
                str = mi1Var3.a;
            } else {
                str = null;
            }
            ZonedDateTime zonedDateTime2 = ZonedDateTime.parse(this.l);
            zonedDateTime2.getClass();
            if (mi1Var3 != null || (str3 = mi1Var3.c) == null) {
                dkxVarA = null;
            } else {
                dkx.Companion.getClass();
                dkxVarA = ckx.a(str3);
            }
            rkxVar = new rkx(zonedDateTime, nnxVar, qkxVar, hkxVar, this.n, str, this.r, this.a, zonedDateTime2, dkxVarA);
            if (z) {
                if (w27Var != null) {
                    mi1Var = w27Var.h;
                } else {
                    mi1Var = null;
                }
                if (mi1Var == null && z3) {
                    String str7 = w27Var.e;
                    mi1 mi1Var4 = w27Var.h;
                    ZonedDateTime zonedDateTime3 = ZonedDateTime.parse(str7);
                    zonedDateTime3.getClass();
                    nkx nkxVar = nkx.INSTANCE;
                    hkx hkxVar2 = new hkx(w27Var.a, this.j, w27Var.c, a20VarA2, mi1Var4.b, mi1Var4.d);
                    String str8 = mi1Var4.a;
                    ZonedDateTime zonedDateTime4 = ZonedDateTime.parse(w27Var.e);
                    zonedDateTime4.getClass();
                    String str9 = mi1Var4.c;
                    if (str9 != null) {
                        dkx.Companion.getClass();
                        dkxVarA2 = ckx.a(str9);
                    }
                    rkxVar3 = new rkx(zonedDateTime3, nnxVar2, nkxVar, hkxVar2, this.n, str8, this.a, zonedDateTime4, dkxVarA2, 64);
                } else {
                    rkxVar2 = null;
                }
                return qkxVar.equals(mkx.INSTANCE) ? new d920(rkxVar) : new z820(rkxVar, rkxVar2);
            }
            ZonedDateTime zonedDateTime5 = ZonedDateTime.parse(w27Var.e);
            zonedDateTime5.getClass();
            nkx nkxVar2 = nkx.INSTANCE;
            double d3 = w27Var.c;
            hkx hkxVar3 = new hkx(d3, this.j, d3, a20VarA2, (Double) null, 48);
            ZonedDateTime zonedDateTime6 = ZonedDateTime.parse(w27Var.e);
            zonedDateTime6.getClass();
            mi1Var2 = w27Var.h;
            if (mi1Var2 != null && (str2 = mi1Var2.c) != null) {
                dkx.Companion.getClass();
                dkxVarA2 = ckx.a(str2);
            }
            rkxVar3 = new rkx(zonedDateTime5, nnxVar2, nkxVar2, hkxVar3, (String) null, (String) null, this.a, zonedDateTime6, dkxVarA2, 96);
            rkxVar2 = rkxVar3;
            if (qkxVar.equals(mkx.INSTANCE)) {
            }
        }
        dValueOf = Double.valueOf(this.i);
        d = dValueOf;
        zonedDateTime.getClass();
        if (mi1Var3 != null) {
            l = mi1Var3.b;
        } else {
            l = null;
        }
        double d4 = this.h;
        z = z2;
        hkx hkxVar4 = new hkx(d4, this.j, d4, a20VarA, l, d);
        if (mi1Var3 != null) {
            str = mi1Var3.a;
        } else {
            str = null;
        }
        ZonedDateTime zonedDateTime7 = ZonedDateTime.parse(this.l);
        zonedDateTime7.getClass();
        if (mi1Var3 != null) {
            dkxVarA = null;
        } else {
            dkxVarA = null;
        }
        rkxVar = new rkx(zonedDateTime, nnxVar, qkxVar, hkxVar4, this.n, str, this.r, this.a, zonedDateTime7, dkxVarA);
        if (z) {
            if (w27Var != null) {
                mi1Var = w27Var.h;
            } else {
                mi1Var = null;
            }
            if (mi1Var == null) {
            }
            rkxVar2 = null;
            if (qkxVar.equals(mkx.INSTANCE)) {
            }
        }
        ZonedDateTime zonedDateTime8 = ZonedDateTime.parse(w27Var.e);
        zonedDateTime8.getClass();
        nkx nkxVar3 = nkx.INSTANCE;
        double d5 = w27Var.c;
        hkx hkxVar5 = new hkx(d5, this.j, d5, a20VarA2, (Double) null, 48);
        ZonedDateTime zonedDateTime9 = ZonedDateTime.parse(w27Var.e);
        zonedDateTime9.getClass();
        mi1Var2 = w27Var.h;
        if (mi1Var2 != null) {
            dkx.Companion.getClass();
            dkxVarA2 = ckx.a(str2);
        }
        rkxVar3 = new rkx(zonedDateTime8, nnxVar2, nkxVar3, hkxVar5, (String) null, (String) null, this.a, zonedDateTime9, dkxVarA2, 96);
        rkxVar2 = rkxVar3;
        if (qkxVar.equals(mkx.INSTANCE)) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y27)) {
            return false;
        }
        y27 y27Var = (y27) obj;
        return this.a == y27Var.a && Intrinsics.f(this.b, y27Var.b) && this.c == y27Var.c && Intrinsics.f(this.d, y27Var.d) && this.e == y27Var.e && this.f == y27Var.f && this.g == y27Var.g && Double.compare(this.h, y27Var.h) == 0 && Double.compare(this.i, y27Var.i) == 0 && Intrinsics.f(this.j, y27Var.j) && Intrinsics.f(this.k, y27Var.k) && Intrinsics.f(this.l, y27Var.l) && Intrinsics.f(this.m, y27Var.m) && Intrinsics.f(this.n, y27Var.n) && this.o == y27Var.o && this.p == y27Var.p && Intrinsics.f(this.q, y27Var.q) && Intrinsics.f(this.r, y27Var.r) && Intrinsics.f(this.s, y27Var.s) && Intrinsics.f(this.t, y27Var.t);
    }

    public final int hashCode() {
        int iB = u.b((this.o.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(jg3.a(this.i, jg3.a(this.h, jg3.b(jg3.b(jg3.b(fbu.a(jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31), 31), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n)) * 31, 31, this.p);
        mi1 mi1Var = this.q;
        int iHashCode = (iB + (mi1Var == null ? 0 : mi1Var.hashCode())) * 31;
        String str = this.r;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        w27 w27Var = this.s;
        int iHashCode3 = (iHashCode2 + (w27Var == null ? 0 : w27Var.hashCode())) * 31;
        String str2 = this.t;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurrentSubscriptionResponseApiModel(platform=");
        sb.append(this.a);
        sb.append(", subscriptionTier=");
        sb.append(this.b);
        sb.append(", autorenewable=");
        jg3.n(", status=", this.d, ", inFreeTrial=", sb, this.c);
        cy3.r(", inPromotionalPeriod=", ", autorenewing=", sb, this.e, this.f);
        sb.append(this.g);
        sb.append(", unitAmount=");
        sb.append(this.h);
        jg3.o(sb, ", lastPaidPrice=", this.i, ", currency=");
        rr4.B(sb, this.j, ", activatedAt=", this.k, ", currentPeriodStartDate=");
        rr4.B(sb, this.l, ", currentPeriodEndDate=", this.m, ", productId=");
        sb.append(this.n);
        sb.append(", periodLengthUnit=");
        sb.append(this.o);
        sb.append(", periodLengthAmount=");
        sb.append(this.p);
        sb.append(", lastPaidCoupon=");
        sb.append(this.q);
        sb.append(", lastAppliedCouponCode=");
        sb.append(this.r);
        sb.append(", renewalInfo=");
        sb.append(this.s);
        return u.q(sb, ", expiresAt=", this.t, ")");
    }
}
