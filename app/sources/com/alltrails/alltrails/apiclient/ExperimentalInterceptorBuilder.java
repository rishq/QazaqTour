package com.alltrails.alltrails.apiclient;

import defpackage.cd20;
import defpackage.gn1;
import defpackage.j6b;
import defpackage.kbt;
import defpackage.mvg;
import defpackage.myh;
import defpackage.nvg;
import defpackage.ofy;
import defpackage.p2a;
import defpackage.w1s;
import defpackage.x3b;
import defpackage.xvh;
import kotlin.Metadata;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u000f\u001a\u00020\r\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/alltrails/alltrails/apiclient/ExperimentalInterceptorBuilder;", "", "Lj6b;", "experimentWorker", "Lofy;", "telemetry", "<init>", "(Lj6b;Lofy;)V", "Lcd20;", "T", "Lx3b;", "experiment", "Lkotlin/Function1;", "Lnvg;", "generateInterceptor", "build", "(Lx3b;Lkotlin/jvm/functions/Function1;)Lnvg;", "Lj6b;", "Lofy;", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ExperimentalInterceptorBuilder {
    private static final String Tag = "ExperimentalInterceptorBuilder";
    private final j6b experimentWorker;
    private final ofy telemetry;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.ExperimentalInterceptorBuilder$build$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u000b\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"com/alltrails/alltrails/apiclient/ExperimentalInterceptorBuilder$build$1", "Lnvg;", "Lmvg;", "chain", "Lkbt;", "intercept", "(Lmvg;)Lkbt;", "experimentVariation$delegate", "Lxvh;", "getExperimentVariation", "()Lcd20;", "experimentVariation", "interceptor$delegate", "getInterceptor", "()Lnvg;", "interceptor", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class AnonymousClass1 implements nvg {

        /* JADX INFO: renamed from: experimentVariation$delegate, reason: from kotlin metadata */
        private final xvh experimentVariation;

        /* JADX INFO: renamed from: interceptor$delegate, reason: from kotlin metadata */
        private final xvh interceptor;

        public AnonymousClass1(ExperimentalInterceptorBuilder experimentalInterceptorBuilder, x3b x3bVar, Function1<? super T, ? extends nvg> function1) {
            this.experimentVariation = myh.b(new p2a(experimentalInterceptorBuilder, x3bVar, (byte) 4));
            this.interceptor = myh.b(new p2a(function1, this, (byte) 5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final cd20 experimentVariation_delegate$lambda$0(ExperimentalInterceptorBuilder experimentalInterceptorBuilder, x3b x3bVar) {
            return (cd20) gn1.U(h.b, new ExperimentalInterceptorBuilder$build$1$experimentVariation$2$1(experimentalInterceptorBuilder, x3bVar, null));
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        private final cd20 getExperimentVariation() {
            return (cd20) this.experimentVariation.getValue();
        }

        private final nvg getInterceptor() {
            return (nvg) this.interceptor.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final nvg interceptor_delegate$lambda$1(Function1 function1, AnonymousClass1 anonymousClass1) {
            return (nvg) function1.invoke(anonymousClass1.getExperimentVariation());
        }

        @Override // defpackage.nvg
        public kbt intercept(mvg chain) {
            kbt kbtVarIntercept;
            chain.getClass();
            nvg interceptor = getInterceptor();
            if (interceptor != null && (kbtVarIntercept = interceptor.intercept(chain)) != null) {
                return kbtVarIntercept;
            }
            w1s w1sVar = (w1s) chain;
            return w1sVar.b(w1sVar.e);
        }
    }

    public ExperimentalInterceptorBuilder(j6b j6bVar, ofy ofyVar) {
        j6bVar.getClass();
        ofyVar.getClass();
        this.experimentWorker = j6bVar;
        this.telemetry = ofyVar;
    }

    public final <T extends cd20> nvg build(x3b experiment, Function1<? super T, ? extends nvg> generateInterceptor) {
        experiment.getClass();
        generateInterceptor.getClass();
        return new AnonymousClass1(this, experiment, generateInterceptor);
    }
}
