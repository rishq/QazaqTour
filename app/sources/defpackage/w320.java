package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w320 {
    private final long _id;
    private final List<p4l> listItems;
    private final long listRemoteId;

    public w320(long j, long j2, List<p4l> list) {
        list.getClass();
        this.listRemoteId = j;
        this._id = j2;
        this.listItems = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ w320 copy$default(w320 w320Var, long j, long j2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = w320Var.listRemoteId;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = w320Var._id;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            list = w320Var.listItems;
        }
        return w320Var.copy(j3, j4, list);
    }

    public final long component1() {
        return this.listRemoteId;
    }

    public final long component2() {
        return this._id;
    }

    public final List<p4l> component3() {
        return this.listItems;
    }

    public final w320 copy(long j, long j2, List<p4l> list) {
        list.getClass();
        return new w320(j, j2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w320)) {
            return false;
        }
        w320 w320Var = (w320) obj;
        return this.listRemoteId == w320Var.listRemoteId && this._id == w320Var._id && Intrinsics.f(this.listItems, w320Var.listItems);
    }

    public final List<p4l> getListItems() {
        return this.listItems;
    }

    public final long getListRemoteId() {
        return this.listRemoteId;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        return this.listItems.hashCode() + u.b(Long.hashCode(this.listRemoteId) * 31, 31, this._id);
    }

    public String toString() {
        long j = this.listRemoteId;
        long j2 = this._id;
        List<p4l> list = this.listItems;
        StringBuilder sbP = fbu.p(j, "UserListsAndItemsEntity(listRemoteId=", ", _id=");
        sbP.append(j2);
        sbP.append(", listItems=");
        sbP.append(list);
        sbP.append(")");
        return sbP.toString();
    }
}
