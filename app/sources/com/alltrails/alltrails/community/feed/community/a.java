package com.alltrails.alltrails.community.feed.community;

import defpackage.a930;
import defpackage.dl20;
import defpackage.hzg;
import defpackage.l85;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.p8b;
import defpackage.qs00;
import defpackage.qxa;
import defpackage.roc;
import defpackage.vo6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ l85 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(l85 l85Var, Continuation continuation) {
        super(2, continuation);
        this.i = l85Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        a aVar = new a(this.i, continuation);
        aVar.h = obj;
        return aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((CommunityFeedConfiguration) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        CommunityFeedConfiguration communityFeedConfiguration = (CommunityFeedConfiguration) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        if ((communityFeedConfiguration instanceof CommunityFeedConfiguration.Local) && ((CommunityFeedConfiguration.Local) communityFeedConfiguration).c) {
            dl20 dl20Var = this.i.c;
            dl20Var.getClass();
            qxa qxaVar = dl20Var.c;
            roc rocVar = roc.a;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(rocVar);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) rocVar, (Continuation) null, (byte) 29), 3);
        }
        return Unit.a;
    }
}
