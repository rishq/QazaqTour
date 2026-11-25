package defpackage;

import com.qazaqtour.qazaqtour.ui.BaseFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zjc implements eor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ zjc(BaseFragment baseFragment, byte b) {
        this.a = b;
        this.b = baseFragment;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        BaseFragment baseFragment = this.b;
        switch (b) {
            case 0:
                return baseFragment.requireContext();
            default:
                return baseFragment.getViewLifecycleOwner();
        }
    }
}
