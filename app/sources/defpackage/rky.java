package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rky implements y3e {
    public final /* synthetic */ mr8 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ lgl e;

    public rky(mr8 mr8Var, boolean z, boolean z2, lgl lglVar) {
        this.b = mr8Var;
        this.c = z;
        this.d = z2;
        this.e = lglVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j;
        rng rngVar = (rng) obj;
        ((Number) obj3).intValue();
        wce wceVar = (wce) ((rk5) obj2);
        wceVar.F0(1423138213);
        boolean z = rngVar == rng.UnfocusedEmpty ? false : this.d;
        wceVar.F0(727091888);
        uhl uhlVarT = jq6.t(this.e, wceVar, 0);
        mr8 mr8Var = this.b;
        if (!this.c) {
            j = mr8Var.r;
        } else if (z) {
            j = mr8Var.s;
        } else {
            j = ((Boolean) uhlVarT.getValue()).booleanValue() ? mr8Var.p : mr8Var.q;
        }
        uhl uhlVarN0 = al6.N0(new vz4(j), wceVar);
        wceVar.C();
        vz4 vz4Var = (vz4) uhlVarN0.getValue();
        long j2 = vz4Var.a;
        wceVar.C();
        return vz4Var;
    }
}
