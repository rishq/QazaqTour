package com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.s4j;
import defpackage.to6;
import defpackage.uq50;
import defpackage.vo6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ s4j i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(s4j s4jVar, Continuation continuation) {
        super(2, continuation);
        this.i = s4jVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            if (uq50.q(this.i, this) == vo6Var) {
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
