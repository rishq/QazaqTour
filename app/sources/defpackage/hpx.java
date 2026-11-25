package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hpx implements hhm, uo6 {
    public final anc b;
    public final swf c;
    public final zxm d;
    public final zt9 e;
    public final hz0 f;
    public final e6x g;
    public final e6x h;
    public final e6x i;
    public final g1s j;

    public hpx(anc ancVar, swf swfVar, zxm zxmVar, zt9 zt9Var, hz0 hz0Var) {
        hz0Var.getClass();
        this.b = ancVar;
        this.c = swfVar;
        this.d = zxmVar;
        this.e = zt9Var;
        this.f = hz0Var;
        this.g = al6.O(Boolean.FALSE);
        this.h = al6.O(0L);
        e6x e6xVarO = al6.O(null);
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        List list;
        fhmVar.getClass();
        long size = 0;
        if (fhmVar instanceof e68) {
            b40 b40Var = ((e68) fhmVar).b;
            long remoteId = b40Var.getRemoteId();
            e6x e6xVar = this.h;
            e6x e6xVar2 = this.g;
            if (remoteId != 0) {
                e6xVar2.m(null, Boolean.FALSE);
                e6xVar.m(null, Long.valueOf(b40Var.getTrailId()));
            } else {
                e6xVar.m(null, 0L);
                e6xVar2.m(null, Boolean.TRUE);
            }
            y.a("SuggestedTrailsStateContainer", "DataAvailable.Map: " + b40Var);
            return;
        }
        if (fhmVar instanceof bpx) {
            mn0 mn0Var = mn0.TrailClicked;
            e6x e6xVar3 = this.i;
            cpx cpxVar = (cpx) e6xVar3.getValue();
            if (cpxVar != null && (list = cpxVar.d) != null) {
                size = list.size();
            }
            cpx cpxVar2 = (cpx) e6xVar3.getValue();
            List list2 = cpxVar2 != null ? cpxVar2.d : null;
            if (list2 == null) {
                list2 = y9a.b;
            }
            this.f.b(new x4s(mn0Var, size, list2));
            e6xVar3.l(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Continuation continuation) {
        fpx fpxVar;
        e6x e6xVar;
        cpx cpxVar;
        if (continuation instanceof fpx) {
            fpxVar = (fpx) continuation;
            int i = fpxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                fpxVar.k = i - Level.ALL_INT;
            } else {
                fpxVar = new fpx(this, continuation);
            }
        } else {
            fpxVar = new fpx(this, continuation);
        }
        Object objQ = fpxVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fpxVar.k;
        cpx cpxVar2 = null;
        if (i2 == 0) {
            hzg.W(objQ);
            vu9 vu9Var = wu9.c;
            long jG0 = bb20.G0(7, cv9.DAYS);
            fpxVar.k = 1;
            objQ = this.b.q(jG0, fpxVar);
            if (objQ != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objQ);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e6xVar = fpxVar.h;
            hzg.W(objQ);
        }
        cpxVar = (cpx) objQ;
        if (cpxVar != null) {
            this.f.b(new y4s(cpxVar.d.size()));
            cpxVar2 = cpxVar;
        }
        e6xVar.l(cpxVar2);
        return Unit.a;
        List listM0 = CollectionsKt.M0(((Map) objQ).keySet());
        e6x e6xVar2 = this.i;
        fpxVar.h = e6xVar2;
        fpxVar.k = 2;
        objQ = this.d.K(listM0, fpxVar);
        if (objQ != vo6Var) {
            e6xVar = e6xVar2;
            cpxVar = (cpx) objQ;
            if (cpxVar != null) {
                this.f.b(new y4s(cpxVar.d.size()));
                cpxVar2 = cpxVar;
            }
            e6xVar.l(cpxVar2);
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final vo6 b(yk6 yk6Var) {
        gpx gpxVar;
        if (yk6Var instanceof gpx) {
            gpxVar = (gpx) yk6Var;
            int i = gpxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gpxVar.j = i - Level.ALL_INT;
            } else {
                gpxVar = new gpx(this, yk6Var);
            }
        } else {
            gpxVar = new gpx(this, yk6Var);
        }
        Object obj = gpxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gpxVar.j;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            epx epxVar = new epx(this, b);
            gpxVar.j = 1;
            if (this.h.collect(epxVar, gpxVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, null, null, new h7x((Object) this, (Continuation) null, (byte) 4), 3);
    }
}
