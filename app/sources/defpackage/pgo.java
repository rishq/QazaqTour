package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class pgo {
    public static final lgo Companion = new lgo();
    public static final xvh[] j = {null, null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new c3n(26))};
    public final int a;
    public final int b;
    public final String c;
    public final float d;
    public final Integer e;
    public final String f;
    public final Double g;
    public final Integer h;
    public final List i;

    public /* synthetic */ pgo(int i, int i2, int i3, String str, float f, Integer num, String str2, Double d, Integer num2, List list) {
        if (271 != (i & 271)) {
            waj.j0(i, 271, kgo.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        this.c = str;
        this.d = f;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = d;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num2;
        }
        this.i = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pgo)) {
            return false;
        }
        pgo pgoVar = (pgo) obj;
        return this.a == pgoVar.a && this.b == pgoVar.b && Intrinsics.f(this.c, pgoVar.c) && Float.compare(this.d, pgoVar.d) == 0 && Intrinsics.f(this.e, pgoVar.e) && Intrinsics.f(this.f, pgoVar.f) && Intrinsics.f(this.g, pgoVar.g) && Intrinsics.f(this.h, pgoVar.h) && Intrinsics.f(this.i, pgoVar.i);
    }

    public final int hashCode() {
        int iB = h18.b(fbu.a(d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), this.d, 31);
        Integer num = this.e;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.g;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.h;
        return this.i.hashCode() + ((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "TimeStepData(dataInterval=", ", step=", ", rgbValue=");
        sbS.append(this.c);
        sbS.append(", chartValue=");
        sbS.append(this.d);
        sbS.append(", iconCode=");
        h18.r(sbS, this.e, ", weatherDescription=", this.f, ", temperature=");
        sbS.append(this.g);
        sbS.append(", aqi=");
        sbS.append(this.h);
        sbS.append(", params=");
        return u.l(")", sbS, this.i);
    }
}
