package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jrx implements mrx {
    public final fqx a;
    public final lp20 b;

    public jrx(fqx fqxVar, lp20 lp20Var) {
        this.a = fqxVar;
        this.b = lp20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jrx)) {
            return false;
        }
        jrx jrxVar = (jrx) obj;
        return Intrinsics.f(this.a, jrxVar.a) && Intrinsics.f(this.b, jrxVar.b);
    }

    @Override // defpackage.mrx
    public final String getKey() {
        return "logbook_and_stamps";
    }

    public final int hashCode() {
        fqx fqxVar = this.a;
        int iHashCode = (fqxVar == null ? 0 : fqxVar.hashCode()) * 31;
        lp20 lp20Var = this.b;
        return iHashCode + (lp20Var != null ? lp20Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogbookAndStamps(logbook=" + this.a + ", stamps=" + this.b + ")";
    }
}
