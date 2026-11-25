package defpackage;

import androidx.compose.foundation.gestures.GestureCancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pjw extends lwx implements y3e {
    public boolean h;
    public /* synthetic */ s3r i;
    public /* synthetic */ long j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ float l;
    public final /* synthetic */ uhl m;
    public final /* synthetic */ w5x n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pjw(boolean z, float f, uhl uhlVar, w5x w5xVar, Continuation continuation) {
        super(3, continuation);
        this.k = z;
        this.l = f;
        this.m = uhlVar;
        this.n = w5xVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((z1o) obj2).a;
        uhl uhlVar = this.m;
        w5x w5xVar = this.n;
        pjw pjwVar = new pjw(this.k, this.l, uhlVar, w5xVar, (Continuation) obj3);
        pjwVar.i = (s3r) obj;
        pjwVar.j = j;
        return pjwVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        float fIntBitsToFloat;
        s3r s3rVar = this.i;
        long j = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        uhl uhlVar = this.m;
        try {
            if (!z) {
                hzg.W(obj);
                if (this.k) {
                    fIntBitsToFloat = this.l - Float.intBitsToFloat((int) (j >> 32));
                } else {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                }
                uhlVar.setValue(new Float(fIntBitsToFloat - ((Number) this.n.getValue()).floatValue()));
                this.i = null;
                this.j = j;
                this.h = true;
                if (s3rVar.k(this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
        } catch (GestureCancellationException unused) {
            uhlVar.setValue(new Float(0.0f));
        }
        return Unit.a;
    }
}
