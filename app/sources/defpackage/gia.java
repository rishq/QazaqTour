package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gia {
    public static final fia Companion = new fia();
    public static final xvh[] e = {null, myh.a(f2i.PUBLICATION, new qba(HttpConstants.CR)), null, null};
    public final String a;
    public final List b;
    public final Integer c;
    public final Integer d;

    public /* synthetic */ gia(int i, String str, List list, Integer num, Integer num2) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, eia.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = list;
        this.c = num;
        this.d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gia)) {
            return false;
        }
        gia giaVar = (gia) obj;
        return Intrinsics.f(this.a, giaVar.a) && Intrinsics.f(this.b, giaVar.b) && Intrinsics.f(this.c, giaVar.c) && Intrinsics.f(this.d, giaVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Source(type=" + this.a + ", tiles=" + this.b + ", minZoom=" + this.c + ", maxZoom=" + this.d + ")";
    }
}
