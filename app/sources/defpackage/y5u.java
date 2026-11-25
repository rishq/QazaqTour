package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y5u {
    public final x8g a;
    public final l5x b;
    public final float c;
    public final cpy d;

    public /* synthetic */ y5u(x8g x8gVar, l5x l5xVar, bpy bpyVar, int i) {
        this(x8gVar, l5xVar, (i & 4) != 0 ? 0.0f : 90.0f, (i & 8) != 0 ? null : bpyVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y5u)) {
            return false;
        }
        y5u y5uVar = (y5u) obj;
        return Intrinsics.f(this.a, y5uVar.a) && Intrinsics.f(this.b, y5uVar.b) && Float.compare(this.c, y5uVar.c) == 0 && Intrinsics.f(this.d, y5uVar.d);
    }

    public final int hashCode() {
        int iB = h18.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31);
        cpy cpyVar = this.d;
        return iB + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "RouteStat(iconSource=" + this.a + ", value=" + this.b + ", iconRotationDegrees=" + this.c + ", iconContentDescription=" + this.d + ")";
    }

    public y5u(x8g x8gVar, l5x l5xVar, float f, cpy cpyVar) {
        this.a = x8gVar;
        this.b = l5xVar;
        this.c = f;
        this.d = cpyVar;
    }
}
