package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.custom.route.gallery.ui.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c77 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRouteDetailsActivity c;

    public /* synthetic */ c77(CustomRouteDetailsActivity customRouteDetailsActivity, byte b) {
        this.b = b;
        this.c = customRouteDetailsActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 29;
        Continuation continuation = null;
        CustomRouteDetailsActivity customRouteDetailsActivity = this.c;
        switch (b) {
            case 0:
                int i = CustomRouteDetailsActivity.z;
                customRouteDetailsActivity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                return Unit.a;
            case 1:
                int i2 = CustomRouteDetailsActivity.z;
                customRouteDetailsActivity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                return Unit.a;
            case 2:
                int i3 = CustomRouteDetailsActivity.z;
                ((c4o) obj).getClass();
                customRouteDetailsActivity.v().H5();
                return Unit.a;
            case 3:
                Uri uri = (Uri) obj;
                int i4 = CustomRouteDetailsActivity.z;
                uri.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.STREAM", uri);
                intent.addFlags(1);
                customRouteDetailsActivity.startActivity(Intent.createChooser(intent, ""));
                return Unit.a;
            case 4:
                qn10 qn10Var = (qn10) obj;
                int i5 = CustomRouteDetailsActivity.z;
                qn10Var.getClass();
                ka7 ka7VarV = customRouteDetailsActivity.v();
                ka7VarV.getClass();
                if (qn10Var instanceof pn10) {
                    dl20 dl20Var = ka7VarV.j;
                    dl20Var.getClass();
                    k97 k97Var = new k97(ka7VarV.H);
                    qxa qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(k97Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, k97Var, continuation, b2), 3);
                }
                return Unit.a;
            case 5:
                qn10 qn10Var2 = (qn10) obj;
                int i6 = CustomRouteDetailsActivity.z;
                qn10Var2.getClass();
                ka7 ka7VarV2 = customRouteDetailsActivity.v();
                ka7VarV2.getClass();
                if (qn10Var2 instanceof pn10) {
                    d40 d40Var = (d40) ka7VarV2.d.f;
                    if (d40Var != null) {
                        CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs customRoutePhotoTourArgsH6 = ka7VarV2.H6(d40Var, a.List);
                        dl20 dl20Var2 = ka7VarV2.j;
                        dl20Var2.getClass();
                        o97 o97Var = new o97(customRoutePhotoTourArgsH6);
                        qxa qxaVar2 = dl20Var2.c;
                        if (qxaVar2 != null) {
                            ((p8b) qxaVar2).b(o97Var);
                        }
                        ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, o97Var, continuation, b2), 3);
                    } else {
                        tfj.k(ka7VarV2.u.a(), "CustomRouteDetailsViewModel", "AlltrailsTrailMapDomain is null while handle tour upsell upgraded result in CRD!", null, null, null, 28);
                    }
                }
                return Unit.a;
            case 6:
                qn10 qn10Var3 = (qn10) obj;
                int i7 = CustomRouteDetailsActivity.z;
                qn10Var3.getClass();
                ka7 ka7VarV3 = customRouteDetailsActivity.v();
                ka7VarV3.getClass();
                if (qn10Var3 instanceof pn10) {
                    dl20 dl20Var3 = ka7VarV3.j;
                    dl20Var3.getClass();
                    i97 i97Var = new i97(ka7VarV3.H);
                    qxa qxaVar3 = dl20Var3.c;
                    if (qxaVar3 != null) {
                        ((p8b) qxaVar3).b(i97Var);
                    }
                    ln1.f0(a930.G(dl20Var3), null, null, new qs00(dl20Var3, i97Var, continuation, b2), 3);
                } else if (!(qn10Var3 instanceof ln10) && !(qn10Var3 instanceof mn10)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            default:
                qn10 qn10Var4 = (qn10) obj;
                int i8 = CustomRouteDetailsActivity.z;
                qn10Var4.getClass();
                ka7 ka7VarV4 = customRouteDetailsActivity.v();
                ka7VarV4.getClass();
                if (qn10Var4 instanceof pn10) {
                    dl20 dl20Var4 = ka7VarV4.j;
                    dl20Var4.getClass();
                    h97 h97Var = new h97(ka7VarV4.H);
                    qxa qxaVar4 = dl20Var4.c;
                    if (qxaVar4 != null) {
                        ((p8b) qxaVar4).b(h97Var);
                    }
                    ln1.f0(a930.G(dl20Var4), null, null, new qs00(dl20Var4, h97Var, continuation, b2), 3);
                } else if (!(qn10Var4 instanceof ln10) && !(qn10Var4 instanceof mn10)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
        }
    }
}
