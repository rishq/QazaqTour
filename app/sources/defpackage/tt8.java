package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tt8 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ut8 c;

    public /* synthetic */ tt8(ut8 ut8Var, byte b) {
        this.b = b;
        this.c = ut8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        boolean z = true;
        ut8 ut8Var = this.c;
        switch (b) {
            case 0:
                int i = ut8Var.c;
                bif bifVar = ut8Var.j;
                Context context = ut8Var.b;
                String str = ut8.p;
                a3y a3yVar = ut8Var.e;
                r830 r830Var = ut8Var.d;
                String str2 = r830Var.a;
                if (ut8Var.h >= 2) {
                    tgj.d().a(str, "Already stopped work for " + str2);
                    return;
                }
                ut8Var.h = (byte) 2;
                tgj.d().a(str, "Stopping work for WorkSpec " + str2);
                Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent.setAction("ACTION_STOP_WORK");
                p15.d(intent, r830Var);
                byte b2 = 6;
                bifVar.execute(new hm1(a3yVar, intent, i, b2));
                wbr wbrVar = a3yVar.e;
                String str3 = r830Var.a;
                synchronized (wbrVar.k) {
                    if (wbrVar.c(str3) == null) {
                        z = false;
                    }
                    break;
                }
                if (!z) {
                    tgj.d().a(str, "Processor does not have WorkSpec " + str2 + ". No need to reschedule");
                    return;
                }
                tgj.d().a(str, "WorkSpec " + str2 + " needs to be rescheduled");
                Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent2.setAction("ACTION_SCHEDULE_WORK");
                p15.d(intent2, r830Var);
                bifVar.execute(new hm1(a3yVar, intent2, i, b2));
                return;
            default:
                if (ut8Var.h != 0) {
                    tgj.d().a(ut8.p, "Already started work for " + ut8Var.d);
                    return;
                }
                ut8Var.h = (byte) 1;
                tgj.d().a(ut8.p, "onAllConstraintsMet for " + ut8Var.d);
                if (!ut8Var.e.e.h(ut8Var.m, null)) {
                    ut8Var.a();
                    return;
                }
                ba30 ba30Var = ut8Var.e.d;
                r830 r830Var2 = ut8Var.d;
                synchronized (ba30Var.d) {
                    tgj.d().a(ba30.e, "Starting timer for " + r830Var2);
                    ba30Var.a(r830Var2);
                    aa30 aa30Var = new aa30(ba30Var, r830Var2);
                    ba30Var.b.put(r830Var2, aa30Var);
                    ba30Var.c.put(r830Var2, ut8Var);
                    ((Handler) ba30Var.a.c).postDelayed(aa30Var, 600000L);
                    break;
                }
                return;
        }
    }
}
