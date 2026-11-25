package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e300 implements m300 {
    public final String a;
    public final tfg b;
    public final boolean c;

    public e300(String str, tfg tfgVar, boolean z) {
        str.getClass();
        this.a = str;
        this.b = tfgVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e300)) {
            return false;
        }
        e300 e300Var = (e300) obj;
        return Intrinsics.f(this.a, e300Var.a) && this.b.equals(e300Var.b) && this.c == e300Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.b(this.a.hashCode() * 31, 31, this.b.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiDayRoute(parentTitle=");
        sb.append(this.a);
        sb.append(", segmentTrailIds=");
        sb.append(this.b);
        sb.append(", openRouteAssistantMenu=");
        return u.m(")", sb, this.c);
    }
}
