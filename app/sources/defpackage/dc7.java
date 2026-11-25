package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dc7 implements ed7 {
    public static final dc7 a = new dc7();
    public static final bpy b = new bpy(R.string.custom_routes_feature_pin_menu_add_to_route);
    public static final bx8 c;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        c = bx8.g;
    }

    @Override // defpackage.ed7
    public final x8g a() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof dc7);
    }

    @Override // defpackage.ed7
    public final cpy getText() {
        return b;
    }

    public final int hashCode() {
        return -2003420453;
    }

    public final String toString() {
        return "AddToRoute";
    }
}
