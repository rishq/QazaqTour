package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ruw {
    public final String a;
    public final ruw b;

    public ruw(String str, ruw ruwVar) {
        str.getClass();
        this.a = str;
        this.b = ruwVar;
    }

    public final String a() {
        String str = this.a;
        ruw ruwVar = this.b;
        return ruwVar == null ? str : d6e.o(ruwVar.a(), ".", str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ruw)) {
            return false;
        }
        ruw ruwVar = (ruw) obj;
        return Intrinsics.f(this.a, ruwVar.a) && Intrinsics.f(this.b, ruwVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ruw ruwVar = this.b;
        return iHashCode + (ruwVar == null ? 0 : ruwVar.hashCode());
    }

    public final String toString() {
        return "SpanIdentifier(id=" + this.a + ", parent=" + this.b + ")";
    }
}
