package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z6e {
    public final k6e a;
    public final ajh b;
    public double c;
    public double d;
    public x3j e;
    public int f;
    public l6e g;
    public final xgj h;
    public final j3a i;

    public z6e(k6e k6eVar) {
        this.a = k6eVar;
        vcj vcjVar = vcj.Smoother;
        vcjVar.getClass();
        xgj xgjVar = scj.b;
        this.h = (xgjVar == null ? xgj.c : xgjVar).c(vcjVar.getTag());
        this.i = k6eVar.b != null ? new j3a((byte) 0) : null;
        this.b = new ajh(new zih(bjh.Velocity, k6eVar.a));
    }

    public final j8j a() {
        bjh bjhVar = bjh.Position;
        bjhVar.getClass();
        ajh ajhVar = this.b;
        bjh bjhVar2 = ajhVar.a.a;
        if (bjhVar.compareTo(bjhVar2) > 0) {
            k530.l("KinematicKalmanFilter.statePredictionForOrder: requested order is greater than configured order");
            return null;
        }
        boolean z = ajhVar.c;
        tgh tghVar = ajhVar.b;
        kd20 kd20Var = z ? tghVar.d : tghVar.c;
        kd20 kd20Var2 = new kd20(3);
        for (int i = 0; i < 3; i++) {
            kd20Var2.q(i, Double.valueOf(kd20Var.l(bjhVar.getValue() + (bjhVar2.variableCount() * i))));
        }
        id20 id20VarC0 = szi.c0(kd20Var2);
        x3j x3jVar = this.e;
        if (x3jVar != null) {
            id20VarC0 = x3jVar.b(id20VarC0);
        }
        j8j.Companion.getClass();
        return i8j.a(id20VarC0);
    }
}
