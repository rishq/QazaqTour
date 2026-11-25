package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class mld implements ovv, i4e {
    public final /* synthetic */ old b;

    public mld(old oldVar) {
        this.b = oldVar;
    }

    @Override // defpackage.ovv
    public final long a() {
        old oldVar = this.b;
        return oldVar.p ? oldVar.f : oldVar.e;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ovv) && (obj instanceof i4e)) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(0, this.b, old.class, "currentThresholdMs", "currentThresholdMs()J", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
