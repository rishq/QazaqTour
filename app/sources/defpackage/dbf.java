package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dbf {
    public final Long a;
    public final String b;
    public final String c;
    public final mb20 d;

    public dbf(Long l, String str, String str2, mb20 mb20Var) {
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = mb20Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dbf)) {
            return false;
        }
        dbf dbfVar = (dbf) obj;
        if (!Intrinsics.f(this.a, dbfVar.a) || !Intrinsics.f(this.b, dbfVar.b) || !Intrinsics.f(this.c, dbfVar.c)) {
            return false;
        }
        mb20 mb20Var = dbfVar.d;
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
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        mb20 mb20Var = this.d;
        return iHashCode3 + (mb20Var != null ? mb20Var.hashCode() : 0);
    }

    public final String toString() {
        mb20 mb20Var = this.d;
        return rr4.r(hza.g("User(id=", this.a, ", firstName=", this.b, ", lastName="), this.c, ", uuid=", mb20Var == null ? "null" : z30.a(mb20Var), ")");
    }
}
