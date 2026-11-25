package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rv5 {
    private final e56 contacts;
    private final dpd followRequests;
    private final List<uz5> suggestions;
    private final wq10 user;

    public rv5(wq10 wq10Var, List<uz5> list, dpd dpdVar, e56 e56Var) {
        wq10Var.getClass();
        this.user = wq10Var;
        this.suggestions = list;
        this.followRequests = dpdVar;
        this.contacts = e56Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ rv5 copy$default(rv5 rv5Var, wq10 wq10Var, List list, dpd dpdVar, e56 e56Var, int i, Object obj) {
        if ((i & 1) != 0) {
            wq10Var = rv5Var.user;
        }
        if ((i & 2) != 0) {
            list = rv5Var.suggestions;
        }
        if ((i & 4) != 0) {
            dpdVar = rv5Var.followRequests;
        }
        if ((i & 8) != 0) {
            e56Var = rv5Var.contacts;
        }
        return rv5Var.copy(wq10Var, list, dpdVar, e56Var);
    }

    public final wq10 component1() {
        return this.user;
    }

    public final List<uz5> component2() {
        return this.suggestions;
    }

    public final dpd component3() {
        return this.followRequests;
    }

    public final e56 component4() {
        return this.contacts;
    }

    public final rv5 copy(wq10 wq10Var, List<uz5> list, dpd dpdVar, e56 e56Var) {
        wq10Var.getClass();
        return new rv5(wq10Var, list, dpdVar, e56Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rv5)) {
            return false;
        }
        rv5 rv5Var = (rv5) obj;
        return Intrinsics.f(this.user, rv5Var.user) && Intrinsics.f(this.suggestions, rv5Var.suggestions) && Intrinsics.f(this.followRequests, rv5Var.followRequests) && Intrinsics.f(this.contacts, rv5Var.contacts);
    }

    public final e56 getContacts() {
        return this.contacts;
    }

    public final dpd getFollowRequests() {
        return this.followRequests;
    }

    public final List<uz5> getSuggestions() {
        return this.suggestions;
    }

    public final wq10 getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = this.user.hashCode() * 31;
        List<uz5> list = this.suggestions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        dpd dpdVar = this.followRequests;
        int iHashCode3 = (iHashCode2 + (dpdVar == null ? 0 : dpdVar.hashCode())) * 31;
        e56 e56Var = this.contacts;
        return iHashCode3 + (e56Var != null ? e56Var.hashCode() : 0);
    }

    public String toString() {
        return "ConnectModel(user=" + this.user + ", suggestions=" + this.suggestions + ", followRequests=" + this.followRequests + ", contacts=" + this.contacts + ")";
    }
}
