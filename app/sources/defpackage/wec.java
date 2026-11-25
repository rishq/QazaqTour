package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class wec implements ffc {
    public static final uec Companion = new uec();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new jyb(19)), null};
    public final nnx a;
    public final long b;

    public /* synthetic */ wec(int i, nnx nnxVar, long j) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, tec.a.getDescriptor());
            throw null;
        }
        this.a = nnxVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wec)) {
            return false;
        }
        wec wecVar = (wec) obj;
        return Intrinsics.f(this.a, wecVar.a) && this.b == wecVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NativeResumeCancelledSub(tier=" + this.a + ", hoursLeftInSub=" + this.b + ")";
    }

    public wec(nnx nnxVar, long j) {
        nnxVar.getClass();
        this.a = nnxVar;
        this.b = j;
    }
}
