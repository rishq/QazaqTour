package defpackage;

import com.alltrails.alltrails.StartActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qo4 implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qo4(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) throws Exception {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((po4) obj2).invoke(obj);
                break;
            case 1:
                ((po4) obj2).invoke(obj);
                break;
            case 2:
                ((vz) obj2).invoke(obj);
                break;
            case 3:
                ((weu) obj2).invoke(obj);
                break;
            case 4:
                ((weu) obj2).invoke(obj);
                break;
            case 5:
                int i = StartActivity.K1;
                ((f3v) obj2).invoke(obj);
                break;
            case 6:
                a4y a4yVar = (a4y) obj2;
                List list = (List) obj;
                list.getClass();
                jpi jpiVar = a4yVar.b;
                y.e(a4yVar.toString(), "handleBatchNotification - " + list.size());
                if (list.isEmpty() && (a4yVar.h.s() instanceof uc5) && !a4yVar.i) {
                    y.e(a4yVar.toString(), "handleBatchNotification - halted");
                } else {
                    byte b2 = 0;
                    a4yVar.i = false;
                    jpiVar.getClass();
                    int i2 = 0;
                    int i3 = 1;
                    Class<a4y> cls = a4y.class;
                    yd5 yd5VarH0 = cn1.h0(ln1.S(ddw.n(new rew(new xoi(jpiVar, b2), b2), new rew(new xoi(jpiVar, (byte) 1), b2), hct.q)), new m79(i3, a4yVar, cls, "handleError", "handleError(Ljava/lang/Throwable;)V", i2, (byte) 8), new m79(i3, a4yVar, cls, "handleListContents", "handleListContents(Lkotlin/Pair;)V", i2, (byte) 7));
                    al5 al5Var = a4yVar.f;
                    al5Var.getClass();
                    al5Var.a(yd5VarH0);
                }
                break;
            default:
                ia30 ia30Var = (ia30) obj2;
                List list2 = (List) obj;
                nyq nyqVar = ia30Var.c;
                r96 r96Var = ia30Var.e;
                r96 r96Var2 = ia30Var.d;
                if (r96Var2 != null && list2 != null && !list2.isEmpty()) {
                    try {
                        r96Var2.accept(ia30Var.a);
                    } catch (Exception e) {
                        y.b("WorkerMonitor", "Error during change detection", e);
                    }
                }
                if (r96Var != null) {
                    if (nyqVar == null) {
                        try {
                            r96Var.accept(list2);
                        } catch (Exception e2) {
                            y.b("WorkerMonitor", "Error during change emission", e2);
                        }
                        break;
                    } else {
                        List list3 = (List) qgn.t(list2).q(nyqVar).I().d();
                        if (list3 != null && !list3.isEmpty()) {
                            try {
                                r96Var.accept(list3);
                            } catch (Exception e3) {
                                y.b("WorkerMonitor", "Error during change selection", e3);
                                return;
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }
}
