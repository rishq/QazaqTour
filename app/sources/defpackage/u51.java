package defpackage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u51 {
    public final Context a;
    public final j39 b;
    public final long c;
    public final cso d;

    public u51(Context context, j39 j39Var, long j, cso csoVar) {
        this.a = context;
        this.b = j39Var;
        this.c = j;
        this.d = csoVar;
    }

    public final t51 a() {
        return new t51(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!u51.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        u51 u51Var = (u51) obj;
        if (!Intrinsics.f(this.a, u51Var.a) || !Intrinsics.f(this.b, u51Var.b)) {
            return false;
        }
        long j = u51Var.c;
        int i = vz4.k;
        return l610.a(this.c, j) && this.d.equals(u51Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        int i = vz4.k;
        k610 k610Var = l610.c;
        return this.d.hashCode() + u.b(iHashCode, 31, this.c);
    }
}
