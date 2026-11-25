package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class od extends rd {
    public final veb a;

    public od(veb vebVar) {
        vebVar.getClass();
        this.a = vebVar;
    }

    public final veb a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof od) && Intrinsics.f(this.a, ((od) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ExploreSelection(exploreLocation=" + this.a + ")";
    }
}
