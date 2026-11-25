package defpackage;

import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zxf extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ HomepageFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zxf(HomepageFragment homepageFragment, byte b) {
        super(0);
        this.h = b;
        this.i = homepageFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        HomepageFragment homepageFragment = this.i;
        switch (b) {
            case 0:
                return homepageFragment.requireActivity().getViewModelStore();
            case 1:
                return homepageFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return homepageFragment.requireActivity().getViewModelStore();
            case 3:
                return homepageFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 4:
                return homepageFragment.requireActivity().getViewModelStore();
            default:
                return homepageFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
