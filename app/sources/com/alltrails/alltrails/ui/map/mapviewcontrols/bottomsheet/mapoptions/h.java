package com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.to6;
import defpackage.vo6;
import defpackage.zt9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ j i;
    public final /* synthetic */ MapOptionsConfirmationDialogFragment.Parameters j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, MapOptionsConfirmationDialogFragment.Parameters parameters, Continuation continuation) {
        super(2, continuation);
        this.i = jVar;
        this.j = parameters;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            zt9 zt9Var = this.i.g;
            long j = ((MapOptionsConfirmationDialogFragment.Parameters.DeleteParkDownload) this.j).b;
            this.h = true;
            if (zt9Var.A(j, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
