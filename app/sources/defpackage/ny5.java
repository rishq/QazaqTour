package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.alltrails.infra.oauth2.OAuth2Activity;
import com.alltrails.shared.oauth.garmin.GarminOAuthWebActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ny5 extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ Context i;
    public final /* synthetic */ foj j;
    public final /* synthetic */ foj k;
    public final /* synthetic */ foj l;
    public final /* synthetic */ dol m;
    public final /* synthetic */ Activity n;
    public final /* synthetic */ foj o;
    public final /* synthetic */ foj p;
    public final /* synthetic */ uhl q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny5(Context context, foj fojVar, foj fojVar2, foj fojVar3, dol dolVar, Activity activity, foj fojVar4, foj fojVar5, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.i = context;
        this.j = fojVar;
        this.k = fojVar2;
        this.l = fojVar3;
        this.m = dolVar;
        this.n = activity;
        this.o = fojVar4;
        this.p = fojVar5;
        this.q = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ny5 ny5Var = new ny5(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        ny5Var.h = obj;
        return ny5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ny5) create((yy5) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objE;
        yy5 yy5Var = (yy5) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        boolean z = yy5Var instanceof sy5;
        Context context = this.i;
        if (z) {
            int i = GarminOAuthWebActivity.e;
            sy5 sy5Var = (sy5) yy5Var;
            String str = sy5Var.a;
            hfn hfnVar = sy5Var.b;
            context.getClass();
            Intent intent = new Intent(context, (Class<?>) GarminOAuthWebActivity.class);
            intent.putExtra("extra:authUrl", str);
            intent.putExtra("extra:requestToken", hfnVar);
            this.j.a(intent, null);
        } else if (yy5Var instanceof ty5) {
            int i2 = OAuth2Activity.f;
            ty5 ty5Var = (ty5) yy5Var;
            this.k.a(vzd.t(context, ty5Var.a, ty5Var.b), null);
        } else if (yy5Var instanceof ry5) {
            int i3 = OAuth2Activity.f;
            ry5 ry5Var = (ry5) yy5Var;
            this.l.a(vzd.t(context, ry5Var.a, ry5Var.b), null);
        } else if (!(yy5Var instanceof xy5)) {
            if (yy5Var instanceof vy5) {
                ub9 ub9Var = ub9.INSTANCE;
                dol dolVar = this.m;
                dolVar.getClass();
                ub9Var.getClass();
                vml vmlVar = dolVar.b;
                if (vmlVar.G(vmlVar.g(ub9Var), false, false)) {
                    vmlVar.c();
                }
            } else if (Intrinsics.f(yy5Var, uy5.a)) {
                Activity activity = this.n;
                if (activity != null) {
                    objE = c0f.E(activity);
                } else {
                    objE = aaa.b;
                    objE.getClass();
                }
                this.q.setValue(objE);
                this.o.a(qlf.d, null);
            } else {
                if (!Intrinsics.f(yy5Var, wy5.a)) {
                    k530.a();
                    return null;
                }
                this.p.a(qlf.e, null);
            }
        }
        return Unit.a;
    }
}
