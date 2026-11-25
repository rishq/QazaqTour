package defpackage;

import android.os.Bundle;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.BasePhotoUploadFragment;
import com.qazaqtour.invalid.localponent.ProgressDialogFragment;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.map.BaseMapPhotoUploadFragment;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m00 implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m00(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) throws Exception {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                ((i00) obj2).invoke(obj);
                break;
            case 1:
                BaseFragment baseFragment = (BaseFragment) obj2;
                try {
                    if (((Boolean) obj).booleanValue()) {
                        y childFragmentManager = baseFragment.getChildFragmentManager();
                        childFragmentManager.getClass();
                        if (childFragmentManager.F("ProgressDialogFragment") == null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("KEY_MESSAGE", null);
                            bundle.putBoolean("KEY_CANCELABLE", false);
                            ProgressDialogFragment progressDialogFragment = new ProgressDialogFragment();
                            progressDialogFragment.setArguments(bundle);
                            progressDialogFragment.b0(childFragmentManager, "ProgressDialogFragment");
                        }
                    } else {
                        baseFragment.T();
                    }
                } catch (Exception e) {
                    y.b("BaseFragment", "Error handling progress indicator change", e);
                    return;
                }
                break;
            case 2:
                ((uf) obj2).invoke(obj);
                break;
            case 3:
                ((BaseMapPhotoUploadFragment) obj2).h0((a8k) obj);
                break;
            case 4:
                BasePhotoUploadFragment basePhotoUploadFragment = (BasePhotoUploadFragment) obj2;
                File file = (File) obj;
                if (file != null) {
                    w7.d(basePhotoUploadFragment.requireContext(), file);
                }
                break;
            case 5:
                dgh[] dghVarArr = BaseShareFragment.r;
                ((o1) obj2).invoke(obj);
                break;
            case 6:
                dgh[] dghVarArr2 = BaseShareFragment.r;
                ((q63) obj2).invoke(obj);
                break;
            case 7:
                dgh[] dghVarArr3 = BaseShareFragment.r;
                ((q63) obj2).invoke(obj);
                break;
            case 8:
                ((lr) obj2).invoke(obj);
                break;
            case 9:
                ((y63) obj2).invoke(obj);
                break;
            case 10:
                ((y63) obj2).invoke(obj);
                break;
            case 11:
                ((r36) obj2).invoke(obj);
                break;
            case 12:
                ((id6) obj2).invoke(obj);
                break;
            case 13:
                ((id6) obj2).invoke(obj);
                break;
            case 14:
                ((ai) obj2).invoke(obj);
                break;
            case 15:
                ((yb8) obj2).invoke(obj);
                break;
            case 16:
                ((h8c) obj2).invoke(obj);
                break;
            case 17:
                ((h8c) obj2).invoke(obj);
                break;
            case 18:
                ((h8c) obj2).invoke(obj);
                break;
            case 19:
                ((rjb) obj2).invoke(obj);
                break;
            case 20:
                ((oq9) obj2).invoke(obj);
                break;
            case 21:
                ((awc) obj2).invoke(obj);
                break;
            case 22:
                ((b6a) obj2).invoke(obj);
                break;
            case 23:
                ((dkd) obj2).invoke(obj);
                break;
            case 24:
                ((dkd) obj2).invoke(obj);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((dkd) obj2).invoke(obj);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((rg3) obj2).invoke(obj);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((pni) obj2).invoke(obj);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((gd8) obj2).invoke(obj);
                break;
            default:
                ((nwh) obj2).invoke(obj);
                break;
        }
    }
}
