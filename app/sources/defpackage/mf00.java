package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mf00 {
    public static final mf00 e;
    public final tfg a;
    public final tfg b;
    public final tfg c;
    public final tfg d;

    static {
        Double dValueOf = Double.valueOf(0.0d);
        e = new mf00(isg.H(dValueOf, dValueOf), isg.H(dValueOf, Double.valueOf(-0.8d)), isg.H(dValueOf, dValueOf), isg.H(Double.valueOf(-0.5d), dValueOf));
    }

    public mf00(tfg tfgVar, tfg tfgVar2, tfg tfgVar3, tfg tfgVar4) {
        tfgVar2.getClass();
        tfgVar4.getClass();
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = tfgVar3;
        this.d = tfgVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf00)) {
            return false;
        }
        mf00 mf00Var = (mf00) obj;
        return this.a.equals(mf00Var.a) && Intrinsics.f(this.b, mf00Var.b) && this.c.equals(mf00Var.c) && Intrinsics.f(this.d, mf00Var.d);
    }

    public final int hashCode() {
        return this.d.b.hashCode() + fbu.b(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c.b);
    }

    public final String toString() {
        return "TrailPinOffsets(collapsed=" + this.a + ", wholePill=" + this.b + ", textWithinPill=" + this.c + ", trailingStatePill=" + this.d + ")";
    }
}
