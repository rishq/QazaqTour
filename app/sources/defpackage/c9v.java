package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c9v implements f9v {
    public final String a;
    public final Function0 b;
    public final x8g c;
    public final e9g d;
    public final xp3 e;
    public final float f;
    public final float g;

    public c9v(String str, Function0 function0, w8g w8gVar, xp3 xp3Var, float f, float f2) {
        str.getClass();
        function0.getClass();
        xp3Var.getClass();
        this.a = str;
        this.b = function0;
        this.c = w8gVar;
        this.d = c9g.b;
        this.e = xp3Var;
        this.f = f;
        this.g = f2;
    }

    @Override // defpackage.f9v
    public final boolean a(String str) {
        return StringsKt.L(this.a, str, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c9v)) {
            return false;
        }
        c9v c9vVar = (c9v) obj;
        return Intrinsics.f(this.a, c9vVar.a) && Intrinsics.f(this.b, c9vVar.b) && Intrinsics.f(this.c, c9vVar.c) && Intrinsics.f(this.d, c9vVar.d) && this.e == c9vVar.e && fp9.b(this.f, c9vVar.f) && fp9.b(this.g, c9vVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        x8g x8gVar = this.c;
        return Float.hashCode(this.g) + h18.b((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31)) * 31)) * 31, this.f, 31);
    }

    public final String toString() {
        String strC = fp9.c(this.f);
        String strC2 = fp9.c(this.g);
        StringBuilder sb = new StringBuilder("Button(text=");
        sb.append(this.a);
        sb.append(", onClick=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", iconStyle=");
        sb.append(this.d);
        sb.append(", buttonSize=");
        sb.append(this.e);
        sb.append(", horizontalPadding=");
        sb.append(strC);
        sb.append(", topPadding=");
        return u.p(sb, strC2, ")");
    }

    public c9v(String str, Function0 function0) {
        this(str, function0, null, xp3.SMALL, 0.0f, 0.0f);
    }
}
