package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jdc implements qdc {
    public final j2t a;

    public jdc(j2t j2tVar) {
        j2tVar.getClass();
        this.a = j2tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jdc) && Intrinsics.f(this.a, ((jdc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ClaimWebCancellationRetentionClicked(renewalOffer=" + this.a + ")";
    }
}
