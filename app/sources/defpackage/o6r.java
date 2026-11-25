package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o6r extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ PrivacyPreferenceChooserBottomSheetFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o6r(Continuation continuation, PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = privacyPreferenceChooserBottomSheetFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = this.j;
        switch (b) {
            case 0:
                o6r o6rVar = new o6r(continuation, privacyPreferenceChooserBottomSheetFragment, (byte) 0);
                o6rVar.i = obj;
                return o6rVar;
            default:
                o6r o6rVar2 = new o6r(continuation, privacyPreferenceChooserBottomSheetFragment, (byte) 1);
                o6rVar2.i = obj;
                return o6rVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((o6r) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.h;
        PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((w6r) obj2).a(privacyPreferenceChooserBottomSheetFragment);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Context contextRequireContext = privacyPreferenceChooserBottomSheetFragment.requireContext();
                contextRequireContext.getClass();
                l8i viewLifecycleOwner = privacyPreferenceChooserBottomSheetFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                x7r x7rVar = (x7r) privacyPreferenceChooserBottomSheetFragment.d0().i.b.getValue();
                PrivacyPreferenceChooserConfiguration privacyPreferenceChooserConfiguration = (PrivacyPreferenceChooserConfiguration) privacyPreferenceChooserBottomSheetFragment.t.getValue();
                Class<z6r> cls = z6r.class;
                wyp wypVar = new wyp(1, privacyPreferenceChooserBottomSheetFragment.d0(), cls, "setPreference", "setPreference(Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceLevel;)V", 0, HttpConstants.CR);
                xyp xypVar = new xyp(0, privacyPreferenceChooserBottomSheetFragment.d0(), cls, "onPrivacyPreferenceSaveClick", "onPrivacyPreferenceSaveClick()V", 0, (byte) 15);
                x7rVar.getClass();
                privacyPreferenceChooserConfiguration.getClass();
                vei veiVarB = a.b();
                w7r w7rVar = com.qazaqtour.shared.privacy.level.domain.android.a.a;
                w7r w7rVarA = com.qazaqtour.shared.privacy.level.domain.android.a.a(x7rVar.a, privacyPreferenceChooserConfiguration);
                oao oaoVar = w7rVarA.a;
                oao oaoVar2 = w7rVarA.d;
                List list = w7rVarA.b;
                gm3 gm3Var = w7rVarA.c;
                String string = contextRequireContext.getString(oaoVar.b);
                string.getClass();
                String string2 = contextRequireContext.getString(oaoVar.c);
                string2.getClass();
                veiVarB.add(new g7r(new f7r(string, string2), viewLifecycleOwner));
                boolean z2 = x7rVar.c;
                if (z2) {
                    veiVarB.add(new n7r(viewLifecycleOwner));
                    z = true;
                } else {
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                    int i = 0;
                    for (Object obj3 : list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        b7r b7rVar = (b7r) obj3;
                        String string3 = contextRequireContext.getString(b7rVar.a);
                        string3.getClass();
                        String string4 = contextRequireContext.getString(b7rVar.b);
                        string4.getClass();
                        x7r x7rVar2 = x7rVar;
                        veiVarB.add(new r7r(new q7r(string3, string4, Intrinsics.f(x7rVar.b, b7rVar.c), i < list.size() + (-1), b7rVar.c), viewLifecycleOwner, wypVar));
                        arrayList.add(Boolean.TRUE);
                        x7rVar = x7rVar2;
                        i = i2;
                    }
                    z = true;
                    if (!(oaoVar2 instanceof a7r)) {
                        veiVarB.add(new v8q(oaoVar2, viewLifecycleOwner));
                    }
                }
                String string5 = contextRequireContext.getString(gm3Var.c);
                string5.getClass();
                veiVarB.add(new l6r(new k6r(string5, !z2), viewLifecycleOwner, xypVar));
                privacyPreferenceChooserBottomSheetFragment.u.k(a.a(veiVarB), z);
                return Unit.a;
        }
    }
}
