package defpackage;

import com.qazaqtour.qazaqtour.ui.ads.InterstitialAdActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.qazaqtour.qazaqtour.ui.map.util.mapcontrols.MapControlsFragment;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditActivity;
import com.qazaqtour.qazaqtour.ui.user.profile.ProfileActivity;
import com.qazaqtour.inspiration.content.ui.InspirationalContentActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeFragment;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yz7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;

    public /* synthetic */ yz7(p28 p28Var, byte b) {
        this.a = b;
        this.b = p28Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new hy7(p28Var, new fv5());
            case 1:
                return new zz7(p28Var, new wku((byte) 4), new mr5(), (HomepageActivity) obj);
            case 2:
                return new c08(p28Var, new vs5(), new pk5((byte) 27), (InspirationalContentActivity) obj);
            case 3:
                return new xy7(p28Var, new pv5(), (InterstitialAdActivity) obj);
            case 4:
                return new jy7(p28Var, b2);
            case 5:
                return new ky7(p28Var, b2);
            case 6:
                return new ly7(p28Var, b2);
            case 7:
                return new py7(p28Var, b2);
            case 8:
                return new xy7(p28Var, new mr5(), (MapControlsFragment) obj);
            case 9:
                return new sy7(p28Var, b2);
            case 10:
                return new xz7(p28Var, new us5((byte) 18, false), (MapLayerMenuSheetFragment) obj);
            case 11:
                return new ez7(p28Var, b2);
            case 12:
                return new fz7(p28Var, b2);
            case 13:
                return new p08(p28Var);
            case 14:
                mr5 mr5Var = new mr5();
                ir5 ir5Var = new ir5();
                mr5 mr5Var2 = new mr5();
                gsv gsvVar = new gsv((byte) 23);
                vo5 vo5Var = new vo5();
                fv5 fv5Var = new fv5();
                return new y08(this.b, mr5Var, ir5Var, mr5Var2, gsvVar, vo5Var, fv5Var, (NavigatorActivity) obj);
            case 15:
                return new sx7(p28Var, new vo5(), new pk5((byte) 27), (ObservationsActivity) obj);
            case 16:
                return new ty7(p28Var, (byte) 1);
            case 17:
                return new j18(p28Var, new pw5(), new pk5((byte) 27), (OutdoorLensActivity) obj);
            case 18:
                wku wkuVar = new wku((byte) 4);
                pk5 pk5Var = new pk5((byte) 27);
                pw5 pw5Var = new pw5();
                sx5 sx5Var = new sx5();
                return new m18(this.b, wkuVar, pk5Var, pw5Var, sx5Var, (ParkActivity) obj);
            case 19:
                return new xe7(p28Var, new hw5(), new pk5((byte) 27), (ParkDetailsActivity) obj);
            case 20:
                return new pl40(p28Var, new pw5());
            case 21:
                return new ko40(p28Var, (byte) 16);
            case 22:
                return new n18(p28Var, new cv5());
            case 23:
                return new n18(p28Var, new pv5(), (PlusWelcomeFragment) obj);
            case 24:
                return new zk60(p28Var, (byte) 21);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ga6 ga6Var = new ga6();
                iyu iyuVar = new iyu((byte) 7);
                wku wkuVar2 = new wku((byte) 4);
                xpu xpuVar = new xpu((byte) 7);
                ss4 ss4Var = new ss4((byte) 29);
                return new q18(this.b, ga6Var, iyuVar, wkuVar2, xpuVar, ss4Var, (ProfileActivity) obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new fy7(p28Var, (byte) 2);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new s18(p28Var, (byte) 0);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vs5 vs5Var = new vs5();
                vo5 vo5Var2 = new vo5();
                pk5 pk5Var2 = new pk5((byte) 27);
                return new w18(this.b, vs5Var, vo5Var2, pk5Var2, (RecordingDetailActivity) obj);
            default:
                return new hy7(p28Var, new pv5(), (RecordingEditActivity) obj);
        }
    }
}
