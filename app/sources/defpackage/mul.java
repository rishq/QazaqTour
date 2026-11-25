package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class mul extends oul {
    public static final lul Companion = new lul();
    public final long b;
    public final String c;
    public final mb20 d;

    public /* synthetic */ mul(int i, long j, String str, mb20 mb20Var) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, kul.a.getDescriptor());
            throw null;
        }
        this.b = j;
        this.c = str;
        if ((i & 4) == 0) {
            this.d = null;
        } else {
            this.d = mb20Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mul)) {
            return false;
        }
        mul mulVar = (mul) obj;
        if (this.b != mulVar.b || !Intrinsics.f(this.c, mulVar.c)) {
            return false;
        }
        mb20 mb20Var = mulVar.d;
        mb20 mb20Var2 = this.d;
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
        int iHashCode = Long.hashCode(this.b) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        mb20 mb20Var = this.d;
        return iHashCode2 + (mb20Var != null ? mb20Var.hashCode() : 0);
    }

    public final String toString() {
        mb20 mb20Var = this.d;
        return u.q(rr4.s(this.b, "UserStats(userRemoteId=", ", achievementKey=", this.c), ", userUuid=", mb20Var == null ? "null" : z30.a(mb20Var), ")");
    }

    public mul(long j, String str) {
        this.b = j;
        this.c = str;
        this.d = null;
    }
}
