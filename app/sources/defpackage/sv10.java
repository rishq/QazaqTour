package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sv10 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ String j;
    public final /* synthetic */ tv10 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv10(tv10 tv10Var, String str, Continuation continuation) {
        super(2, continuation);
        this.k = tv10Var;
        this.j = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        tv10 tv10Var = this.k;
        String str = this.j;
        switch (b) {
            case 0:
                return new sv10(tv10Var, str, continuation);
            default:
                return new sv10(str, tv10Var, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((sv10) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        tv10 tv10Var = this.k;
        String str = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ycd responseForImageUrl = tv10Var.b.getResponseForImageUrl(str);
                    this.i = true;
                    obj = cn3.M(responseForImageUrl, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                tv10Var.c.h("USER_PROFILE_IMAGE_IS_PLACEHOLDER", Boolean.parseBoolean(((kbt) obj).g.f("x-placeholder")));
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        sv10 sv10Var = new sv10(tv10Var, str, (Continuation) null);
                        this.i = true;
                        if (isi.Y(10000L, sv10Var, this) == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    break;
                } catch (TimeoutCancellationException unused) {
                    y.c("UserDetailsUIEvents", "UserProfileImageUpdated: The glide request took too long to complete. Not storing placeholder information about this profile photo: " + str, true);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv10(String str, tv10 tv10Var, Continuation continuation) {
        super(2, continuation);
        this.j = str;
        this.k = tv10Var;
    }
}
