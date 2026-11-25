package defpackage;

import com.qazaqtour.cmty.collab.lists.ui.decisiondrawer.CollabListDecisionDrawerFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hu4 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ CollabListDecisionDrawerFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hu4(CollabListDecisionDrawerFragment collabListDecisionDrawerFragment, byte b) {
        super(0);
        this.h = b;
        this.i = collabListDecisionDrawerFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        CollabListDecisionDrawerFragment collabListDecisionDrawerFragment = this.i;
        switch (b) {
            case 0:
                return collabListDecisionDrawerFragment.requireActivity().getViewModelStore();
            default:
                return collabListDecisionDrawerFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
