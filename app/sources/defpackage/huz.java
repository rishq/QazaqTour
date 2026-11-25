package defpackage;

import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class huz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailDetailsFragment c;

    public /* synthetic */ huz(TrailDetailsFragment trailDetailsFragment, byte b) {
        this.b = b;
        this.c = trailDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        TrailDetailsFragment trailDetailsFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = trailDetailsFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                ll20 viewModelStore2 = trailDetailsFragment.getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
        }
    }
}
