package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class grv {
    public static final frv Companion = new frv();
    public final String a;
    public final String b;
    public final int c;

    public /* synthetic */ grv(String str, int i, int i2, String str2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, erv.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof grv)) {
            return false;
        }
        grv grvVar = (grv) obj;
        return Intrinsics.f(this.a, grvVar.a) && Intrinsics.f(this.b, grvVar.b) && this.c == grvVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return d6e.q(rr4.w("SessionDataSourceInformation(file=", this.a, ", function=", this.b, ", line="), ")", this.c);
    }

    public grv(String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
    }
}
