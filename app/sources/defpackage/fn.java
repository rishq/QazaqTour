package defpackage;

import android.content.Intent;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.user.detail.ProfileOfflineAlertDialog;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ long i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(s0o s0oVar, q qVar, long j, mb20 mb20Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.j = s0oVar;
        this.k = qVar;
        this.i = j;
        this.l = mb20Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        Object obj3 = this.k;
        switch (b) {
            case 0:
                return new fn((s0o) this.j, (q) obj3, this.i, (mb20) obj2, continuation);
            case 1:
                fn fnVar = new fn(obj3, this.i, obj2, continuation, (byte) 1);
                fnVar.j = obj;
                return fnVar;
            case 2:
                fn fnVar2 = new fn((ArrayList) obj3, (iw8) obj2, this.i, continuation);
                fnVar2.j = obj;
                return fnVar2;
            case 3:
                fn fnVar3 = new fn(obj3, this.i, obj2, continuation, (byte) 3);
                fnVar3.j = obj;
                return fnVar3;
            case 4:
                fn fnVar4 = new fn(obj3, this.i, obj2, continuation, (byte) 4);
                fnVar4.j = obj;
                return fnVar4;
            case 5:
                fn fnVar5 = new fn(continuation, (tuc) obj3, this.i, (bra) obj2);
                fnVar5.j = obj;
                return fnVar5;
            default:
                fn fnVar6 = new fn(obj3, this.i, obj2, continuation, (byte) 6);
                fnVar6.j = obj;
                return fnVar6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((fn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((fn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((fn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((fn) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((fn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((fn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((fn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        y supportFragmentManager;
        Object fctVar;
        Object fctVar2;
        String str;
        byte b = this.h;
        byte b2 = 2;
        long j = this.i;
        Object obj2 = this.k;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                q qVar = (q) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!((s0o) this.j).isConnected()) {
                    q qVar2 = qVar != null ? qVar : null;
                    if (qVar2 != null && (supportFragmentManager = qVar2.getSupportFragmentManager()) != null) {
                        new ProfileOfflineAlertDialog().b0(supportFragmentManager, "ActivityUtil");
                    }
                    return Unit.a;
                }
                int i = ProfileActivity.O;
                mb20 mb20Var = (mb20) obj3;
                Intent intentD = hw5.d(qVar, new Long(j), wd0.Unknown, mb20Var != null ? mb20Var : null);
                intentD.addFlags(268435456);
                qVar.startActivityForResult(intentD, Level.TRACE_INT);
                return Unit.a;
            case 1:
                to6 to6Var = (to6) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                k3l k3lVar = (k3l) obj2;
                ln1.f0(to6Var, null, null, new eq2(k3lVar, this.i, (Long) obj3, null, (byte) 0), 3);
                return ln1.f0(to6Var, null, null, new eq2(k3lVar, this.i, (Long) obj3, null, (byte) 1), 3);
            case 2:
                to6 to6Var2 = (to6) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList arrayList = (ArrayList) obj2;
                iw8 iw8Var = (iw8) obj3;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                int i2 = 0;
                for (Object obj4 : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    arrayList2.add(ln1.i(to6Var2, iw8Var.d, new hw8(iw8Var, i2, this.i, (nhy) obj4, null), 2));
                    i2 = i3;
                }
                return arrayList2;
            case 3:
                ghl ghlVar = (ghl) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVarQ = p9b.q(j, (zgi) obj3);
                Boolean bool = Boolean.TRUE;
                ghlVar.getClass();
                ghlVar.f(d0rVarQ, bool);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zfk zfkVar = (zfk) obj2;
                long j2 = this.i;
                String str2 = (String) obj3;
                try {
                    ect ectVar = gct.c;
                    sfk sfkVar = zfkVar.a;
                    str2.getClass();
                    fctVar = ((MapCollectionResponse) new vf3(new z5e((Object) str2, (Object) sfkVar, j2, (byte) 6), b2).d()).getMaps();
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
            case 5:
                long j3 = this.i;
                tuc tucVar = (tuc) obj2;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar3 = gct.c;
                    dc8 dc8Var = (dc8) tucVar.d;
                    bra braVar = (bra) obj3;
                    dc8Var.getClass();
                    braVar.getClass();
                    cra craVar = (cra) khg.x0(dc8Var.a, true, false, new x32(j3, (Object) dc8Var, (Object) braVar, (byte) 4));
                    if (craVar == null || (str = craVar.f) == null || (fctVar2 = (pmp) ((Gson) tucVar.b).fromJson(str, pmp.class)) == null) {
                        throw new IllegalStateException(("Park visitor info page for " + j3 + " not found").toString());
                    }
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return new gct(fctVar2);
            default:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ov9 ov9Var = (ov9) obj2;
                lc8 lc8Var = (lc8) ov9Var.b;
                a8h a8hVarB = lc8Var.b(j);
                if (a8hVarB == null) {
                    tfj.h(((ofy) ov9Var.f).a(), "RepositoryAreaDownload", d6e.i(j, "No area download request found for areaId "), null, null, null, 28);
                    return Unit.a;
                }
                fc8 fc8Var = a8hVarB.a;
                String string = ((UUID) obj3).toString();
                string.getClass();
                return new Long(lc8Var.c(fc8.a(fc8Var, null, string, null, 0, 495)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fn(Object obj, long j, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.i = j;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(ArrayList arrayList, iw8 iw8Var, long j, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.k = arrayList;
        this.l = iw8Var;
        this.i = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(Continuation continuation, tuc tucVar, long j, bra braVar) {
        super(2, continuation);
        this.h = (byte) 5;
        this.k = tucVar;
        this.i = j;
        this.l = braVar;
    }
}
