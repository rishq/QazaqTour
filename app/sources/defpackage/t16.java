package defpackage;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t16 {
    public final int a;
    public final View b;
    public final lr10 c;
    public final hr10 d;
    public final String e;
    public final mu5 f;

    public t16(int i, View view, lr10 lr10Var, hr10 hr10Var, String str, mu5 mu5Var) {
        view.getClass();
        str.getClass();
        mu5Var.getClass();
        this.a = i;
        this.b = view;
        this.c = lr10Var;
        this.d = hr10Var;
        this.e = str;
        this.f = mu5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t16)) {
            return false;
        }
        t16 t16Var = (t16) obj;
        return this.a == t16Var.a && Intrinsics.f(this.b, t16Var.b) && this.c.equals(t16Var.c) && this.d.equals(t16Var.d) && Intrinsics.f(this.e, t16Var.e) && Intrinsics.f(this.f, t16Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        return "ConnectionItemPopupMenuDetails(index=" + this.a + ", view=" + this.b + ", userConnection=" + this.c + ", actionLink=" + this.d + ", actionText=" + this.e + ", clickHandler=" + this.f + ")";
    }
}
