package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bbc implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bbc(float f, Object obj, byte b) {
        this.b = b;
        this.c = f;
        this.d = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((j39) obj).getClass();
                return new mug(((long) gmk.b(((Number) ((hb1) obj2).e()).floatValue() * f)) << 32);
            case 1:
                pm9 pm9Var = (pm9) obj2;
                dnj dnjVar = (dnj) obj;
                p2j p2jVar = dnjVar.e;
                if (p2jVar != null) {
                    if (p2jVar instanceof cnj) {
                        boolean z = f == 1.0f;
                        i1r i1rVar = ((cnj) p2jVar).c;
                        i1rVar.getClass();
                        return dnj.c(dnjVar, false, z, false, new cnj(i1rVar, f), pm9Var, 5);
                    }
                    if (p2jVar instanceof bnj) {
                        return dnj.c(dnjVar, false, f == 1.0f, false, null, pm9Var, 13);
                    }
                }
                k530.a();
                return null;
            case 2:
                Function1 function1 = (Function1) obj2;
                qc1 qc1Var = (qc1) obj;
                return new ei6(((ei6) function1.invoke(qc1Var)).a, ((ei6) function1.invoke(qc1Var)).b, f, null);
            case 3:
                Function0 function0 = (Function0) obj2;
                if (((Float) obj).floatValue() > f) {
                    function0.invoke();
                }
                return Unit.a;
            default:
                pp00 pp00Var = (pp00) obj2;
                long jLongValue = ((Long) obj).longValue();
                boolean zI = pp00Var.i();
                jqw jqwVar = pp00Var.g;
                if (!zI) {
                    if (jqwVar.g() == Long.MIN_VALUE) {
                        jqwVar.h(jLongValue);
                        ((nqw) ((uhl) pp00Var.a.c)).setValue(Boolean.TRUE);
                    }
                    long jG = jLongValue - jqwVar.g();
                    if (f != 0.0f) {
                        jG = gmk.c(jG / ((double) f));
                    }
                    pp00Var.p(jG);
                    pp00Var.j(jG, f == 0.0f);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ bbc(Object obj, float f, byte b) {
        this.b = b;
        this.d = obj;
        this.c = f;
    }
}
