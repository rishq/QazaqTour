package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class cuc {
    public static final buc Companion = new buc();
    public static final xvh[] l = {null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new jyb(27)), null, null, null};
    public final Long a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final Long g;
    public final List h;
    public final ztc i;
    public final luc j;
    public final ttc k;

    public cuc(int i, Long l2, String str, String str2, Integer num, String str3, String str4, Long l3, List list, ztc ztcVar, luc lucVar, ttc ttcVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l2;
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
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l3;
        }
        if ((i & 128) == 0) {
            this.h = y9a.b;
        } else {
            this.h = list;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = ztcVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = lucVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = ttcVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cuc)) {
            return false;
        }
        cuc cucVar = (cuc) obj;
        return Intrinsics.f(this.a, cucVar.a) && Intrinsics.f(this.b, cucVar.b) && Intrinsics.f(this.c, cucVar.c) && Intrinsics.f(this.d, cucVar.d) && Intrinsics.f(this.e, cucVar.e) && Intrinsics.f(this.f, cucVar.f) && Intrinsics.f(this.g, cucVar.g) && Intrinsics.f(this.h, cucVar.h) && Intrinsics.f(this.i, cucVar.i) && Intrinsics.f(this.j, cucVar.j) && Intrinsics.f(this.k, cucVar.k);
    }

    public final int hashCode() {
        Long l2 = this.a;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l3 = this.g;
        int iB = fbu.b((iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31, 31, this.h);
        ztc ztcVar = this.i;
        int iHashCode7 = (iB + (ztcVar == null ? 0 : ztcVar.hashCode())) * 31;
        luc lucVar = this.j;
        int iHashCode8 = (iHashCode7 + (lucVar == null ? 0 : lucVar.hashCode())) * 31;
        ttc ttcVar = this.k;
        return iHashCode8 + (ttcVar != null ? ttcVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ProfilePhotoResponse(id=", this.a, ", title=", this.b, ", description=");
        h18.u(sbG, this.c, ", likeCount=", this.d, ", photoHash=");
        rr4.B(sbG, this.e, ", dataUid=", this.f, ", trailId=");
        sbG.append(this.g);
        sbG.append(", trailIds=");
        sbG.append(this.h);
        sbG.append(", location=");
        sbG.append(this.i);
        sbG.append(", user=");
        sbG.append(this.j);
        sbG.append(", metadata=");
        sbG.append(this.k);
        sbG.append(")");
        return sbG.toString();
    }
}
