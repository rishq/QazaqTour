package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s2d implements uo6 {
    public static final /* synthetic */ dgh[] A = {new khl(s2d.class, "neverShowPostNavPromptAgain", "getNeverShowPostNavPromptAgain()Z", 0)};
    public final zt9 b;
    public final ox50 c;
    public final Context d;
    public final io6 e;
    public final io6 f;
    public final nxe g;
    public final qdz h;
    public final hz0 i;
    public final l8w j;
    public final ntd k;
    public final s9 l;
    public final baw m;
    public final r110 n;
    public final s0o o;
    public final skd p;
    public final f3h q;
    public final e6x r;
    public final g1s s;
    public final e6x t;
    public final e6x u;
    public final e6x v;
    public final e6x w;
    public final e6x x;
    public final ArrayList y;
    public final v0s z;

    public s2d(zt9 zt9Var, ox50 ox50Var, Context context, io6 io6Var, io6 io6Var2, nxe nxeVar, qdz qdzVar, hz0 hz0Var, l8w l8wVar, ntd ntdVar, s9 s9Var, ozq ozqVar, baw bawVar, r110 r110Var, s0o s0oVar, skd skdVar, f3h f3hVar) {
        io6Var.getClass();
        io6Var2.getClass();
        nxeVar.getClass();
        qdzVar.getClass();
        hz0Var.getClass();
        s9Var.getClass();
        ozqVar.getClass();
        bawVar.getClass();
        r110Var.getClass();
        s0oVar.getClass();
        f3hVar.getClass();
        this.b = zt9Var;
        this.c = ox50Var;
        this.d = context;
        this.e = io6Var;
        this.f = io6Var2;
        this.g = nxeVar;
        this.h = qdzVar;
        this.i = hz0Var;
        this.j = l8wVar;
        this.k = ntdVar;
        this.l = s9Var;
        this.m = bawVar;
        this.n = r110Var;
        this.o = s0oVar;
        this.p = skdVar;
        this.q = f3hVar;
        e6x e6xVarO = al6.O(t2d.i);
        this.r = e6xVarO;
        this.s = oo3.s(e6xVarO);
        this.t = al6.O(null);
        Boolean bool = Boolean.FALSE;
        this.u = al6.O(bool);
        this.v = al6.O(bool);
        this.w = al6.O(bool);
        this.x = al6.O(bool);
        this.y = new ArrayList();
        this.z = ozqVar.c(new y12(s9Var, (byte) 1), bool, kzq.Apply);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Continuation continuation) {
        k2d k2dVar;
        boolean zIsConnected;
        boolean z;
        boolean z2;
        if (continuation instanceof k2d) {
            k2dVar = (k2d) continuation;
            int i = k2dVar.m;
            if ((i & Level.ALL_INT) != 0) {
                k2dVar.m = i - Level.ALL_INT;
            } else {
                k2dVar = new k2d(this, (yk6) continuation);
            }
        } else {
            k2dVar = new k2d(this, (yk6) continuation);
        }
        Object obj = k2dVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k2dVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            boolean zBooleanValue = ((Boolean) this.n.o.b.getValue()).booleanValue();
            zIsConnected = this.o.isConnected();
            boolean zBooleanValue2 = ((Boolean) this.w.getValue()).booleanValue();
            UpsellTrigger.Behavioral behavioral = UpsellTrigger.Behavioral.PostNavCachedOfflineMap;
            k2dVar.h = zBooleanValue;
            k2dVar.i = zIsConnected;
            k2dVar.j = zBooleanValue2;
            k2dVar.m = 1;
            Object objA = ((i3h) this.q).a(behavioral, k2dVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            z = zBooleanValue;
            obj = objA;
            z2 = zBooleanValue2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = k2dVar.j;
            zIsConnected = k2dVar.i;
            z = k2dVar.h;
            hzg.W(obj);
        }
        boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
        e6x e6xVar = this.x;
        if (z2 && zIsConnected && !zBooleanValue3) {
            return new wwq(((Boolean) e6xVar.getValue()).booleanValue());
        }
        if (z && zIsConnected) {
            return new ywq(((Boolean) e6xVar.getValue()).booleanValue());
        }
        if (!z || zIsConnected) {
            return ((Boolean) this.u.getValue()).booleanValue() ? xwq.a : uwq.a;
        }
        return vwq.a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        l2d l2dVar;
        long j;
        long j2;
        l8w l8wVar;
        dpl dplVar;
        Object objK0;
        if (yk6Var instanceof l2d) {
            l2dVar = (l2d) yk6Var;
            int i = l2dVar.k;
            if ((i & Level.ALL_INT) != 0) {
                l2dVar.k = i - Level.ALL_INT;
            } else {
                l2dVar = new l2d(this, yk6Var);
            }
        } else {
            l2dVar = new l2d(this, yk6Var);
        }
        Object objD = l2dVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l2dVar.k;
        if (i2 == 0) {
            hzg.W(objD);
            l2dVar.k = 1;
            objD = this.b.D(l2dVar);
            if (objD != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objD);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    hzg.W(objD);
                    return objD;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = l2dVar.h;
            hzg.W(objD);
        }
        if (((Boolean) objD).booleanValue()) {
            if (!((Boolean) this.z.getValue(this, A[0])).booleanValue()) {
                j2 = l8w.c;
                if (wu9.c(j, j2) >= 0) {
                    l2dVar.h = j;
                    l2dVar.k = 3;
                    l8wVar = this.j;
                    dplVar = l8wVar.b;
                    if (((Boolean) dplVar.b.getValue(dplVar, dpl.d[0])).booleanValue()) {
                        objK0 = Boolean.FALSE;
                    } else {
                        ine ineVar = l8wVar.a;
                        ineVar.getClass();
                        objK0 = ln1.K0(ineVar.c, new pa1(ineVar, wu9.q(j2, cv9.SECONDS), null, (byte) 14), l2dVar);
                    }
                    if (objK0 != vo6Var) {
                        return vo6Var;
                    }
                    return objK0;
                }
            }
        }
        return Boolean.FALSE;
        long jH0 = bb20.H0(((dez) objD).getElapsedTimeInfo().a(), cv9.MILLISECONDS);
        l2dVar.h = jH0;
        l2dVar.k = 2;
        objD = this.k.a.b(ggc.FreePostNavUpsell, l2dVar);
        if (objD != vo6Var) {
            j = jH0;
            if (((Boolean) objD).booleanValue()) {
                if (!((Boolean) this.z.getValue(this, A[0])).booleanValue()) {
                    j2 = l8w.c;
                    if (wu9.c(j, j2) >= 0) {
                        l2dVar.h = j;
                        l2dVar.k = 3;
                        l8wVar = this.j;
                        dplVar = l8wVar.b;
                        if (((Boolean) dplVar.b.getValue(dplVar, dpl.d[0])).booleanValue()) {
                            ine ineVar2 = l8wVar.a;
                            ineVar2.getClass();
                            objK0 = ln1.K0(ineVar2.c, new pa1(ineVar2, wu9.q(j2, cv9.SECONDS), null, (byte) 14), l2dVar);
                        } else {
                            objK0 = Boolean.FALSE;
                        }
                        if (objK0 != vo6Var) {
                            return objK0;
                        }
                    }
                }
            }
            return Boolean.FALSE;
        }
        return vo6Var;
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        i2d i2dVar = new i2d(this, continuation, (byte) 0);
        io6 io6Var = this.e;
        byte b = 2;
        ln1.f0(mr4Var, io6Var, null, i2dVar, 2);
        ea eaVar = new ea(this, continuation, (byte) 7);
        io6 io6Var2 = this.f;
        ln1.f0(mr4Var, io6Var2, null, eaVar, 2);
        if (!((Boolean) this.z.getValue(this, A[0])).booleanValue()) {
            ws10 ws10Var = this.l.a.k;
            ws10Var.getClass();
            if (ws10Var.s()) {
                ln1.f0(mr4Var, io6Var2, null, new i2d(this, continuation, (byte) 1), 2);
            }
        }
        ln1.f0(mr4Var, io6Var, null, new j2d(this, null), 2);
        ln1.f0(mr4Var, io6Var, null, new i2d(this, continuation, b), 2);
    }
}
