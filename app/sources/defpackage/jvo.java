package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jvo implements svo {
    public final String a;
    public final String b;
    public final tfg c;
    public final u8v d;

    public jvo(String str, String str2, tfg tfgVar, u8v u8vVar) {
        this.a = str;
        this.b = str2;
        this.c = tfgVar;
        this.d = u8vVar;
    }

    @Override // defpackage.svo
    public final u8v b() {
        return this.d;
    }

    @Override // defpackage.svo
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jvo)) {
            return false;
        }
        jvo jvoVar = (jvo) obj;
        return this.a.equals(jvoVar.a) && this.b.equals(jvoVar.b) && this.c.equals(jvoVar.c) && Intrinsics.f(this.d, jvoVar.d);
    }

    public final int hashCode() {
        int iB = fbu.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c.b);
        u8v u8vVar = this.d;
        return iB + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ChallengeCarousel(sectionId=", a9v.a(this.a), ", title=", this.b, ", cards=");
        sbW.append(this.c);
        sbW.append(", eventProperties=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
