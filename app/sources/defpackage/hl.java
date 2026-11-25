package defpackage;

import com.alltrails.alltrails.community.activitytabs.ActivityTabsFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hl extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ActivityTabsFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hl(ActivityTabsFragment activityTabsFragment, byte b) {
        super(0);
        this.h = b;
        this.i = activityTabsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        ActivityTabsFragment activityTabsFragment = this.i;
        switch (b) {
            case 0:
                return activityTabsFragment.requireActivity().getViewModelStore();
            default:
                return activityTabsFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
