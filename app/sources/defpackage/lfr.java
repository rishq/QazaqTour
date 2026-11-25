package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lfr {
    public static final lfr c = new lfr(isg.H(new kfr[0]), kir.a);
    public final tfg a;
    public final tfg b;

    public lfr(tfg tfgVar, tfg tfgVar2) {
        tfgVar2.getClass();
        this.a = tfgVar;
        this.b = tfgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lfr)) {
            return false;
        }
        lfr lfrVar = (lfr) obj;
        return this.a.equals(lfrVar.a) && Intrinsics.f(this.b, lfrVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Content(bars=" + this.a + ", yAxis=" + this.b + ")";
    }
}
