package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class mcs extends tcs {
    public static final lcs Companion = new lcs();
    public final long c;
    public final boolean d;

    public /* synthetic */ mcs(int i, long j, boolean z) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, kcs.a.getDescriptor());
            throw null;
        }
        this.c = j;
        if ((i & 2) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
    }

    public final long a() {
        return this.c;
    }

    public final boolean b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mcs)) {
            return false;
        }
        mcs mcsVar = (mcs) obj;
        return this.c == mcsVar.c && this.d == mcsVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (Long.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("byLocalId(localId=", this.c, ", isDownload=", this.d);
        sbV.append(")");
        return sbV.toString();
    }

    public mcs(long j) {
        this.c = j;
        this.d = false;
    }
}
