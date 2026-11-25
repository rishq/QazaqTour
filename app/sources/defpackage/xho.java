package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xho extends yho {
    public final List a;
    public final qlo b;

    public xho(List list, qlo qloVar) {
        list.getClass();
        qloVar.getClass();
        this.a = list;
        this.b = qloVar;
    }

    @Override // defpackage.yho
    public final qlo a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xho)) {
            return false;
        }
        xho xhoVar = (xho) obj;
        return Intrinsics.f(this.a, xhoVar.a) && this.b == xhoVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ValueLegendViewState(values=" + this.a + ", overlayType=" + this.b + ")";
    }
}
