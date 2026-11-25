package defpackage;

import com.alltrails.saved.parks.ui.SavedParksFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class omu extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ SavedParksFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ omu(SavedParksFragment savedParksFragment, byte b) {
        super(0);
        this.h = b;
        this.i = savedParksFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        SavedParksFragment savedParksFragment = this.i;
        switch (b) {
            case 0:
                return savedParksFragment.requireActivity().getViewModelStore();
            default:
                return savedParksFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
