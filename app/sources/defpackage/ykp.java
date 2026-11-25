package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ykp {
    public static final xkp Companion = new xkp();
    public static final xvh[] g = {null, null, null, myh.a(f2i.PUBLICATION, new vpo(23)), null, null};
    public final Long a;
    public final String b;
    public final String c;
    public final List d;
    public final Boolean e;
    public final Integer f;

    public /* synthetic */ ykp(int i, Long l, String str, String str2, List list, Boolean bool, Integer num) {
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
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykp)) {
            return false;
        }
        ykp ykpVar = (ykp) obj;
        return Intrinsics.f(this.a, ykpVar.a) && Intrinsics.f(this.b, ykpVar.b) && Intrinsics.f(this.c, ykpVar.c) && Intrinsics.f(this.d, ykpVar.d) && Intrinsics.f(this.e, ykpVar.e) && Intrinsics.f(this.f, ykpVar.f);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.f;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ParkStampItemApiResponse(parkId=", this.a, ", parkName=", this.b, ", assetName=");
        yjx.w(sbG, this.c, ", activityMapIds=", this.d, ", visited=");
        sbG.append(this.e);
        sbG.append(", shareAssetOrder=");
        sbG.append(this.f);
        sbG.append(")");
        return sbG.toString();
    }
}
