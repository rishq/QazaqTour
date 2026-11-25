package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jny {
    public final nvw a;
    public final nvw b;
    public final nvw c;
    public final nvw d;

    public jny(nvw nvwVar, nvw nvwVar2, nvw nvwVar3, nvw nvwVar4) {
        this.a = nvwVar;
        this.b = nvwVar2;
        this.c = nvwVar3;
        this.d = nvwVar4;
    }

    public final nvw a() {
        return this.b;
    }

    public final nvw b() {
        return this.c;
    }

    public final nvw c() {
        return this.d;
    }

    public final nvw d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof jny)) {
            return false;
        }
        jny jnyVar = (jny) obj;
        return Intrinsics.f(this.a, jnyVar.a) && Intrinsics.f(this.b, jnyVar.b) && Intrinsics.f(this.c, jnyVar.c) && Intrinsics.f(this.d, jnyVar.d);
    }

    public final int hashCode() {
        nvw nvwVar = this.a;
        int iHashCode = (nvwVar != null ? nvwVar.hashCode() : 0) * 31;
        nvw nvwVar2 = this.b;
        int iHashCode2 = (iHashCode + (nvwVar2 != null ? nvwVar2.hashCode() : 0)) * 31;
        nvw nvwVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (nvwVar3 != null ? nvwVar3.hashCode() : 0)) * 31;
        nvw nvwVar4 = this.d;
        return iHashCode3 + (nvwVar4 != null ? nvwVar4.hashCode() : 0);
    }
}
