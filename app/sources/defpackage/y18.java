package defpackage;

import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostActivity;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.trail.recordings.RecordingExtendedListActivity;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Activity;
import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y18 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;

    public y18(p28 p28Var, z28 z28Var) {
        this.a = (byte) 29;
        this.b = p28Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new xs4(p28Var, new ga6(), (RecordingExtendedListActivity) obj);
            case 1:
                return new i550(p28Var, (byte) 20);
            case 2:
                return new iy7(p28Var, b2);
            case 3:
                return new gw7(p28Var, (byte) 5);
            case 4:
                return new ty7(p28Var, (byte) 2);
            case 5:
                return new pl40(p28Var);
            case 6:
                xpu xpuVar = new xpu((byte) 7);
                ss4 ss4Var = new ss4((byte) 29);
                ypu ypuVar = new ypu((byte) 7);
                pk5 pk5Var = new pk5((byte) 27);
                fv5 fv5Var = new fv5();
                return new e28(this.b, xpuVar, ss4Var, ypuVar, pk5Var, fv5Var, (SavedActivity) obj);
            case 7:
                return new d28(p28Var);
            case 8:
                return new pl40(p28Var, new kmu((byte) 1));
            case 9:
                xpu xpuVar2 = new xpu((byte) 7);
                kdw kdwVar = new kdw((byte) 0);
                e0t e0tVar = new e0t();
                wku wkuVar = new wku((byte) 4);
                ss4 ss4Var2 = new ss4((byte) 29);
                return new d28(this.b, xpuVar2, kdwVar, e0tVar, wkuVar, ss4Var2, (SingleCommunityFeedPostActivity) obj);
            case 10:
                return new p18(p28Var, new iyu((byte) 1), (SmartDownloadActivity) obj);
            case 11:
                return new jy7(p28Var, b2);
            case 12:
                return new f08(p28Var);
            case 13:
                return new ry7(p28Var);
            case 14:
                return new pz7(p28Var);
            case 15:
                return new r28(p28Var, new ypu((byte) 6));
            case 16:
                return new ko40(p28Var, (byte) 18);
            case 17:
                return new zk60(p28Var, (byte) 22);
            case 18:
                return new ky7(p28Var, b2);
            case 19:
                return new hy7(p28Var);
            case 20:
                return new ly7(p28Var, b2);
            case 21:
                return new py7(p28Var, b2);
            case 22:
                return new ty7(p28Var, (byte) 3);
            case 23:
                usu usuVar = new usu((byte) 6);
                u4u u4uVar = new u4u((byte) 7);
                pk5 pk5Var2 = new pk5((byte) 27);
                iyu iyuVar = new iyu((byte) 6);
                return new d18(this.b, usuVar, u4uVar, pk5Var2, iyuVar, (TripAssistantActivity) obj);
            case 24:
                return new ty7(p28Var, (byte) 4);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new sy7(p28Var, b2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                wku wkuVar2 = new wku((byte) 7);
                xpu xpuVar3 = new xpu((byte) 7);
                ss4 ss4Var3 = new ss4((byte) 29);
                ypu ypuVar2 = new ypu((byte) 7);
                return new z28(this.b, wkuVar2, xpuVar3, ss4Var3, ypuVar2, (UserContentListActivity) obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new gw7(p28Var, new sju((byte) 8), (UserStatsV2Activity) obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new uy7(p28Var);
            default:
                return new ez7(p28Var, b2);
        }
    }

    public /* synthetic */ y18(p28 p28Var, byte b) {
        this.a = b;
        this.b = p28Var;
    }
}
