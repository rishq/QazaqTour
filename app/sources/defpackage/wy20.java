package defpackage;

import ch.qos.logback.classic.Level;
import java.time.ZonedDateTime;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wy20 {
    public final upv a;
    public final yza b;
    public final n030 c;
    public final ofy d;

    public wy20(upv upvVar, yza yzaVar, n030 n030Var, ofy ofyVar) {
        upvVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = upvVar;
        this.b = yzaVar;
        this.c = n030Var;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(long j, ZonedDateTime zonedDateTime, yk6 yk6Var) {
        ty20 ty20Var;
        Object objA;
        if (yk6Var instanceof ty20) {
            ty20Var = (ty20) yk6Var;
            int i = ty20Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ty20Var.j = i - Level.ALL_INT;
            } else {
                ty20Var = new ty20(this, yk6Var);
            }
        } else {
            ty20Var = new ty20(this, yk6Var);
        }
        ty20 ty20Var2 = ty20Var;
        Object obj = ty20Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ty20Var2.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            uy20 uy20Var = new uy20(this, j, zonedDateTime, this.c.k(), null, (byte) 0);
            lpn lpnVar = new lpn(2, continuation, (byte) 26);
            ty20Var2.j = 1;
            objA = this.b.a(uy20Var, lpnVar, ty20Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new oyi((gy20) objA);
        }
        tfj.k(this.d.a(), "WeatherOverviewRepositoryImpl", "Error getting weather conditions", thB, null, null, 24);
        return new lyi(thB);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object b(long j, ZonedDateTime zonedDateTime, yk6 yk6Var) {
        vy20 vy20Var;
        Object objA;
        if (yk6Var instanceof vy20) {
            vy20Var = (vy20) yk6Var;
            int i = vy20Var.j;
            if ((i & Level.ALL_INT) != 0) {
                vy20Var.j = i - Level.ALL_INT;
            } else {
                vy20Var = new vy20(this, yk6Var);
            }
        } else {
            vy20Var = new vy20(this, yk6Var);
        }
        vy20 vy20Var2 = vy20Var;
        Object obj = vy20Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vy20Var2.j;
        byte b = 1;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            vok vokVarK = this.c.k();
            uy20 uy20Var = new uy20(this, j, zonedDateTime, vokVarK, null, (byte) 1);
            jl00 jl00Var = new jl00(vokVarK, continuation, b);
            vy20Var2.j = 1;
            objA = this.b.a(uy20Var, jl00Var, vy20Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new oyi((qy20) objA);
        }
        tfj.k(this.d.a(), "WeatherOverviewRepositoryImpl", "Error getting weather overview", thB, null, null, 24);
        return new lyi(thB);
    }
}
