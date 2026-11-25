package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vqa {
    public final long a;
    public final long b;
    public final Long c;
    public final int d;
    public final String e;

    public vqa(int i, long j, long j2, Long l, String str) {
        this.a = j;
        this.b = j2;
        this.c = l;
        this.d = i;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vqa)) {
            return false;
        }
        vqa vqaVar = (vqa) obj;
        return this.a == vqaVar.a && this.b == vqaVar.b && Intrinsics.f(this.c, vqaVar.c) && this.d == vqaVar.d && Intrinsics.f(this.e, vqaVar.e);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        Long l = this.c;
        int iA = d6e.a(this.d, (iB + (l == null ? 0 : l.hashCode())) * 31, 31);
        String str = this.e;
        return iA + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityParkAlertsPage(_rowId=", ", canonicalParkId=");
        sbP.append(this.b);
        sbP.append(", expirationId=");
        sbP.append(this.c);
        sbP.append(", schemaVersion=");
        sbP.append(this.d);
        sbP.append(", parkAlertsPageContentJsonString=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
