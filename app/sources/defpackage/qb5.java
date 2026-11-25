package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class qb5 extends tb5 {
    public static final pb5 Companion = new pb5();
    public final String b;
    public final boolean c;

    public /* synthetic */ qb5(int i, String str, boolean z) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, ob5.a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qb5)) {
            return false;
        }
        qb5 qb5Var = (qb5) obj;
        return Intrinsics.f(this.b, qb5Var.b) && this.c == qb5Var.c;
    }

    public final int hashCode() {
        String str = this.b;
        return Boolean.hashCode(this.c) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "LocalFeed(feedLocationId=" + this.b + ", showSearch=" + this.c + ")";
    }

    public qb5(String str, boolean z) {
        this.b = str;
        this.c = z;
    }
}
