package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yup {
    public final eaz a;
    public final String b;
    public final String c;

    public yup(eaz eazVar, String str, String str2) {
        eazVar.getClass();
        str.getClass();
        this.a = eazVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yup)) {
            return false;
        }
        yup yupVar = (yup) obj;
        return Intrinsics.f(this.a, yupVar.a) && Intrinsics.f(this.b, yupVar.b) && this.c.equals(yupVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SectionKey(traceIdentifier=");
        sb.append(this.a);
        sb.append(", spanName=");
        sb.append(this.b);
        sb.append(", sectionName=");
        return u.p(sb, this.c, ")");
    }
}
