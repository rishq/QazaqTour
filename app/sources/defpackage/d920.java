package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class d920 implements j920 {
    public static final c920 Companion = new c920();
    public final rkx a;

    public /* synthetic */ d920(int i, rkx rkxVar) {
        if (1 == (i & 1)) {
            this.a = rkxVar;
        } else {
            waj.j0(i, 1, b920.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d920) && Intrinsics.f(this.a, ((d920) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Expired(currentSubscription=" + this.a + ")";
    }

    public d920(rkx rkxVar) {
        this.a = rkxVar;
    }
}
