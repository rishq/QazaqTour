package defpackage;

import com.alltrails.alltrails.community.page.CommunityActivity;
import com.alltrails.alltrails.ui.activityMap.ActivityMapActivity;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mx7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;

    public mx7(p28 p28Var, q18 q18Var) {
        this.a = (byte) 22;
        this.b = p28Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                evg evgVar = new evg();
                s2l s2lVar = new s2l();
                pk5 pk5Var = new pk5((byte) 27);
                return new sx7(this.b, evgVar, s2lVar, pk5Var, (ActivityMapActivity) obj);
            case 1:
                return new i550(p28Var, (byte) 18);
            case 2:
                return new zx7(p28Var, new e3o((byte) 23), (AllTrailsSettingsActivity) obj);
            case 3:
                return new tb60(p28Var);
            case 4:
                return new ey7(p28Var, new e0t(), new pk5((byte) 27), (AreaTrailListActivity) obj);
            case 5:
                return new fy7(p28Var, b3);
            case 6:
                return new gw7(p28Var, (byte) 2);
            case 7:
                return new hy7(p28Var, new e3o((byte) 25), (AuthBottomSheetFragment) obj);
            case 8:
                return new iy7(p28Var, b3);
            case 9:
                return new vhi(p28Var);
            case 10:
                return new jy7(p28Var, b3);
            case 11:
                return new ky7(p28Var, b3);
            case 12:
                return new ly7(p28Var, b3);
            case 13:
                return new py7(p28Var, b3);
            case 14:
                evg evgVar2 = new evg();
                e0t e0tVar = new e0t();
                xpu xpuVar = new xpu((byte) 7);
                ss4 ss4Var = new ss4((byte) 29);
                return new qy7(this.b, evgVar2, e0tVar, xpuVar, ss4Var, (CommunityActivity) obj);
            case 15:
                return new sy7(p28Var, b3);
            case 16:
                return new mq50(p28Var);
            case 17:
                return new hy7(p28Var, new pv5());
            case 18:
                vo5 vo5Var = new vo5();
                wku wkuVar = new wku((byte) 4);
                ypu ypuVar = new ypu((byte) 6);
                ir5 ir5Var = new ir5();
                pk5 pk5Var2 = new pk5((byte) 27);
                fv5 fv5Var = new fv5();
                return new yy7(this.b, vo5Var, wkuVar, ypuVar, ir5Var, pk5Var2, fv5Var, (CustomRouteDetailsActivity) obj);
            case 19:
                return new az7(p28Var, new cv5(), new fv5());
            case 20:
                return new cz7(p28Var, new hw5());
            case 21:
                return new zk60(p28Var, (byte) 20);
            case 22:
                return new ez7(p28Var, b3);
            case 23:
                return new fz7(p28Var, b3);
            case 24:
                return new fy7(p28Var, b2);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new iy7(p28Var, b2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new lng(p28Var);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new i550(p28Var, (byte) 19);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo5 vo5Var2 = new vo5();
                wku wkuVar2 = new wku((byte) 4);
                pk5 pk5Var3 = new pk5((byte) 27);
                return new b350(this.b, vo5Var2, wkuVar2, pk5Var3, (GuideActivity) obj);
            default:
                return new xy7(p28Var, new mr5());
        }
    }

    public /* synthetic */ mx7(p28 p28Var, byte b) {
        this.a = b;
        this.b = p28Var;
    }
}
