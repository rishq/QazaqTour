package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n8x {
    public final cso a;
    public final yiy b;
    public final float c;
    public final float d;

    public n8x(cso csoVar, viy viyVar, float f, float f2) {
        viyVar.getClass();
        this.a = csoVar;
        this.b = viyVar;
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n8x)) {
            return false;
        }
        n8x n8xVar = (n8x) obj;
        return this.a.equals(n8xVar.a) && Intrinsics.f(this.b, n8xVar.b) && fp9.b(this.c, n8xVar.c) && fp9.b(this.d, n8xVar.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + h18.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31);
    }

    public final String toString() {
        String strC = fp9.c(this.c);
        String strC2 = fp9.c(this.d);
        StringBuilder sb = new StringBuilder("SizeGeometry(padding=");
        sb.append(this.a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", cornerRadius=");
        return rr4.r(sb, strC, ", minHeight=", strC2, ")");
    }
}
