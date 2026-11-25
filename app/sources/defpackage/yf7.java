package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yf7 implements zf7 {
    public final o1a a;
    public final f3a b;

    public yf7(o1a o1aVar, f3a f3aVar) {
        o1aVar.getClass();
        f3aVar.getClass();
        this.a = o1aVar;
        this.b = f3aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf7)) {
            return false;
        }
        yf7 yf7Var = (yf7) obj;
        return Intrinsics.f(this.a, yf7Var.a) && Intrinsics.f(this.b, yf7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(graphViewState=" + this.a + ", segmentData=" + this.b + ")";
    }
}
