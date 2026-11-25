package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ovo implements svo {
    public final String a;
    public final String b;
    public final String c;

    public ovo(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // defpackage.svo
    public final u8v b() {
        return null;
    }

    @Override // defpackage.svo
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ovo)) {
            return false;
        }
        ovo ovoVar = (ovo) obj;
        return this.a.equals(ovoVar.a) && this.b.equals(ovoVar.b) && Intrinsics.f(this.c, ovoVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return (iA + (str == null ? 0 : str.hashCode())) * 31;
    }

    public final String toString() {
        return u.p(rr4.w("SectionDescription(sectionId=", a9v.a(this.a), ", title=", this.b, ", subtitle="), this.c, ", eventProperties=null)");
    }
}
