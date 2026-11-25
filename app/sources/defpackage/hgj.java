package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hgj extends o7 {
    public final i1r c;
    public final z4r d;
    public final o7v e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hgj(i1r i1rVar) {
        super((byte) 5);
        i1rVar.getClass();
        this.c = i1rVar;
        bpy bpyVar = new bpy(R.string.observation_camera_permission_modal_try);
        bpy bpyVar2 = new bpy(R.string.observation_camera_entry_click_action);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        this.d = new z4r(bpyVar, bpyVar2, gx8.j, false, true);
        this.e = new o7v(new bpy(R.string.custom_routes_preview_intro_get_plus_cta), new bpy(R.string.custom_routes_preview_intro_get_plus_cta), false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hgj) && this.c == ((hgj) obj).c;
    }

    @Override // defpackage.o7
    public final i1r h() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.o7
    public final z4r i() {
        return this.d;
    }

    @Override // defpackage.o7
    public final o7v m() {
        return this.e;
    }

    public final String toString() {
        return "NonPeakTryOnce(premiumBadge=" + this.c + ")";
    }
}
