package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class lsa {
    public static final ksa Companion = new ksa();
    public static final xvh[] g = {null, null, null, myh.a(f2i.PUBLICATION, new qba(24)), null, null};
    public final String a;
    public final String b;
    public final String c;
    public final Set d;
    public final String e;
    public final String f;

    public /* synthetic */ lsa(int i, String str, String str2, String str3, Set set, String str4, String str5) {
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
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lsa)) {
            return false;
        }
        lsa lsaVar = (lsa) obj;
        return Intrinsics.f(this.a, lsaVar.a) && Intrinsics.f(this.b, lsaVar.b) && Intrinsics.f(this.c, lsaVar.c) && Intrinsics.f(this.d, lsaVar.d) && Intrinsics.f(this.e, lsaVar.e) && Intrinsics.f(this.f, lsaVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Set set = this.d;
        int iHashCode4 = (iHashCode3 + (set == null ? 0 : set.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("EnvelopeMetadata(userId=", this.a, ", email=", this.b, ", username=");
        sbW.append(this.c);
        sbW.append(", personas=");
        sbW.append(this.d);
        sbW.append(", timezoneDescription=");
        return rr4.r(sbW, this.e, ", locale=", this.f, ")");
    }

    public lsa(String str, String str2, String str3, Set set, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = set;
        this.e = str4;
        this.f = str5;
    }
}
