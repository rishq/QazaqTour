package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uc5 extends wc5 {
    public final List a;
    public final h220 b;
    public final h220 c;
    public final h220 d;

    public uc5(List list, h220 h220Var, h220 h220Var2, h220 h220Var3) {
        list.getClass();
        h220Var.getClass();
        h220Var2.getClass();
        h220Var3.getClass();
        this.a = list;
        this.b = h220Var;
        this.c = h220Var2;
        this.d = h220Var3;
    }

    public final boolean a(long j) {
        r020.b bVar = r020.b.Trail;
        if (this.c.a(new eji(bVar, Long.valueOf(j), null)) != null) {
            return true;
        }
        return this.d.a(new eji(bVar, Long.valueOf(j), null)) != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc5)) {
            return false;
        }
        uc5 uc5Var = (uc5) obj;
        return Intrinsics.f(this.a, uc5Var.a) && Intrinsics.f(this.b, uc5Var.b) && Intrinsics.f(this.c, uc5Var.c) && Intrinsics.f(this.d, uc5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Available(anyListItemIdentifiers=" + this.a + ", favoritesList=" + this.b + ", completedList=" + this.c + ", verifiedCompletedList=" + this.d + ")";
    }
}
