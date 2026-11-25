package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ip5 {
    public final tfg a;
    public final tfg b;
    public final tfg c;
    public final tfg d;
    public final zb30 e;
    public final Integer f;
    public final Float g;
    public final hci h;
    public final tfg i;
    public final tfg j;

    public ip5(tfg tfgVar, tfg tfgVar2, tfg tfgVar3, tfg tfgVar4, zb30 zb30Var, Integer num, Float f) {
        zb30Var.getClass();
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = tfgVar3;
        this.d = tfgVar4;
        this.e = zb30Var;
        this.f = num;
        this.g = f;
        this.h = new hci(a(1.0f));
        this.i = isg.G(new jbi(isg.G(new gbi()), a(0.33f)));
        this.j = f != null ? isg.G(new nai(f.floatValue())) : isg.H(new pai[0]);
    }

    public final rci a(float f) {
        tfg tfgVar = this.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
        Iterator it = tfgVar.b.iterator();
        while (it.hasNext()) {
            arrayList.add(new vz4(vz4.c(((gp5) it.next()).c, f)));
        }
        return ofj.B(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ip5)) {
            return false;
        }
        ip5 ip5Var = (ip5) obj;
        return this.a.equals(ip5Var.a) && this.b.equals(ip5Var.b) && this.c.equals(ip5Var.c) && this.d.equals(ip5Var.d) && Intrinsics.f(this.e, ip5Var.e) && Intrinsics.f(this.f, ip5Var.f) && Intrinsics.f(this.g, ip5Var.g);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + fbu.b(fbu.b(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c.b), 31, this.d.b)) * 31;
        Integer num = this.f;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.g;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        return "ConditionsGraphViewState(conditionPoints=" + this.a + ", elevationPoints=" + this.b + ", xAxisLabels=" + this.c + ", yAxisLabels=" + this.d + ", yAxisRange=" + this.e + ", currentScrubIndex=" + this.f + ", currentPositionPercentage=" + this.g + ")";
    }
}
