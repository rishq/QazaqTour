package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l8x {
    public final ufx a;
    public final ufx b;
    public final yiy c;
    public final cso d;
    public final m8g e;
    public final float f;
    public final float g;

    public l8x(ufx ufxVar, ufx ufxVar2, yiy yiyVar, cso csoVar, m8g m8gVar, float f, float f2) {
        ufxVar2.getClass();
        yiyVar.getClass();
        m8gVar.getClass();
        this.a = ufxVar;
        this.b = ufxVar2;
        this.c = yiyVar;
        this.d = csoVar;
        this.e = m8gVar;
        this.f = f;
        this.g = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l8x)) {
            return false;
        }
        l8x l8xVar = (l8x) obj;
        return Intrinsics.f(this.a, l8xVar.a) && Intrinsics.f(this.b, l8xVar.b) && Intrinsics.f(this.c, l8xVar.c) && this.d.equals(l8xVar.d) && this.e == l8xVar.e && fp9.b(this.f, l8xVar.f) && fp9.b(this.g, l8xVar.g);
    }

    public final int hashCode() {
        ufx ufxVar = this.a;
        return Float.hashCode(this.g) + h18.b((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + h18.c(this.b, (ufxVar == null ? 0 : ufxVar.hashCode()) * 31, 31)) * 31)) * 31)) * 31, this.f, 31);
    }

    public final String toString() {
        String strC = fp9.c(this.f);
        String strC2 = fp9.c(this.g);
        StringBuilder sb = new StringBuilder("Resolved(background=");
        sb.append(this.a);
        sb.append(", foreground=");
        sb.append(this.b);
        sb.append(", textStyle=");
        sb.append(this.c);
        sb.append(", padding=");
        sb.append(this.d);
        sb.append(", iconSize=");
        sb.append(this.e);
        sb.append(", cornerRadius=");
        sb.append(strC);
        sb.append(", minHeight=");
        return u.p(sb, strC2, ")");
    }
}
