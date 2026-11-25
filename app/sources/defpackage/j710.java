package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j710 implements sy0, xa0 {
    public final ax0 a;
    public final String b;
    public final boolean c;

    public j710(ax0 ax0Var, String str, boolean z) {
        ax0Var.getClass();
        str.getClass();
        this.a = ax0Var;
        this.b = str;
        this.c = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("entity", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("language selected", new sz0(this.b));
        linkedHashMapW.put("original language", new gc0(this.c));
        gb0Var.b("ugc language toggled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("UgcLanguageToggled : ", sjk.e(new Pair("entity", this.a), new Pair("language_selected", this.b), new Pair("original_language", Boolean.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j710)) {
            return false;
        }
        j710 j710Var = (j710) obj;
        return this.a == j710Var.a && Intrinsics.f(this.b, j710Var.b) && this.c == j710Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UgcLanguageToggledEvent(entity=");
        sb.append(this.a);
        sb.append(", language_selected=");
        sb.append(this.b);
        sb.append(", original_language=");
        return u.m(")", sb, this.c);
    }
}
