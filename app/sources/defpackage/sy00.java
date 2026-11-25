package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class sy00 {
    public static final ry00 Companion = new ry00();
    public static final xvh[] e = {null, null, null, myh.a(f2i.PUBLICATION, new ux00(1))};
    public final Integer a;
    public final String b;
    public final String c;
    public final List d;

    public sy00(int i, Integer num, String str, String str2, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = y9a.b;
        } else {
            this.d = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy00)) {
            return false;
        }
        sy00 sy00Var = (sy00) obj;
        return Intrinsics.f(this.a, sy00Var.a) && Intrinsics.f(this.b, sy00Var.b) && Intrinsics.f(this.c, sy00Var.c) && Intrinsics.f(this.d, sy00Var.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Day(day=" + this.a + ", title=" + this.b + ", description=" + this.c + ", trails=" + this.d + ")";
    }
}
