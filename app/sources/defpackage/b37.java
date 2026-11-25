package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b37 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ short j;
    public final /* synthetic */ ov9 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int, short] */
    public b37(byte b, long j, ov9 ov9Var, Continuation continuation) {
        super(1, continuation);
        this.h = b;
        switch (b) {
            case 1:
                this.j = (int) j;
                this.k = ov9Var;
                super(1, continuation);
                break;
            default:
                this.j = (int) j;
                this.k = ov9Var;
                break;
        }
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        short s = this.j;
        switch (b) {
            case 0:
                return new b37((byte) 0, s, this.k, continuation);
            default:
                return new b37((byte) 1, s, this.k, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((b37) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ov9 ov9Var = this.k;
        short s = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                a37 a37Var = new a37(ov9Var, null, (byte) 0);
                this.i = true;
                Object objY = isi.Y(s, a37Var, this);
                return objY == vo6Var ? vo6Var : objY;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                a37 a37Var2 = new a37(ov9Var, null, (byte) 2);
                this.i = true;
                Object objY2 = isi.Y(s, a37Var2, this);
                return objY2 == vo6Var2 ? vo6Var2 : objY2;
        }
    }
}
