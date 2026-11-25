package defpackage;

import android.view.View;
import ch.qos.logback.core.CoreConstants;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fn20 {
    public final Object a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public final boolean j;

    public fn20(View view, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2) {
        this.a = view;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = z;
        this.j = z2;
        new WeakReference(view);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn20)) {
            return false;
        }
        fn20 fn20Var = (fn20) obj;
        return Intrinsics.f(this.a, fn20Var.a) && Intrinsics.f(this.b, fn20Var.b) && Intrinsics.f(this.c, fn20Var.c) && Intrinsics.f(this.d, fn20Var.d) && Intrinsics.f(this.e, fn20Var.e) && Intrinsics.f(this.f, fn20Var.f) && this.g.equals(fn20Var.g) && Intrinsics.f(this.h, fn20Var.h) && this.i == fn20Var.i && this.j == fn20Var.j;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iA = fbu.a((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.g);
        String str6 = this.h;
        return Boolean.hashCode(this.j) + jg3.b((iA + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewTarget(_view=");
        sb.append(this.a);
        sb.append(", className=");
        sb.append(this.b);
        sb.append(", resourceName=");
        sb.append(this.c);
        sb.append(", tag=");
        sb.append(this.d);
        sb.append(", text=");
        sb.append(this.e);
        sb.append(", accessibilityLabel=");
        sb.append(this.f);
        sb.append(", source=");
        sb.append(this.g);
        sb.append(", hierarchy=");
        sb.append(this.h);
        sb.append(", ampIgnoreRageClick=");
        sb.append(this.i);
        sb.append(", ampIgnoreDeadClick=");
        return fbu.n(sb, this.j, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
