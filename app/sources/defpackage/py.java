package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class py implements qy {
    public final tfg b;
    public final cpy c;

    public py(tfg tfgVar, cpy cpyVar) {
        this.b = tfgVar;
        this.c = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py)) {
            return false;
        }
        py pyVar = (py) obj;
        return this.b.equals(pyVar.b) && Intrinsics.f(this.c, pyVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.b.hashCode() * 31;
        cpy cpyVar = this.c;
        return iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "Ready(alertSections=" + this.b + ", updatedDateTime=" + this.c + ")";
    }
}
