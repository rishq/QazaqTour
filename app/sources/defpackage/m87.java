package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m87 implements n87 {
    public final bpy a = new bpy(R.string.trail_details_static_map_preview_trail_button);
    public final bpy b = new bpy(R.string.trail_details_static_map_preview_trail_button);
    public final ex8 c;

    public m87() {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        this.c = ex8.q;
    }

    @Override // defpackage.n87
    public final cpy a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof m87);
    }

    @Override // defpackage.n87
    public final x8g getIcon() {
        return this.c;
    }

    @Override // defpackage.n87
    public final cpy getText() {
        return this.a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true);
    }

    public final String toString() {
        return "PreviewTrail(isEnabled=true)";
    }
}
