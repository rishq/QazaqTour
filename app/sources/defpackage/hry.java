package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class hry {
    public static final gry Companion = new gry();
    public static final xvh[] g;
    public final long a;
    public final Thread.State b;
    public final String c;
    public final int d;
    public final List e;
    public final int f;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        g = new xvh[]{null, myh.a(f2iVar, new ekx((byte) 29)), null, null, myh.a(f2iVar, new ery((byte) 0)), null};
    }

    public /* synthetic */ hry(int i, long j, Thread.State state, String str, int i2, List list, int i3) {
        if (63 != (i & 63)) {
            waj.j0(i, 63, fry.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = state;
        this.c = str;
        this.d = i2;
        this.e = list;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hry)) {
            return false;
        }
        hry hryVar = (hry) obj;
        return this.a == hryVar.a && this.b == hryVar.b && Intrinsics.f(this.c, hryVar.c) && this.d == hryVar.d && Intrinsics.f(this.e, hryVar.e) && this.f == hryVar.f;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Thread.State state = this.b;
        int iHashCode2 = (iHashCode + (state == null ? 0 : state.hashCode())) * 31;
        String str = this.c;
        int iA = d6e.a(this.d, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31);
        List list = this.e;
        return Integer.hashCode(this.f) + ((iA + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ThreadInfo(threadId=" + this.a + ", state=" + this.b + ", name=" + this.c + ", priority=" + this.d + ", lines=" + this.e + ", frameCount=" + this.f + ")";
    }

    public hry(long j, Thread.State state, String str, int i, ArrayList arrayList, int i2) {
        this.a = j;
        this.b = state;
        this.c = str;
        this.d = i;
        this.e = arrayList;
        this.f = i2;
    }
}
