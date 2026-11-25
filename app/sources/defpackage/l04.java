package defpackage;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l04 extends lwx implements Function2 {
    public final /* synthetic */ u4r h;
    public final /* synthetic */ w5x i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l04(u4r u4rVar, w5x w5xVar, Continuation continuation) {
        super(2, continuation);
        this.h = u4rVar;
        this.i = w5xVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new l04(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((l04) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        w5x w5xVar = this.i;
        float fFloatValue = ((Number) w5xVar.getValue()).floatValue();
        u4r u4rVar = this.h;
        if (fFloatValue > 0.1f) {
            u4rVar.setRenderEffect(RenderEffect.createBlurEffect(((Number) w5xVar.getValue()).floatValue(), ((Number) w5xVar.getValue()).floatValue(), Shader.TileMode.CLAMP));
        } else {
            u4rVar.setRenderEffect(null);
        }
        return Unit.a;
    }
}
