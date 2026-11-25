package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class yyi extends qzi {
    public static final xyi Companion = new xyi();
    public final long d;
    public final boolean e;
    public final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yyi(int i, boolean z, long j, boolean z2, boolean z3) {
        super(z, 0);
        if (7 != (i & 7)) {
            waj.j0(i, 7, wyi.a.getDescriptor());
            throw null;
        }
        this.d = j;
        this.e = z2;
        if ((i & 8) == 0) {
            this.f = true;
        } else {
            this.f = z3;
        }
    }

    public final boolean b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yyi)) {
            return false;
        }
        yyi yyiVar = (yyi) obj;
        return this.d == yyiVar.d && this.e == yyiVar.e && this.f == yyiVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + jg3.b(Long.hashCode(this.d) * 31, 31, this.e);
    }

    public final String toString() {
        return coi.m(rr4.v("Activities(userRemoteId=", this.d, ", isCurrentSelfUser=", this.e), ", showActivityWidgets=", this.f, ")");
    }

    public yyi(long j, boolean z, boolean z2) {
        super(z);
        this.d = j;
        this.e = z;
        this.f = z2;
    }
}
