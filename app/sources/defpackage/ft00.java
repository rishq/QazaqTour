package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ft00 {
    public static final et00 Companion = new et00();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new wi00(12)), null, null};
    public final ot00 a;
    public final Long b;
    public final Long c;

    public /* synthetic */ ft00(int i, ot00 ot00Var, Long l, Long l2) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, dt00.a.getDescriptor());
            throw null;
        }
        this.a = ot00Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ft00)) {
            return false;
        }
        ft00 ft00Var = (ft00) obj;
        return this.a == ft00Var.a && Intrinsics.f(this.b, ft00Var.b) && Intrinsics.f(this.c, ft00Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TripAssistantAnalyticsContext(entryPoint=");
        sb.append(this.a);
        sb.append(", parkId=");
        sb.append(this.b);
        sb.append(", locationId=");
        return h18.m(sb, this.c, ")");
    }

    public ft00(ot00 ot00Var, Long l, Long l2) {
        ot00Var.getClass();
        this.a = ot00Var;
        this.b = l;
        this.c = l2;
    }

    public /* synthetic */ ft00(ot00 ot00Var, Long l, int i) {
        this(ot00Var, (i & 2) != 0 ? null : l, (Long) null);
    }
}
