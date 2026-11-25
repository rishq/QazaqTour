package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class juw {
    public static final iuw Companion = new iuw();
    public static final xvh[] d = {null, null, myh.a(f2i.PUBLICATION, new qtw(4))};
    public final String a;
    public final Long b;
    public final List c;

    public /* synthetic */ juw(int i, String str, Long l, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof juw)) {
            return false;
        }
        juw juwVar = (juw) obj;
        return Intrinsics.f(this.a, juwVar.a) && Intrinsics.f(this.b, juwVar.b) && Intrinsics.f(this.c, juwVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return u.l(")", hza.h("SpanEvent(name=", this.a, ", timestampNanos=", this.b, ", attributes="), this.c);
    }

    public juw(String str, Long l, ArrayList arrayList) {
        this.a = str;
        this.b = l;
        this.c = arrayList;
    }
}
