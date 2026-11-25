package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i7m {
    public final gpv a;
    public final yza b;
    public final dc8 c;
    public final ofy d;
    public final io6 e;
    public final caz f;

    public i7m(gpv gpvVar, yza yzaVar, dc8 dc8Var, ofy ofyVar, io6 io6Var) {
        gpvVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = gpvVar;
        this.b = yzaVar;
        this.c = dc8Var;
        this.d = ofyVar;
        this.e = io6Var;
        daz dazVar = eaz.V0;
        Set setA0 = w52.a0(new nfy[]{s2l.u, w2l.t, gjk.s});
        dazVar.getClass();
        setA0.getClass();
        this.f = new caz("android_navigator_climbs_download", setA0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, yk6 yk6Var) throws Exception {
        f7m f7mVar;
        ofy ofyVar;
        caz cazVar;
        laz lazVar;
        if (yk6Var instanceof f7m) {
            f7mVar = (f7m) yk6Var;
            int i = f7mVar.m;
            if ((i & Level.ALL_INT) != 0) {
                f7mVar.m = i - Level.ALL_INT;
            } else {
                f7mVar = new f7m(this, yk6Var);
            }
        } else {
            f7mVar = new f7m(this, yk6Var);
        }
        Object obj = f7mVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f7mVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            ofy ofyVar2 = this.d;
            caz cazVar2 = this.f;
            ofyVar2.f(cazVar2);
            try {
                laz lazVar2 = new laz(ofyVar2, cazVar2);
                lazVar2.b("Downloading climbs");
                io6 io6Var = this.e;
                fu fuVar = new fu(list, this, lazVar2, (Continuation) null);
                f7mVar.h = ofyVar2;
                f7mVar.i = cazVar2;
                f7mVar.j = lazVar2;
                f7mVar.m = 1;
                if (ln1.K0(io6Var, fuVar, f7mVar) == vo6Var) {
                    return vo6Var;
                }
                ofyVar = ofyVar2;
                cazVar = cazVar2;
                lazVar = lazVar2;
            } catch (Exception e) {
                e = e;
                ofyVar = ofyVar2;
                cazVar = cazVar2;
                ofyVar.e(cazVar);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lazVar = f7mVar.j;
            cazVar = f7mVar.i;
            ofyVar = f7mVar.h;
            try {
                hzg.W(obj);
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(cazVar);
                throw e;
            }
        }
        lazVar.getClass();
        ofyVar.c(cazVar);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(laz lazVar, List list, yk6 yk6Var) throws Throwable {
        g7m g7mVar;
        lvw lvwVar;
        String str;
        Object obj;
        lvw lvwVar2;
        String str2;
        Throwable th;
        laz lazVar2 = lazVar;
        List list2 = list;
        if (yk6Var instanceof g7m) {
            g7mVar = (g7m) yk6Var;
            int i = g7mVar.o;
            if ((i & Level.ALL_INT) != 0) {
                g7mVar.o = i - Level.ALL_INT;
            } else {
                g7mVar = new g7m(this, yk6Var);
            }
        } else {
            g7mVar = new g7m(this, yk6Var);
        }
        Object obj2 = g7mVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g7mVar.o;
        Object obj3 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i2 == 0) {
            hzg.W(obj2);
            ofy ofyVar = lazVar2.a;
            eaz eazVar = lazVar2.b;
            str = "download chunk";
            ruw ruwVar = new ruw("download chunk", lazVar2.c);
            lvwVar = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("download chunk", lazVar2.a.o(), eazVar, ruwVar);
            try {
                lvwVar.b("Fetching maps");
                yza yzaVar = this.b;
                f4k f4kVar = new f4k((Object) this, (Object) list2, (Continuation) (objArr2 == true ? 1 : 0), (byte) 3);
                n0j n0jVar = new n0j((Object) this, (Object) lvwVar, (Continuation) (objArr == true ? 1 : 0), (byte) 29);
                g7mVar.h = list2;
                g7mVar.i = lazVar2;
                g7mVar.j = "download chunk";
                g7mVar.k = lvwVar;
                g7mVar.l = lvwVar;
                g7mVar.o = 1;
                Object objA = yzaVar.a(f4kVar, n0jVar, g7mVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                obj = objA;
                lvwVar2 = lvwVar;
            } catch (Throwable th2) {
                th = th2;
                str2 = str;
                phd.l(str2, str2, lazVar2.a.o(), lazVar2.b, lvwVar.c);
                throw th;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar2 = g7mVar.l;
            lvw lvwVar3 = g7mVar.k;
            str2 = g7mVar.j;
            laz lazVar3 = g7mVar.i;
            List list3 = g7mVar.h;
            try {
                hzg.W(obj2);
                str = str2;
                list2 = list3;
                obj = ((gct) obj2).b;
                lvwVar = lvwVar3;
                lazVar2 = lazVar3;
            } catch (Throwable th3) {
                th = th3;
                lvwVar = lvwVar3;
                lazVar2 = lazVar3;
                phd.l(str2, str2, lazVar2.a.o(), lazVar2.b, lvwVar.c);
                throw th;
            }
        }
        Throwable thB = gct.b(obj);
        if (thB == null) {
            obj3 = obj;
        } else {
            tfj.h(lvwVar2.d, "NavigatorClimbsRepositoryImpl", "Failed to get climbs for maps " + list2, thB, null, null, 24);
        }
        Unit unit = (Unit) obj3;
        phd.l(str, str, lazVar2.a.o(), lazVar2.b, lvwVar.c);
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(lvw lvwVar, jqj jqjVar, yk6 yk6Var) throws Throwable {
        h7m h7mVar;
        String str;
        Throwable th;
        lvw lvwVar2;
        if (yk6Var instanceof h7m) {
            h7mVar = (h7m) yk6Var;
            int i = h7mVar.m;
            if ((i & Level.ALL_INT) != 0) {
                h7mVar.m = i - Level.ALL_INT;
            } else {
                h7mVar = new h7m(this, yk6Var);
            }
        } else {
            h7mVar = new h7m(this, yk6Var);
        }
        Object obj = h7mVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = h7mVar.m;
        Continuation continuation = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            ofy ofyVar = lvwVar.a;
            eaz eazVar = lvwVar.b;
            str = "persist climbs";
            ruw ruwVar = new ruw("persist climbs", lvwVar.c);
            lvw lvwVar3 = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("persist climbs", lvwVar.a.o(), eazVar, ruwVar);
            try {
                List list = jqjVar.a;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    oz4.w(arrayList, syi.Q((iqj) it.next()));
                }
                if (!arrayList.isEmpty()) {
                    lvwVar3.b("Persisting " + arrayList.size() + " climb entities");
                    dc8 dc8Var = this.c;
                    h7mVar.h = lvwVar;
                    h7mVar.i = "persist climbs";
                    h7mVar.j = lvwVar3;
                    h7mVar.m = 1;
                    Object objY0 = khg.y0(dc8Var.a, new bc8(dc8Var, arrayList, continuation, b), h7mVar);
                    if (objY0 != vo6.COROUTINE_SUSPENDED) {
                        objY0 = Unit.a;
                    }
                    if (objY0 == obj2) {
                        return obj2;
                    }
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
            lvwVar2 = h7mVar.j;
            String str2 = h7mVar.i;
            lvw lvwVar4 = h7mVar.h;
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
}
