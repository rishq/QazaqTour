package defpackage;

import com.qazaqtour.ui.alerts.domain.UiAlert$Parameters;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z710 implements c810 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final UiAlert$Parameters e;

    public z710(int i, String str, String str2, String str3, UiAlert$Parameters uiAlert$Parameters) {
        str3.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = uiAlert$Parameters;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z710)) {
            return false;
        }
        z710 z710Var = (z710) obj;
        return this.a == z710Var.a && this.b.equals(z710Var.b) && this.c.equals(z710Var.c) && Intrinsics.f(this.d, z710Var.d) && Intrinsics.f(this.e, z710Var.e);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        UiAlert$Parameters uiAlert$Parameters = this.e;
        return iA + (uiAlert$Parameters == null ? 0 : uiAlert$Parameters.hashCode());
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.a, "Dialog(imageResId=", ", title=", this.b, ", description=");
        rr4.B(sbM, this.c, ", ctaText=", this.d, ", parameters=");
        sbM.append(this.e);
        sbM.append(")");
        return sbM.toString();
    }
}
