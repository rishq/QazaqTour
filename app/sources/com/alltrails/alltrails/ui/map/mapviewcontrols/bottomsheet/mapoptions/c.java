package com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import defpackage.b40;
import defpackage.hzg;
import defpackage.k530;
import defpackage.k8j;
import defpackage.ln1;
import defpackage.lv8;
import defpackage.lwx;
import defpackage.sfk;
import defpackage.to6;
import defpackage.vo6;
import java.util.Optional;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ d i;
    public final /* synthetic */ Optional j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Optional optional, Continuation continuation) {
        super(2, continuation);
        this.i = dVar;
        this.j = optional;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        k8j location;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        String country = null;
        if (!z) {
            hzg.W(obj);
            sfk sfkVar = this.i.b;
            Object obj2 = this.j.get();
            obj2.getClass();
            long jLongValue = ((Number) obj2).longValue();
            this.h = true;
            obj = ln1.K0(sfkVar.D, new lv8(sfkVar, jLongValue, null, (byte) 6), this);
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
        b40 b40Var = (b40) obj;
        if (b40Var != null && (location = b40Var.getLocation()) != null) {
            country = location.getCountry();
        }
        return Optional.ofNullable(country);
    }
}
