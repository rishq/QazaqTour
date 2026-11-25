package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iqr implements sqr {
    public final onx b;

    public iqr(onx onxVar) {
        onxVar.getClass();
        this.b = onxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iqr) && Intrinsics.f(this.b, ((iqr) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "TierAlreadyOwned(subscriptionTier=" + this.b + ")";
    }
}
