package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.photo.TrailPhotoEditFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vd00 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailPhotoEditFragment c;

    public /* synthetic */ vd00(TrailPhotoEditFragment trailPhotoEditFragment, byte b) {
        this.b = b;
        this.c = trailPhotoEditFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        TrailPhotoEditFragment trailPhotoEditFragment = this.c;
        switch (b) {
            case 0:
                pd00 pd00Var = (pd00) obj;
                if (pd00Var == null || pd00Var.equals(pd00.NONE)) {
                    y.b("TrailPhotoEditFragment", "Unable to find trail photo by local id", new RuntimeException("Unable to find trail photo by local id"));
                    q activity = trailPhotoEditFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                trailPhotoEditFragment.f = pd00Var;
                trailPhotoEditFragment.a0();
                return Unit.a;
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("TrailPhotoEditFragment", "Unable to retrieve trail photo", th);
                q activity2 = trailPhotoEditFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                return Unit.a;
            default:
                pcz pczVar = trailPhotoEditFragment.j;
                if (pczVar == null) {
                    Intrinsics.l("trackRecorder");
                    throw null;
                }
                pczVar.y();
                q activity3 = trailPhotoEditFragment.getActivity();
                if (activity3 != null) {
                    activity3.setResult(2);
                }
                q activity4 = trailPhotoEditFragment.getActivity();
                if (activity4 != null) {
                    activity4.finish();
                }
                return Unit.a;
        }
    }
}
