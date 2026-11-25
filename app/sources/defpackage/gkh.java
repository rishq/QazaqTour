package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gkh {
    public final ceh a;

    public gkh(ceh cehVar) {
        cehVar.getClass();
        this.a = cehVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gkh) {
            return Intrinsics.f(this.a, ((gkh) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return vbh.E(this.a).getName();
    }
}
