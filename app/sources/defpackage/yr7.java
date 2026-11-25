package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.qazaqtour.shared.custom.route.gallery.ui.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yr7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRoutePhotoTourActivity c;

    public /* synthetic */ yr7(CustomRoutePhotoTourActivity customRoutePhotoTourActivity, byte b) {
        this.b = b;
        this.c = customRoutePhotoTourActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        CustomRoutePhotoTourActivity customRoutePhotoTourActivity = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = CustomRoutePhotoTourActivity.g;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1745018137, wceVar, new yr7(customRoutePhotoTourActivity, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                v2y v2yVar = customRoutePhotoTourActivity.e;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = CustomRoutePhotoTourActivity.g;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b bVar = (b) v2yVar.getValue();
                    cs7 cs7Var = (cs7) customRoutePhotoTourActivity.f.getValue();
                    boolean zJ = wceVar2.j(customRoutePhotoTourActivity);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new zr7(customRoutePhotoTourActivity, (byte) 1);
                        wceVar2.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    aqu aquVar = customRoutePhotoTourActivity.d;
                    if (aquVar == null) {
                        Intrinsics.l("savedStateFactory");
                        throw null;
                    }
                    el20 el20Var = customRoutePhotoTourActivity.c;
                    if (el20Var == null) {
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    }
                    Long l = ((b) v2yVar.getValue()).B6().b;
                    j61.h(bVar, cs7Var, function0, aquVar, el20Var, new b8e(l != null ? l.longValue() : -1L), wceVar2, 72);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
