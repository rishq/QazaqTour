package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class mr00 {
    public static final lr00 Companion = new lr00();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new wi00(10))};
    public final sr00 a;
    public final List b;

    public mr00(int i, sr00 sr00Var, List list) {
        this.a = (i & 1) == 0 ? null : sr00Var;
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr00)) {
            return false;
        }
        mr00 mr00Var = (mr00) obj;
        return Intrinsics.f(this.a, mr00Var.a) && Intrinsics.f(this.b, mr00Var.b);
    }

    public final int hashCode() {
        sr00 sr00Var = this.a;
        return this.b.hashCode() + ((sr00Var == null ? 0 : sr00Var.hashCode()) * 31);
    }

    public final String toString() {
        return "TrendingTopSightPhotosDto(meta=" + this.a + ", topSightPhotos=" + this.b + ")";
    }
}
