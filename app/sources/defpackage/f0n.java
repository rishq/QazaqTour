package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f0n {
    public final lxm a;

    public f0n(lxm lxmVar) {
        this.a = lxmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0n) && Intrinsics.f(this.a, ((f0n) obj).a);
    }

    public final int hashCode() {
        lxm lxmVar = this.a;
        if (lxmVar == null) {
            return 0;
        }
        return lxmVar.hashCode();
    }

    public final String toString() {
        return "NetworkTierOverride(current=" + this.a + ")";
    }
}
