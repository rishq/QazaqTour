package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bo5 {
    public final x8g a;
    public final lge b;

    public bo5(x8g x8gVar, lge lgeVar) {
        lgeVar.getClass();
        this.a = x8gVar;
        this.b = lgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo5)) {
            return false;
        }
        bo5 bo5Var = (bo5) obj;
        return this.a.equals(bo5Var.a) && Intrinsics.f(this.b, bo5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Gauge(icon=" + this.a + ", level=" + this.b + ")";
    }
}
