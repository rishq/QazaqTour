package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iv8 implements cqn {
    public final wjf a;
    public final z4r b;
    public final bpy c = new bpy(R.string.observation_delete_modal_title);
    public final bpy d = new bpy(R.string.observation_delete_modal_subtitle);
    public final o7v e = new o7v(new bpy(R.string.keep), new bpy(R.string.observation_keep_scan_click_action), false);

    public iv8(wjf wjfVar, z4r z4rVar) {
        this.a = wjfVar;
        this.b = z4rVar;
    }

    @Override // defpackage.cqn
    public final bpy a() {
        return this.d;
    }

    @Override // defpackage.cqn
    public final z4r b() {
        return this.b;
    }

    @Override // defpackage.cqn
    public final i1r c() {
        return null;
    }

    @Override // defpackage.cqn
    public final o7v d() {
        return this.e;
    }

    @Override // defpackage.cqn
    public final yjf e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv8)) {
            return false;
        }
        iv8 iv8Var = (iv8) obj;
        return this.a.equals(iv8Var.a) && this.b.equals(iv8Var.b);
    }

    @Override // defpackage.cqn
    public final cpy getDescription() {
        return null;
    }

    @Override // defpackage.cqn
    public final bpy getTitle() {
        return this.c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "DeleteModal(headerImage=" + this.a + ", primaryButton=" + this.b + ")";
    }
}
