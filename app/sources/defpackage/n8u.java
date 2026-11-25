package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class n8u {
    public static final i8u Companion = new i8u();
    public static final xvh[] f = {null, null, null, myh.a(f2i.PUBLICATION, new o4u(9)), null};
    public final int a;
    public final eov b;
    public final String c;
    public final tov d;
    public final l8u e;

    public /* synthetic */ n8u(int i, int i2, eov eovVar, String str, tov tovVar, l8u l8uVar) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, h8u.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = eovVar;
        this.c = str;
        this.d = tovVar;
        this.e = l8uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n8u)) {
            return false;
        }
        n8u n8uVar = (n8u) obj;
        return this.a == n8uVar.a && this.b == n8uVar.b && Intrinsics.f(this.c, n8uVar.c) && this.d == n8uVar.d && this.e == n8uVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + fbu.a((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31, this.c)) * 31);
    }

    public final String toString() {
        return "ActivityType(id=" + this.a + ", uid=" + this.b + ", name=" + this.c + ", routingMode=" + this.d + ", iconCode=" + this.e + ")";
    }
}
