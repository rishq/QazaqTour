package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nc7 implements pc7 {
    public static final nc7 a = new nc7();
    public static final bpy b = new bpy(R.string.custom_routes_menu_reverse_entire_route);
    public static final gx8 c;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        c = gx8.q;
    }

    @Override // defpackage.ed7
    public final x8g a() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof nc7);
    }

    @Override // defpackage.ed7
    public final cpy getText() {
        return b;
    }

    public final int hashCode() {
        return 896222865;
    }

    public final String toString() {
        return "ReverseEntireRoute";
    }
}
