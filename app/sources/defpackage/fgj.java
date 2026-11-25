package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fgj {
    public final i1r a;
    public final List b;
    public final bpn c;
    public final boolean d;
    public final boolean e;

    public fgj(i1r i1rVar, List list, bpn bpnVar, boolean z) {
        list.getClass();
        this.a = i1rVar;
        this.b = list;
        this.c = bpnVar;
        this.d = z;
        this.e = list.size() < 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fgj)) {
            return false;
        }
        fgj fgjVar = (fgj) obj;
        return this.a == fgjVar.a && Intrinsics.f(this.b, fgjVar.b) && Intrinsics.f(this.c, fgjVar.c) && this.d == fgjVar.d;
    }

    public final int hashCode() {
        i1r i1rVar = this.a;
        int iB = fbu.b((i1rVar == null ? 0 : i1rVar.hashCode()) * 31, 31, this.b);
        bpn bpnVar = this.c;
        return Boolean.hashCode(this.d) + ((iB + (bpnVar != null ? bpnVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LogbookProfileButtonState(badge=" + this.a + ", logbookItems=" + this.b + ", logbookStats=" + this.c + ", isConnected=" + this.d + ")";
    }
}
