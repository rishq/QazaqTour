package defpackage;

import com.alltrails.trails.gallery.ui.interop.TrailGalleryFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v700 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailGalleryFragment c;

    public /* synthetic */ v700(TrailGalleryFragment trailGalleryFragment, byte b) {
        this.b = b;
        this.c = trailGalleryFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        TrailGalleryFragment trailGalleryFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = trailGalleryFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = trailGalleryFragment.b;
                if (aquVar != null) {
                    return new zpu(trailGalleryFragment, trailGalleryFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
        }
    }
}
