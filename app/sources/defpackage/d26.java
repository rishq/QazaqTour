package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d26 {
    private final uz5 connection;
    private final boolean isLoading;

    public d26(uz5 uz5Var, boolean z) {
        uz5Var.getClass();
        this.connection = uz5Var;
        this.isLoading = z;
    }

    public static /* synthetic */ d26 copy$default(d26 d26Var, uz5 uz5Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            uz5Var = d26Var.connection;
        }
        if ((i & 2) != 0) {
            z = d26Var.isLoading;
        }
        return d26Var.copy(uz5Var, z);
    }

    public final uz5 component1() {
        return this.connection;
    }

    public final boolean component2() {
        return this.isLoading;
    }

    public final d26 copy(uz5 uz5Var, boolean z) {
        uz5Var.getClass();
        return new d26(uz5Var, z);
    }

    public final d26 copyWithUpdate(f36 f36Var) {
        f36Var.getClass();
        if (f36Var != null) {
            if (f36Var instanceof f36.c) {
                return new d26(((f36.c) f36Var).getConnection(), false);
            }
            if (f36Var instanceof f36.b) {
                return copy$default(this, null, true, 1, null);
            }
            if (f36Var instanceof f36.a) {
                return copy$default(this, null, false, 1, null);
            }
        }
        k530.a();
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d26)) {
            return false;
        }
        d26 d26Var = (d26) obj;
        return Intrinsics.f(this.connection, d26Var.connection) && this.isLoading == d26Var.isLoading;
    }

    public final uz5 getConnection() {
        return this.connection;
    }

    public final long getUserRemoteId() {
        return this.connection.getUser().getRemoteId();
    }

    public int hashCode() {
        return Boolean.hashCode(this.isLoading) + (this.connection.hashCode() * 31);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "ConnectionLoad(connection=" + this.connection + ", isLoading=" + this.isLoading + ")";
    }
}
