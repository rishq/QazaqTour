package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vxf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HomepageFragment c;

    public /* synthetic */ vxf(HomepageFragment homepageFragment, byte b) {
        this.b = b;
        this.c = homepageFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 1;
        HomepageFragment homepageFragment = this.c;
        switch (b) {
            case 0:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("https://support.invalid.local/hc/en-us/articles/27502744045716-Mapbox-Downloader-Upgrade"));
                jp8 jp8Var = homepageFragment.m;
                if (jp8Var == null) {
                    Intrinsics.l("defaultMapTypePreference");
                    throw null;
                }
                jp8Var.d.setValue(jp8Var, jp8.e[1], Boolean.FALSE);
                homepageFragment.startActivity(intent);
                return Unit.a;
            case 1:
                ll20 viewModelStore = homepageFragment.requireActivity().getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 2:
                aqu aquVar = homepageFragment.i;
                if (aquVar != null) {
                    return new zpu(homepageFragment, homepageFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
            case 3:
                ll20 viewModelStore2 = homepageFragment.requireActivity().getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
            case 4:
                aqu aquVar2 = homepageFragment.i;
                if (aquVar2 != null) {
                    return new zpu(homepageFragment, homepageFragment.getArguments(), aquVar2);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
            default:
                return new jdb(homepageFragment, b2);
        }
    }
}
