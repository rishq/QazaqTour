package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jjl implements ljl {
    public final ajl a;
    public final kjl b;

    public jjl(ajl ajlVar) {
        ajlVar.getClass();
        this.a = ajlVar;
        this.b = kjl.SETTINGS;
    }

    @Override // defpackage.ljl
    public final kjl a() {
        return this.b;
    }

    @Override // defpackage.ljl
    public final ajl b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jjl) && Intrinsics.f(this.a, ((jjl) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DeniedPermanently(permission=" + this.a + ")";
    }
}
