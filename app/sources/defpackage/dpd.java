package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dpd {
    private final List<uz5> received;

    public dpd(List<uz5> list) {
        this.received = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ dpd copy$default(dpd dpdVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dpdVar.received;
        }
        return dpdVar.copy(list);
    }

    public final List<uz5> component1() {
        return this.received;
    }

    public final dpd copy(List<uz5> list) {
        return new dpd(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dpd) && Intrinsics.f(this.received, ((dpd) obj).received);
    }

    public final List<uz5> getReceived() {
        return this.received;
    }

    public int hashCode() {
        List<uz5> list = this.received;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return yjx.j("FollowRequests(received=", ")", this.received);
    }
}
