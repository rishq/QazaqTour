package defpackage;

import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iwi implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ LiveShareSettingsFragment c;

    public /* synthetic */ iwi(LiveShareSettingsFragment liveShareSettingsFragment, byte b) {
        this.b = b;
        this.c = liveShareSettingsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        LiveShareSettingsFragment liveShareSettingsFragment = this.c;
        switch (b) {
            case 0:
                return liveShareSettingsFragment.getViewModelFactory();
            default:
                liveShareSettingsFragment.T().B6(cwi.b);
                return Unit.a;
        }
    }
}
