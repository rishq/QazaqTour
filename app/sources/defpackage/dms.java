package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dms extends bl20 {
    public final hjf c;
    public final jjf d;
    public final cms e;
    public final cl20 f;
    public final eh4 g;

    public dms(hjf hjfVar, jjf jjfVar, cms cmsVar) {
        cmsVar.getClass();
        this.c = hjfVar;
        this.d = jjfVar;
        this.e = cmsVar;
        cl20 cl20Var = new cl20(this);
        this.f = cl20Var;
        this.g = j740.S(cl20Var.c);
    }

    public final boolean B6() {
        hjf hjfVar = this.c;
        if (((Boolean) hjfVar.a.getValue(hjfVar, hjf.b[0])).booleanValue()) {
            jjf jjfVar = this.d;
            v0s v0sVar = jjfVar.a;
            dgh[] dghVarArr = jjf.b;
            if (!((Boolean) v0sVar.getValue(jjfVar, dghVarArr[0])).booleanValue()) {
                this.f.b(new xi9(this.e.a));
                jjfVar.a.setValue(jjfVar, dghVarArr[0], Boolean.TRUE);
                return true;
            }
        }
        return false;
    }

    public final ycd C6() {
        return this.g;
    }
}
