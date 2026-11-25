package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class vr00 {
    public static final ur00 Companion = new ur00();
    public final o6q a;
    public final ya00 b;
    public final String c;

    public /* synthetic */ vr00(int i, o6q o6qVar, ya00 ya00Var, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = o6qVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = ya00Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr00)) {
            return false;
        }
        vr00 vr00Var = (vr00) obj;
        return Intrinsics.f(this.a, vr00Var.a) && Intrinsics.f(this.b, vr00Var.b) && Intrinsics.f(this.c, vr00Var.c);
    }

    public final int hashCode() {
        o6q o6qVar = this.a;
        int iHashCode = (o6qVar == null ? 0 : o6qVar.hashCode()) * 31;
        ya00 ya00Var = this.b;
        int iHashCode2 = (iHashCode + (ya00Var == null ? 0 : ya00Var.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrendingTrailPhotoDto(photo=");
        sb.append(this.a);
        sb.append(", trail=");
        sb.append(this.b);
        sb.append(", attribution=");
        return u.p(sb, this.c, ")");
    }
}
