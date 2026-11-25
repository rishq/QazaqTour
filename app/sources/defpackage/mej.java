package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mej {
    public static final lej Companion = new lej();
    public static final xvh[] i = {null, null, null, myh.a(f2i.PUBLICATION, new v5j((byte) 9)), null, null, null, null};
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public mej(int i2, String str, String str2, String str3, List list, String str4, String str5, String str6, String str7) {
        if (3 != (i2 & 3)) {
            waj.j0(i2, 3, kej.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i2 & 8) == 0) {
            this.d = y9a.b;
        } else {
            this.d = list;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mej)) {
            return false;
        }
        mej mejVar = (mej) obj;
        return Intrinsics.f(this.a, mejVar.a) && Intrinsics.f(this.b, mejVar.b) && Intrinsics.f(this.c, mejVar.c) && Intrinsics.f(this.d, mejVar.d) && Intrinsics.f(this.e, mejVar.e) && Intrinsics.f(this.f, mejVar.f) && Intrinsics.f(this.g, mejVar.g) && Intrinsics.f(this.h, mejVar.h);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iB = fbu.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SessionInformation(sessionId=", this.a, ", startDate=", this.b, ", endTime=");
        yjx.w(sbW, this.c, ", navigatorRecordingIds=", this.d, ", osVersion=");
        rr4.B(sbW, this.e, ", appVersion=", this.f, ", buildNumber=");
        return rr4.r(sbW, this.g, ", crashId=", this.h, ")");
    }

    public mej(String str, String str2, String str3, List list, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = null;
    }
}
