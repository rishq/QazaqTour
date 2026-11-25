package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cdp implements edp {
    public final z1e a;

    public cdp(z1e z1eVar) {
        z1eVar.getClass();
        this.a = z1eVar;
    }

    @Override // defpackage.edp
    public final z1e a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cdp) && Intrinsics.f(this.a, ((cdp) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Expired(metadata=" + this.a + ")";
    }
}
