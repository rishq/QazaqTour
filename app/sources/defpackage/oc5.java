package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oc5 implements pc5 {
    public static final oc5 a = new oc5();
    public static final bx8 b;
    public static final bpy c;
    public static final bpy d;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        b = bx8.D;
        c = new bpy(R.string.for_you_member_message_banner_dismiss);
        d = new bpy(R.string.for_you_member_message_banner_dismiss_click_label);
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
        return this == obj || (obj instanceof oc5);
    }

    public final int hashCode() {
        return 1688325598;
    }

    public final String toString() {
        return "ForYou";
    }
}
