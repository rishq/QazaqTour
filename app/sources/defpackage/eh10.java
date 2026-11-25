package defpackage;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eh10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ els i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh10(els elsVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = elsVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new eh10(this.i, continuation, (byte) 0);
            case 1:
                return new eh10(this.i, continuation, (byte) 1);
            default:
                return new eh10(this.i, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((eh10) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        els elsVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new BufferedInputStream(new FileInputStream(((ch10) elsVar.b).d));
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mj6 mj6Var = til.a;
                til.a((ch10) elsVar.b, true);
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mj6 mj6Var2 = til.a;
                til.a((ch10) elsVar.b, false);
                return Unit.a;
        }
    }
}
