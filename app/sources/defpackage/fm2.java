package defpackage;

import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditFragment;
import com.alltrails.alltrails.ui.photo.UserPhotoFragment;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;
import com.alltrails.infra.map.data.offline.DatabaseOfflineTileCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fm2 implements wb {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fm2(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.wb
    public final void run() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((fa) ((hm2) obj).o.get()).a();
                return;
            case 1:
                ((UserPhotoFragment) obj).X().g(Boolean.FALSE);
                return;
            case 2:
                y.e("GdprEmailSignupFragmentViewModel", "Requesting sync");
                ((yge) obj).g.s(p2y.GdprPreferenceChanged);
                return;
            case 3:
                ((wni) obj).w();
                return;
            case 4:
                ((wwi) obj).w();
                return;
            case 5:
                ((g8k) obj).w();
                return;
            case 6:
                ((j8k) obj).w();
                return;
            case 7:
                ((ock) obj).w();
                return;
            case 8:
                ((qnk) obj).w();
                return;
            case 9:
                bgn bgnVar = (bgn) obj;
                hvp hvpVar = new hvp("OTCRepository", "purgeAndResetAllTileStores");
                List list = bgnVar.e;
                if (list != null) {
                    hvpVar.e("Existing tile stores: " + list);
                    List<ya30> list2 = bgnVar.e;
                    if (list2 == null) {
                        Intrinsics.l("managerTileStores");
                        throw null;
                    }
                    for (ya30 ya30Var : list2) {
                        if (ya30Var == null) {
                            ya30Var = null;
                        }
                        if (ya30Var != null) {
                            qty qtyVar = (qty) ya30Var;
                            String str = qtyVar.d;
                            String str2 = qtyVar.b;
                            y.e(str, "deleteDatabaseFile: " + str2);
                            qtyVar.e.g(Boolean.FALSE);
                            try {
                                Object obj2 = DatabaseOfflineTileCache.l;
                                j740.Q(str2);
                                qtyVar.g();
                            } catch (Exception e) {
                                y.b(str, "Error reinitializing database - " + str2, e);
                            }
                        }
                    }
                }
                cgn cgnVar = bgnVar.a;
                cgnVar.getClass();
                synchronized (cgn.i) {
                    y.e("OTCStorageManager", "reset");
                    cgnVar.f = null;
                    cgnVar.e = null;
                    cgnVar.d = null;
                    cgnVar.g = null;
                    cgnVar.h.clear();
                    break;
                }
                hvpVar.e("Files removed");
                hvpVar.b("");
                return;
            case 10:
                y.a("RecordingEditFragment", "Success setting highlight photo");
                ((RecordingEditFragment) obj).a0().x.g(Boolean.TRUE);
                return;
            case 11:
                ((hpr) obj).a();
                return;
            case 12:
                ((kqt) obj).w();
                return;
            case 13:
                TrailPhotoEditFragment trailPhotoEditFragment = (TrailPhotoEditFragment) obj;
                q activity = trailPhotoEditFragment.getActivity();
                if (activity != null) {
                    activity.setResult(2);
                }
                q activity2 = trailPhotoEditFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                    return;
                }
                return;
            default:
                ((jj00) obj).p.k(Boolean.FALSE);
                return;
        }
    }
}
