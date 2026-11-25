package defpackage;

import com.alltrails.model.rpc.response.PageInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d220 {
    public final h220 a;
    public final PageInfo b;

    public d220(h220 h220Var, PageInfo pageInfo) {
        this.a = h220Var;
        this.b = pageInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d220) {
            d220 d220Var = (d220) obj;
            if (this.a == d220Var.a && Intrinsics.f(this.b, d220Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        PageInfo pageInfo = this.b;
        return iHashCode + (pageInfo == null ? 0 : pageInfo.hashCode());
    }

    public final String toString() {
        return "UserListItemWrapperResponse(userListItemWrapper=" + this.a + ", pageInfo=" + this.b + ")";
    }
}
