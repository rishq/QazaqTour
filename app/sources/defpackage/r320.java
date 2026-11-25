package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r320 {
    public final List a;
    public final List b;
    public final List c;

    static {
        y9a y9aVar = y9a.b;
        new r320(y9aVar, y9aVar, y9aVar);
    }

    public r320(List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r320)) {
            return false;
        }
        r320 r320Var = (r320) obj;
        return Intrinsics.f(this.a, r320Var.a) && Intrinsics.f(this.b, r320Var.b) && Intrinsics.f(this.c, r320Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.l(")", rr4.x("UserListSyncStatusResponse(newIds=", ", updatedIds=", ", deletedIds=", this.a, this.b), this.c);
    }
}
