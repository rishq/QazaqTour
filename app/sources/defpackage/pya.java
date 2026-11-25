package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class pya {
    public static final oya Companion = new oya();
    public final rwa a;

    public /* synthetic */ pya(int i, rwa rwaVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = rwaVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pya) && Intrinsics.f(this.a, ((pya) obj).a);
    }

    public final int hashCode() {
        rwa rwaVar = this.a;
        if (rwaVar == null) {
            return 0;
        }
        return rwaVar.hashCode();
    }

    public final String toString() {
        return "EventResponse(event=" + this.a + ")";
    }
}
