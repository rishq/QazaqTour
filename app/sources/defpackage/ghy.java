package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ghy implements jhy {
    public final ogy a;

    public ghy(ogy ogyVar) {
        ogyVar.getClass();
        this.a = ogyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ghy) && Intrinsics.f(this.a, ((ghy) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "Loading(terrainHeaderViewState=" + this.a + ")";
    }
}
