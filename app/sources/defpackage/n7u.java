package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n7u {
    public static final n7u c;
    public final List a;
    public final List b;

    static {
        y9a y9aVar = y9a.b;
        c = new n7u(y9aVar, y9aVar);
    }

    public n7u(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7u)) {
            return false;
        }
        n7u n7uVar = (n7u) obj;
        return Intrinsics.f(this.a, n7uVar.a) && Intrinsics.f(this.b, n7uVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.i("RouteUpdateResult(updates=", ", alerts=", ")", this.a, this.b);
    }
}
