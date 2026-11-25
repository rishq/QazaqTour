package defpackage;

import com.qazaqtour.ui.alerts.domain.UiAlert$Parameters;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b810 implements c810 {
    public final x8g a;
    public final e9g b;
    public final String c;
    public final a810 d;
    public final String e;
    public final UiAlert$Parameters f;
    public final Boolean g;
    public final Boolean h;

    public b810(x8g x8gVar, String str, a810 a810Var, String str2, UiAlert$Parameters uiAlert$Parameters, int i) {
        Boolean bool = Boolean.TRUE;
        e9g e9gVar = (i & 2) != 0 ? c9g.b : a9g.b;
        str2 = (i & 16) != 0 ? null : str2;
        uiAlert$Parameters = (i & 32) != 0 ? null : uiAlert$Parameters;
        Boolean bool2 = (i & 64) != 0 ? null : bool;
        bool = (i & 128) != 0 ? null : bool;
        str.getClass();
        a810Var.getClass();
        this.a = x8gVar;
        this.b = e9gVar;
        this.c = str;
        this.d = a810Var;
        this.e = str2;
        this.f = uiAlert$Parameters;
        this.g = bool2;
        this.h = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b810)) {
            return false;
        }
        b810 b810Var = (b810) obj;
        return Intrinsics.f(this.a, b810Var.a) && Intrinsics.f(this.b, b810Var.b) && Intrinsics.f(this.c, b810Var.c) && this.d == b810Var.d && Intrinsics.f(this.e, b810Var.e) && Intrinsics.f(this.f, b810Var.f) && Intrinsics.f(this.g, b810Var.g) && Intrinsics.f(this.h, b810Var.h);
    }

    public final int hashCode() {
        x8g x8gVar = this.a;
        int iHashCode = (x8gVar == null ? 0 : x8gVar.hashCode()) * 31;
        e9g e9gVar = this.b;
        int iHashCode2 = (this.d.hashCode() + fbu.a((iHashCode + (e9gVar == null ? 0 : e9gVar.hashCode())) * 31, 31, this.c)) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        UiAlert$Parameters uiAlert$Parameters = this.f;
        int iHashCode4 = (iHashCode3 + (uiAlert$Parameters == null ? 0 : uiAlert$Parameters.hashCode())) * 31;
        Boolean bool = this.g;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.h;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "Snackbar(iconSource=" + this.a + ", iconStyle=" + this.b + ", text=" + this.c + ", style=" + this.d + ", actionText=" + this.e + ", parameters=" + this.f + ", showErrorIcon=" + this.g + ", isFullScreen=" + this.h + ")";
    }
}
