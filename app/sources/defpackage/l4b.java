package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l4b implements n4b {
    public final j4b a;
    public final i4b b;
    public final boolean c;
    public final q4b d;
    public final String e;

    public l4b(j4b j4bVar, i4b i4bVar, boolean z, q4b q4bVar, String str) {
        this.a = j4bVar;
        this.b = i4bVar;
        this.c = z;
        this.d = q4bVar;
        this.e = str;
    }

    public static l4b a(l4b l4bVar, j4b j4bVar, i4b i4bVar, q4b q4bVar, String str, int i) {
        if ((i & 1) != 0) {
            j4bVar = l4bVar.a;
        }
        j4b j4bVar2 = j4bVar;
        if ((i & 2) != 0) {
            i4bVar = l4bVar.b;
        }
        i4b i4bVar2 = i4bVar;
        boolean z = (i & 4) != 0 ? l4bVar.c : false;
        if ((i & 8) != 0) {
            q4bVar = l4bVar.d;
        }
        q4b q4bVar2 = q4bVar;
        if ((i & 16) != 0) {
            str = l4bVar.e;
        }
        l4bVar.getClass();
        return new l4b(j4bVar2, i4bVar2, z, q4bVar2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4b)) {
            return false;
        }
        l4b l4bVar = (l4b) obj;
        return this.a.equals(l4bVar.a) && Intrinsics.f(this.b, l4bVar.b) && this.c == l4bVar.c && this.d.equals(l4bVar.d) && Intrinsics.f(this.e, l4bVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        i4b i4bVar = this.b;
        int iHashCode2 = (this.d.hashCode() + jg3.b((iHashCode + (i4bVar == null ? 0 : i4bVar.hashCode())) * 31, 31, this.c)) * 31;
        String str = this.e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Loaded(headerInfo=");
        sb.append(this.a);
        sb.append(", amplitudeDetails=");
        sb.append(this.b);
        sb.append(", isLoadingAmplitudeDetails=");
        sb.append(this.c);
        sb.append(", variantSection=");
        sb.append(this.d);
        sb.append(", payloadDialogJson=");
        return u.p(sb, this.e, ")");
    }
}
