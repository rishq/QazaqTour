package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class adr implements bdr {
    public static final int $stable = dmc.$stable;
    private final dmc loadedPage;

    public adr(dmc dmcVar) {
        dmcVar.getClass();
        this.loadedPage = dmcVar;
    }

    public static /* synthetic */ adr copy$default(adr adrVar, dmc dmcVar, int i, Object obj) {
        if ((i & 1) != 0) {
            dmcVar = adrVar.loadedPage;
        }
        return adrVar.copy(dmcVar);
    }

    public final dmc component1() {
        return this.loadedPage;
    }

    public final adr copy(dmc dmcVar) {
        dmcVar.getClass();
        return new adr(dmcVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof adr) && Intrinsics.f(this.loadedPage, ((adr) obj).loadedPage);
    }

    public final dmc getLoadedPage() {
        return this.loadedPage;
    }

    public int hashCode() {
        return this.loadedPage.hashCode();
    }

    public String toString() {
        return "Success(loadedPage=" + this.loadedPage + ")";
    }
}
