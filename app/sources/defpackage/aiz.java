package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aiz extends biz {
    public final piz a;

    public aiz(piz pizVar) {
        pizVar.getClass();
        this.a = pizVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aiz) && Intrinsics.f(this.a, ((aiz) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UiModel(trailCardSubmodel=" + this.a + ")";
    }
}
