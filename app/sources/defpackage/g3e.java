package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g3e {
    public final f3e a;

    public g3e(f3e f3eVar) {
        this.a = f3eVar;
    }

    public final f3e a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g3e) && Intrinsics.f(this.a, ((g3e) obj).a);
    }

    public final int hashCode() {
        f3e f3eVar = this.a;
        if (f3eVar == null) {
            return 0;
        }
        return f3eVar.hashCode();
    }

    public final String toString() {
        return "Params(destination=" + this.a + ")";
    }
}
