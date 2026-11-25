package com.qazaqtour.qazaqtour.apiclient;

import defpackage.cd20;
import defpackage.hzg;
import defpackage.j6b;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.tfj;
import defpackage.to6;
import defpackage.vo6;
import defpackage.x3b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n"}, d2 = {"Lcd20;", "T", "Lto6;", "<anonymous>"}, k = 3, mv = {2, 4, 0})
@pf8(c = "com.qazaqtour.qazaqtour.apiclient.ExperimentalInterceptorBuilder$build$1$experimentVariation$2$1", f = "ExperimentalInterceptorBuilder.kt", l = {47, 48}, m = "invokeSuspend", v = 2)
public final class ExperimentalInterceptorBuilder$build$1$experimentVariation$2$1<T> extends lwx implements Function2<to6, Continuation<? super T>, Object> {
    final /* synthetic */ x3b $experiment;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ ExperimentalInterceptorBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalInterceptorBuilder$build$1$experimentVariation$2$1(ExperimentalInterceptorBuilder experimentalInterceptorBuilder, x3b x3bVar, Continuation<? super ExperimentalInterceptorBuilder$build$1$experimentVariation$2$1> continuation) {
        super(2, continuation);
        this.this$0 = experimentalInterceptorBuilder;
        this.$experiment = x3bVar;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExperimentalInterceptorBuilder$build$1$experimentVariation$2$1(this.this$0, this.$experiment, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super T> continuation) {
        return ((ExperimentalInterceptorBuilder$build$1$experimentVariation$2$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        ExperimentalInterceptorBuilder experimentalInterceptorBuilder;
        x3b x3bVar;
        cd20 cd20Var;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            j6b j6bVar = this.this$0.experimentWorker;
            x3b x3bVar2 = this.$experiment;
            this.label = 1;
            obj = j6bVar.f(x3bVar2, this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (i == 1) {
            hzg.W(obj);
        } else {
            if (i != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cd20Var = (cd20) this.L$3;
            x3bVar = (x3b) this.L$2;
            experimentalInterceptorBuilder = (ExperimentalInterceptorBuilder) this.L$1;
            obj2 = this.L$0;
            hzg.W(obj);
        }
        tfj.i(experimentalInterceptorBuilder.telemetry.a(), "ExperimentalInterceptorBuilder", x3bVar.getClass().getSimpleName() + ": " + cd20Var, null, 12);
        return obj2;
        ExperimentalInterceptorBuilder experimentalInterceptorBuilder2 = this.this$0;
        x3b x3bVar3 = this.$experiment;
        cd20 cd20Var2 = (cd20) obj;
        j6b j6bVar2 = experimentalInterceptorBuilder2.experimentWorker;
        this.L$0 = obj;
        this.L$1 = experimentalInterceptorBuilder2;
        this.L$2 = x3bVar3;
        this.L$3 = cd20Var2;
        this.label = 2;
        if (j6bVar2.i(x3bVar3, this) != vo6Var) {
            obj2 = obj;
            experimentalInterceptorBuilder = experimentalInterceptorBuilder2;
            x3bVar = x3bVar3;
            cd20Var = cd20Var2;
            tfj.i(experimentalInterceptorBuilder.telemetry.a(), "ExperimentalInterceptorBuilder", x3bVar.getClass().getSimpleName() + ": " + cd20Var, null, 12);
            return obj2;
        }
        return vo6Var;
    }
}
