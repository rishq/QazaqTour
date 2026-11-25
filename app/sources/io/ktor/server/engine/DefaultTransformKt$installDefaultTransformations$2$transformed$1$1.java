package io.ktor.server.engine;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import io.ktor.http.ParametersBuilder;
import io.ktor.http.content.PartData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "part", "Lio/ktor/http/content/PartData;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.engine.DefaultTransformKt$installDefaultTransformations$2$transformed$1$1", f = "DefaultTransform.kt", l = {}, m = "invokeSuspend")
public final class DefaultTransformKt$installDefaultTransformations$2$transformed$1$1 extends lwx implements Function2<PartData, Continuation<? super Unit>, Object> {
    final /* synthetic */ ParametersBuilder $this_build;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTransformKt$installDefaultTransformations$2$transformed$1$1(ParametersBuilder parametersBuilder, Continuation<? super DefaultTransformKt$installDefaultTransformations$2$transformed$1$1> continuation) {
        super(2, continuation);
        this.$this_build = parametersBuilder;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultTransformKt$installDefaultTransformations$2$transformed$1$1 defaultTransformKt$installDefaultTransformations$2$transformed$1$1 = new DefaultTransformKt$installDefaultTransformations$2$transformed$1$1(this.$this_build, continuation);
        defaultTransformKt$installDefaultTransformations$2$transformed$1$1.L$0 = obj;
        return defaultTransformKt$installDefaultTransformations$2$transformed$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PartData partData, Continuation<? super Unit> continuation) {
        return ((DefaultTransformKt$installDefaultTransformations$2$transformed$1$1) create(partData, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String name;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        PartData partData = (PartData) this.L$0;
        if ((partData instanceof PartData.FormItem) && (name = partData.getName()) != null) {
            this.$this_build.append(name, ((PartData.FormItem) partData).getValue());
        }
        partData.getDispose().invoke();
        return Unit.a;
    }
}
