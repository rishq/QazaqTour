package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b210 implements f210 {
    public final n03 a;

    public b210(k03 k03Var) {
        k03Var.getClass();
        this.a = k03Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b210) && Intrinsics.f(this.a, ((b210) obj).a);
    }

    @Override // defpackage.f210
    public final n03 getKey() {
        return l03.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Loading(nextKey=" + this.a + ")";
    }
}
