package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y36 {
    private final l36 contactBook;
    private final l36 facebook;

    public y36(l36 l36Var, l36 l36Var2) {
        this.contactBook = l36Var;
        this.facebook = l36Var2;
    }

    public static /* synthetic */ y36 copy$default(y36 y36Var, l36 l36Var, l36 l36Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            l36Var = y36Var.contactBook;
        }
        if ((i & 2) != 0) {
            l36Var2 = y36Var.facebook;
        }
        return y36Var.copy(l36Var, l36Var2);
    }

    public final l36 component1() {
        return this.contactBook;
    }

    public final l36 component2() {
        return this.facebook;
    }

    public final y36 copy(l36 l36Var, l36 l36Var2) {
        return new y36(l36Var, l36Var2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y36)) {
            return false;
        }
        y36 y36Var = (y36) obj;
        return Intrinsics.f(this.contactBook, y36Var.contactBook) && Intrinsics.f(this.facebook, y36Var.facebook);
    }

    public final l36 getContactBook() {
        return this.contactBook;
    }

    public final l36 getFacebook() {
        return this.facebook;
    }

    public int hashCode() {
        l36 l36Var = this.contactBook;
        int iHashCode = (l36Var == null ? 0 : l36Var.hashCode()) * 31;
        l36 l36Var2 = this.facebook;
        return iHashCode + (l36Var2 != null ? l36Var2.hashCode() : 0);
    }

    public String toString() {
        return "ConnectionsIntegrationsResult(contactBook=" + this.contactBook + ", facebook=" + this.facebook + ")";
    }
}
