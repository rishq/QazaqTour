package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class je30 implements ke30 {
    public final cpy a;
    public final tfg b;

    public je30(apy apyVar, tfg tfgVar) {
        this.a = apyVar;
        this.b = tfgVar;
    }

    @Override // defpackage.ke30
    public final int a() {
        return this.b.b.size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof je30)) {
            return false;
        }
        je30 je30Var = (je30) obj;
        return Intrinsics.f(this.a, je30Var.a) && this.b.equals(je30Var.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(5000L) * 31;
        cpy cpyVar = this.a;
        return this.b.b.hashCode() + ((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31);
    }

    public final String toString() {
        return "Ready(slideDurationMs=5000, footer=" + this.a + ", slides=" + this.b + ")";
    }
}
