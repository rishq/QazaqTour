package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kqb implements sqb {
    public final pqb b;
    public final pqb c;
    public final pqb d;
    public final pqb e;
    public final qt8 f;
    public final boolean g;
    public final boolean h;

    public kqb(pqb pqbVar, pqb pqbVar2, pqb pqbVar3, pqb pqbVar4, qt8 qt8Var, boolean z, boolean z2) {
        this.b = pqbVar;
        this.c = pqbVar2;
        this.d = pqbVar3;
        this.e = pqbVar4;
        this.f = qt8Var;
        this.g = z;
        this.h = z2;
    }

    @Override // defpackage.sqb
    public final boolean d() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kqb)) {
            return false;
        }
        kqb kqbVar = (kqb) obj;
        return Intrinsics.f(this.b, kqbVar.b) && Intrinsics.f(this.c, kqbVar.c) && Intrinsics.f(this.d, kqbVar.d) && Intrinsics.f(this.e, kqbVar.e) && Intrinsics.f(this.f, kqbVar.f) && this.g == kqbVar.g && this.h == kqbVar.h;
    }

    @Override // defpackage.sqb
    public final boolean f() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        pqb pqbVar = this.c;
        int iHashCode2 = (this.d.hashCode() + ((iHashCode + (pqbVar == null ? 0 : pqbVar.hashCode())) * 31)) * 31;
        pqb pqbVar2 = this.e;
        return Boolean.hashCode(this.h) + jg3.b(jg3.a(this.f.a, (iHashCode2 + (pqbVar2 != null ? pqbVar2.hashCode() : 0)) * 31, 31), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoundingBox(topRightPoint=");
        sb.append(this.b);
        sb.append(", topLeftPoint=");
        sb.append(this.c);
        sb.append(", bottomLeftPoint=");
        sb.append(this.d);
        sb.append(", bottomRightPoint=");
        sb.append(this.e);
        sb.append(", mapRotation=");
        sb.append(this.f);
        sb.append(", expectsBoundingBoxResponse=");
        sb.append(this.g);
        sb.append(", shouldSendViewportContext=");
        return u.m(")", sb, this.h);
    }
}
