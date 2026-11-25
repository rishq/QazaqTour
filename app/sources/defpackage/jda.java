package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class jda {
    public static final cda Companion = new cda();
    public final int a;
    public final int b;
    public final ida c;

    public /* synthetic */ jda(int i, int i2, int i3, ida idaVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, bda.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        this.c = idaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jda)) {
            return false;
        }
        jda jdaVar = (jda) obj;
        return this.a == jdaVar.a && this.b == jdaVar.b && Intrinsics.f(this.c, jdaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "ArFinderLandmarksRequestApiModel(limit=", ", page=", ", location=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }

    public jda(ida idaVar) {
        this.a = 20;
        this.b = 1;
        this.c = idaVar;
    }
}
