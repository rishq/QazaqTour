package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p15 implements a0b {
    public static final String g = tgj.f("CommandHandler");
    public final Context b;
    public final HashMap c = new HashMap();
    public final Object d = new Object();
    public final zgx e;
    public final s39 f;

    public p15(Context context, zgx zgxVar, s39 s39Var) {
        this.b = context;
        this.e = zgxVar;
        this.f = s39Var;
    }

    public static r830 c(Intent intent) {
        return new r830(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, r830 r830Var) {
        intent.putExtra("KEY_WORKSPEC_ID", r830Var.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", r830Var.b);
    }

    @Override // defpackage.a0b
    public final void a(r830 r830Var, boolean z) {
        synchronized (this.d) {
            try {
                ut8 ut8Var = (ut8) this.c.remove(r830Var);
                this.f.K(r830Var);
                if (ut8Var != null) {
                    ut8Var.c(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Intent intent, int i, a3y a3yVar) {
        List<o4x> listL;
        String action = intent.getAction();
        byte b = 6;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            tgj.d().a(g, "Handling constraints changed " + intent);
            Context context = this.b;
            d96 d96Var = new d96(context, this.e, i, a3yVar);
            ArrayList<t930> arrayListI = a3yVar.f.c.E().i();
            String str = b86.a;
            Iterator it = arrayListI.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (it.hasNext()) {
                a96 a96Var = ((t930) it.next()).j;
                z |= a96Var.d;
                z2 |= a96Var.b;
                z3 |= a96Var.e;
                z4 |= a96Var.a != l0n.NOT_REQUIRED;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList<t930> arrayList = new ArrayList(arrayListI.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (t930 t930Var : arrayListI) {
                if (jCurrentTimeMillis >= t930Var.a() && (!t930Var.b() || d96Var.b.a(t930Var))) {
                    arrayList.add(t930Var);
                }
            }
            for (t930 t930Var2 : arrayList) {
                String str3 = t930Var2.a;
                r830 r830VarC = ghz.c(t930Var2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, r830VarC);
                tgj.d().a(d96.c, "Creating a delay_met command for workSpec with id (" + str3 + ")");
                ((i930) a3yVar.c).d.execute(new hm1(a3yVar, intent3, d96Var.a, b));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            tgj.d().a(g, "Handling reschedule " + intent + ", " + i);
            a3yVar.f.g();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            tgj.d().b(g, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.b;
            r830 r830VarC2 = c(intent);
            tgj tgjVarD = tgj.d();
            String str4 = g;
            tgjVarD.a(str4, "Handling schedule work for " + r830VarC2);
            WorkDatabase workDatabase = a3yVar.f.c;
            workDatabase.c();
            try {
                t930 t930VarM = workDatabase.E().m(r830VarC2.a);
                if (t930VarM == null) {
                    tgj.d().g(str4, "Skipping scheduling " + r830VarC2 + " because it's no longer in the DB");
                    return;
                }
                if (t930VarM.b.isFinished()) {
                    tgj.d().g(str4, "Skipping scheduling " + r830VarC2 + "because it is finished.");
                    return;
                }
                long jA = t930VarM.a();
                if (t930VarM.b()) {
                    tgj.d().a(str4, "Opportunistically setting an alarm for " + r830VarC2 + "at " + jA);
                    cx.b(context2, workDatabase, r830VarC2, jA);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((i930) a3yVar.c).d.execute(new hm1(a3yVar, intent4, i, b));
                } else {
                    tgj.d().a(str4, "Setting up Alarms for " + r830VarC2 + "at " + jA);
                    cx.b(context2, workDatabase, r830VarC2, jA);
                }
                workDatabase.x();
                return;
            } finally {
                workDatabase.t();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.d) {
                try {
                    r830 r830VarC3 = c(intent);
                    tgj tgjVarD2 = tgj.d();
                    String str5 = g;
                    tgjVarD2.a(str5, "Handing delay met for " + r830VarC3);
                    if (this.c.containsKey(r830VarC3)) {
                        tgj.d().a(str5, "WorkSpec " + r830VarC3 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        ut8 ut8Var = new ut8(this.b, i, a3yVar, this.f.R(r830VarC3));
                        this.c.put(r830VarC3, ut8Var);
                        ut8Var.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                tgj.d().g(g, "Ignoring intent " + intent);
                return;
            }
            r830 r830VarC4 = c(intent);
            boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            tgj.d().a(g, "Handling onExecutionCompleted " + intent + ", " + i);
            a(r830VarC4, z5);
            return;
        }
        s39 s39Var = this.f;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i2 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            o4x o4xVarK = s39Var.K(new r830(string, i2));
            listL = arrayList2;
            if (o4xVarK != null) {
                arrayList2.add(o4xVarK);
                listL = arrayList2;
            }
        } else {
            listL = s39Var.L(string);
        }
        for (o4x o4xVar : listL) {
            tgj.d().a(g, "Handing stopWork work for " + string);
            s39 s39Var2 = a3yVar.k;
            s39Var2.getClass();
            o4xVar.getClass();
            s39Var2.P(o4xVar, -512);
            r830 r830Var = o4xVar.a;
            Context context3 = this.b;
            WorkDatabase workDatabase2 = a3yVar.f.c;
            String str6 = cx.a;
            q3y q3yVarB = workDatabase2.B();
            o3y o3yVarC = q3yVarB.C(r830Var);
            if (o3yVarC != null) {
                cx.a(context3, r830Var, o3yVarC.c);
                tgj.d().a(cx.a, "Removing SystemIdInfo for workSpecId (" + r830Var + ")");
                String str7 = r830Var.a;
                int i3 = r830Var.b;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) q3yVarB.b;
                workDatabase_Impl.b();
                p3y p3yVar = (p3y) q3yVarB.d;
                y0e y0eVarB = p3yVar.b();
                if (str7 == null) {
                    y0eVarB.t(1);
                } else {
                    y0eVarB.r0(1, str7);
                }
                y0eVarB.p(2, i3);
                workDatabase_Impl.c();
                try {
                    y0eVarB.c();
                    workDatabase_Impl.x();
                    workDatabase_Impl.t();
                    p3yVar.p(y0eVarB);
                } catch (Throwable th2) {
                    workDatabase_Impl.t();
                    p3yVar.p(y0eVarB);
                    throw th2;
                }
            }
            a3yVar.a(r830Var, false);
        }
    }
}
