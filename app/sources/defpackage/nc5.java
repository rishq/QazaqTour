package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nc5 implements pc5 {
    public static final nc5 a = new nc5();
    public static final bx8 b;
    public static final bpy c;
    public static final bpy d;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        b = bx8.D;
        c = new bpy(R.string.subscription_retention_close_content_desc);
        d = new bpy(R.string.subscription_retention_close_on_click_label);
    }

    @Override // defpackage.pc5
    public final bpy a() {
        return c;
    }

    @Override // defpackage.pc5
    public final bx8 b() {
        return b;
    }

    @Override // defpackage.pc5
    public final bpy c() {
        return d;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof nc5);
    }

    public final int hashCode() {
        return -1778714230;
    }

    public final String toString() {
        return "FeatureBenefits";
    }
}
