package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f8h {
    public final yqa a;
    public final List b;

    public f8h(yqa yqaVar, List list) {
        list.getClass();
        this.a = yqaVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8h)) {
            return false;
        }
        f8h f8hVar = (f8h) obj;
        return this.a.equals(f8hVar.a) && Intrinsics.f(this.b, f8hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "JoinModelParkStampsWithActivities(parkStamp=" + this.a + ", activityMapIds=" + this.b + ")";
    }
}
