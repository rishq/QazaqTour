package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f8r extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ k8r j;
    public final /* synthetic */ PrivacyPreferenceType k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8r(k8r k8rVar, PrivacyPreferenceType privacyPreferenceType, Continuation continuation) {
        super(2, continuation);
        this.j = k8rVar;
        this.k = privacyPreferenceType;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        PrivacyPreferenceType privacyPreferenceType = this.k;
        k8r k8rVar = this.j;
        switch (b) {
            case 0:
                return new f8r(privacyPreferenceType, k8rVar, continuation);
            default:
                return new f8r(k8rVar, privacyPreferenceType, continuation);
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
        return ((f8r) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        List listJ;
        byte b = this.h;
        PrivacyPreferenceType privacyPreferenceType = this.k;
        k8r k8rVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    y.e("PrivacyPreferenceWorker", "getPreference: " + privacyPreferenceType);
                    this.i = true;
                    obj = k8rVar.h(privacyPreferenceType, this);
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
                a aVar = (a) obj;
                y.e("PrivacyPreferenceWorker", "getPossibleLevels: " + privacyPreferenceType);
                int i = y7r.a[privacyPreferenceType.getPrivacyPreferenceDataType().ordinal()];
                if (i == 1) {
                    a.b bVar = a.Companion;
                    listJ = iz4.j(bVar.getPUBLIC(), bVar.getFOLLOWERS_ONLY(), bVar.getONLY_ME());
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    a.b bVar2 = a.Companion;
                    listJ = iz4.j(bVar2.getON(), bVar2.getOFF());
                }
                return new s7r(aVar, listJ);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Serializable serializableH = k8rVar.h(privacyPreferenceType, this);
                    return serializableH == vo6Var2 ? vo6Var2 : serializableH;
                }
                if (z2) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8r(PrivacyPreferenceType privacyPreferenceType, k8r k8rVar, Continuation continuation) {
        super(2, continuation);
        this.k = privacyPreferenceType;
        this.j = k8rVar;
    }
}
