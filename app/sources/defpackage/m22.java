package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m22 implements ku6 {
    public final long a;
    public final List b;
    public final njk c;
    public final y50 d;
    public final long e;

    public m22(long j, List list, njk njkVar, y50 y50Var) {
        njkVar.getClass();
        y50Var.getClass();
        this.a = j;
        this.b = list;
        this.c = njkVar;
        this.d = y50Var;
        this.e = j;
    }

    @Override // defpackage.ku6
    public final rie a() {
        return i010.a(this.b);
    }

    @Override // defpackage.ku6
    public final long b() {
        return this.a;
    }

    @Override // defpackage.ku6
    public final long c() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m22)) {
            return false;
        }
        m22 m22Var = (m22) obj;
        if (this.a != m22Var.a) {
            return false;
        }
        List list = m22Var.b;
        h010 h010Var = i010.Companion;
        return Intrinsics.f(this.b, list) && this.c == m22Var.c && this.d == m22Var.d;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        h010 h010Var = i010.Companion;
        List list = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + (((list == null ? 0 : list.hashCode()) + iHashCode) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "AreaToDownload(areaId=", ", areaBoundaryGeometry=", i010.b(this.b));
        sbS.append(", mapResolutionCategory=");
        sbS.append(this.c);
        sbS.append(", layer=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
