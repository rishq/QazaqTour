package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lr10 implements mr10 {
    public final nx10 b;
    public final List c;
    public final List d;
    public final kr10 e;
    public final boolean f;

    public lr10(nx10 nx10Var, List list, List list2, kr10 kr10Var, boolean z) {
        nx10Var.getClass();
        kr10Var.getClass();
        this.b = nx10Var;
        this.c = list;
        this.d = list2;
        this.e = kr10Var;
        this.f = z;
    }

    public static lr10 a(lr10 lr10Var, boolean z) {
        nx10 nx10Var = lr10Var.b;
        List list = lr10Var.c;
        List list2 = lr10Var.d;
        kr10 kr10Var = lr10Var.e;
        lr10Var.getClass();
        nx10Var.getClass();
        kr10Var.getClass();
        return new lr10(nx10Var, list, list2, kr10Var, z);
    }

    public final nx10 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr10)) {
            return false;
        }
        lr10 lr10Var = (lr10) obj;
        return Intrinsics.f(this.b, lr10Var.b) && this.c.equals(lr10Var.c) && this.d.equals(lr10Var.d) && Intrinsics.f(this.e, lr10Var.e) && this.f == lr10Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + fbu.b(fbu.b(this.b.hashCode() * 31, 31, this.c), 31, this.d)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection(user=");
        sb.append(this.b);
        sb.append(", connectionStatuses=");
        sb.append(this.c);
        sb.append(", links=");
        sb.append(this.d);
        sb.append(", suggestionContext=");
        sb.append(this.e);
        sb.append(", loading=");
        return u.m(")", sb, this.f);
    }
}
