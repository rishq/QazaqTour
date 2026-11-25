package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j7v implements l7v {
    public final y3v a;
    public final boolean b;
    public final String c;

    public j7v(y3v y3vVar, boolean z, String str) {
        y3vVar.getClass();
        this.a = y3vVar;
        this.b = z;
        this.c = str;
    }

    @Override // defpackage.l7v
    public final int a() {
        return 2;
    }

    public final y3v b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7v)) {
            return false;
        }
        j7v j7vVar = (j7v) obj;
        return Intrinsics.f(this.a, j7vVar.a) && this.b == j7vVar.b && Intrinsics.f(this.c, j7vVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Suggestion(searchItemModel=");
        sb.append(this.a);
        sb.append(", isHistoryItem=");
        sb.append(this.b);
        sb.append(", recommendationKind=");
        return u.p(sb, this.c, ")");
    }

    public /* synthetic */ j7v(y3v y3vVar, boolean z) {
        this(y3vVar, z, null);
    }
}
