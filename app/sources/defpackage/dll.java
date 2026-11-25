package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dll implements ell {
    public final bll a;

    public dll(bll bllVar) {
        this.a = bllVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dll) && Intrinsics.f(this.a, ((dll) obj).a);
    }

    @Override // defpackage.ell
    public final bll getResponse() {
        return this.a;
    }

    public final int hashCode() {
        bll bllVar = this.a;
        if (bllVar == null) {
            return 0;
        }
        return bllVar.hashCode();
    }

    public final String toString() {
        return "WithinParkProximity(response=" + this.a + ")";
    }
}
