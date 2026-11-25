package defpackage;

import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class krf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HikeTogetherEventActivity c;

    public /* synthetic */ krf(HikeTogetherEventActivity hikeTogetherEventActivity, byte b) {
        this.b = b;
        this.c = hikeTogetherEventActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        HikeTogetherEventActivity hikeTogetherEventActivity = this.c;
        switch (b) {
            case 0:
                return hikeTogetherEventActivity.getViewModelStore();
            case 1:
                return hikeTogetherEventActivity.getDefaultViewModelCreationExtras();
            case 2:
                return hikeTogetherEventActivity.getViewModelStore();
            default:
                return hikeTogetherEventActivity.getDefaultViewModelCreationExtras();
        }
    }
}
