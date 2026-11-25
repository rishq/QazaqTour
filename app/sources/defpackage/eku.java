package defpackage;

import com.alltrails.saved.area.ui.SavedAreasFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eku extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ SavedAreasFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eku(SavedAreasFragment savedAreasFragment, byte b) {
        super(0);
        this.h = b;
        this.i = savedAreasFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        SavedAreasFragment savedAreasFragment = this.i;
        switch (b) {
            case 0:
                return savedAreasFragment.requireActivity().getViewModelStore();
            default:
                return savedAreasFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
