package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zaf {
    public final long a;
    public final yaf b;

    public zaf(long j, yaf yafVar) {
        yafVar.getClass();
        this.a = j;
        this.b = yafVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zaf)) {
            return false;
        }
        zaf zafVar = (zaf) obj;
        return this.a == zafVar.a && Intrinsics.f(this.b, zafVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "GuidePageAnalyticsContext(guideId=" + this.a + ", event=" + this.b + ")";
    }
}
