package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class vsv {
    public static final usv Companion = new usv();
    public static final xvh[] d;
    public final List a;
    public final List b;
    public final Map c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new kqv((byte) 12)), myh.a(f2iVar, new kqv(HttpConstants.CR)), myh.a(f2iVar, new kqv((byte) 14))};
    }

    public /* synthetic */ vsv(int i, List list, List list2, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vsv)) {
            return false;
        }
        vsv vsvVar = (vsv) obj;
        return Intrinsics.f(this.a, vsvVar.a) && Intrinsics.f(this.b, vsvVar.b) && Intrinsics.f(this.c, vsvVar.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("SessionPartPayload(spans=", ", spanSnapshots=", ", sharedLibSymbolMapping=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(")");
        return sbX.toString();
    }

    public vsv(List list, List list2, Map map) {
        this.a = list;
        this.b = list2;
        this.c = map;
    }
}
