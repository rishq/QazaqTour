package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iac implements jac {
    public final tfg a;
    public final int b;
    public final boolean c;
    public final cpy d;

    public iac(tfg tfgVar, int i, boolean z, cpy cpyVar) {
        tfgVar.getClass();
        this.a = tfgVar;
        this.b = i;
        this.c = z;
        this.d = cpyVar;
        if (tfgVar.b.isEmpty()) {
            k530.l("Ready requires at least one foliage week");
            throw null;
        }
    }

    public static iac a(iac iacVar, int i, boolean z, int i2) {
        tfg tfgVar = iacVar.a;
        if ((i2 & 2) != 0) {
            i = iacVar.b;
        }
        if ((i2 & 4) != 0) {
            z = iacVar.c;
        }
        cpy cpyVar = iacVar.d;
        tfgVar.getClass();
        return new iac(tfgVar, i, z, cpyVar);
    }

    public final int b() {
        return ixr.d(this.b, 0, iz4.i(this.a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iac)) {
            return false;
        }
        iac iacVar = (iac) obj;
        return Intrinsics.f(this.a, iacVar.a) && this.b == iacVar.b && this.c == iacVar.c && this.d.equals(iacVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b(d6e.a(this.b, this.a.b.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "Ready(weeks=" + this.a + ", selectedWeekIndex=" + this.b + ", isPlaying=" + this.c + ", weekPickerClickLabel=" + this.d + ")";
    }
}
