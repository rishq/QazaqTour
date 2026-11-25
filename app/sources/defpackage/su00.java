package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class su00 {
    public static final su00 e = new su00(isg.H(new gf00[0]), isg.H(new vie[0]));
    public final tfg a;
    public final tfg b;
    public final v30 c;
    public final puq d;

    public su00(tfg tfgVar, tfg tfgVar2, v30 v30Var, puq puqVar) {
        puqVar.getClass();
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = v30Var;
        this.d = puqVar;
    }

    public static su00 a(su00 su00Var, tfg tfgVar, v30 v30Var, puq puqVar, int i) {
        if ((i & 1) != 0) {
            tfgVar = su00Var.a;
        }
        tfg tfgVar2 = su00Var.b;
        if ((i & 4) != 0) {
            v30Var = su00Var.c;
        }
        su00Var.getClass();
        tfgVar.getClass();
        tfgVar2.getClass();
        puqVar.getClass();
        return new su00(tfgVar, tfgVar2, v30Var, puqVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su00)) {
            return false;
        }
        su00 su00Var = (su00) obj;
        return Intrinsics.f(this.a, su00Var.a) && Intrinsics.f(this.b, su00Var.b) && Intrinsics.f(this.c, su00Var.c) && Intrinsics.f(this.d, su00Var.d);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.b.hashCode() * 31, 31, this.b.b);
        v30 v30Var = this.c;
        return this.d.hashCode() + ((iB + (v30Var == null ? 0 : Long.hashCode(v30Var.a))) * 31);
    }

    public final String toString() {
        return "TripAssistantMapViewState(trailPins=" + this.a + ", cameraBounds=" + this.b + ", selectedTrailId=" + this.c + ", selectedTrailPolyline=" + this.d + ")";
    }

    public su00(tfg tfgVar, tfg tfgVar2) {
        this(tfgVar, tfgVar2, null, puq.e);
    }
}
