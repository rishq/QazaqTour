package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class im {
    public static final im c = new im(y9a.b, null);
    public final List a;
    public final al b;

    public im(List list, al alVar) {
        list.getClass();
        this.a = list;
        this.b = alVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof im)) {
            return false;
        }
        im imVar = (im) obj;
        return Intrinsics.f(this.a, imVar.a) && this.b == imVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        al alVar = this.b;
        return iHashCode + (alVar == null ? 0 : alVar.hashCode());
    }

    public final String toString() {
        return "ActivityTabsUiState(tabIds=" + this.a + ", selectedTabId=" + this.b + ")";
    }
}
