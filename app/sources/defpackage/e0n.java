package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e0n {
    public final boolean a;
    public final boolean b;
    public final long c;
    public final List d;

    public e0n(boolean z, boolean z2, long j, List list) {
        list.getClass();
        this.a = z;
        this.b = z2;
        this.c = j;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0n)) {
            return false;
        }
        e0n e0nVar = (e0n) obj;
        return this.a == e0nVar.a && this.b == e0nVar.b && this.c == e0nVar.c && Intrinsics.f(this.d, e0nVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("NetworkOverridesDialog(showDialog=", this.a, ", shouldPersist=", this.b, ", loadingDelayMs=");
        sbE.append(this.c);
        sbE.append(", initialResponses=");
        sbE.append(this.d);
        sbE.append(")");
        return sbE.toString();
    }
}
