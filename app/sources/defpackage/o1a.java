package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o1a implements p1a {
    public static final o1a i = new o1a(vok.Imperial, isg.H(new t2a[0]), new b3a());
    public final vok a;
    public final n3l b;
    public final tfg c;
    public final d3a d;
    public final tfg e;
    public final zb30 f;
    public final tfg g;
    public final tfg h;

    public o1a(vok vokVar, n3l n3lVar, tfg tfgVar, d3a d3aVar, tfg tfgVar2) {
        vokVar.getClass();
        this.a = vokVar;
        this.b = n3lVar;
        this.c = tfgVar;
        this.d = d3aVar;
        this.e = tfgVar2;
        zb30 zb30VarA0 = gfj.a0(tfgVar);
        this.f = zb30VarA0;
        this.g = w0a.e(zb30VarA0, vokVar);
        this.h = w0a.d(tfgVar, vokVar);
    }

    public static o1a e(o1a o1aVar, vok vokVar, n3l n3lVar, tfg tfgVar, b3a b3aVar, tfg tfgVar2, int i2) {
        if ((i2 & 1) != 0) {
            vokVar = o1aVar.a;
        }
        vok vokVar2 = vokVar;
        if ((i2 & 2) != 0) {
            n3lVar = o1aVar.b;
        }
        n3l n3lVar2 = n3lVar;
        if ((i2 & 4) != 0) {
            tfgVar = o1aVar.c;
        }
        tfg tfgVar3 = tfgVar;
        d3a d3aVar = b3aVar;
        if ((i2 & 8) != 0) {
            d3aVar = o1aVar.d;
        }
        d3a d3aVar2 = d3aVar;
        if ((i2 & 16) != 0) {
            tfgVar2 = o1aVar.e;
        }
        tfg tfgVar4 = tfgVar2;
        o1aVar.getClass();
        vokVar2.getClass();
        tfgVar3.getClass();
        d3aVar2.getClass();
        tfgVar4.getClass();
        return new o1a(vokVar2, n3lVar2, tfgVar3, d3aVar2, tfgVar4);
    }

    @Override // defpackage.p1a
    public final tfg b() {
        return this.h;
    }

    @Override // defpackage.p1a
    public final n3l c() {
        return this.b;
    }

    @Override // defpackage.p1a
    public final tfg d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1a)) {
            return false;
        }
        o1a o1aVar = (o1a) obj;
        return this.a == o1aVar.a && Intrinsics.f(this.b, o1aVar.b) && Intrinsics.f(this.c, o1aVar.c) && Intrinsics.f(this.d, o1aVar.d) && Intrinsics.f(this.e, o1aVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        n3l n3lVar = this.b;
        return this.e.b.hashCode() + ((this.d.hashCode() + fbu.b((iHashCode + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31, 31, this.c.b)) * 31);
    }

    public final String toString() {
        return "SingleSegment(measurementSystem=" + this.a + ", progress=" + this.b + ", elevationPoints=" + this.c + ", elevationSections=" + this.d + ", markers=" + this.e + ")";
    }

    public /* synthetic */ o1a(vok vokVar, tfg tfgVar, b3a b3aVar) {
        this(vokVar, null, tfgVar, b3aVar, isg.H(new pai[0]));
    }
}
