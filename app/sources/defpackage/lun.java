package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class lun {
    public static final kun Companion = new kun();
    public final oun a;

    public /* synthetic */ lun(int i, oun ounVar) {
        if (1 == (i & 1)) {
            this.a = ounVar;
        } else {
            waj.j0(i, 1, jun.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lun) && Intrinsics.f(this.a, ((lun) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ObservationStatsApiResponse(stats=" + this.a + ")";
    }
}
