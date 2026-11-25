package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q920 {
    public final vg9 a;
    public final avm b;

    public q920(vg9 vg9Var, avm avmVar) {
        vg9Var.getClass();
        this.a = vg9Var;
        this.b = avmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q920)) {
            return false;
        }
        q920 q920Var = (q920) obj;
        return this.a == q920Var.a && Intrinsics.f(this.b, q920Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        avm avmVar = this.b;
        return iHashCode + (avmVar == null ? 0 : avmVar.hashCode());
    }

    public final String toString() {
        return "DirectionEntry(direction=" + this.a + ", result=" + this.b + ")";
    }
}
