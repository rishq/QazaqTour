package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bbs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingDetailFragment c;

    public /* synthetic */ bbs(RecordingDetailFragment recordingDetailFragment, byte b) {
        this.b = b;
        this.c = recordingDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 1;
        RecordingDetailFragment recordingDetailFragment = this.c;
        switch (b) {
            case 0:
                cv5 cv5Var = RecordingDetailFragment.P;
                return new srm(recordingDetailFragment, b2);
            case 1:
                hm2 hm2Var = recordingDetailFragment.i;
                if (hm2Var == null) {
                    Intrinsics.l("authenticationManager");
                    throw null;
                }
                sfk sfkVar = recordingDetailFragment.g;
                if (sfkVar == null) {
                    Intrinsics.l("mapWorker");
                    throw null;
                }
                cgn cgnVar = recordingDetailFragment.k;
                if (cgnVar == null) {
                    Intrinsics.l("otcStorageManager");
                    throw null;
                }
                v1k v1kVar = recordingDetailFragment.l;
                if (v1kVar == null) {
                    Intrinsics.l("mapLayerDownloadWorker");
                    throw null;
                }
                j1k j1kVar = recordingDetailFragment.m;
                if (j1kVar == null) {
                    Intrinsics.l("mapLayerDownloadTileStatusWorker");
                    throw null;
                }
                al5 al5VarW = recordingDetailFragment.W();
                al5VarW.getClass();
                xi50 xi50Var = recordingDetailFragment.z;
                if (xi50Var != null) {
                    return new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5VarW, null, xi50Var);
                }
                Intrinsics.l("getAllLocalMapsAndRemoteIdsUseCase");
                throw null;
            case 2:
                cv5 cv5Var2 = RecordingDetailFragment.P;
                return new jb6(((zyj) recordingDetailFragment.D.getValue()).l);
            case 3:
                cv5 cv5Var3 = RecordingDetailFragment.P;
                el20 el20Var = recordingDetailFragment.s;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 4:
                cv5 cv5Var4 = RecordingDetailFragment.P;
                recordingDetailFragment.d0().D6(h7y.a);
                return Unit.a;
            case 5:
                cv5 cv5Var5 = RecordingDetailFragment.P;
                recordingDetailFragment.e0().J6(jyk.ActivityDetailsShare);
                return Unit.a;
            case 6:
                cv5 cv5Var6 = RecordingDetailFragment.P;
                recordingDetailFragment.e0().J6(jyk.ActivityDetailsRecap);
                return Unit.a;
            case 7:
                cv5 cv5Var7 = RecordingDetailFragment.P;
                el20 el20Var2 = recordingDetailFragment.s;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 8:
                cv5 cv5Var8 = RecordingDetailFragment.P;
                recordingDetailFragment.d0().D6(g7y.a);
                return Unit.a;
            case 9:
                cv5 cv5Var9 = RecordingDetailFragment.P;
                el20 el20Var3 = recordingDetailFragment.s;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 10:
                recordingDetailFragment.K.l(null);
                return Unit.a;
            case 11:
                cv5 cv5Var10 = RecordingDetailFragment.P;
                ((ids) recordingDetailFragment.e0().u.k).a.b(new ui20(jds.a));
                recordingDetailFragment.J.a(new lrh(), null);
                return Unit.a;
            case 12:
                recordingDetailFragment.K.l(null);
                return Unit.a;
            case 13:
                cv5 cv5Var11 = RecordingDetailFragment.P;
                el20 el20Var4 = recordingDetailFragment.s;
                if (el20Var4 != null) {
                    return el20Var4;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                cv5 cv5Var12 = RecordingDetailFragment.P;
                if (recordingDetailFragment.u == null) {
                    Intrinsics.l("recordingDetailLogger");
                    throw null;
                }
                ucs.a("detail");
                p9q.H(recordingDetailFragment, true);
                return Unit.a;
        }
    }
}
