package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class vh00 {
    public static final rh00 Companion = new rh00();
    public final uh00 a;
    public final vi00 b;

    public /* synthetic */ vh00(int i, uh00 uh00Var, vi00 vi00Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = uh00Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vi00Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh00)) {
            return false;
        }
        vh00 vh00Var = (vh00) obj;
        return Intrinsics.f(this.a, vh00Var.a) && Intrinsics.f(this.b, vh00Var.b);
    }

    public final int hashCode() {
        uh00 uh00Var = this.a;
        int iHashCode = (uh00Var == null ? 0 : uh00Var.hashCode()) * 31;
        vi00 vi00Var = this.b;
        return iHashCode + (vi00Var != null ? vi00Var.hashCode() : 0);
    }

    public final String toString() {
        return "TrailRecommendationResponseApiModel(meta=" + this.a + ", recommendation=" + this.b + ")";
    }
}
