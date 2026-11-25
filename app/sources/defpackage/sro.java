package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sro implements ym4 {
    public final Class b;

    public sro(Class cls) {
        cls.getClass();
        this.b = cls;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sro) {
            return Intrinsics.f(this.b, ((sro) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.ym4
    public final Class s() {
        return this.b;
    }

    public final String toString() {
        return this.b.toString() + " (Kotlin reflection is not available)";
    }
}
