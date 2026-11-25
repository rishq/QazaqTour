package defpackage;

import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class xwn extends ywn {
    public static final wwn Companion = new wwn();
    public static final xvh[] g = {null, myh.a(f2i.PUBLICATION, new c3n(16)), null, null, null};
    public final Long b;
    public final ResultEntryPoint c;
    public final String d;
    public final boolean e;
    public final String f;

    public /* synthetic */ xwn(int i, Long l, ResultEntryPoint resultEntryPoint, String str, boolean z, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, vwn.a.getDescriptor());
            throw null;
        }
        this.b = l;
        this.c = resultEntryPoint;
        if ((i & 4) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 8) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 16) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xwn)) {
            return false;
        }
        xwn xwnVar = (xwn) obj;
        return Intrinsics.f(this.b, xwnVar.b) && this.c == xwnVar.c && Intrinsics.f(this.d, xwnVar.d) && this.e == xwnVar.e && Intrinsics.f(this.f, xwnVar.f);
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (this.c.hashCode() + ((l == null ? 0 : l.hashCode()) * 31)) * 31;
        String str = this.d;
        int iB = jg3.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        String str2 = this.f;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(observationLocalId=");
        sb.append(this.b);
        sb.append(", entryPoint=");
        sb.append(this.c);
        sb.append(", preRenderImageFile=");
        hza.j(this.d, ", isLocalOnly=", ", uri=", sb, this.e);
        return u.p(sb, this.f, ")");
    }

    public xwn(Long l, ResultEntryPoint resultEntryPoint, String str, boolean z, String str2, int i) {
        str = (i & 4) != 0 ? null : str;
        z = (i & 8) != 0 ? false : z;
        str2 = (i & 16) != 0 ? null : str2;
        resultEntryPoint.getClass();
        this.b = l;
        this.c = resultEntryPoint;
        this.d = str;
        this.e = z;
        this.f = str2;
    }
}
