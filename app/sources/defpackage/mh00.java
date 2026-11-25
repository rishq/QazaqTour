package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mh00 implements oh00 {
    public final wh00 a;

    public mh00(wh00 wh00Var) {
        wh00Var.getClass();
        this.a = wh00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mh00) && Intrinsics.f(this.a, ((mh00) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(trailRecommendationResult=" + this.a + ")";
    }
}
