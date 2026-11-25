package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gtb implements dgb, awb {
    public final cj3 a;
    public final vrb b;

    public gtb(cj3 cj3Var, vrb vrbVar) {
        this.a = cj3Var;
        this.b = vrbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gtb)) {
            return false;
        }
        gtb gtbVar = (gtb) obj;
        return Intrinsics.f(this.a, gtbVar.a) && this.b.equals(gtbVar.b);
    }

    @Override // defpackage.dgb
    public final dj3 getBounds() {
        return this.a;
    }

    public final int hashCode() {
        cj3 cj3Var = this.a;
        return this.b.hashCode() + ((cj3Var == null ? 0 : cj3Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ParkSelected(bounds=" + this.a + ", park=" + this.b + ")";
    }
}
