package defpackage;

import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListFragment;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareFragment;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileFragment;
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Fragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wy7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final p61 c;

    public /* synthetic */ wy7(p28 p28Var, p61 p61Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = p61Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        p28 p28Var = this.b;
        p61 p61Var = this.c;
        switch (b) {
            case 0:
                return new xy7(p28Var, (mq50) p61Var);
            case 1:
                return new hy7(p28Var, (zk60) p61Var, new fv5(), (EditProfileFragment) obj);
            case 2:
                return new oz7(p28Var, (lng) p61Var, new fv5());
            case 3:
                return new xz7(p28Var, (i550) p61Var, new vs5(), new vo5());
            case 4:
                return new hy7(p28Var, (pl40) p61Var, new sx5());
            case 5:
                return new gw7(p28Var, (hy7) p61Var, new hw5(), (RecordingEditFragment) obj);
            case 6:
                return new mq50(p28Var, (i550) p61Var, new sx5(), (RecordingShareFragment) obj);
            case 7:
                return new sx7(p28Var, (pl40) p61Var);
            case 8:
                return new gw7(p28Var, (zk60) p61Var, new iyu((byte) 5), (TrackingSaveTrailSelectionListFragment) obj);
            case 9:
                UserStatsV2Fragment userStatsV2Fragment = (UserStatsV2Fragment) obj;
                wku wkuVar = new wku((byte) 8);
                pk5 pk5Var = new pk5((byte) 27);
                return new d18(this.b, (gw7) p61Var, wkuVar, pk5Var, userStatsV2Fragment);
            case 10:
                return new gw7(p28Var, (yy7) p61Var);
            case 11:
                return new sb60(p28Var, (sx7) p61Var);
            case 12:
                return new gw7(p28Var, (d18) p61Var);
            case 13:
                return new gw7(p28Var, (sx7) p61Var);
            case 14:
                return new gw7(p28Var, (c08) p61Var);
            default:
                return new xy7(p28Var, (b350) p61Var);
        }
    }
}
