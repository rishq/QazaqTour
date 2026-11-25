package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class msw {
    public final boolean a;
    public final ovb b;
    public final cpy c;
    public final boolean d;

    public msw(boolean z, ovb ovbVar, cpy cpyVar, boolean z2) {
        ovbVar.getClass();
        this.a = z;
        this.b = ovbVar;
        this.c = cpyVar;
        this.d = z2;
    }

    public static msw a(msw mswVar, boolean z, ovb ovbVar, bpy bpyVar, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = mswVar.a;
        }
        if ((i & 2) != 0) {
            ovbVar = mswVar.b;
        }
        cpy cpyVar = bpyVar;
        if ((i & 4) != 0) {
            cpyVar = mswVar.c;
        }
        if ((i & 8) != 0) {
            z2 = mswVar.d;
        }
        ovbVar.getClass();
        cpyVar.getClass();
        return new msw(z, ovbVar, cpyVar, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof msw)) {
            return false;
        }
        msw mswVar = (msw) obj;
        return this.a == mswVar.a && this.b == mswVar.b && Intrinsics.f(this.c, mswVar.c) && this.d == mswVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + rr4.b(this.c, (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "SortState(isSheetOpen=" + this.a + ", selectedSortType=" + this.b + ", sortLabel=" + this.c + ", isLoading=" + this.d + ")";
    }
}
