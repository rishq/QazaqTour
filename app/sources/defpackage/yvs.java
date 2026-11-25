package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yvs {
    public final cpy a;
    public final gss b;
    public final xvs c;

    public yvs(cpy cpyVar, gss gssVar, xvs xvsVar) {
        xvsVar.getClass();
        this.a = cpyVar;
        this.b = gssVar;
        this.c = xvsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yvs)) {
            return false;
        }
        yvs yvsVar = (yvs) obj;
        return Intrinsics.f(this.a, yvsVar.a) && Intrinsics.f(this.b, yvsVar.b) && this.c == yvsVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b.a);
    }

    public final String toString() {
        return "ClaimCta(text=" + this.a + ", action=" + this.b + ", style=" + this.c + ")";
    }

    public /* synthetic */ yvs(cpy cpyVar, gss gssVar) {
        this(cpyVar, gssVar, xvs.Primary);
    }
}
