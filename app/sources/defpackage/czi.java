package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class czi extends qzi {
    public static final bzi Companion = new bzi();
    public final long d;
    public final boolean e;
    public final mb20 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ czi(int i, boolean z, long j, boolean z2, mb20 mb20Var) {
        super(z, 0);
        if (7 != (i & 7)) {
            waj.j0(i, 7, azi.a.getDescriptor());
            throw null;
        }
        this.d = j;
        this.e = z2;
        if ((i & 8) == 0) {
            this.f = null;
        } else {
            this.f = mb20Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0026  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof czi)) {
            return false;
        }
        czi cziVar = (czi) obj;
        if (this.d != cziVar.d || this.e != cziVar.e) {
            return false;
        }
        mb20 mb20Var = cziVar.f;
        mb20 mb20Var2 = this.f;
        if (mb20Var2 == null) {
            if (mb20Var == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (mb20Var == null) {
            zEquals = false;
        } else {
            zEquals = mb20Var2.equals(mb20Var);
        }
        return zEquals;
    }

    public final int hashCode() {
        int iB = jg3.b(Long.hashCode(this.d) * 31, 31, this.e);
        mb20 mb20Var = this.f;
        return iB + (mb20Var == null ? 0 : mb20Var.hashCode());
    }

    public final String toString() {
        mb20 mb20Var = this.f;
        return u.q(rr4.v("Completed(userRemoteId=", this.d, ", isCurrentSelfUser=", this.e), ", userUuid=", mb20Var == null ? "null" : z30.a(mb20Var), ")");
    }

    public czi(long j, mb20 mb20Var, boolean z) {
        super(z);
        this.d = j;
        this.e = z;
        this.f = mb20Var;
    }
}
