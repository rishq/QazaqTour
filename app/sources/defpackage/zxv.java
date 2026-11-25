package defpackage;

import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zxv extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ShareActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zxv(ShareActivity shareActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = shareActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ShareActivity shareActivity = this.j;
        switch (b) {
            case 0:
                zxv zxvVar = new zxv(shareActivity, continuation, (byte) 0);
                zxvVar.i = obj;
                return zxvVar;
            default:
                zxv zxvVar2 = new zxv(shareActivity, continuation, (byte) 1);
                zxvVar2.i = obj;
                return zxvVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        g3w g3wVar = (g3w) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((zxv) create(g3wVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        byte b = this.h;
        ShareActivity shareActivity = this.j;
        g3w g3wVar = (g3w) this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i = ShareActivity.I;
                mxt mxtVar = shareActivity.A;
                if (mxtVar != null) {
                    mxtVar.u(shareActivity, g3wVar, (mf4) shareActivity.G.getValue());
                    return Unit.a;
                }
                Intrinsics.l("shareUiEffectHandler");
                throw null;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i2 = ShareActivity.I;
                mxt mxtVar2 = shareActivity.A;
                if (mxtVar2 != null) {
                    mxtVar2.u(shareActivity, g3wVar, (t1x) shareActivity.F.getValue());
                    return Unit.a;
                }
                Intrinsics.l("shareUiEffectHandler");
                throw null;
        }
    }
}
