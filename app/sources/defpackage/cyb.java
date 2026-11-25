package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class cyb {
    public static final yxb Companion = new yxb();
    public final byb a;

    public /* synthetic */ cyb(int i, byb bybVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bybVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cyb) && Intrinsics.f(this.a, ((cyb) obj).a);
    }

    public final int hashCode() {
        byb bybVar = this.a;
        if (bybVar == null) {
            return 0;
        }
        return bybVar.hashCode();
    }

    public final String toString() {
        return "HighlightResult(name=" + this.a + ")";
    }
}
