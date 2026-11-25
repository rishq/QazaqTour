package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vln implements xln {
    public static final vln a = new vln();
    public static final bpy b = new bpy(R.string.observation_educational_modal_title);
    public static final bpy c = new bpy(R.string.observation_educational_modal_subtitle);
    public static final bpy d = new bpy(R.string.observation_educational_modal_description);
    public static final z4r e = new z4r(new bpy(R.string.observation_educational_modal_button), new bpy(R.string.observation_dismiss_modal_click_action), null, false, true);

    @Override // defpackage.cqn
    public final bpy a() {
        return c;
    }

    @Override // defpackage.cqn
    public final z4r b() {
        return e;
    }

    @Override // defpackage.cqn
    public final i1r c() {
        return null;
    }

    @Override // defpackage.cqn
    public final o7v d() {
        return null;
    }

    @Override // defpackage.cqn
    public final yjf e() {
        return xjf.a;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof vln);
    }

    @Override // defpackage.cqn
    public final cpy getDescription() {
        return d;
    }

    @Override // defpackage.cqn
    public final bpy getTitle() {
        return b;
    }

    public final int hashCode() {
        return 5788971;
    }

    public final String toString() {
        return "AllowCamera";
    }
}
