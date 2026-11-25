package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wln implements xln {
    public final i1r a;
    public final bpy b;
    public final bpy c;
    public final bpy d;
    public final z4r e;
    public final o7v f;

    public wln(i1r i1rVar) {
        i1rVar.getClass();
        this.a = i1rVar;
        this.b = new bpy(R.string.observation_educational_modal_title);
        this.c = new bpy(R.string.observation_educational_modal_subtitle);
        this.d = new bpy(R.string.observation_educational_modal_description);
        bpy bpyVar = new bpy(R.string.observation_camera_permission_modal_try);
        bpy bpyVar2 = new bpy(R.string.observation_camera_permission_modal_try);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        this.e = new z4r(bpyVar, bpyVar2, gx8.j, false, true);
        this.f = new o7v(new bpy(R.string.custom_routes_preview_intro_get_plus_cta), new bpy(R.string.custom_routes_preview_intro_get_plus_cta), false);
    }

    @Override // defpackage.cqn
    public final bpy a() {
        return this.c;
    }

    @Override // defpackage.cqn
    public final z4r b() {
        return this.e;
    }

    @Override // defpackage.cqn
    public final i1r c() {
        return this.a;
    }

    @Override // defpackage.cqn
    public final o7v d() {
        return this.f;
    }

    @Override // defpackage.cqn
    public final yjf e() {
        return xjf.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wln) && this.a == ((wln) obj).a;
    }

    @Override // defpackage.cqn
    public final cpy getDescription() {
        return this.d;
    }

    @Override // defpackage.cqn
    public final bpy getTitle() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PreviewIntro(premiumBadge=" + this.a + ")";
    }
}
