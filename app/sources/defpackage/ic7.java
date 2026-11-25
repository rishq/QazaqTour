package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ic7 implements rc7 {
    public static final ic7 a = new ic7();
    public static final bpy b = new bpy(R.string.custom_routes_route_assistant_menu_item);
    public static final gx8 c;
    public static final gh5 d;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        c = gx8.H;
        d = eg4.b;
    }

    @Override // defpackage.ed7
    public final x8g a() {
        return c;
    }

    @Override // defpackage.ed7
    public final Function2 b() {
        return d;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ic7);
    }

    @Override // defpackage.ed7
    public final cpy getText() {
        return b;
    }

    public final int hashCode() {
        return 1287620285;
    }

    public final String toString() {
        return "RouteAssistant";
    }
}
