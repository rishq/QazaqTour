package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l87 implements n87 {
    public static final l87 a = new l87();
    public static final bpy b = new bpy(R.string.trail_details_link_driving_directions);
    public static final bpy c = new bpy(R.string.trail_details_link_driving_directions);
    public static final bx8 d;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        d = bx8.p;
    }

    @Override // defpackage.n87
    public final cpy a() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof l87);
    }

    @Override // defpackage.n87
    public final x8g getIcon() {
        return d;
    }

    @Override // defpackage.n87
    public final cpy getText() {
        return b;
    }

    public final int hashCode() {
        return -666534242;
    }

    public final String toString() {
        return "DrivingDirections";
    }
}
