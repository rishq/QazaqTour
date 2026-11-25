package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zhz extends biz {
    public final xgz a;

    public zhz(xgz xgzVar) {
        xgzVar.getClass();
        this.a = xgzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zhz) && Intrinsics.f(this.a, ((zhz) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeEvent(trailCardChangeEvent=" + this.a + ")";
    }
}
