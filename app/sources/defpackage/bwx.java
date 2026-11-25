package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bwx implements cwx {
    public final fwx a;

    public bwx(fwx fwxVar) {
        fwxVar.getClass();
        this.a = fwxVar;
    }

    @Override // defpackage.cwx
    public final float a() {
        return 1.0f;
    }

    public final fwx b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bwx) && Intrinsics.f(this.a, ((bwx) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UpdateEngagementInfo(info=" + this.a + ")";
    }
}
