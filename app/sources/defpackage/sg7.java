package defpackage;

import com.qazaqtour.shared.flexmap.android.models.FlexMapPadding$Dp;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sg7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ float i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sg7(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                sg7 sg7Var = new sg7((hqw) this.j, continuation, (byte) 0);
                sg7Var.i = ((Number) obj).floatValue();
                return sg7Var;
            default:
                sg7 sg7Var2 = new sg7((uad) this.j, continuation, (byte) 1);
                sg7Var2.i = ((fp9) obj).b;
                return sg7Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((sg7) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                float f = ((fp9) obj).b;
                sg7 sg7Var = new sg7((uad) this.j, (Continuation) obj2, (byte) 1);
                sg7Var.i = f;
                return sg7Var.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.j;
        float f = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((hqw) obj2).h((int) f);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((uad) obj2).J4(new d8d(new FlexMapPadding$Dp(12, 24.0f, f, 0.0f), new FlexMapPadding$Dp(15, 0.0f, 0.0f, 0.0f)));
                break;
        }
        return Unit.a;
    }
}
