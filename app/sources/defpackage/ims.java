package defpackage;

import com.qazaqtour.qazaqtour.ui.referral.invite.ReferralInviteFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ims extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ReferralInviteFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ims(Continuation continuation, ReferralInviteFragment referralInviteFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = referralInviteFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ReferralInviteFragment referralInviteFragment = this.j;
        switch (b) {
            case 0:
                ims imsVar = new ims(continuation, referralInviteFragment, (byte) 0);
                imsVar.i = obj;
                return imsVar;
            default:
                ims imsVar2 = new ims(continuation, referralInviteFragment, (byte) 1);
                imsVar2.i = obj;
                return imsVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ims) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ReferralInviteFragment referralInviteFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj2).a(referralInviteFragment);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj2).a(referralInviteFragment);
                break;
        }
        return Unit.a;
    }
}
