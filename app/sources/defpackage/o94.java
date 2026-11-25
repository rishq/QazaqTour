package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class o94 implements rxo {
    public static final n94 Companion = new n94();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new au1(24)), null, null};
    public final List a;
    public final String b;
    public final x8v c;

    public /* synthetic */ o94(int i, List list, String str, x8v x8vVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o94)) {
            return false;
        }
        o94 o94Var = (o94) obj;
        return Intrinsics.f(this.a, o94Var.a) && Intrinsics.f(this.b, o94Var.b) && Intrinsics.f(this.c, o94Var.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        x8v x8vVar = this.c;
        return iHashCode2 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        return "CardCarouselSectionDto(items=" + this.a + ", sectionId=" + this.b + ", eventProperties=" + this.c + ")";
    }
}
