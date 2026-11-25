package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bhb {
    public final q3c a;
    public final uad b;
    public final tfb c;
    public final vhb d;
    public final xak e;
    public final iek f;
    public final hz0 g;
    public final acb h;
    public final acb i;
    public final acb j;
    public final acb k;

    static {
        int i = vhb.d;
        int i2 = uad.t;
    }

    public bhb(q3c q3cVar, uad uadVar, tfb tfbVar, vhb vhbVar, xak xakVar, iek iekVar, hz0 hz0Var, acb acbVar, acb acbVar2, acb acbVar3, acb acbVar4) {
        q3cVar.getClass();
        uadVar.getClass();
        tfbVar.getClass();
        vhbVar.getClass();
        xakVar.getClass();
        iekVar.getClass();
        hz0Var.getClass();
        this.a = q3cVar;
        this.b = uadVar;
        this.c = tfbVar;
        this.d = vhbVar;
        this.e = xakVar;
        this.f = iekVar;
        this.g = hz0Var;
        this.h = acbVar;
        this.i = acbVar2;
        this.j = acbVar3;
        this.k = acbVar4;
    }

    public final sie a() {
        fek fekVar = (fek) this.f.a.getValue();
        int i = fekVar.a;
        eek eekVar = fekVar.b;
        eek eekVar2 = new eek(eekVar.a + i, eekVar.b + i, eekVar.c + i, eekVar.d + i);
        tfb tfbVar = this.c;
        rie rieVarA = tfbVar.a(eekVar2);
        if (rieVarA == null) {
            return null;
        }
        qt8 qt8Var = ((mek) tfbVar.a.c.a.getValue()).a.d;
        return new sie(rieVarA, qt8Var != null ? qt8Var.a : 0.0d);
    }
}
