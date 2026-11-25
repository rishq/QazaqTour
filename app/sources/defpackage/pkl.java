package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class pkl {
    public static final okl Companion = new okl();
    public final Long a;
    public final String b;
    public final y6p c;
    public final Double d;
    public final String e;

    public /* synthetic */ pkl(int i, Long l, String str, y6p y6pVar, Double d, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = y6pVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = d;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pkl)) {
            return false;
        }
        pkl pklVar = (pkl) obj;
        return Intrinsics.f(this.a, pklVar.a) && Intrinsics.f(this.b, pklVar.b) && Intrinsics.f(this.c, pklVar.c) && Intrinsics.f(this.d, pklVar.d) && Intrinsics.f(this.e, pklVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        y6p y6pVar = this.c;
        int iHashCode3 = (iHashCode2 + (y6pVar == null ? 0 : y6pVar.hashCode())) * 31;
        Double d = this.d;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("NationalParkBoundResponse(parkId=", this.a, ", parkName=", this.b, ", center=");
        sbG.append(this.c);
        sbG.append(", radiusMeters=");
        sbG.append(this.d);
        sbG.append(", assetName=");
        return u.p(sbG, this.e, ")");
    }
}
