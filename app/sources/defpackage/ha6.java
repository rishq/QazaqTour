package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ha6 {
    private final List<uz5> connections;
    private final wq10 user;

    public ha6(wq10 wq10Var, List<uz5> list) {
        wq10Var.getClass();
        list.getClass();
        this.user = wq10Var;
        this.connections = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ha6 copy$default(ha6 ha6Var, wq10 wq10Var, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            wq10Var = ha6Var.user;
        }
        if ((i & 2) != 0) {
            list = ha6Var.connections;
        }
        return ha6Var.copy(wq10Var, list);
    }

    public final wq10 component1() {
        return this.user;
    }

    public final List<uz5> component2() {
        return this.connections;
    }

    public final ha6 copy(wq10 wq10Var, List<uz5> list) {
        wq10Var.getClass();
        list.getClass();
        return new ha6(wq10Var, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha6)) {
            return false;
        }
        ha6 ha6Var = (ha6) obj;
        return Intrinsics.f(this.user, ha6Var.user) && Intrinsics.f(this.connections, ha6Var.connections);
    }

    public final List<uz5> getConnections() {
        return this.connections;
    }

    public final wq10 getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.connections.hashCode() + (this.user.hashCode() * 31);
    }

    public String toString() {
        return "ContactSuggestions(user=" + this.user + ", connections=" + this.connections + ")";
    }
}
