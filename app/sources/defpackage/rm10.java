package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rm10 implements tm10 {
    public final cpy a;

    public rm10(cpy cpyVar) {
        cpyVar.getClass();
        this.a = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rm10) && Intrinsics.f(this.a, ((rm10) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return sh5.q("FeatureBlurb(text=", this.a, ")");
    }
}
