package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zd30 {
    public final toy a;
    public final cpy b;

    public zd30(toy toyVar, apy apyVar) {
        this.a = toyVar;
        this.b = apyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd30)) {
            return false;
        }
        zd30 zd30Var = (zd30) obj;
        return this.a.equals(zd30Var.a) && Intrinsics.f(this.b, zd30Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        cpy cpyVar = this.b;
        return iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "Stat(stat=" + this.a + ", description=" + this.b + ")";
    }
}
