package defpackage;

import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.community.service.privacy.a;
import com.alltrails.alltrails.ui.settings.privacy.settings.PrivacySettingsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s8r implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PrivacySettingsFragment c;

    public /* synthetic */ s8r(PrivacySettingsFragment privacySettingsFragment, byte b) {
        this.b = b;
        this.c = privacySettingsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        a aVar;
        byte b = this.b;
        PrivacySettingsFragment privacySettingsFragment = this.c;
        switch (b) {
            case 0:
                PrivacyPreferenceType privacyPreferenceType = (PrivacyPreferenceType) obj;
                privacyPreferenceType.getClass();
                vs5 vs5Var = PrivacySettingsFragment.h;
                m9r m9rVarT = privacySettingsFragment.T();
                cl20 cl20Var = m9rVarT.i;
                l9r l9rVar = m9rVarT.f;
                if (privacyPreferenceType instanceof PrivacyPreferenceType.CommunityFollowerRequests) {
                    aVar = m9rVarT.B6().b;
                } else if (privacyPreferenceType instanceof PrivacyPreferenceType.YourCommunity) {
                    aVar = m9rVarT.B6().c;
                } else if (privacyPreferenceType instanceof PrivacyPreferenceType.CompletedTrailsDefault) {
                    aVar = m9rVarT.B6().d;
                } else if (privacyPreferenceType instanceof PrivacyPreferenceType.RecordingsDefault) {
                    aVar = m9rVarT.B6().e;
                } else if (privacyPreferenceType instanceof PrivacyPreferenceType.MapsDefault) {
                    aVar = m9rVarT.B6().f;
                } else if (privacyPreferenceType instanceof PrivacyPreferenceType.ListsDefault) {
                    aVar = m9rVarT.B6().g;
                } else {
                    if (!(privacyPreferenceType instanceof PrivacyPreferenceType.WaypointsDefault)) {
                        lr6.i(privacyPreferenceType, "Unable to get current level for unsupported type: ");
                        return null;
                    }
                    aVar = m9rVarT.B6().h;
                }
                l9rVar.getClass();
                aVar.getClass();
                cl20Var.b(new i9r(privacyPreferenceType, aVar));
                return Unit.a;
            default:
                long jLongValue = ((Number) obj).longValue();
                vs5 vs5Var2 = PrivacySettingsFragment.h;
                m9r m9rVarT2 = privacySettingsFragment.T();
                if (jLongValue == re3.b.a) {
                    cl20 cl20Var2 = m9rVarT2.i;
                    m9rVarT2.f.getClass();
                    cl20Var2.b(j9r.a);
                }
                return Unit.a;
        }
    }
}
