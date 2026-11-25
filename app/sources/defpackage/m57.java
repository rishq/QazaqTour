package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m57 {
    public static final m57 f;
    public final uz a;
    public final pau b;
    public final x8g c;
    public final String d;
    public final boolean e;

    static {
        uz uzVar = uz.Hiking;
        pau pauVar = pau.Hike;
        mx8 mx8Var = mx8.a;
        f = new m57(uzVar, pauVar, fx8.j, "");
    }

    public m57(uz uzVar, pau pauVar, x8g x8gVar, String str, boolean z) {
        uzVar.getClass();
        pauVar.getClass();
        x8gVar.getClass();
        str.getClass();
        this.a = uzVar;
        this.b = pauVar;
        this.c = x8gVar;
        this.d = str;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m57)) {
            return false;
        }
        m57 m57Var = (m57) obj;
        return this.a == m57Var.a && this.b == m57Var.b && Intrinsics.f(this.c, m57Var.c) && Intrinsics.f(this.d, m57Var.d) && this.e == m57Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + fbu.a((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomRouteActivityTypeViewState(activityType=");
        sb.append(this.a);
        sb.append(", routingMode=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", isSelected=");
        return u.m(")", sb, this.e);
    }

    public /* synthetic */ m57(uz uzVar, pau pauVar, x8g x8gVar, String str) {
        this(uzVar, pauVar, x8gVar, str, uzVar == uz.Hiking);
    }
}
