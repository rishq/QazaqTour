package defpackage;

import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r8e implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ GalleryPagerFragment c;

    public /* synthetic */ r8e(GalleryPagerFragment galleryPagerFragment, byte b) {
        this.b = b;
        this.c = galleryPagerFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        GalleryPagerFragment galleryPagerFragment = this.c;
        switch (b) {
            case 0:
                a8k a8kVar = (a8k) obj;
                a8kVar.getClass();
                sfk sfkVar = galleryPagerFragment.h;
                if (sfkVar != null) {
                    return sfkVar.c0(a8kVar.getMapLocalId());
                }
                Intrinsics.l("mapWorker");
                throw null;
            case 1:
                String str = (String) obj;
                q activity = galleryPagerFragment.getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.setTitle(str);
                }
                return Unit.a;
            case 2:
                q activity2 = galleryPagerFragment.getActivity();
                if (activity2 != null) {
                    activity2.invalidateOptionsMenu();
                }
                return Unit.a;
            default:
                ((xkg) obj).getClass();
                q activity3 = galleryPagerFragment.getActivity();
                if (activity3 != null) {
                    activity3.setResult(64);
                }
                q activity4 = galleryPagerFragment.getActivity();
                if (activity4 != null) {
                    activity4.finish();
                }
                return Unit.a;
        }
    }
}
