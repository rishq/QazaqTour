package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fan {
    private final List<String> notificationIds;

    public fan(List<String> list) {
        list.getClass();
        this.notificationIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ fan copy$default(fan fanVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fanVar.notificationIds;
        }
        return fanVar.copy(list);
    }

    public final List<String> component1() {
        return this.notificationIds;
    }

    public final fan copy(List<String> list) {
        list.getClass();
        return new fan(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fan) && Intrinsics.f(this.notificationIds, ((fan) obj).notificationIds);
    }

    public final List<String> getNotificationIds() {
        return this.notificationIds;
    }

    public int hashCode() {
        return this.notificationIds.hashCode();
    }

    public String toString() {
        return yjx.j("NotificationReadRequest(notificationIds=", ")", this.notificationIds);
    }
}
