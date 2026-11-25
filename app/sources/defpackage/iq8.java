package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iq8 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ iq8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                kq8 kq8Var = (kq8) obj4;
                qv2 qv2Var = (qv2) obj3;
                String str = qv2Var.a;
                cr00 cr00Var = (cr00) obj2;
                ys2 ys2Var = (ys2) obj;
                kq8Var.getClass();
                Logger logger = kq8.f;
                try {
                    rq00 rq00VarA = kq8Var.c.a(str);
                    if (rq00VarA == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        cr00Var.a(new IllegalArgumentException(str2));
                    } else {
                        kq8Var.e.g(new v90(kq8Var, qv2Var, ((rb4) rq00VarA).a(ys2Var), (byte) 6));
                        cr00Var.a(null);
                    }
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    cr00Var.a(e);
                    return;
                }
                break;
            default:
                List list = (List) obj4;
                r830 r830Var = (r830) obj3;
                kt5 kt5Var = (kt5) obj2;
                WorkDatabase workDatabase = (WorkDatabase) obj;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((rvu) it.next()).b(r830Var.a);
                }
                bwu.b(kt5Var, workDatabase, list);
                break;
        }
    }
}
