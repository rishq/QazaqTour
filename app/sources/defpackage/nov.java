package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class nov {
    public static final mov Companion = new mov();
    public static final xvh[] h = {null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new mcu(26))};
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;
    public final String f;
    public final List g;

    public /* synthetic */ nov(int i, int i2, int i3, int i4, int i5, String str, String str2, List list) {
        if ((i & 1) == 0) {
            this.a = 1;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 1;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = 1;
        } else {
            this.c = i4;
        }
        if ((i & 8) == 0) {
            this.d = 1;
        } else {
            this.d = i5;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nov)) {
            return false;
        }
        nov novVar = (nov) obj;
        return this.a == novVar.a && this.b == novVar.b && this.c == novVar.c && this.d == novVar.d && Intrinsics.f(this.e, novVar.e) && Intrinsics.f(this.f, novVar.f) && Intrinsics.f(this.g, novVar.g);
    }

    public final int hashCode() {
        int iA = d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
        String str = this.e;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.g;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "Costings(leastGain=", ", mostScenic=", ", makeShorter=");
        h18.o(this.c, this.d, ", mostPopular=", ", optimizeFor=", sbS);
        rr4.B(sbS, this.e, ", elevationGain=", this.f, ", surfaceType=");
        return u.l(")", sbS, this.g);
    }

    public nov(int i, int i2, int i3, int i4, String str, String str2, List list) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = str;
        this.f = str2;
        this.g = list;
    }

    public /* synthetic */ nov(int i, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? 1 : i, (i4 & 2) != 0 ? 1 : i2, (i4 & 4) != 0 ? 1 : i3, 1, null, null, null);
    }
}
