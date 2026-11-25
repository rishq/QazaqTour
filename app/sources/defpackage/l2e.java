package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.FullProfilePhotoFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l2e implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FullProfilePhotoFragment c;

    public /* synthetic */ l2e(FullProfilePhotoFragment fullProfilePhotoFragment, byte b) {
        this.b = b;
        this.c = fullProfilePhotoFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        FullProfilePhotoFragment fullProfilePhotoFragment = this.c;
        switch (b) {
            case 0:
                sx5 sx5Var = FullProfilePhotoFragment.e;
                ((xkg) obj).getClass();
                q activity = fullProfilePhotoFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            default:
                sx5 sx5Var2 = FullProfilePhotoFragment.e;
                ((c4o) obj).getClass();
                d0e d0eVar = ((r2e) fullProfilePhotoFragment.c.getValue()).c;
                d0eVar.getClass();
                cl20 cl20Var = d0eVar.d;
                ((n2e) d0eVar.c).getClass();
                cl20Var.b(o2e.b);
                break;
        }
        return Unit.a;
    }
}
