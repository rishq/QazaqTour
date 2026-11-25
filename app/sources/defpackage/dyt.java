package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dyt implements eyt {
    public final byt a;
    public final b3n b;

    public dyt(byt bytVar, b3n b3nVar) {
        bytVar.getClass();
        b3nVar.getClass();
        this.a = bytVar;
        this.b = b3nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dyt)) {
            return false;
        }
        dyt dytVar = (dyt) obj;
        return this.a == dytVar.a && Intrinsics.f(this.b, dytVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Progress(stage=" + this.a + ", progress=" + this.b + ")";
    }
}
