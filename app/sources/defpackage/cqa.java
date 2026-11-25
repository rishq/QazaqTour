package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cqa {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final String f;
    public final String g;
    public final String h;

    public cqa(long j, String str, String str2, long j2, long j3, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = j3;
        this.f = str3;
        this.g = str4;
        this.h = str5;
    }

    public static cqa a(cqa cqaVar, long j) {
        long j2 = cqaVar.a;
        String str = cqaVar.b;
        String str2 = cqaVar.c;
        long j3 = cqaVar.d;
        String str3 = cqaVar.f;
        String str4 = cqaVar.g;
        String str5 = cqaVar.h;
        cqaVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new cqa(j2, str, str2, j3, j, str3, str4, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cqa)) {
            return false;
        }
        cqa cqaVar = (cqa) obj;
        return this.a == cqaVar.a && Intrinsics.f(this.b, cqaVar.b) && Intrinsics.f(this.c, cqaVar.c) && this.d == cqaVar.d && this.e == cqaVar.e && Intrinsics.f(this.f, cqaVar.f) && Intrinsics.f(this.g, cqaVar.g) && Intrinsics.f(this.h, cqaVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + fbu.a(fbu.a(u.b(u.b(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EntityLogSession(sessionId=", ", processId=", this.b);
        cy3.s(sbS, ", threadId=", this.c, ", startTimeMs=");
        sbS.append(this.d);
        u.B(this.e, ", endTimeMs=", ", logModelVersion=", sbS);
        rr4.B(sbS, this.f, ", appState=", this.g, ", startMode=");
        return u.p(sbS, this.h, ")");
    }
}
