package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dk5 extends gk5 {
    public final vf1 a;

    public dk5(vf1 vf1Var) {
        vf1Var.getClass();
        this.a = vf1Var;
    }

    @Override // defpackage.gk5
    public final CharSequence a() {
        return this.a;
    }

    public final vf1 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dk5) && Intrinsics.f(this.a, ((dk5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.c;
    }
}
