package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jfm implements sy0, xa0 {
    public final im0 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public jfm(im0 im0Var, boolean z, boolean z2, boolean z3) {
        im0Var.getClass();
        this.a = im0Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("elements displayed", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("is fullscreen entry", new gc0(this.b));
        linkedHashMapW.put("is minicard swipe", new gc0(this.c));
        linkedHashMapW.put("is screen tap", new gc0(this.d));
        gb0Var.b("navigator full screen toggled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorFullScreenToggled : ", sjk.e(new Pair("elements_displayed", this.a), new Pair("is_fullscreen_entry", Boolean.valueOf(this.b)), new Pair("is_minicard_swipe", Boolean.valueOf(this.c)), new Pair("is_screen_tap", Boolean.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jfm)) {
            return false;
        }
        jfm jfmVar = (jfm) obj;
        return this.a == jfmVar.a && this.b == jfmVar.b && this.c == jfmVar.c && this.d == jfmVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorFullScreenToggledEvent(elements_displayed=");
        sb.append(this.a);
        sb.append(", is_fullscreen_entry=");
        sb.append(this.b);
        sb.append(", is_minicard_swipe=");
        return rr4.m(", is_screen_tap=", ")", sb, this.c, this.d);
    }
}
