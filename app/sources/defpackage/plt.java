package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class plt implements vlt {
    public final long a;
    public final mb20 b;

    public plt(long j, mb20 mb20Var) {
        this.a = j;
        this.b = mb20Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001f  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof plt)) {
            return false;
        }
        plt pltVar = (plt) obj;
        if (this.a != pltVar.a) {
            return false;
        }
        mb20 mb20Var = pltVar.b;
        mb20 mb20Var2 = this.b;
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
        int iHashCode = Long.hashCode(this.a) * 31;
        mb20 mb20Var = this.b;
        return iHashCode + (mb20Var == null ? 0 : mb20Var.hashCode());
    }

    public final String toString() {
        mb20 mb20Var = this.b;
        StringBuilder sbS = rr4.s(this.a, "NavigateToUserProfile(userRemoteId=", ", userUuid=", mb20Var == null ? "null" : z30.a(mb20Var));
        sbS.append(")");
        return sbS.toString();
    }
}
