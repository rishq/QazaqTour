package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lsif;", "Lw7l;", "Lvif;", "zoomable_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class sif extends w7l {
    public final rf30 c;
    public final wif d;

    public sif(rf30 rf30Var, wif wifVar) {
        wifVar.getClass();
        this.c = rf30Var;
        this.d = wifVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sif)) {
            return false;
        }
        sif sifVar = (sif) obj;
        return this.c.equals(sifVar.c) && Intrinsics.f(this.d, sifVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new vif(this.c, this.d);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "hardwareShortcuts";
        logVar.c.c(this.d, "spec");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        vif vifVar = (vif) n7lVar;
        vifVar.getClass();
        vifVar.p = this.c;
        wif wifVar = this.d;
        wifVar.getClass();
        vifVar.q = wifVar;
    }

    public final String toString() {
        return "HardwareShortcutsElement(state=" + this.c + ", spec=" + this.d + ")";
    }
}
