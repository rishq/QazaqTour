package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l8s implements m8s {
    public final k03 a;
    public final cpy b;
    public final ris c = ris.Small;

    public l8s(k03 k03Var, cpy cpyVar) {
        this.a = k03Var;
        this.b = cpyVar;
    }

    @Override // defpackage.m8s
    public final cpy a() {
        return this.b;
    }

    @Override // defpackage.m8s
    public final ris b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l8s)) {
            return false;
        }
        l8s l8sVar = (l8s) obj;
        return this.a.equals(l8sVar.a) && Intrinsics.f(this.b, l8sVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cpy cpyVar = this.b;
        return iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "Turn(key=" + this.a + ", textToSpeak=" + this.b + ")";
    }
}
