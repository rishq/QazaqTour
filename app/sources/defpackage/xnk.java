package defpackage;

import android.os.SystemClock;
import ch.qos.logback.classic.Level;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xnk extends v63 {
    public final s9 l;
    public final hyx m;
    public final p920 n;
    public final xyx o;
    public final yza p;
    public final xp30 q;
    public final i1y r;

    public xnk(s9 s9Var, hyx hyxVar, p920 p920Var, xyx xyxVar, gzx gzxVar, ofy ofyVar, fzx fzxVar, yza yzaVar, xp30 xp30Var) {
        super(ofyVar, fzxVar);
        this.l = s9Var;
        this.m = hyxVar;
        this.n = p920Var;
        this.o = xyxVar;
        this.p = yzaVar;
        this.q = xp30Var;
        this.r = i1y.ME;
    }

    public static void E(lvw lvwVar, long j, boolean z, boolean z2) {
        lvwVar.d.l(vzd.c, String.format(Locale.US, "Syncing user to server: %d - isMetric %s - displaySpeed %s", Arrays.copyOf(new Object[]{Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)}, 3)), new LinkedHashMap(), new LinkedHashSet());
    }

    public final kl8 D(h0x h0xVar) {
        l1y l1yVar = m1y.S0;
        g4y g4yVar = (g4y) this.q.b;
        ((duy) g4yVar).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        l1yVar.getClass();
        g4yVar.getClass();
        long j = l1y.b;
        g4yVar.getClass();
        kl8 kl8Var = new kl8();
        kl8Var.b = jElapsedRealtime;
        kl8Var.c = j;
        kl8Var.d = g4yVar;
        kl8Var.e = h0xVar;
        return kl8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(lvw lvwVar, kl8 kl8Var, yk6 yk6Var) {
        rnk rnkVar;
        byte b;
        if (yk6Var instanceof rnk) {
            rnkVar = (rnk) yk6Var;
            int i = rnkVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rnkVar.j = i - Level.ALL_INT;
            } else {
                rnkVar = new rnk(this, yk6Var);
            }
        } else {
            rnkVar = new rnk(this, yk6Var);
        }
        Object objH = rnkVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = rnkVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objH);
                lvwVar.getClass();
                lvwVar.d.a("NoFile-MeSyncTaskSuspending", "performSyncObservable", new LinkedHashMap(), new LinkedHashSet());
                v();
                rnkVar.j = 1;
                objH = H(lvwVar, kl8Var, rnkVar);
                if (objH == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objH);
            }
            r1y r1yVar = (r1y) objH;
            if (r1yVar == null) {
                b = -1;
            } else if (r1yVar instanceof p1y) {
                b = 0;
            } else {
                b = r1yVar instanceof q1y ? (byte) 1 : (byte) -2;
            }
            if (b == 0) {
                w();
            } else {
                if (b != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                y("Sync task yielded");
                laz lazVar = this.k;
                if (lazVar != null) {
                    lazVar.i();
                }
                this.k = null;
            }
            return (r1y) objH;
        } catch (CancellationException e) {
            y("Sync task cancelled");
            laz lazVar2 = this.k;
            if (lazVar2 != null) {
                lazVar2.i();
            }
            this.k = null;
            throw e;
        } catch (Exception e2) {
            A(e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00a6: MOVE (r1 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:167), block:B:32:0x00a5 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [lvw] */
    /* JADX WARN: Type inference failed for: r11v7 */
    public final Object G(lvw lvwVar, yk6 yk6Var) throws Throwable {
        snk snkVar;
        Throwable th;
        String str;
        String str2;
        ?? r11;
        Exception exc;
        lvw lvwVar2;
        lvw lvwVar3;
        if (yk6Var instanceof snk) {
            snkVar = (snk) yk6Var;
            int i = snkVar.n;
            if ((i & Level.ALL_INT) != 0) {
                snkVar.n = i - Level.ALL_INT;
            } else {
                snkVar = new snk(this, yk6Var);
            }
        } else {
            snkVar = new snk(this, yk6Var);
        }
        Object obj = snkVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = snkVar.n;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("sync_server_to_device", lvwVar.c);
                lvw lvwVar4 = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("sync_server_to_device", lvwVar.a.o(), eazVar, ruwVar);
                lvwVar4.d.a("NoFile-MeSyncTaskSuspending", "syncServerToDevice", new LinkedHashMap(), new LinkedHashSet());
                try {
                    de5 de5VarC = this.n.c();
                    snkVar.h = lvwVar;
                    snkVar.i = "sync_server_to_device";
                    snkVar.j = lvwVar4;
                    snkVar.k = lvwVar4;
                    snkVar.n = 1;
                    if (p45.m(de5VarC, snkVar) == vo6Var) {
                        return vo6Var;
                    }
                    str2 = "sync_server_to_device";
                    lvwVar3 = lvwVar4;
                    Unit unit = Unit.a;
                    phd.l(str2, str2, lvwVar.a.o(), lvwVar.b, lvwVar3.c);
                    return Unit.a;
                } catch (Exception e) {
                    exc = e;
                    lvwVar2 = lvwVar4;
                    lvwVar2.getClass();
                    lvwVar2.d.e("NoFile-MeSyncTaskSuspending", "syncServerToDevice Failed", exc, new LinkedHashMap(), new LinkedHashSet());
                    throw exc;
                }
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvw lvwVar5 = snkVar.k;
            lvw lvwVar6 = snkVar.j;
            str2 = snkVar.i;
            lvw lvwVar7 = snkVar.h;
            try {
                hzg.W(obj);
                lvwVar3 = lvwVar6;
                lvwVar = lvwVar7;
                try {
                    Unit unit2 = Unit.a;
                    phd.l(str2, str2, lvwVar.a.o(), lvwVar.b, lvwVar3.c);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    r11 = lvwVar3;
                }
            } catch (Exception e2) {
                exc = e2;
                lvwVar2 = lvwVar5;
                lvwVar2.getClass();
                lvwVar2.d.e("NoFile-MeSyncTaskSuspending", "syncServerToDevice Failed", exc, new LinkedHashMap(), new LinkedHashSet());
                throw exc;
            } catch (Throwable th3) {
                th = th3;
                r11 = lvwVar6;
                lvwVar = lvwVar7;
            }
        } catch (Throwable th4) {
            th = th4;
            str2 = str;
            r11 = obj;
        }
        phd.l(str2, str2, lvwVar.a.o(), lvwVar.b, r11.c);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(lvw lvwVar, m1y m1yVar, yk6 yk6Var) {
        tnk tnkVar;
        m1y m1yVar2;
        if (yk6Var instanceof tnk) {
            tnkVar = (tnk) yk6Var;
            int i = tnkVar.l;
            if ((i & Level.ALL_INT) != 0) {
                tnkVar.l = i - Level.ALL_INT;
            } else {
                tnkVar = new tnk(this, yk6Var);
            }
        } else {
            tnkVar = new tnk(this, yk6Var);
        }
        Object obj = tnkVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = tnkVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            tnkVar.h = lvwVar;
            tnkVar.i = m1yVar;
            tnkVar.l = 1;
            if (I(lvwVar, tnkVar) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            m1yVar = tnkVar.i;
            lvwVar = tnkVar.h;
            hzg.W(obj);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m1yVar2 = tnkVar.i;
            hzg.W(obj);
        }
        m1yVar2.getClass();
        return p1y.a;
        m1yVar.getClass();
        if (m1yVar.isExhausted()) {
            q1y q1yVar = new q1y();
            lvwVar.getClass();
            lvwVar.d.a("NoFile-MeSyncTaskSuspending", "budget exhausted, yielding", new LinkedHashMap(), new LinkedHashSet());
            return q1yVar;
        }
        tnkVar.h = null;
        tnkVar.i = m1yVar;
        tnkVar.l = 2;
        if (G(lvwVar, tnkVar) != obj2) {
            m1yVar2 = m1yVar;
            m1yVar2.getClass();
            return p1y.a;
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object I(lvw lvwVar, yk6 yk6Var) throws Throwable {
        unk unkVar;
        String str;
        lvw lvwVar2;
        lvw lvwVar3 = lvwVar;
        if (yk6Var instanceof unk) {
            unkVar = (unk) yk6Var;
            int i = unkVar.m;
            if ((i & Level.ALL_INT) != 0) {
                unkVar.m = i - Level.ALL_INT;
            } else {
                unkVar = new unk(this, yk6Var);
            }
        } else {
            unkVar = new unk(this, yk6Var);
        }
        Object obj = unkVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = unkVar.m;
        wq10 wq10Var = null;
        if (i2 == 0) {
            hzg.W(obj);
            ofy ofyVar = lvwVar3.a;
            eaz eazVar = lvwVar3.b;
            str = "sync_device_to_server";
            ruw ruwVar = new ruw("sync_device_to_server", lvwVar3.c);
            lvw lvwVar4 = new lvw(ofyVar, eazVar, ruwVar);
            kvw kvwVar = lvwVar4.d;
            phd.r("sync_device_to_server", lvwVar3.a.o(), eazVar, ruwVar);
            try {
                kvwVar.a("NoFile-MeSyncTaskSuspending", "syncDeviceToServer", new LinkedHashMap(), new LinkedHashSet());
                try {
                    wq10Var = (wq10) this.n.a().d();
                } catch (NoSuchElementException unused) {
                } catch (Exception e) {
                    kvwVar.e("NoFile-MeSyncTaskSuspending", "Unable to retrieve users for sync", e, new LinkedHashMap(), new LinkedHashSet());
                }
                if (wq10Var == null) {
                    kvwVar.l("NoFile-MeSyncTaskSuspending", "No user marked for sync", new LinkedHashMap(), new LinkedHashSet());
                } else {
                    E(lvwVar4, wq10Var.getRemoteId(), wq10Var.isMetric(), this.o.a.a());
                    unkVar.h = lvwVar3;
                    unkVar.i = "sync_device_to_server";
                    unkVar.j = lvwVar4;
                    unkVar.m = 1;
                    if (J(lvwVar4, wq10Var, unkVar) == obj2) {
                        return obj2;
                    }
                }
                lvwVar2 = lvwVar4;
                Unit unit = Unit.a;
                phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                lvwVar2 = lvwVar4;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar2 = unkVar.j;
            String str2 = unkVar.i;
            lvw lvwVar5 = unkVar.h;
            try {
                hzg.W(obj);
                str = str2;
                lvwVar3 = lvwVar5;
                try {
                    Unit unit2 = Unit.a;
                    phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                str = str2;
                lvwVar3 = lvwVar5;
            }
        }
        phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J(lvw lvwVar, wq10 wq10Var, yk6 yk6Var) throws Throwable {
        vnk vnkVar;
        String str;
        Throwable th;
        lvw lvwVar2;
        if (yk6Var instanceof vnk) {
            vnkVar = (vnk) yk6Var;
            int i = vnkVar.m;
            if ((i & Level.ALL_INT) != 0) {
                vnkVar.m = i - Level.ALL_INT;
            } else {
                vnkVar = new vnk(this, yk6Var);
            }
        } else {
            vnkVar = new vnk(this, yk6Var);
        }
        Object obj = vnkVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vnkVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            ofy ofyVar = lvwVar.a;
            eaz eazVar = lvwVar.b;
            str = "update_profile_on_server";
            ruw ruwVar = new ruw("update_profile_on_server", lvwVar.c);
            lvw lvwVar3 = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("update_profile_on_server", lvwVar.a.o(), eazVar, ruwVar);
            try {
                pi9 pi9Var = pi9.a;
                yn8 yn8Var = yn8.b;
                wnk wnkVar = new wnk(wq10Var, this, lvwVar3, null);
                vnkVar.h = lvwVar;
                vnkVar.i = "update_profile_on_server";
                vnkVar.j = lvwVar3;
                vnkVar.m = 1;
                if (ln1.K0(yn8Var, wnkVar, vnkVar) == vo6Var) {
                    return vo6Var;
                }
                lvwVar2 = lvwVar3;
                Unit unit = Unit.a;
                phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                lvwVar2 = lvwVar3;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar2 = vnkVar.j;
            String str2 = vnkVar.i;
            lvw lvwVar4 = vnkVar.h;
            try {
                hzg.W(obj);
                str = str2;
                lvwVar = lvwVar4;
                try {
                    Unit unit2 = Unit.a;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return Unit.a;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                str = str2;
                lvwVar = lvwVar4;
            }
        }
        phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
        throw th;
    }

    @Override // defpackage.v63
    public final i1y x() {
        return this.r;
    }

    @Override // defpackage.v63
    public final qgn z(laz lazVar) {
        tfj.k(lazVar.d, vzd.c, "Started from observable instead of worker", null, null, null, 28);
        return new vf3(new vgk((byte) 7), (byte) 2);
    }
}
