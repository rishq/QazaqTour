package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jvz {
    public static final jvz g;
    public final float a;
    public final yiy b;
    public final ivz c;
    public final ivz d;
    public final z7g e;
    public final hvz f;

    static {
        viy viyVar = viy.Size150;
        y7g y7gVar = y7g.b;
        mx8 mx8Var = zfx.a;
        x19 x19Var = x19.d;
        g = new jvz(0.72507554f, viyVar, null, null, y7gVar, new hvz());
    }

    public jvz(float f, yiy yiyVar, ivz ivzVar, ivz ivzVar2, z7g z7gVar, hvz hvzVar) {
        yiyVar.getClass();
        this.a = f;
        this.b = yiyVar;
        this.c = ivzVar;
        this.d = ivzVar2;
        this.e = z7gVar;
        this.f = hvzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jvz)) {
            return false;
        }
        jvz jvzVar = (jvz) obj;
        return Float.compare(this.a, jvzVar.a) == 0 && Intrinsics.f(this.b, jvzVar.b) && Intrinsics.f(this.c, jvzVar.c) && Intrinsics.f(this.d, jvzVar.d) && Intrinsics.f(this.e, jvzVar.e) && Intrinsics.f(this.f, jvzVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31;
        ivz ivzVar = this.c;
        int iHashCode2 = (iHashCode + (ivzVar == null ? 0 : ivzVar.hashCode())) * 31;
        ivz ivzVar2 = this.d;
        int iHashCode3 = (this.e.hashCode() + ((iHashCode2 + (ivzVar2 == null ? 0 : ivzVar2.hashCode())) * 31)) * 31;
        hvz hvzVar = this.f;
        return iHashCode3 + (hvzVar != null ? hvzVar.hashCode() : 0);
    }

    public final String toString() {
        return "TrailDetailsImageActionCardStyle(heightToWidthRatio=" + this.a + ", titleStyle=" + this.b + ", topScrim=" + this.c + ", bottomScrim=" + this.d + ", playButtonElevation=" + this.e + ", lockedScrim=" + this.f + ")";
    }
}
