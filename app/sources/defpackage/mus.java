package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.CalendarContract;
import io.ktor.http.LinkHeader;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mus extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public /* synthetic */ Object i;
    public final /* synthetic */ foj j;
    public final /* synthetic */ uhl k;
    public final /* synthetic */ Context l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mus(Activity activity, a8q a8qVar, foj fojVar, foj fojVar2, foj fojVar3, drh drhVar, nrt nrtVar, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.l = activity;
        this.m = a8qVar;
        this.j = fojVar;
        this.n = fojVar2;
        this.o = fojVar3;
        this.p = drhVar;
        this.q = nrtVar;
        this.k = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.q;
        Object obj3 = this.p;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        switch (b) {
            case 0:
                mus musVar = new mus(this.l, (Function2) obj6, this.j, (Function0) obj5, (Function1) obj3, (Function0) obj4, this.k, (uhl) obj2, continuation);
                musVar.i = obj;
                return musVar;
            default:
                uhl uhlVar = this.k;
                mus musVar2 = new mus((Activity) this.l, (a8q) obj6, this.j, (foj) obj5, (foj) obj4, (drh) obj3, (nrt) obj2, uhlVar, continuation);
                musVar2.i = obj;
                return musVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((mus) create((avs) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((mus) create((w7q) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.p;
        Object obj3 = this.o;
        Object obj4 = this.n;
        foj fojVar = this.j;
        Object obj5 = this.q;
        Context context = this.l;
        uhl uhlVar = this.k;
        Object obj6 = this.m;
        switch (b) {
            case 0:
                uhl uhlVar2 = (uhl) obj5;
                avs avsVar = (avs) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (avsVar instanceof sus) {
                    vv3 vv3Var = ((sus) avsVar).a;
                    context.startActivity(new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra(LinkHeader.Parameters.Title, vv3Var.a).putExtra("description", vv3Var.b).putExtra("allDay", true).putExtra("beginTime", vv3Var.c.toInstant().toEpochMilli()));
                } else if (avsVar instanceof zus) {
                    uhlVar.setValue((zus) avsVar);
                } else if (Intrinsics.f(avsVar, tus.a)) {
                    uhlVar2.setValue(fus.a);
                } else if (avsVar instanceof uus) {
                    uhlVar2.setValue(new eus(((uus) avsVar).a));
                } else if (Intrinsics.f(avsVar, vus.a)) {
                    uhlVar2.setValue(hus.a);
                } else if (avsVar instanceof qus) {
                    ((Function2) obj6).invoke(((qus) avsVar).a, fojVar);
                } else if (Intrinsics.f(avsVar, rus.a)) {
                    ((Function0) obj4).invoke();
                } else if (avsVar instanceof wus) {
                    ((Function1) obj2).invoke(((wus) avsVar).a);
                } else {
                    if (!Intrinsics.f(avsVar, pus.a)) {
                        k530.a();
                        return null;
                    }
                    ((Function0) obj3).invoke();
                }
                return Unit.a;
            default:
                a8q a8qVar = (a8q) obj6;
                w7q w7qVar = (w7q) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (w7qVar != null) {
                    if (w7qVar instanceof q7q) {
                        Activity activity = (Activity) context;
                        if (activity != null) {
                            nrt nrtVar = (nrt) obj5;
                            w9w w9wVarA = a8qVar.m.a(activity);
                            nrtVar.G6(new hkt(w9wVarA));
                            nrtVar.F6(new aft(w9wVarA));
                            Function2 function2 = ((q7q) w7qVar).a;
                            ContentResolver contentResolver = activity.getContentResolver();
                            contentResolver.getClass();
                            a8qVar.D6((m7q) function2.invoke(w9wVarA, contentResolver));
                        }
                    } else if (w7qVar instanceof r7q) {
                        jwp jwpVar = Build.VERSION.SDK_INT >= 33 ? a8qVar.n : a8qVar.o;
                        if (((r7q) w7qVar).a) {
                            fojVar.a(jwpVar.b().getPermissionString(), null);
                        } else {
                            ((foj) obj4).a(jwpVar.b().getPermissionString(), null);
                        }
                        jwpVar.d(true);
                    } else if (w7qVar instanceof t7q) {
                        uhlVar.setValue(y6q.a);
                    } else if (w7qVar instanceof s7q) {
                        uhlVar.setValue(x6q.a);
                    } else if (w7qVar instanceof u7q) {
                        uhlVar.setValue(new z6q(((u7q) w7qVar).a));
                    } else if (w7qVar instanceof v7q) {
                        ((foj) obj3).a((drh) obj2, null);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mus(Context context, Function2 function2, foj fojVar, Function0 function0, Function1 function1, Function0 function3, uhl uhlVar, uhl uhlVar2, Continuation continuation) {
        super(2, continuation);
        this.l = context;
        this.m = function2;
        this.j = fojVar;
        this.n = function0;
        this.p = function1;
        this.o = function3;
        this.k = uhlVar;
        this.q = uhlVar2;
    }
}
