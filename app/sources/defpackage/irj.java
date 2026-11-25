package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class irj {
    public final vie a;
    public final List b;
    public final gf30 c;
    public final qt8 d;
    public final qt8 e;
    public final e9d f;
    public final rie g;

    public /* synthetic */ irj(vie vieVar, gf30 gf30Var, qt8 qt8Var, qt8 qt8Var2, e9d e9dVar, rie rieVar, int i) {
        this((i & 1) != 0 ? null : vieVar, (List) null, (i & 4) != 0 ? null : gf30Var, (i & 8) != 0 ? null : qt8Var, (i & 16) != 0 ? null : qt8Var2, (i & 32) != 0 ? null : e9dVar, (i & 64) != 0 ? null : rieVar);
    }

    public static irj a(irj irjVar, vie vieVar, List list, gf30 gf30Var, qt8 qt8Var, qt8 qt8Var2, e9d e9dVar, int i) {
        if ((i & 1) != 0) {
            vieVar = irjVar.a;
        }
        vie vieVar2 = vieVar;
        if ((i & 2) != 0) {
            list = irjVar.b;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            gf30Var = irjVar.c;
        }
        gf30 gf30Var2 = gf30Var;
        if ((i & 8) != 0) {
            qt8Var = irjVar.d;
        }
        qt8 qt8Var3 = qt8Var;
        if ((i & 16) != 0) {
            qt8Var2 = irjVar.e;
        }
        qt8 qt8Var4 = qt8Var2;
        if ((i & 32) != 0) {
            e9dVar = irjVar.f;
        }
        rie rieVar = irjVar.g;
        irjVar.getClass();
        return new irj(vieVar2, list2, gf30Var2, qt8Var3, qt8Var4, e9dVar, rieVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof irj)) {
            return false;
        }
        irj irjVar = (irj) obj;
        return Intrinsics.f(this.a, irjVar.a) && Intrinsics.f(this.b, irjVar.b) && Intrinsics.f(this.c, irjVar.c) && Intrinsics.f(this.d, irjVar.d) && Intrinsics.f(this.e, irjVar.e) && Intrinsics.f(this.f, irjVar.f) && Intrinsics.f(this.g, irjVar.g);
    }

    public final int hashCode() {
        vie vieVar = this.a;
        int iHashCode = (vieVar == null ? 0 : vieVar.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        gf30 gf30Var = this.c;
        int iHashCode3 = (iHashCode2 + (gf30Var == null ? 0 : Double.hashCode(gf30Var.a))) * 31;
        qt8 qt8Var = this.d;
        int iHashCode4 = (iHashCode3 + (qt8Var == null ? 0 : Double.hashCode(qt8Var.a))) * 31;
        qt8 qt8Var2 = this.e;
        int iHashCode5 = (iHashCode4 + (qt8Var2 == null ? 0 : Double.hashCode(qt8Var2.a))) * 31;
        e9d e9dVar = this.f;
        int iHashCode6 = (iHashCode5 + (e9dVar == null ? 0 : e9dVar.hashCode())) * 31;
        rie rieVar = this.g;
        return iHashCode6 + (rieVar != null ? rieVar.hashCode() : 0);
    }

    public final String toString() {
        return "MapCameraState(center=" + this.a + ", bounds=" + this.b + ", zoom=" + this.c + ", bearing=" + this.d + ", pitch=" + this.e + ", padding=" + this.f + ", visibleViewBounds=" + this.g + ")";
    }

    public irj(vie vieVar, List list, gf30 gf30Var, qt8 qt8Var, qt8 qt8Var2, e9d e9dVar, rie rieVar) {
        this.a = vieVar;
        this.b = list;
        this.c = gf30Var;
        this.d = qt8Var;
        this.e = qt8Var2;
        this.f = e9dVar;
        this.g = rieVar;
    }
}
