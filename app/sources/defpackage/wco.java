package defpackage;

import android.os.Bundle;
import androidx.preference.Preference;
import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.community.service.privacy.a;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.StyleLoaded;
import com.mapbox.maps.StyleLoadedCallback;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wco implements x3e, StyleLoadedCallback, bzq, ryd, Expected.Action, ga3 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wco(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (f36.a) ((ixn) obj2).invoke(obj);
            case 1:
                obj.getClass();
                return (lgw) ((egn) obj2).invoke(obj);
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 10:
            case 13:
            case 14:
            case 15:
            default:
                int i = RecordingDetailActivity.B1;
                obj.getClass();
                return (njn) ((e9s) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (List) ((v3q) obj2).invoke(obj);
            case 8:
                obj.getClass();
                return (xd5) ((egn) obj2).invoke(obj);
            case 9:
                return (lgw) ((le2) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (scr) ((egn) obj2).invoke(obj);
            case 12:
                obj.getClass();
                return (xcr) ((ucr) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (Map) ((jtr) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (e56) ((jtr) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (xd5) ((voi) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (Pair) ((w94) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (List) ((yyq) obj2).invoke(obj);
            case 21:
                int i2 = RecordingDetailActivity.B1;
                obj.getClass();
                return (njn) ((e9s) obj2).invoke(obj);
            case 22:
                int i3 = RecordingDetailActivity.B1;
                obj.getClass();
                return (d4y) ((jtr) obj2).invoke(obj);
            case 23:
                int i4 = RecordingDetailActivity.B1;
                obj.getClass();
                return (njn) ((yyq) obj2).invoke(obj);
            case 24:
                int i5 = RecordingDetailActivity.B1;
                obj.getClass();
                return (njn) ((yyq) obj2).invoke(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                int i6 = RecordingDetailActivity.B1;
                obj.getClass();
                return (njn) ((e9s) obj2).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                int i7 = RecordingDetailActivity.B1;
                obj.getClass();
                return (njn) ((e9s) obj2).invoke(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                int i8 = RecordingDetailActivity.B1;
                obj.getClass();
                return (njn) ((e9s) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                int i9 = RecordingDetailActivity.B1;
                obj.getClass();
                return (njn) ((e9s) obj2).invoke(obj);
        }
    }

    @Override // defpackage.ryd
    public void d(Bundle bundle, String str) {
        n9r n9rVarA;
        PrivacySettingsFragment privacySettingsFragment = (PrivacySettingsFragment) this.c;
        vs5 vs5Var = PrivacySettingsFragment.h;
        bundle.getClass();
        Serializable serializable = bundle.getSerializable("privacy_preference_result");
        Continuation continuation = null;
        r6r r6rVar = serializable instanceof r6r ? (r6r) serializable : null;
        if (r6rVar != null) {
            PrivacyPreferenceType privacyPreferenceType = r6rVar.d;
            m9r m9rVarT = privacySettingsFragment.T();
            y.a("PrivacySettingsViewModel", "Save preference: " + r6rVar);
            k8r k8rVar = m9rVarT.c;
            a aVar = r6rVar.c;
            k8rVar.getClass();
            privacyPreferenceType.getClass();
            aVar.getClass();
            ln1.f0(k8rVar.f, null, null, new j8r(k8rVar, privacyPreferenceType, aVar, continuation, (byte) 1), 3);
            e6x e6xVar = m9rVarT.k;
            o9r o9rVar = m9rVarT.e;
            n9r n9rVarB6 = m9rVarT.B6();
            o9rVar.getClass();
            n9rVarB6.getClass();
            if (privacyPreferenceType.equals(PrivacyPreferenceType.CommunityFollowerRequests.INSTANCE)) {
                n9rVarA = n9r.a(n9rVarB6, false, aVar, null, null, null, null, null, null, 253);
                aVar = aVar;
            } else if (privacyPreferenceType.equals(PrivacyPreferenceType.YourCommunity.INSTANCE)) {
                n9rVarA = n9r.a(n9rVarB6, false, null, aVar, null, null, null, null, null, 251);
                aVar = aVar;
            } else if (privacyPreferenceType.equals(PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE)) {
                n9rVarA = n9r.a(n9rVarB6, false, null, null, aVar, null, null, null, null, 247);
                aVar = aVar;
            } else if (privacyPreferenceType.equals(PrivacyPreferenceType.RecordingsDefault.INSTANCE)) {
                n9rVarA = n9r.a(n9rVarB6, false, null, null, null, aVar, null, null, null, 239);
            } else if (privacyPreferenceType.equals(PrivacyPreferenceType.MapsDefault.INSTANCE)) {
                n9rVarA = n9r.a(n9rVarB6, false, null, null, null, null, aVar, null, null, 223);
                aVar = aVar;
            } else if (privacyPreferenceType.equals(PrivacyPreferenceType.ListsDefault.INSTANCE)) {
                n9rVarA = n9r.a(n9rVarB6, false, null, null, null, null, null, aVar, null, 191);
                aVar = aVar;
            } else if (!privacyPreferenceType.equals(PrivacyPreferenceType.WaypointsDefault.INSTANCE)) {
                lr6.i(privacyPreferenceType, "ViewState does not support type: ");
                return;
            } else {
                n9rVarA = n9r.a(n9rVarB6, false, null, null, null, null, null, null, aVar, ModuleDescriptor.MODULE_VERSION);
                aVar = aVar;
            }
            e6xVar.getClass();
            e6xVar.m(null, n9rVarA);
            if (!privacyPreferenceType.equals(PrivacyPreferenceType.WaypointsDefault.INSTANCE) || Intrinsics.f(r6rVar.b, aVar)) {
                return;
            }
            ln1.f0(a930.G(m9rVarT), null, null, new riq((Object) m9rVarT, (Object) r6rVar, continuation, (byte) 6), 3);
        }
    }

    @Override // defpackage.bzq
    public void r(Preference preference) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 5:
                y.a("AllTrailsSettingsFragment", "Advanced settings clicked");
                vzq.a("advanced");
                ((wzq) obj).a.invoke();
                break;
            case 6:
                y.a("AllTrailsSettingsFragment", "Deleting account");
                vzq.a("delete_account");
                ((zv) ((xzq) obj).d).invoke();
                break;
            default:
                y.a("AllTrailsSettingsFragment", "Log out clicked");
                vzq.a("logout");
                ((j00) ((xzq) obj).d).invoke();
                break;
        }
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        zwr zwrVar = (zwr) this.c;
        zwrVar.getClass();
        ((None) obj).getClass();
        MapboxLogger.logD("RainStateApplier", "Added rain: " + zwrVar);
        zwrVar.d = true;
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded styleLoaded) {
        ((uhl) this.c).setValue(Boolean.TRUE);
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        wwp wwpVar = (wwp) this.c;
        Map map = (Map) obj;
        map.getClass();
        obj2.getClass();
        return (Map) wwpVar.invoke(map, obj2);
    }
}
