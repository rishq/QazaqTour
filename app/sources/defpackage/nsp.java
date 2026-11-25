package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class nsp {
    public static final msp Companion = new msp();
    public final String a;
    public final String b;

    public /* synthetic */ nsp(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, lsp.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nsp)) {
            return false;
        }
        nsp nspVar = (nsp) obj;
        return Intrinsics.f(this.a, nspVar.a) && Intrinsics.f(this.b, nspVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("CustomVariantRecord(name=", this.a, ", jsonText=", this.b, ")");
    }

    public nsp(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
