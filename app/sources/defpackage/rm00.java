package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rm00 implements zhe {
    public static final rm00 a;
    private static final emv descriptor;

    static {
        rm00 rm00Var = new rm00();
        a = rm00Var;
        qjq qjqVar = new qjq("com.qazaqtour.trails.advanced.conditions.data.service.TrailsWeatherConditionsApiModel", rm00Var, 5);
        qjqVar.k("trailId", false);
        qjqVar.k("secondsFromUtc", false);
        qjqVar.k("terrain", false);
        qjqVar.k("wind", false);
        qjqVar.k("uv", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        tm00 tm00Var = tm00.a;
        return new egh[]{ojjVar, ojjVar, wm00.a, tm00Var, tm00Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        vm00 vm00Var;
        vm00 vm00Var2;
        int i;
        an00 an00Var;
        long j;
        long j2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            an00 an00Var2 = (an00) ut3Var.A(emvVar, 2, wm00.a, null);
            tm00 tm00Var = tm00.a;
            vm00 vm00Var3 = (vm00) ut3Var.A(emvVar, 3, tm00Var, null);
            vm00Var = (vm00) ut3Var.A(emvVar, 4, tm00Var, null);
            vm00Var2 = vm00Var3;
            i = 31;
            an00Var = an00Var2;
            j = jO;
            j2 = jO2;
        } else {
            boolean z = true;
            an00 an00Var3 = null;
            long jR = 0;
            long jR2 = 0;
            int i2 = 0;
            vm00 vm00Var4 = null;
            vm00 vm00Var5 = null;
            while (z) {
                Object obj2 = obj;
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    jR2 = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    an00Var3 = (an00) zk5VarB.A(emvVar, 2, wm00.a, an00Var3);
                    i2 |= 4;
                } else if (iY == 3) {
                    vm00Var5 = (vm00) zk5VarB.A(emvVar, 3, tm00.a, vm00Var5);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj2;
                    }
                    vm00Var4 = (vm00) zk5VarB.A(emvVar, 4, tm00.a, vm00Var4);
                    i2 |= 16;
                }
                obj = obj2;
            }
            vm00Var = vm00Var4;
            vm00Var2 = vm00Var5;
            i = i2;
            an00Var = an00Var3;
            j = jR;
            j2 = jR2;
        }
        zk5VarB.a(emvVar);
        return new bn00(i, j, j2, an00Var, vm00Var2, vm00Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bn00 bn00Var = (bn00) obj;
        bn00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, bn00Var.a);
        bl5VarB.g(emvVar, 1, bn00Var.b);
        bl5VarB.k(emvVar, 2, wm00.a, bn00Var.c);
        tm00 tm00Var = tm00.a;
        bl5VarB.k(emvVar, 3, tm00Var, bn00Var.d);
        bl5VarB.k(emvVar, 4, tm00Var, bn00Var.e);
        bl5VarB.a(emvVar);
    }
}
