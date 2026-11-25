package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class li6 extends ji6 {
    public final ksj a;

    public li6(ksj ksjVar) {
        ksjVar.getClass();
        this.a = ksjVar;
    }

    public final ksj a() {
        return this.a;
    }

    public final ag6 b(boolean z, boolean z2) {
        ksj ksjVarA = this.a;
        if (z) {
            ksjVarA.getClass();
            ksjVarA = ksj.a(ksjVarA, 8, 0, 2075647);
        } else if (z2) {
            ksjVarA.getClass();
            ksjVarA = ksj.a(ksjVarA, 0, 8, 2042879);
        }
        return new ag6(new li6(ksjVarA), z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof li6) && Intrinsics.f(this.a, ((li6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ContentUiModelMapWrapper(uiModel=" + this.a + ")";
    }
}
