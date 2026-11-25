package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lsv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qsv c;

    public /* synthetic */ lsv(qsv qsvVar, byte b) {
        this.b = b;
        this.c = qsvVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        dtv dtvVar;
        Boolean bool;
        byte b = this.b;
        boolean z = false;
        qsv qsvVar = this.c;
        switch (b) {
            case 0:
                lbr lbrVar = qsvVar.u;
                lbrVar.getClass();
                return Boolean.valueOf(lbrVar == lbr.FOREGROUND);
            case 1:
                lbr lbrVar2 = qsvVar.u;
                lbrVar2.getClass();
                return Boolean.valueOf(lbrVar2 == lbr.BACKGROUND);
            case 2:
                f620 f620VarE = qsvVar.e();
                return Integer.valueOf(f620VarE != null ? (int) f620VarE.b() : 1);
            case 3:
                return Boolean.valueOf(qsvVar.u != lbr.BACKGROUND);
            default:
                xs5 xs5Var = qsvVar.d;
                cr4 cr4Var = qsvVar.c;
                f620 f620VarE2 = qsvVar.e();
                Long lValueOf = f620VarE2 != null ? Long.valueOf(f620VarE2.g()) : null;
                Long l = qsvVar.w;
                xs5Var.getClass();
                zs5 zs5Var = (zs5) xs5Var;
                mys mysVar = (mys) zs5Var.p.b;
                if (((mysVar == null || (dtvVar = mysVar.g) == null || (bool = dtvVar.a) == null) ? false : bool.booleanValue()) || lValueOf == null) {
                    z = true;
                } else if (l != null) {
                    long jD = cr4Var.d() - l.longValue();
                    zs5Var.p.getClass();
                    if (jD < 5000) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
