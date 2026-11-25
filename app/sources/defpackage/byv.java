package defpackage;

import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class byv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ShareActivity c;
    public final /* synthetic */ ShareActivity d;

    public /* synthetic */ byv(ShareActivity shareActivity, ShareActivity shareActivity2, byte b) {
        this.b = b;
        this.c = shareActivity;
        this.d = shareActivity2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ShareActivity shareActivity = this.d;
        ShareActivity shareActivity2 = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = shareActivity2.getViewModelStore();
                viewModelStore.getClass();
                ayv ayvVar = new ayv(shareActivity2, shareActivity, (byte) 0);
                fw6 fw6Var = fw6.b;
                fw6Var.getClass();
                return euw.m(new euw(viewModelStore, ayvVar, fw6Var), tos.a.b(ok00.class));
            case 1:
                ll20 viewModelStore2 = shareActivity2.getViewModelStore();
                viewModelStore2.getClass();
                ayv ayvVar2 = new ayv(shareActivity2, shareActivity, (byte) 1);
                fw6 fw6Var2 = fw6.b;
                fw6Var2.getClass();
                return euw.m(new euw(viewModelStore2, ayvVar2, fw6Var2), tos.a.b(t1x.class));
            default:
                ll20 viewModelStore3 = shareActivity2.getViewModelStore();
                viewModelStore3.getClass();
                ayv ayvVar3 = new ayv(shareActivity2, shareActivity, (byte) 2);
                fw6 fw6Var3 = fw6.b;
                fw6Var3.getClass();
                return euw.m(new euw(viewModelStore3, ayvVar3, fw6Var3), tos.a.b(mf4.class));
        }
    }
}
