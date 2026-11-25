package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class knm {
    public final List a;
    public final Integer b;
    public final boolean c;
    public final zel d;

    public knm(List list, Integer num, boolean z, zel zelVar) {
        zelVar.getClass();
        this.a = list;
        this.b = num;
        this.c = z;
        this.d = zelVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof knm)) {
            return false;
        }
        knm knmVar = (knm) obj;
        return Intrinsics.f(this.a, knmVar.a) && Intrinsics.f(this.b, knmVar.b) && this.c == knmVar.c && Intrinsics.f(this.d, knmVar.d);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.b;
        return this.d.hashCode() + jg3.b((iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        return "SegmentSnapshot(lines=" + this.a + ", focusedIndex=" + this.b + ", hasStarted=" + this.c + ", viewState=" + this.d + ")";
    }
}
