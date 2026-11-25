package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class sr00 {
    public static final rr00 Companion = new rr00();
    public final String a;
    public final pr00 b;

    public /* synthetic */ sr00(int i, String str, pr00 pr00Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = pr00Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr00)) {
            return false;
        }
        sr00 sr00Var = (sr00) obj;
        return Intrinsics.f(this.a, sr00Var.a) && Intrinsics.f(this.b, sr00Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        pr00 pr00Var = this.b;
        return iHashCode + (pr00Var != null ? pr00Var.hashCode() : 0);
    }

    public final String toString() {
        return "TrendingTopSightPhotosMetaDto(title=" + this.a + ", eventProperties=" + this.b + ")";
    }
}
