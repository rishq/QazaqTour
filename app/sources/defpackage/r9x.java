package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r9x {
    public final p9x a;
    public final ArrayList b;

    public r9x(p9x p9xVar, ArrayList arrayList) {
        this.a = p9xVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9x)) {
            return false;
        }
        r9x r9xVar = (r9x) obj;
        return Intrinsics.f(this.a, r9xVar.a) && this.b.equals(r9xVar.b);
    }

    public final int hashCode() {
        p9x p9xVar = this.a;
        return this.b.hashCode() + ((p9xVar == null ? 0 : p9xVar.hashCode()) * 31);
    }

    public final String toString() {
        return "StickyGridSection(header=" + this.a + ", rows=" + this.b + ")";
    }
}
