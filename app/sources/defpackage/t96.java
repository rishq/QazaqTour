package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t96 {
    private final List<String> uris;
    private final ts10 userData;

    public t96(List<String> list, ts10 ts10Var) {
        list.getClass();
        ts10Var.getClass();
        this.uris = list;
        this.userData = ts10Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ t96 copy$default(t96 t96Var, List list, ts10 ts10Var, int i, Object obj) {
        if ((i & 1) != 0) {
            list = t96Var.uris;
        }
        if ((i & 2) != 0) {
            ts10Var = t96Var.userData;
        }
        return t96Var.copy(list, ts10Var);
    }

    public final List<String> component1() {
        return this.uris;
    }

    public final ts10 component2() {
        return this.userData;
    }

    public final t96 copy(List<String> list, ts10 ts10Var) {
        list.getClass();
        ts10Var.getClass();
        return new t96(list, ts10Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t96)) {
            return false;
        }
        t96 t96Var = (t96) obj;
        return Intrinsics.f(this.uris, t96Var.uris) && Intrinsics.f(this.userData, t96Var.userData);
    }

    public final List<String> getUris() {
        return this.uris;
    }

    public final ts10 getUserData() {
        return this.userData;
    }

    public int hashCode() {
        return this.userData.hashCode() + (this.uris.hashCode() * 31);
    }

    public String toString() {
        return "ContactBookEntry(uris=" + this.uris + ", userData=" + this.userData + ")";
    }
}
