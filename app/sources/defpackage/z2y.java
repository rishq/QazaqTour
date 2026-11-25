package defpackage;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z2y implements Runnable {
    public final /* synthetic */ byte b;
    public final a3y c;

    public /* synthetic */ z2y(a3y a3yVar, byte b) {
        this.b = b;
        this.c = a3yVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:6:0x001b, B:8:0x001f, B:10:0x0044, B:13:0x004a, B:14:0x0051, B:15:0x0052, B:16:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0070, B:27:0x007a, B:29:0x0087, B:37:0x0099, B:33:0x008d, B:34:0x008e, B:36:0x0096, B:41:0x009d, B:24:0x0071, B:25:0x0077, B:17:0x005d, B:18:0x0063), top: B:68:0x001b, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:6:0x001b, B:8:0x001f, B:10:0x0044, B:13:0x004a, B:14:0x0051, B:15:0x0052, B:16:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0070, B:27:0x007a, B:29:0x0087, B:37:0x0099, B:33:0x008d, B:34:0x008e, B:36:0x0096, B:41:0x009d, B:24:0x0071, B:25:0x0077, B:17:0x005d, B:18:0x0063), top: B:68:0x001b, inners: #3, #4 }] */
    @Override // java.lang.Runnable
    public final void run() {
        bif bifVar;
        z2y z2yVar;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        switch (this.b) {
            case 0:
                synchronized (this.c.h) {
                    a3y a3yVar = this.c;
                    a3yVar.i = (Intent) a3yVar.h.get(0);
                    break;
                }
                Intent intent = this.c.i;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.c.i.getIntExtra("KEY_START_ID", 0);
                    tgj tgjVarD = tgj.d();
                    String str = a3y.l;
                    tgjVarD.a(str, "Processing command " + this.c.i + ", " + intExtra);
                    PowerManager.WakeLock wakeLockA = nq20.a(this.c.b, action + " (" + intExtra + ")");
                    byte b = 1;
                    try {
                        tgj.d().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.acquire();
                        a3y a3yVar2 = this.c;
                        a3yVar2.g.b(a3yVar2.i, intExtra, a3yVar2);
                        tgj.d().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.release();
                        a3y a3yVar3 = this.c;
                        bifVar = ((i930) a3yVar3.c).d;
                        z2yVar = new z2y(a3yVar3, b);
                    } catch (Throwable th) {
                        try {
                            tgj tgjVarD2 = tgj.d();
                            String str2 = a3y.l;
                            tgjVarD2.c(str2, "Unexpected error in onHandleIntent", th);
                            tgj.d().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            a3y a3yVar4 = this.c;
                            bifVar = ((i930) a3yVar4.c).d;
                            z2yVar = new z2y(a3yVar4, b);
                        } catch (Throwable th2) {
                            tgj.d().a(a3y.l, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            a3y a3yVar5 = this.c;
                            ((i930) a3yVar5.c).d.execute(new z2y(a3yVar5, b));
                            throw th2;
                        }
                    }
                    bifVar.execute(z2yVar);
                    return;
                }
                return;
            default:
                a3y a3yVar6 = this.c;
                tgj tgjVarD3 = tgj.d();
                String str3 = a3y.l;
                tgjVarD3.a(str3, "Checking if commands are complete.");
                a3y.c();
                synchronized (a3yVar6.h) {
                    try {
                        if (a3yVar6.i != null) {
                            tgj.d().a(str3, "Removing command " + a3yVar6.i);
                            if (!((Intent) a3yVar6.h.remove(0)).equals(a3yVar6.i)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            a3yVar6.i = null;
                        }
                        imv imvVar = ((i930) a3yVar6.c).a;
                        p15 p15Var = a3yVar6.g;
                        synchronized (p15Var.d) {
                            zIsEmpty = p15Var.c.isEmpty();
                            break;
                        }
                        if (zIsEmpty && a3yVar6.h.isEmpty()) {
                            synchronized (imvVar.f) {
                                zIsEmpty2 = imvVar.d.isEmpty();
                                break;
                            }
                            if (zIsEmpty2) {
                                tgj.d().a(str3, "No more commands & intents.");
                                SystemAlarmService systemAlarmService = a3yVar6.j;
                                if (systemAlarmService != null) {
                                    systemAlarmService.a();
                                }
                            } else if (!a3yVar6.h.isEmpty()) {
                                a3yVar6.d();
                            }
                        } else if (!a3yVar6.h.isEmpty()) {
                            a3yVar6.d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
