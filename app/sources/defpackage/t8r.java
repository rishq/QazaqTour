package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.qazaqtour.ui.settings.privacy.settings.PrivacySettingsFragment;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t8r extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ PrivacySettingsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t8r(Continuation continuation, PrivacySettingsFragment privacySettingsFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = privacySettingsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        PrivacySettingsFragment privacySettingsFragment = this.j;
        switch (b) {
            case 0:
                t8r t8rVar = new t8r(continuation, privacySettingsFragment, (byte) 0);
                t8rVar.i = obj;
                return t8rVar;
            default:
                t8r t8rVar2 = new t8r(continuation, privacySettingsFragment, (byte) 1);
                t8rVar2.i = obj;
                return t8rVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((t8r) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        int i;
        byte b = this.h;
        PrivacySettingsFragment privacySettingsFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                n9r n9rVar = (n9r) obj2;
                Context contextRequireContext = privacySettingsFragment.requireContext();
                contextRequireContext.getClass();
                l8i viewLifecycleOwner = privacySettingsFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                int i2 = 0;
                s8r s8rVar = new s8r(privacySettingsFragment, (byte) 0);
                boolean z2 = true;
                s8r s8rVar2 = new s8r(privacySettingsFragment, (byte) 1);
                n9rVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(se30.a);
                vei veiVarB = a.b();
                veiVarB.add(qe3.b);
                veiVarB.add(mb6.b);
                veiVarB.add(za6.b);
                veiVarB.add(qf5.c);
                veiVarB.add(oe.c);
                veiVarB.add(au7.c);
                veiVarB.add(fqi.c);
                veiVarB.add(mv20.c);
                arrayList.addAll(a.a(veiVarB));
                arrayList.addAll(huk.b);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    m8r m8rVar = (m8r) obj3;
                    if (m8rVar != null) {
                        if (m8rVar instanceof mb6) {
                            long j = i2;
                            String string = contextRequireContext.getString(((mb6) m8rVar).a);
                            string.getClass();
                            arrayList2.add(new d9r(new q8r(j, string), viewLifecycleOwner));
                        } else {
                            if (m8rVar instanceof za6) {
                                long j2 = i2;
                                String string2 = contextRequireContext.getString(((za6) m8rVar).a);
                                string2.getClass();
                                arrayList2.add(new z8r(new o8r(j2, string2), viewLifecycleOwner));
                            } else if (m8rVar instanceof l8r) {
                                long j3 = i2;
                                l8r l8rVar = (l8r) m8rVar;
                                PrivacyPreferenceType privacyPreferenceType = l8rVar.a;
                                String string3 = contextRequireContext.getString(l8rVar.b);
                                string3.getClass();
                                com.qazaqtour.invalid.localmunity.service.privacy.a aVarB = n9rVar.b(privacyPreferenceType);
                                aVarB.getClass();
                                com.qazaqtour.invalid.localmunity.service.privacy.a.b bVar = com.qazaqtour.invalid.localmunity.service.privacy.a.Companion;
                                z = z2;
                                if (aVarB.equals(bVar.getPUBLIC())) {
                                    i = R.string.privacy_preference_level_public;
                                } else if (aVarB.equals(bVar.getFOLLOWERS_ONLY())) {
                                    i = R.string.privacy_preference_level_followers_only;
                                } else if (aVarB.equals(bVar.getONLY_ME())) {
                                    i = R.string.privacy_preference_level_private;
                                } else if (aVarB.equals(bVar.getOFF())) {
                                    i = R.string.privacy_preference_level_no;
                                } else if (aVarB.equals(bVar.getON())) {
                                    i = R.string.privacy_preference_level_yes;
                                } else {
                                    i = aVarB.equals(com.qazaqtour.invalid.localmunity.service.privacy.a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
                                }
                                String string4 = contextRequireContext.getString(i);
                                string4.getClass();
                                arrayList2.add(new g9r(new r8r(j3, string3, privacyPreferenceType, string4, n9rVar.b(privacyPreferenceType)), viewLifecycleOwner, s8rVar));
                            } else {
                                z = z2;
                                if (m8rVar instanceof re3) {
                                    long j4 = ((re3) m8rVar).a;
                                    String string5 = contextRequireContext.getString(R.string.settings_privacy_manage_members_blocked);
                                    string5.getClass();
                                    arrayList2.add(new x8r(new n8r(j4, string5), viewLifecycleOwner, s8rVar2));
                                } else if (m8rVar instanceof pe3) {
                                    arrayList2.add(new c9r(new p8r(i2)));
                                } else if (m8rVar instanceof qe3) {
                                    arrayList2.add(new cg20(contextRequireContext, R.dimen.space_32));
                                }
                            }
                            z2 = z;
                            i2 = i3;
                        }
                        z = z2;
                        z2 = z;
                        i2 = i3;
                    }
                    k530.a();
                    return null;
                }
                boolean z3 = z2;
                ((w7f) privacySettingsFragment.g.getValue(privacySettingsFragment, PrivacySettingsFragment.i[z3 ? 1 : 0])).k(arrayList2, z3);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((k9r) obj2).a(privacySettingsFragment);
                return Unit.a;
        }
    }
}
