package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k0l {
    public final String a;
    public final String b;
    public final List c;

    public k0l(String str, String str2, List list) {
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0l)) {
            return false;
        }
        k0l k0lVar = (k0l) obj;
        return this.a.equals(k0lVar.a) && this.b.equals(k0lVar.b) && Intrinsics.f(this.c, k0lVar.c);
    }

    public final int hashCode() {
        return fbu.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return u.l(", visibleInContexts=null)", rr4.w("MenuTab(id=", l0l.a(this.a), ", titleKey=", bj9.a(this.b), ", sections="), this.c);
    }
}
