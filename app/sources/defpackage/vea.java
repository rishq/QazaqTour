package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class vea {
    public static final uea Companion = new uea();
    public static final xvh[] d = {null, null, myh.a(f2i.PUBLICATION, new qba(5))};
    public final String a;
    public final String b;
    public final List c;

    public /* synthetic */ vea(int i, String str, String str2, List list) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, tea.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vea)) {
            return false;
        }
        vea veaVar = (vea) obj;
        return Intrinsics.f(this.a, veaVar.a) && Intrinsics.f(this.b, veaVar.b) && Intrinsics.f(this.c, veaVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return u.l(")", rr4.w("Response(featurePreviewToken=", this.a, ", expiresAt=", this.b, ", featureSerializedName="), this.c);
    }
}
