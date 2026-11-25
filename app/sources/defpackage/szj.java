package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class szj {
    public static final b40 applyMapReview(b40 b40Var, int i, String str) {
        b40Var.getClass();
        b40Var.setMarkedForSync(true);
        b40Var.setRating(i);
        b40Var.setReviewComment(str);
        return b40Var;
    }

    public static final boolean isActivity(b40 b40Var) {
        b40Var.getClass();
        return Intrinsics.f(b40Var.getPresentationType(), "track");
    }

    public static final boolean isValidTrailId(Long l) {
        return (l == null || l.longValue() == 0 || l.longValue() == -1) ? false : true;
    }
}
