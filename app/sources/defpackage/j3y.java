package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j3y implements t4o, a0b {
    public static final String k = tgj.f("SystemFgDispatcher");
    public final y830 b;
    public final iey c;
    public final Object d = new Object();
    public r830 e;
    public final LinkedHashMap f;
    public final HashMap g;
    public final HashMap h;
    public final p410 i;
    public SystemForegroundService j;

    public j3y(Context context) {
        y830 y830VarD = y830.d(context);
        this.b = y830VarD;
        this.c = y830VarD.d;
        this.e = null;
        this.f = new LinkedHashMap();
        this.h = new HashMap();
        this.g = new HashMap();
        this.i = new p410(y830VarD.j);
        y830VarD.f.a(this);
    }

    public static Intent b(Context context, r830 r830Var, cud cudVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", cudVar.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", cudVar.b);
        intent.putExtra("KEY_NOTIFICATION", cudVar.c);
        intent.putExtra("KEY_WORKSPEC_ID", r830Var.a);
        intent.putExtra("KEY_GENERATION", r830Var.b);
        return intent;
    }

    public static Intent c(Context context, r830 r830Var, cud cudVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", r830Var.a);
        intent.putExtra("KEY_GENERATION", r830Var.b);
        intent.putExtra("KEY_NOTIFICATION_ID", cudVar.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", cudVar.b);
        intent.putExtra("KEY_NOTIFICATION", cudVar.c);
        return intent;
    }

    public static Intent e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // defpackage.a0b
    public final void a(r830 r830Var, boolean z) {
        Map.Entry entry;
        synchronized (this.d) {
            try {
                m7h m7hVar = ((t930) this.g.remove(r830Var)) != null ? (m7h) this.h.remove(r830Var) : null;
                if (m7hVar != null) {
                    m7hVar.a(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        cud cudVar = (cud) this.f.remove(r830Var);
        byte b = 2;
        if (r830Var.equals(this.e)) {
            if (this.f.size() > 0) {
                Iterator it = this.f.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.e = (r830) entry.getKey();
                if (this.j != null) {
                    cud cudVar2 = (cud) entry.getValue();
                    SystemForegroundService systemForegroundService = this.j;
                    systemForegroundService.c.post(new cw7(systemForegroundService, cudVar2.a, cudVar2.c, cudVar2.b));
                    SystemForegroundService systemForegroundService2 = this.j;
                    systemForegroundService2.c.post(new xw3(systemForegroundService2, cudVar2.a, b));
                }
            } else {
                this.e = null;
            }
        }
        SystemForegroundService systemForegroundService3 = this.j;
        if (cudVar == null || systemForegroundService3 == null) {
            return;
        }
        tgj.d().a(k, "Removing Notification (id: " + cudVar.a + ", workSpecId: " + r830Var + ", notificationType: " + cudVar.b);
        systemForegroundService3.c.post(new xw3(systemForegroundService3, cudVar.a, b));
    }

    @Override // defpackage.t4o
    public final void d(t930 t930Var, l96 l96Var) {
        if (l96Var instanceof k96) {
            String str = t930Var.a;
            tgj.d().a(k, "Constraints unmet for WorkSpec " + str);
            r830 r830VarC = ghz.c(t930Var);
            y830 y830Var = this.b;
            iey ieyVar = y830Var.d;
            wbr wbrVar = y830Var.f;
            o4x o4xVar = new o4x(r830VarC);
            wbrVar.getClass();
            ieyVar.a(new bax(wbrVar, o4xVar, true, -512));
        }
    }

    public final void f(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        r830 r830Var = new r830(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        tgj tgjVarD = tgj.d();
        StringBuilder sbM = yjx.m(intExtra, "Notifying with (id:", ", workSpecId: ", stringExtra, ", notificationType :");
        sbM.append(intExtra2);
        sbM.append(")");
        tgjVarD.a(k, sbM.toString());
        if (notification == null || this.j == null) {
            return;
        }
        cud cudVar = new cud(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f;
        linkedHashMap.put(r830Var, cudVar);
        if (this.e == null) {
            this.e = r830Var;
            SystemForegroundService systemForegroundService = this.j;
            systemForegroundService.c.post(new cw7(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.j;
        systemForegroundService2.c.post(new hm1((Object) systemForegroundService2, intExtra, (Object) notification, (byte) 7));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((cud) ((Map.Entry) it.next()).getValue()).b;
        }
        cud cudVar2 = (cud) linkedHashMap.get(this.e);
        if (cudVar2 != null) {
            SystemForegroundService systemForegroundService3 = this.j;
            systemForegroundService3.c.post(new cw7(systemForegroundService3, cudVar2.a, cudVar2.c, i));
        }
    }

    public final void g() {
        this.j = null;
        synchronized (this.d) {
            try {
                Iterator it = this.h.values().iterator();
                while (it.hasNext()) {
                    ((m7h) it.next()).a(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.f.e(this);
    }
}
