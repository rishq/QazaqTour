package defpackage;

import com.qazaqtour.qazaqtour.BaseTrailPhotoUploadFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b73 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ BaseTrailPhotoUploadFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b73(BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = baseTrailPhotoUploadFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment = this.j;
        switch (b) {
            case 0:
                return new b73(baseTrailPhotoUploadFragment, continuation, (byte) 0);
            case 1:
                return new b73(baseTrailPhotoUploadFragment, continuation, (byte) 1);
            default:
                return new b73(baseTrailPhotoUploadFragment, continuation, (byte) 2);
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
        return ((b73) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    Object objE0 = baseTrailPhotoUploadFragment.e0(this);
                    return objE0 == vo6Var ? vo6Var : objE0;
                }
                if (z) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Object objE1 = baseTrailPhotoUploadFragment.e0(this);
                    return objE1 == vo6Var2 ? vo6Var2 : objE1;
                }
                if (z2) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    yvx yvxVar = baseTrailPhotoUploadFragment.q;
                    if (yvxVar == null) {
                        Intrinsics.l("surveyPlatform");
                        throw null;
                    }
                    this.i = true;
                    aaa aaaVar = aaa.b;
                    aaaVar.getClass();
                    if (yvxVar.f("Trail_Photos_Upload_Success", aaaVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
