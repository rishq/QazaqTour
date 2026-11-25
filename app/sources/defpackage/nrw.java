package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class nrw implements rxo {
    public static final mrw Companion = new mrw();
    public static final xvh[] f = {myh.a(f2i.PUBLICATION, new kqv(27)), null, null, null, null};
    public final List a;
    public final String b;
    public final Integer c;
    public final String d;
    public final x8v e;

    public /* synthetic */ nrw(int i, List list, String str, Integer num, String str2, x8v x8vVar) {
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
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nrw)) {
            return false;
        }
        nrw nrwVar = (nrw) obj;
        return Intrinsics.f(this.a, nrwVar.a) && Intrinsics.f(this.b, nrwVar.b) && Intrinsics.f(this.c, nrwVar.c) && Intrinsics.f(this.d, nrwVar.d) && Intrinsics.f(this.e, nrwVar.e);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        x8v x8vVar = this.e;
        return iHashCode4 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SocialProofSectionDto(avatarUrls=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", participantCount=");
        h18.r(sb, this.c, ", sectionId=", this.d, ", eventProperties=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
