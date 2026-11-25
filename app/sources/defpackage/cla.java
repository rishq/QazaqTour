package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class cla {
    public static final bla Companion = new bla();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new qba(21)), null};
    public final List a;
    public final String b;

    public /* synthetic */ cla(int i, String str, List list) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, ala.a.getDescriptor());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cla)) {
            return false;
        }
        cla claVar = (cla) obj;
        return Intrinsics.f(this.a, claVar.a) && Intrinsics.f(this.b, claVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Stat(value=" + this.a + ", label=" + this.b + ")";
    }
}
