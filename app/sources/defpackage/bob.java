package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bob implements tob {
    public final eob b;

    public /* synthetic */ bob(eob eobVar) {
        this.b = eobVar;
    }

    public static final /* synthetic */ bob a(eob eobVar) {
        return new bob(eobVar);
    }

    public static void b(eob eobVar) {
        eobVar.getClass();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bob) {
            return Intrinsics.f(this.b, ((bob) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "HighestPoint(value=" + this.b + ")";
    }
}
