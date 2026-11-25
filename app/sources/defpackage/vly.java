package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vly {
    public static final fzq d = new fzq(new etu(26), new ftu(24), 19);
    public final vf1 a;
    public final long b;
    public final tny c;

    public vly(vf1 vf1Var, long j, tny tnyVar) {
        tny tnyVar2;
        this.a = vf1Var;
        this.b = uny.c(vf1Var.c.length(), j);
        if (tnyVar != null) {
            tnyVar2 = new tny(uny.c(vf1Var.c.length(), tnyVar.a));
        } else {
            tnyVar2 = null;
        }
        this.c = tnyVar2;
    }

    public static vly a(vly vlyVar, vf1 vf1Var, long j, int i) {
        if ((i & 1) != 0) {
            vf1Var = vlyVar.a;
        }
        if ((i & 2) != 0) {
            j = vlyVar.b;
        }
        tny tnyVar = (i & 4) != 0 ? vlyVar.c : null;
        vlyVar.getClass();
        return new vly(vf1Var, j, tnyVar);
    }

    public static vly b(vly vlyVar, String str, long j, int i) {
        if ((i & 2) != 0) {
            j = vlyVar.b;
        }
        tny tnyVar = vlyVar.c;
        vlyVar.getClass();
        return new vly(new vf1(str), j, tnyVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vly)) {
            return false;
        }
        vly vlyVar = (vly) obj;
        return tny.b(this.b, vlyVar.b) && Intrinsics.f(this.c, vlyVar.c) && Intrinsics.f(this.a, vlyVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = tny.c;
        int iB = u.b(iHashCode, 31, this.b);
        tny tnyVar = this.c;
        return iB + (tnyVar != null ? Long.hashCode(tnyVar.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) tny.h(this.b)) + ", composition=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public vly(int i, long j, String str) {
        this(new vf1((i & 1) != 0 ? "" : str), (i & 2) != 0 ? tny.b : j, (tny) null);
    }
}
