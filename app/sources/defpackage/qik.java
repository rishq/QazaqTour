package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qik {
    public final String a;
    public final String b;
    public final long c;
    public final int d;

    public qik(long j, String str, String str2, int i) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qik)) {
            return false;
        }
        qik qikVar = (qik) obj;
        return this.a.equals(qikVar.a) && Intrinsics.f(this.b, qikVar.b) && this.c == qikVar.c && this.d == qikVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("StorageEntry(label=", this.a, ", path=", this.b, ", sizeBytes=");
        sbW.append(this.c);
        sbW.append(", fileCount=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
