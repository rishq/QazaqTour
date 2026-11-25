package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iqg implements nqg {
    public final String a;
    public final xyw b;
    public final String c;

    public iqg(String str, xyw xywVar, String str2) {
        this.a = str;
        this.b = xywVar;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iqg)) {
            return false;
        }
        iqg iqgVar = (iqg) obj;
        return this.a.equals(iqgVar.a) && Intrinsics.f(this.b, iqgVar.b) && Intrinsics.f(this.c, iqgVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        xyw xywVar = this.b;
        int iHashCode2 = (iHashCode + (xywVar == null ? 0 : xywVar.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderContentSection(titleRichText=");
        sb.append(this.a);
        sb.append(", sponsoredComponentViewState=");
        sb.append(this.b);
        sb.append(", paragraphText=");
        return u.p(sb, this.c, ")");
    }
}
