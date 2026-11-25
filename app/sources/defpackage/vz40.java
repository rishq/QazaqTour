package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vz40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;

    public /* synthetic */ vz40(wl60 wl60Var, wl60 wl60Var2, wl60 wl60Var3, rl60 rl60Var, byte b) {
        this.a = b;
        this.b = wl60Var;
        this.c = wl60Var2;
        this.d = wl60Var3;
        this.e = rl60Var;
    }

    public ak50 a() {
        return new ak50((dl50) this.b.g(), ((q050) this.c).a(), ((iu40) this.d).a(), (lp40) this.e.g(), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0234  */
    /* JADX WARN: Code duplicated, block: B:42:0x0251  */
    /* JADX WARN: Code duplicated, block: B:43:0x025c  */
    @Override // defpackage.wl60
    public final Object g() {
        lpi lpiVarB;
        byte b = this.a;
        wl60 wl60Var = this.e;
        wl60 wl60Var2 = this.d;
        wl60 wl60Var3 = this.c;
        wl60 wl60Var4 = this.b;
        switch (b) {
            case 0:
                return new uz40((vl8) wl60Var4.g(), (wz40) wl60Var3.g(), ((q050) wl60Var2).a(), (String) wl60Var.g());
            case 1:
                final x340 x340Var = (x340) wl60Var4.g();
                final Context contextA = ((iu40) wl60Var3).a();
                dq50 dq50VarA = ((q050) wl60Var2).a();
                long jLongValue = ((Long) wl60Var.g()).longValue();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                qa40 qa40Var = xa40.F2;
                qb40 qb40Var = qb40.d;
                int iIntValue = ((Integer) qb40Var.c.a(qa40Var)).intValue();
                if (iIntValue != -1) {
                    if (Integer.toString(iIntValue).equals(p2j.P(p2j.Q(dq50VarA.d)))) {
                        g470.A.getClass();
                        if (System.currentTimeMillis() - jLongValue < ((Integer) qb40Var.c.a(xa40.H2)).intValue()) {
                            final byte b2 = 0;
                            lpiVarB = pp40Var.b(new Callable() { // from class: tc50
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    byte b3 = b2;
                                    Context context = contextA;
                                    x340 x340Var2 = x340Var;
                                    switch (b3) {
                                        case 0:
                                            return x340Var2.b.c(context);
                                        default:
                                            return x340Var2.b.b(context);
                                    }
                                }
                            });
                        } else {
                            final byte b3 = 1;
                            lpiVarB = pp40Var.b(new Callable() { // from class: tc50
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    byte b4 = b3;
                                    Context context = contextA;
                                    x340 x340Var2 = x340Var;
                                    switch (b4) {
                                        case 0:
                                            return x340Var2.b.c(context);
                                        default:
                                            return x340Var2.b.b(context);
                                    }
                                }
                            });
                        }
                    } else {
                        final byte b4 = 1;
                        lpiVarB = pp40Var.b(new Callable() { // from class: tc50
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                byte b5 = b4;
                                Context context = contextA;
                                x340 x340Var2 = x340Var;
                                switch (b5) {
                                    case 0:
                                        return x340Var2.b.c(context);
                                    default:
                                        return x340Var2.b.b(context);
                                }
                            }
                        });
                    }
                } else {
                    g470.A.getClass();
                    if (System.currentTimeMillis() - jLongValue < ((Integer) qb40Var.c.a(xa40.H2)).intValue()) {
                        final byte b5 = 0;
                        lpiVarB = pp40Var.b(new Callable() { // from class: tc50
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                byte b6 = b5;
                                Context context = contextA;
                                x340 x340Var2 = x340Var;
                                switch (b6) {
                                    case 0:
                                        return x340Var2.b.c(context);
                                    default:
                                        return x340Var2.b.b(context);
                                }
                            }
                        });
                    } else {
                        final byte b6 = 1;
                        lpiVarB = pp40Var.b(new Callable() { // from class: tc50
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                byte b7 = b6;
                                Context context = contextA;
                                x340 x340Var2 = x340Var;
                                switch (b7) {
                                    case 0:
                                        return x340Var2.b.c(context);
                                    default:
                                        return x340Var2.b.b(context);
                                }
                            }
                        });
                    }
                }
                av50.b(lpiVarB);
                return lpiVarB;
            case 2:
                return a();
            case 3:
                ck50 ck50VarG = ((qk50) wl60Var4).g();
                dl50 dl50Var = (dl50) wl60Var3.g();
                List list = (List) wl60Var2.g();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) wl60Var.g();
                if (list.contains("10")) {
                    return new xl50(dl50Var, ((Integer) qb40.d.c.a(xa40.Mb)).intValue(), scheduledExecutorService);
                }
                return new xl50(ck50VarG, ((Integer) qb40.d.c.a(xa40.Mb)).intValue(), scheduledExecutorService);
            case 4:
                ck50 ck50VarG2 = ((wk50) wl60Var4).g();
                dl50 dl50Var2 = (dl50) wl60Var3.g();
                List list2 = (List) wl60Var2.g();
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) wl60Var.g();
                if (list2.contains("54")) {
                    return new xl50(dl50Var2, ((Integer) qb40.d.c.a(xa40.Vb)).intValue(), scheduledExecutorService2);
                }
                return new xl50(ck50VarG2, ((Integer) qb40.d.c.a(xa40.Vb)).intValue(), scheduledExecutorService2);
            case 5:
                mk50 mk50VarG = ((zk50) wl60Var4).g();
                dl50 dl50Var3 = (dl50) wl60Var3.g();
                List list3 = (List) wl60Var2.g();
                ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) wl60Var.g();
                if (list3.contains("13")) {
                    return new xl50(dl50Var3, ((Integer) qb40.d.c.a(xa40.Ub)).intValue(), scheduledExecutorService3);
                }
                return new xl50(mk50VarG, ((Integer) qb40.d.c.a(xa40.Ub)).intValue(), scheduledExecutorService3);
            case 6:
                ck50 ck50VarG3 = ((sl50) wl60Var4).g();
                dl50 dl50Var4 = (dl50) wl60Var3.g();
                List list4 = (List) wl60Var2.g();
                ScheduledExecutorService scheduledExecutorService4 = (ScheduledExecutorService) wl60Var.g();
                if (list4.contains("60")) {
                    return new xl50(dl50Var4, ((Integer) qb40.d.c.a(xa40.tc)).intValue(), scheduledExecutorService4);
                }
                return new xl50(ck50VarG3, ((Integer) qb40.d.c.a(xa40.tc)).intValue(), scheduledExecutorService4);
            case 7:
                ak50 ak50VarG = ((lm50) wl60Var4).g();
                dl50 dl50Var5 = (dl50) wl60Var3.g();
                List list5 = (List) wl60Var2.g();
                ScheduledExecutorService scheduledExecutorService5 = (ScheduledExecutorService) wl60Var.g();
                if (list5.contains("35")) {
                    return new xl50(dl50Var5, ((Integer) qb40.d.c.a(xa40.Jb)).intValue(), scheduledExecutorService5);
                }
                return new xl50(ak50VarG, ((Integer) qb40.d.c.a(xa40.Jb)).intValue(), scheduledExecutorService5);
            default:
                mk50 mk50VarG2 = ((wm50) wl60Var4).g();
                dl50 dl50Var6 = (dl50) wl60Var3.g();
                List list6 = (List) wl60Var2.g();
                ScheduledExecutorService scheduledExecutorService6 = (ScheduledExecutorService) wl60Var.g();
                if (list6.contains("39")) {
                    return new xl50(dl50Var6, ((Integer) qb40.d.c.a(xa40.Gb)).intValue(), scheduledExecutorService6);
                }
                return new xl50(mk50VarG2, ((Integer) qb40.d.c.a(xa40.Gb)).intValue(), scheduledExecutorService6);
        }
    }
}
