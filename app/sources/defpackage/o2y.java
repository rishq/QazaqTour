package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o2y {
    public final tfg a;
    public final boolean b;
    public final l2y c;

    public o2y(tfg tfgVar, boolean z, l2y l2yVar) {
        this.a = tfgVar;
        this.b = z;
        this.c = l2yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2y)) {
            return false;
        }
        o2y o2yVar = (o2y) obj;
        return this.a.equals(o2yVar.a) && this.b == o2yVar.b && Intrinsics.f(this.c, o2yVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.b.hashCode() * 31, 31, this.b);
        l2y l2yVar = this.c;
        return iB + (l2yVar == null ? 0 : l2yVar.hashCode());
    }

    public final String toString() {
        return "SyncToolboxViewState(taskToggles=" + this.a + ", canTrigger=" + this.b + ", report=" + this.c + ")";
    }
}
