package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class f3n {
    public static final e3n Companion = new e3n();
    public static final xvh[] d = {null, null, myh.a(f2i.PUBLICATION, new c3n(0))};
    public final Integer a;
    public final Integer b;
    public final List c;

    public /* synthetic */ f3n(int i, Integer num, Integer num2, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3n)) {
            return false;
        }
        f3n f3nVar = (f3n) obj;
        return Intrinsics.f(this.a, f3nVar.a) && Intrinsics.f(this.b, f3nVar.b) && Intrinsics.f(this.c, f3nVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NigelTaskProgressApiModel(schemaVer=");
        sb.append(this.a);
        sb.append(", progressSeq=");
        sb.append(this.b);
        sb.append(", messages=");
        return u.l(")", sb, this.c);
    }
}
