package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.qazaqtour.qazaqtour.ui.contentlist.components.alertdialog.ListActionModalDialogFragment;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.ListItemIncompatiblePrivacyLevelDialog;
import com.qazaqtour.qazaqtour.ui.trail.MapAlreadyDownloadedDialog;
import com.qazaqtour.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuErrorDialog;
import com.qazaqtour.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuOfflineDialog;
import com.qazaqtour.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuWifiOnlyDownloadDialog;
import com.qazaqtour.navigator.liveshare.ui.LiveShareExpiringLinkDialog;
import com.qazaqtour.navigator.liveshare.ui.LiveShareExtendEndTimeDialog;
import com.qazaqtour.navigator.liveshare.ui.LiveShareIntroScreen;
import com.qazaqtour.ui.alerts.compose.UiAlertDialogFragment;
import com.qazaqtour.ui.alerts.compose.UiAlertSnackbarDialogFragment;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hpg implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ hpg(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = false;
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                eg4.r((rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj;
                y yVar = (y) obj2;
                inviteInformationModalDialog.getClass();
                yVar.getClass();
                inviteInformationModalDialog.b0(yVar, "InviteInformationModalDialog");
                return Unit.a;
            case 2:
                guh guhVar = (guh) obj;
                int iIntValue = ((Integer) obj2).intValue();
                guhVar.getClass();
                int iG = (int) (guhVar.g() >> 32);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (guhVar.V(0L) >> 32));
                float f = iG + fIntBitsToFloat;
                zis zisVarK = szr.k(guhVar, true);
                float f2 = zisVarK.a;
                float f3 = (iIntValue * iG) / 100;
                if (zisVarK.c - fIntBitsToFloat >= f3 && f2 <= f - f3) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                guh guhVar2 = (guh) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                guhVar2.getClass();
                int iG2 = (int) (guhVar2.g() & 4294967295L);
                int i = (iIntValue2 * iG2) / 100;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (guhVar2.V(0L) & 4294967295L));
                float f4 = iG2 + fIntBitsToFloat2;
                zis zisVarK2 = szr.k(guhVar2, true);
                float f5 = zisVarK2.b;
                float f6 = i;
                if (zisVarK2.d - fIntBitsToFloat2 >= f6 && f5 <= f4 - f6) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                ((Integer) obj2).getClass();
                doj.r((rk5) obj, p45.i0(7));
                return Unit.a;
            case 5:
                LayerMenuErrorDialog layerMenuErrorDialog = (LayerMenuErrorDialog) obj;
                y yVar2 = (y) obj2;
                layerMenuErrorDialog.getClass();
                yVar2.getClass();
                layerMenuErrorDialog.b0(yVar2, "LayerMenuErrorDialog");
                return Unit.a;
            case 6:
                LayerMenuOfflineDialog layerMenuOfflineDialog = (LayerMenuOfflineDialog) obj;
                y yVar3 = (y) obj2;
                layerMenuOfflineDialog.getClass();
                yVar3.getClass();
                layerMenuOfflineDialog.b0(yVar3, "LayerMenuOfflineDialog");
                return Unit.a;
            case 7:
                LayerMenuWifiOnlyDownloadDialog layerMenuWifiOnlyDownloadDialog = (LayerMenuWifiOnlyDownloadDialog) obj;
                y yVar4 = (y) obj2;
                layerMenuWifiOnlyDownloadDialog.getClass();
                yVar4.getClass();
                layerMenuWifiOnlyDownloadDialog.b0(yVar4, "LayerMenuWifiOnlyDownloadDialog");
                return Unit.a;
            case 8:
                ((Integer) obj2).intValue();
                return new d5f(pjf.m(1));
            case 9:
                ywh ywhVar = (ywh) obj2;
                return iz4.j(Integer.valueOf(ywhVar.d.k()), Integer.valueOf(ywhVar.d.l()));
            case 10:
                Map mapE = ((q1i) obj2).e();
                if (mapE.isEmpty()) {
                    return null;
                }
                return mapE;
            case 11:
                ListActionModalDialogFragment listActionModalDialogFragment = (ListActionModalDialogFragment) obj;
                y yVar5 = (y) obj2;
                listActionModalDialogFragment.getClass();
                yVar5.getClass();
                listActionModalDialogFragment.b0(yVar5, "ListActionModalDialogFragment");
                return Unit.a;
            case 12:
                ListItemIncompatiblePrivacyLevelDialog listItemIncompatiblePrivacyLevelDialog = (ListItemIncompatiblePrivacyLevelDialog) obj;
                y yVar6 = (y) obj2;
                listItemIncompatiblePrivacyLevelDialog.getClass();
                yVar6.getClass();
                listItemIncompatiblePrivacyLevelDialog.b0(yVar6, "ListItemIncompatiblePrivacyLevelDialogFragment");
                return Unit.a;
            case 13:
                sli sliVar = (sli) obj2;
                ((twh) obj).getClass();
                sliVar.getClass();
                return new d5f((Intrinsics.f(sliVar, oli.a) || Intrinsics.f(sliVar, pli.a)) ? pjf.m(2) : pjf.m(1));
            case 14:
                return new Pair(obj, obj2);
            case 15:
                LiveShareExpiringLinkDialog liveShareExpiringLinkDialog = (LiveShareExpiringLinkDialog) obj;
                y yVar7 = (y) obj2;
                liveShareExpiringLinkDialog.getClass();
                yVar7.getClass();
                liveShareExpiringLinkDialog.b0(yVar7, "LiveShareExpiringLinkDialog");
                return Unit.a;
            case 16:
                LiveShareExtendEndTimeDialog liveShareExtendEndTimeDialog = (LiveShareExtendEndTimeDialog) obj;
                y yVar8 = (y) obj2;
                liveShareExtendEndTimeDialog.getClass();
                yVar8.getClass();
                liveShareExtendEndTimeDialog.b0(yVar8, "LiveShareExpiringLinkDialog");
                return Unit.a;
            case 17:
                LiveShareIntroScreen liveShareIntroScreen = (LiveShareIntroScreen) obj;
                y yVar9 = (y) obj2;
                liveShareIntroScreen.getClass();
                yVar9.getClass();
                liveShareIntroScreen.b0(yVar9, "LiveShareIntroDialog");
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                q2j.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                q2j.v((rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                q2j.g((rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                q2j.n((rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                q2j.o((rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                r2j.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                s2j.h((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                t2j.h((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                b3j.b((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                UiAlertDialogFragment uiAlertDialogFragment = (UiAlertDialogFragment) obj;
                y yVar10 = (y) obj2;
                uiAlertDialogFragment.getClass();
                yVar10.getClass();
                uiAlertDialogFragment.b0(yVar10, "UiAlertDialogFragment");
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                UiAlertSnackbarDialogFragment uiAlertSnackbarDialogFragment = (UiAlertSnackbarDialogFragment) obj;
                y yVar11 = (y) obj2;
                uiAlertSnackbarDialogFragment.getClass();
                yVar11.getClass();
                yVar11.getClass();
                uiAlertSnackbarDialogFragment.b0(yVar11, "UiAlertSnackbarDialogFragment");
                return Unit.a;
            default:
                MapAlreadyDownloadedDialog mapAlreadyDownloadedDialog = (MapAlreadyDownloadedDialog) obj;
                y yVar12 = (y) obj2;
                mapAlreadyDownloadedDialog.getClass();
                yVar12.getClass();
                mapAlreadyDownloadedDialog.b0(yVar12, "MapAlreadyDownloadedDialog");
                return Unit.a;
        }
    }

    public /* synthetic */ hpg(int i, byte b) {
        this.b = b;
    }
}
