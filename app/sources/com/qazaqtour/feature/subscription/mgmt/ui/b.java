package com.qazaqtour.feature.subscription.mgmt.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeActivity;
import defpackage.amx;
import defpackage.baw;
import defpackage.blx;
import defpackage.bmx;
import defpackage.car;
import defpackage.clx;
import defpackage.cmx;
import defpackage.dmx;
import defpackage.emx;
import defpackage.fmx;
import defpackage.ftg;
import defpackage.gmx;
import defpackage.hzg;
import defpackage.k530;
import defpackage.l3j;
import defpackage.lwx;
import defpackage.nv5;
import defpackage.pnx;
import defpackage.qrr;
import defpackage.rrr;
import defpackage.srr;
import defpackage.trr;
import defpackage.u;
import defpackage.urr;
import defpackage.vo6;
import defpackage.xpu;
import defpackage.yj;
import defpackage.zi3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ ftg i;
    public final /* synthetic */ Context j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ Activity l;
    public final /* synthetic */ Function1 m;
    public final /* synthetic */ yj n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ftg ftgVar, Context context, Function1 function1, Activity activity, Function1 function2, yj yjVar, Continuation continuation) {
        super(2, continuation);
        this.i = ftgVar;
        this.j = context;
        this.k = function1;
        this.l = activity;
        this.m = function2;
        this.n = yjVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.i, this.j, this.k, this.l, this.m, this.n, continuation);
        bVar.h = obj;
        return bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((pnx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        pnx pnxVar = (pnx) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        if (pnxVar != null) {
            boolean z = pnxVar instanceof urr;
            ftg ftgVar = this.i;
            Context context = this.j;
            if (z) {
                urr urrVar = (urr) pnxVar;
                if (urrVar instanceof qrr) {
                    ((qrr) pnxVar).a.invoke();
                } else if (!(urrVar instanceof rrr)) {
                    boolean z2 = urrVar instanceof srr;
                    Function1 function1 = this.k;
                    if (z2) {
                        function1.invoke(new blx(((xpu) ftgVar.f).f(((srr) pnxVar).a, context)));
                    } else {
                        if (!(urrVar instanceof trr)) {
                            k530.a();
                            return null;
                        }
                        function1.invoke(clx.a);
                        if (!((trr) pnxVar).a) {
                            context.getClass();
                            int i = PlusWelcomeActivity.c;
                            context.startActivity(nv5.t(context, null));
                        }
                    }
                }
            } else if (pnxVar instanceof dmx) {
                String string = context.getString(((dmx) pnxVar).a);
                string.getClass();
                l3j.M(context, Uri.parse(string), 60);
            } else {
                boolean z3 = pnxVar instanceof bmx;
                Activity activity = this.l;
                if (z3) {
                    if (activity != null) {
                        Uri uriBuild = new Uri.Builder().scheme("https").authority(activity.getString(R.string.deep_linking_host)).appendEncodedPath(activity.getString(((bmx) pnxVar).a)).build();
                        uriBuild.getClass();
                        zi3.H(activity, uriBuild);
                    }
                } else if (pnxVar instanceof gmx) {
                    if (activity != null) {
                        ((car) ((baw) ftgVar.e)).c(activity, new UpsellTrigger.GenericWithParams.SubscriptionManagement(((gmx) pnxVar).a), this.n);
                    }
                } else if (pnxVar instanceof cmx) {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(u.j("https://play.google.com/store/account/subscriptions?sku=", ((cmx) pnxVar).a, "&package=", context.getPackageName()))));
                } else if (pnxVar instanceof amx) {
                    if (activity != null) {
                        activity.finish();
                    }
                } else if (pnxVar instanceof fmx) {
                    if (activity != null) {
                        Intent intent = new Intent();
                        intent.putExtra("subscription_management_result", SubscriptionManagementResult.DismissedOnLoadFailure.b);
                        Unit unit = Unit.a;
                        activity.setResult(1000, intent);
                        activity.finish();
                    }
                } else if (pnxVar instanceof emx) {
                    this.m.invoke(((emx) pnxVar).a);
                }
            }
        }
        return Unit.a;
    }
}
