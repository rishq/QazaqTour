package defpackage;

import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q6r extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ un8 j;
    public final /* synthetic */ k7i k;
    public final /* synthetic */ ycd l;
    public final /* synthetic */ PrivacyPreferenceChooserBottomSheetFragment m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q6r(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = privacyPreferenceChooserBottomSheetFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new q6r(this.j, this.k, this.l, continuation, this.m, (byte) 0);
            default:
                return new q6r(this.j, this.k, this.l, continuation, this.m, (byte) 1);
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
        return ((q6r) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = this.m;
        ycd ycdVar = this.l;
        k7i k7iVar = this.k;
        un8 un8Var = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    l8i l8iVar = (l8i) un8Var.c;
                    p6r p6rVar = new p6r(ycdVar, continuation, privacyPreferenceChooserBottomSheetFragment, (byte) 0);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, p6rVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    l8i l8iVar2 = (l8i) un8Var.c;
                    p6r p6rVar2 = new p6r(ycdVar, continuation, privacyPreferenceChooserBottomSheetFragment, b2);
                    this.i = true;
                    if (e78.Q(l8iVar2, k7iVar, p6rVar2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
