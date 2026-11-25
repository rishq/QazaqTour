package com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import defpackage.aij;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.oxe;
import defpackage.ti00;
import defpackage.to6;
import defpackage.vo6;
import defpackage.xkz;
import defpackage.yh00;
import java.util.Optional;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ d i;
    public final /* synthetic */ Optional j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Optional optional, Continuation continuation) {
        super(2, continuation);
        this.i = dVar;
        this.j = optional;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            ti00 ti00Var = this.i.a;
            Object obj2 = this.j.get();
            obj2.getClass();
            yh00 yh00Var = new yh00(((Number) obj2).longValue(), oxe.GetSupportedMapTypesUseCase, null, null, 28);
            this.h = true;
            obj = ti00Var.b(yh00Var, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return aij.O((xkz) obj);
    }
}
