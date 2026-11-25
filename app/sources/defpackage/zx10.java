package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class zx10 {
    public static final yx10 Companion = new yx10();
    public static final xvh[] e = {null, null, null, myh.a(f2i.PUBLICATION, new wx10(0))};
    public final String a;
    public final String b;
    public final String c;
    public final Set d;

    public /* synthetic */ zx10(int i, String str, String str2, String str3, Set set) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = set;
        }
    }

    public static zx10 a(zx10 zx10Var, String str, String str2, String str3, Set set, int i) {
        if ((i & 1) != 0) {
            str = zx10Var.a;
        }
        if ((i & 2) != 0) {
            str2 = zx10Var.b;
        }
        if ((i & 4) != 0) {
            str3 = zx10Var.c;
        }
        if ((i & 8) != 0) {
            set = zx10Var.d;
        }
        zx10Var.getClass();
        return new zx10(str, str2, str3, set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zx10)) {
            return false;
        }
        zx10 zx10Var = (zx10) obj;
        return Intrinsics.f(this.a, zx10Var.a) && Intrinsics.f(this.b, zx10Var.b) && Intrinsics.f(this.c, zx10Var.c) && Intrinsics.f(this.d, zx10Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Set set = this.d;
        return iHashCode3 + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("UserInfo(userId=", this.a, ", email=", this.b, ", username=");
        sbW.append(this.c);
        sbW.append(", personas=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }

    public zx10(String str, String str2, String str3, Set set) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = set;
    }
}
