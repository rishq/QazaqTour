package com.qazaqtour.qazaqtour.ui.homepage;

import defpackage.a930;
import defpackage.cyf;
import defpackage.dl20;
import defpackage.feb;
import defpackage.hzg;
import defpackage.l0c;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.p8b;
import defpackage.qs00;
import defpackage.qxa;
import defpackage.to6;
import defpackage.u3c;
import defpackage.vo6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends lwx implements Function2 {
    public final /* synthetic */ c h;
    public final /* synthetic */ HomepageState i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, HomepageState homepageState, Continuation continuation) {
        super(2, continuation);
        this.h = cVar;
        this.i = homepageState;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        c cVar = this.h;
        dl20 dl20Var = cVar.c;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        cyf cyfVar = cyf.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(cyfVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) cyfVar, (Continuation) null, (byte) 29), 3);
        cVar.n.b(new l0c(feb.a(HomepageState.HybridMapResults.c), feb.a(this.i), u3c.Click));
        return Unit.a;
    }
}
