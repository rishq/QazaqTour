package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class x8u {
    public static final q8u Companion = new q8u();
    public final w8u a;
    public final w8u b;
    public final w8u c;
    public final w8u d;
    public final t8u e;
    public final t8u f;
    public final t8u g;

    public /* synthetic */ x8u(int i, w8u w8uVar, w8u w8uVar2, w8u w8uVar3, w8u w8uVar4, t8u t8uVar, t8u t8uVar2, t8u t8uVar3) {
        this.a = (i & 1) == 0 ? new w8u() : w8uVar;
        if ((i & 2) == 0) {
            this.b = new w8u();
        } else {
            this.b = w8uVar2;
        }
        if ((i & 4) == 0) {
            this.c = new w8u();
        } else {
            this.c = w8uVar3;
        }
        if ((i & 8) == 0) {
            this.d = new w8u();
        } else {
            this.d = w8uVar4;
        }
        if ((i & 16) == 0) {
            this.e = new t8u();
        } else {
            this.e = t8uVar;
        }
        if ((i & 32) == 0) {
            this.f = new t8u();
        } else {
            this.f = t8uVar2;
        }
        if ((i & 64) == 0) {
            this.g = new t8u();
        } else {
            this.g = t8uVar3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8u)) {
            return false;
        }
        x8u x8uVar = (x8u) obj;
        return Intrinsics.f(this.a, x8uVar.a) && Intrinsics.f(this.b, x8uVar.b) && Intrinsics.f(this.c, x8uVar.c) && Intrinsics.f(this.d, x8uVar.d) && Intrinsics.f(this.e, x8uVar.e) && Intrinsics.f(this.f, x8uVar.f) && Intrinsics.f(this.g, x8uVar.g);
    }

    public final int hashCode() {
        return this.g.a.hashCode() + fbu.b(fbu.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e.a), 31, this.f.a);
    }

    public final String toString() {
        return "CostingOptions(leastGain=" + this.a + ", mostPopular=" + this.b + ", mostScenic=" + this.c + ", makeShorter=" + this.d + ", optimizeFor=" + this.e + ", elevationGain=" + this.f + ", surfaceType=" + this.g + ")";
    }
}
