package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class efr implements hfr {
    public final cpy a;
    public final float b;
    public final x8g c;
    public final e9g d;
    public final gfr e;

    public /* synthetic */ efr(bpy bpyVar, float f, x8g x8gVar, int i) {
        this(bpyVar, f, (i & 4) != 0 ? null : x8gVar, (i & 8) != 0 ? c9g.b : a9g.b, null);
    }

    public final zp3 a() {
        mx8 mx8Var = zfx.a;
        return new zp3(b29.d, l29.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efr)) {
            return false;
        }
        efr efrVar = (efr) obj;
        return Intrinsics.f(this.a, efrVar.a) && Float.compare(this.b, efrVar.b) == 0 && Intrinsics.f(this.c, efrVar.c) && Intrinsics.f(this.d, efrVar.d) && Intrinsics.f(this.e, efrVar.e);
    }

    public final int hashCode() {
        int iB = h18.b(this.a.hashCode() * 31, this.b, 31);
        x8g x8gVar = this.c;
        int iHashCode = (this.d.hashCode() + ((iB + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31)) * 31;
        gfr gfrVar = this.e;
        return iHashCode + (gfrVar != null ? gfrVar.hashCode() : 0);
    }

    public final String toString() {
        return "BrandColors(text=" + this.a + ", downloadProgress=" + this.b + ", iconSource=" + this.c + ", iconStyle=" + this.d + ", downloadStateTitles=" + this.e + ")";
    }

    public efr(cpy cpyVar, float f, x8g x8gVar, e9g e9gVar, gfr gfrVar) {
        cpyVar.getClass();
        e9gVar.getClass();
        this.a = cpyVar;
        this.b = f;
        this.c = x8gVar;
        this.d = e9gVar;
        this.e = gfrVar;
    }
}
