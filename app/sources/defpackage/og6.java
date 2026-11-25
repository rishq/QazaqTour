package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class og6 extends rg6 {
    public final goi a;

    public og6(goi goiVar) {
        goiVar.getClass();
        this.a = goiVar;
    }

    public final goi b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof og6) && Intrinsics.f(this.a, ((og6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ListResult(listUiModel=" + this.a + ")";
    }
}
