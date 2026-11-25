package defpackage;

import androidx.health.platform.client.impl.data.ProtoParcelable;
import androidx.health.platform.client.proto.a;
import androidx.health.platform.client.proto.l;
import com.alltrails.alltrails.community.notifications.NotificationsInboxFragment;
import com.alltrails.alltrails.ui.navigator.listselection.ListSelectionFragment;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import com.alltrails.alltrails.ui.reviews.RecentReviewsDialogFragment;
import com.alltrails.alltrails.ui.settings.notifications.NotificationSettingsFragment;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.alltrails.alltrails.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.alltrails.alltrails.util.debugdrawer.loglevel.LogLevelPickerFragment;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.mapbox.maps.CameraOptions;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dni extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dni(Object obj, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        guh guhVar = null;
        Object obj = this.i;
        switch (b) {
            case 0:
                return (ListSelectionFragment) obj;
            case 1:
                return (ol20) ((dni) obj).invoke();
            case 2:
                return (LiveShareSettingsFragment) obj;
            case 3:
                return (ol20) ((dni) obj).invoke();
            case 4:
                return (ol20) ((z4j) obj).invoke();
            case 5:
                return (LogLevelPickerFragment) obj;
            case 6:
                return (ol20) ((dni) obj).invoke();
            case 7:
                return Float.valueOf(((Number) ((rkj) obj).getValue()).floatValue());
            case 8:
                m04 m04VarD = isg.D(((psj) obj).a);
                CameraOptions.Builder builder = new CameraOptions.Builder();
                builder.bearing(Double.valueOf(0.0d));
                CameraOptions cameraOptionsBuild = builder.build();
                cameraOptionsBuild.getClass();
                Unit unit = Unit.a;
                ((z04) m04VarD).d(cameraOptionsBuild, new soj("Maps-Gestures", null, null, null), null);
                return Unit.a;
            case 9:
                rek rekVar = new rek();
                ((gzh) obj).invoke(rekVar);
                return rekVar;
            case 10:
                rek rekVar2 = new rek();
                ((gzh) obj).invoke(rekVar2);
                return rekVar2;
            case 11:
                return (ol20) ((z2k) obj).invoke();
            case 12:
                return ((w04) obj).invoke();
            case 13:
                w4n w4nVar = (w4n) obj;
                k74 k74Var = w4nVar.I;
                k74Var.getClass();
                w4nVar.c1(k74Var, w4nVar.H);
                return Unit.a;
            case 14:
                return (NotificationSettingsFragment) obj;
            case 15:
                return (ol20) ((dni) obj).invoke();
            case 16:
                return (NotificationsInboxFragment) obj;
            case 17:
                return (ol20) ((dni) obj).invoke();
            case 18:
                return (ol20) ((sco) obj).invoke();
            case 19:
                return (ol20) ((sco) obj).invoke();
            case 20:
                return (PlusWelcomeFragment) obj;
            case 21:
                return (ol20) ((dni) obj).invoke();
            case 22:
                bwq bwqVar = (bwq) obj;
                guh parentLayoutCoordinates = bwqVar.getParentLayoutCoordinates();
                if (parentLayoutCoordinates != null && parentLayoutCoordinates.h()) {
                    guhVar = parentLayoutCoordinates;
                }
                return Boolean.valueOf((guhVar == null || bwqVar.m40getPopupContentSizebOM6tXw() == null) ? false : true);
            case 23:
                return (PrivacyPreferenceChooserBottomSheetFragment) obj;
            case 24:
                return (ol20) ((dni) obj).invoke();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return (PrivacySettingsFragment) obj;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return (ol20) ((dni) obj).invoke();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                a aVarA = ((ProtoParcelable) obj).a();
                aVarA.getClass();
                try {
                    int iA = ((l) aVarA).a(null);
                    byte[] bArr = new byte[iA];
                    ls4 ls4Var = new ls4(bArr, iA);
                    aVarA.b(ls4Var);
                    if (iA - ls4Var.d == 0) {
                        return bArr;
                    }
                    throw new IllegalStateException("Did not write as much data as expected.");
                } catch (IOException e) {
                    throw new RuntimeException("Serializing " + aVarA.getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return (RecentReviewsDialogFragment) obj;
            default:
                return (ol20) ((dni) obj).invoke();
        }
    }
}
