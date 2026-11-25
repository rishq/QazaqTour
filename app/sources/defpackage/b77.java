package defpackage;

import android.widget.Toast;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b77 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRouteDetailsActivity c;

    public /* synthetic */ b77(CustomRouteDetailsActivity customRouteDetailsActivity, byte b) {
        this.b = b;
        this.c = customRouteDetailsActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CustomRouteDetailsActivity customRouteDetailsActivity = this.c;
        switch (b) {
            case 0:
                int i = CustomRouteDetailsActivity.z;
                el20 el20Var = customRouteDetailsActivity.d;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                int i2 = CustomRouteDetailsActivity.z;
                p0n.k(customRouteDetailsActivity);
                return Unit.a;
            case 2:
                int i3 = CustomRouteDetailsActivity.z;
                el20 el20Var2 = customRouteDetailsActivity.d;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                int i4 = CustomRouteDetailsActivity.z;
                el20 el20Var3 = customRouteDetailsActivity.d;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 4:
                int i5 = CustomRouteDetailsActivity.z;
                el20 el20Var4 = customRouteDetailsActivity.d;
                if (el20Var4 != null) {
                    return el20Var4;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                Toast.makeText(customRouteDetailsActivity, R.string.recorder_load_map_failure_text, 0).show();
                return Unit.a;
        }
    }
}
