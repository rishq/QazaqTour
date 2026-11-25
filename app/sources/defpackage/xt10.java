package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xt10 implements yt10 {
    public final wq10 a;
    public final int b;
    public final int c;

    public xt10(wq10 wq10Var) {
        wq10Var.getClass();
        this.a = wq10Var;
        this.b = wq10Var.getReviews();
        this.c = wq10Var.getPhotos();
    }

    @Override // defpackage.yt10
    public final int a() {
        return this.b;
    }

    @Override // defpackage.yt10
    public final int b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xt10) && Intrinsics.f(this.a, ((xt10) obj).a);
    }

    @Override // defpackage.yt10
    public final wq10 getUser() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ThirdParty(user=" + this.a + ")";
    }
}
