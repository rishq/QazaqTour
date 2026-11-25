package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ra7 {
    public final boolean a;
    public final oa7 b;
    public final qa7 c;
    public final i1r d;
    public final vox e;
    public final pa7 f;
    public final boolean g;

    public ra7(boolean z, oa7 oa7Var, qa7 qa7Var, i1r i1rVar, vox voxVar, pa7 pa7Var) {
        oa7Var.getClass();
        qa7Var.getClass();
        voxVar.getClass();
        this.a = z;
        this.b = oa7Var;
        this.c = qa7Var;
        this.d = i1rVar;
        this.e = voxVar;
        this.f = pa7Var;
        this.g = !Intrinsics.f(oa7Var, na7.b);
    }

    public static ra7 a(ra7 ra7Var, boolean z, oa7 oa7Var, qa7 qa7Var, i1r i1rVar, vox voxVar, pa7 pa7Var, int i) {
        if ((i & 1) != 0) {
            z = ra7Var.a;
        }
        boolean z2 = z;
        if ((i & 2) != 0) {
            oa7Var = ra7Var.b;
        }
        oa7 oa7Var2 = oa7Var;
        if ((i & 4) != 0) {
            qa7Var = ra7Var.c;
        }
        qa7 qa7Var2 = qa7Var;
        if ((i & 8) != 0) {
            i1rVar = ra7Var.d;
        }
        i1r i1rVar2 = i1rVar;
        if ((i & 16) != 0) {
            voxVar = ra7Var.e;
        }
        vox voxVar2 = voxVar;
        if ((i & 32) != 0) {
            pa7Var = ra7Var.f;
        }
        ra7Var.getClass();
        oa7Var2.getClass();
        qa7Var2.getClass();
        voxVar2.getClass();
        return new ra7(z2, oa7Var2, qa7Var2, i1rVar2, voxVar2, pa7Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra7)) {
            return false;
        }
        ra7 ra7Var = (ra7) obj;
        return this.a == ra7Var.a && Intrinsics.f(this.b, ra7Var.b) && this.c == ra7Var.c && this.d == ra7Var.d && Intrinsics.f(this.e, ra7Var.e) && Intrinsics.f(this.f, ra7Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31;
        i1r i1rVar = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iHashCode + (i1rVar == null ? 0 : i1rVar.hashCode())) * 31)) * 31;
        pa7 pa7Var = this.f;
        return iHashCode2 + (pa7Var != null ? pa7Var.hashCode() : 0);
    }

    public final String toString() {
        return "CustomRouteDetailsViewState(fullscreenLoadingOverlayVisible=" + this.a + ", dialogContent=" + this.b + ", toastContent=" + this.c + ", userTierBadge=" + this.d + ", suggestNewTrailDialogContent=" + this.e + ", renameRouteContent=" + this.f + ")";
    }
}
