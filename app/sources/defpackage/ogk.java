package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ogk {
    public final long a;
    public final long b;
    public final String c;
    public final njk d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ogk(s0k s0kVar, njk njkVar) {
        this(s0kVar.b, s0kVar.a, s0kVar.c, njkVar);
        s0kVar.getClass();
        njkVar.getClass();
    }

    public static ogk a(ogk ogkVar, long j, njk njkVar, int i) {
        if ((i & 1) != 0) {
            j = ogkVar.a;
        }
        long j2 = j;
        long j3 = ogkVar.b;
        String str = ogkVar.c;
        if ((i & 8) != 0) {
            njkVar = ogkVar.d;
        }
        njk njkVar2 = njkVar;
        str.getClass();
        njkVar2.getClass();
        return new ogk(j2, j3, str, njkVar2);
    }

    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.b;
    }

    public final long d() {
        return this.a;
    }

    public final njk e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ogk)) {
            return false;
        }
        ogk ogkVar = (ogk) obj;
        return this.a == ogkVar.a && this.b == ogkVar.b && Intrinsics.f(this.c, ogkVar.c) && this.d == ogkVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return this.a + "-" + this.b + "-" + this.c + "-" + this.d;
    }

    public ogk(long j, long j2, String str, njk njkVar) {
        str.getClass();
        njkVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = njkVar;
    }
}
