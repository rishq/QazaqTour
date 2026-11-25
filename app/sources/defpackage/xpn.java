package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xpn extends aqn {
    public final cpn a;

    public xpn(cpn cpnVar) {
        this.a = cpnVar;
    }

    @Override // defpackage.aqn
    public final cpn a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xpn) && Intrinsics.f(this.a, ((xpn) obj).a);
    }

    public final int hashCode() {
        cpn cpnVar = this.a;
        if (cpnVar == null) {
            return 0;
        }
        return cpnVar.hashCode();
    }

    public final String toString() {
        return "LogbookItems(logbookTopBar=" + this.a + ")";
    }
}
