package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mvo implements svo {
    public final String a;
    public final String b;
    public final String c;
    public final u8v d;

    public mvo(String str, String str2, String str3, u8v u8vVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = u8vVar;
    }

    @Override // defpackage.svo
    public final u8v b() {
        return this.d;
    }

    @Override // defpackage.svo
    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mvo)) {
            return false;
        }
        mvo mvoVar = (mvo) obj;
        return this.a.equals(mvoVar.a) && this.b.equals(mvoVar.b) && this.c.equals(mvoVar.c) && Intrinsics.f(this.d, mvoVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        u8v u8vVar = this.d;
        return iA + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        String strA = a9v.a(this.c);
        StringBuilder sbW = rr4.w("OnePercentForThePlanetCard(title=", this.a, ", subtitle=", this.b, ", sectionId=");
        sbW.append(strA);
        sbW.append(", eventProperties=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
