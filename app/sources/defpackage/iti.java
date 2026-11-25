package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iti {
    public static final int $stable = 8;
    private final jri liveShare;
    private final lvi missedData;

    public iti(jri jriVar, lvi lviVar) {
        this.liveShare = jriVar;
        this.missedData = lviVar;
    }

    public final jri a() {
        return this.liveShare;
    }

    public final lvi b() {
        return this.missedData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iti)) {
            return false;
        }
        iti itiVar = (iti) obj;
        return Intrinsics.f(this.liveShare, itiVar.liveShare) && Intrinsics.f(this.missedData, itiVar.missedData);
    }

    public final int hashCode() {
        return this.missedData.hashCode() + (this.liveShare.hashCode() * 31);
    }

    public final String toString() {
        return "LiveShareMissedData(liveShare=" + this.liveShare + ", missedData=" + this.missedData + ")";
    }
}
