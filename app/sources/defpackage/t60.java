package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t60 {
    public final List a;
    public final k60 b;
    public final s60 c;
    public final w60 d;
    public final v60 e;
    public final y60 f;
    public final i70 g;
    public final j70 h;
    public final l70 i;
    public final List j;
    public final z70 k;
    public final m80 l;
    public final Set m;

    public t60(List list, k60 k60Var, s60 s60Var, w60 w60Var, v60 v60Var, y60 y60Var, i70 i70Var, j70 j70Var, l70 l70Var, List list2, z70 z70Var, m80 m80Var, Set set) {
        list.getClass();
        list2.getClass();
        set.getClass();
        this.a = list;
        this.b = k60Var;
        this.c = s60Var;
        this.d = w60Var;
        this.e = v60Var;
        this.f = y60Var;
        this.g = i70Var;
        this.h = j70Var;
        this.i = l70Var;
        this.j = list2;
        this.k = z70Var;
        this.l = m80Var;
        this.m = set;
    }

    public static t60 a(t60 t60Var, s60 s60Var, m80 m80Var, Set set, int i) {
        List list = t60Var.a;
        k60 k60Var = t60Var.b;
        s60 s60Var2 = (i & 4) != 0 ? t60Var.c : s60Var;
        w60 w60Var = t60Var.d;
        v60 v60Var = t60Var.e;
        y60 y60Var = t60Var.f;
        i70 i70Var = t60Var.g;
        j70 j70Var = t60Var.h;
        l70 l70Var = t60Var.i;
        List list2 = t60Var.j;
        z70 z70Var = t60Var.k;
        m80 m80Var2 = (i & 2048) != 0 ? t60Var.l : m80Var;
        Set set2 = (i & 4096) != 0 ? t60Var.m : set;
        t60Var.getClass();
        list.getClass();
        list2.getClass();
        set2.getClass();
        return new t60(list, k60Var, s60Var2, w60Var, v60Var, y60Var, i70Var, j70Var, l70Var, list2, z70Var, m80Var2, set2);
    }

    public final k60 b() {
        return this.b;
    }

    public final s60 c() {
        return this.c;
    }

    public final y60 d() {
        return this.f;
    }

    public final i70 e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t60)) {
            return false;
        }
        t60 t60Var = (t60) obj;
        return Intrinsics.f(this.a, t60Var.a) && Intrinsics.f(this.b, t60Var.b) && this.c.equals(t60Var.c) && this.d.equals(t60Var.d) && this.e.equals(t60Var.e) && this.f.equals(t60Var.f) && this.g.equals(t60Var.g) && this.h.equals(t60Var.h) && this.i.equals(t60Var.i) && Intrinsics.f(this.j, t60Var.j) && this.k.equals(t60Var.k) && this.l.equals(t60Var.l) && Intrinsics.f(this.m, t60Var.m);
    }

    public final z70 f() {
        return this.k;
    }

    public final a80 g() {
        a80 a80Var;
        Iterator it = this.m.iterator();
        do {
            a80Var = null;
            if (!it.hasNext()) {
                break;
            }
            b80 b80Var = (b80) it.next();
            ngz ngzVar = b80Var instanceof ngz ? (ngz) b80Var : null;
            if (ngzVar != null) {
                a80Var = ngzVar.a;
            }
        } while (a80Var == null);
        return a80Var == null ? a80.g : a80Var;
    }

    public final m80 h() {
        return this.l;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        k60 k60Var = this.b;
        return this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + fbu.b((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (k60Var == null ? 0 : k60Var.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.j)) * 31)) * 31);
    }

    public final String toString() {
        return "Core(alerts=" + this.a + ", area=" + this.b + ", basicInfo=" + this.c + ", extendedInfo=" + this.d + ", expiration=" + this.e + ", identity=" + this.f + ", location=" + this.g + ", metadata=" + this.h + ", ratingsBreakdown=" + this.i + ", tags=" + this.j + ", trailAspectCounts=" + this.k + ", trailStats=" + this.l + ", trailComponents=" + this.m + ")";
    }
}
