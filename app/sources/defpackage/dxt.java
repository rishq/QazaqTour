package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dxt implements jxt {
    public final cpy a;

    public dxt(cpy cpyVar) {
        this.a = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dxt) && Intrinsics.f(this.a, ((dxt) obj).a);
    }

    public final int hashCode() {
        cpy cpyVar = this.a;
        if (cpyVar == null) {
            return 0;
        }
        return cpyVar.hashCode();
    }

    public final String toString() {
        return sh5.q("Building(caption=", this.a, ")");
    }
}
