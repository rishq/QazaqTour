package defpackage;

import com.alltrails.byot.ui.CustomRouteEditorActivity;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b97 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ b97(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Boolean.TRUE;
            case 1:
                return new a52(dci.a, (byte) 0);
            case 2:
                return new a52(jr20.a, (byte) 0);
            case 3:
                return new a52(c1u.a, (byte) 0);
            case 4:
                uos uosVar = tos.a;
                return new v1v("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction", uosVar.b(cc7.class), new ceh[]{uosVar.b(cb7.class), uosVar.b(gb7.class), uosVar.b(hb7.class), uosVar.b(kb7.class), uosVar.b(nb7.class), uosVar.b(ob7.class), uosVar.b(rb7.class), uosVar.b(ub7.class), uosVar.b(xb7.class), uosVar.b(bc7.class)}, new egh[]{ab7.a, eb7.a, new mgn("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.DirectToPreview", hb7.INSTANCE, new Annotation[0]), ib7.a, lb7.a, new mgn("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.None", ob7.INSTANCE, new Annotation[0]), pb7.a, sb7.a, vb7.a, zb7.a}, new Annotation[0]);
            case 5:
                uos uosVar2 = tos.a;
                return new v1v("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith", uosVar2.b(yb7.class), new ceh[]{uosVar2.b(cb7.class), uosVar2.b(gb7.class), uosVar2.b(hb7.class), uosVar2.b(kb7.class), uosVar2.b(nb7.class), uosVar2.b(ob7.class), uosVar2.b(rb7.class), uosVar2.b(ub7.class), uosVar2.b(xb7.class)}, new egh[]{ab7.a, eb7.a, new mgn("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.DirectToPreview", hb7.INSTANCE, new Annotation[0]), ib7.a, lb7.a, new mgn("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.None", ob7.INSTANCE, new Annotation[0]), pb7.a, sb7.a, vb7.a}, new Annotation[0]);
            case 6:
                return new mgn("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.DirectToPreview", hb7.INSTANCE, new Annotation[0]);
            case 7:
                return new a52(ojj.a, (byte) 0);
            case 8:
                return new mgn("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.None", ob7.INSTANCE, new Annotation[0]);
            case 9:
                return new a52(tie.a, (byte) 0);
            case 10:
                int i = CustomRouteEditorActivity.z;
                return Unit.a;
            case 11:
                int i2 = CustomRouteEditorActivity.z;
                return Unit.a;
            case 12:
                return new mgn("com.alltrails.byot.domain.navigation.destination.CustomRouteEditorDestination.EditorMap", nf7.INSTANCE, new Annotation[0]);
            case 13:
                return new mgn("com.alltrails.byot.domain.navigation.destination.CustomRouteEditorDestination.FullScreenPoiImage", of7.INSTANCE, new Annotation[0]);
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                return new a52(mt7.a, (byte) 0);
            case 20:
                return Unit.a;
            case 21:
                return Boolean.TRUE;
            case 22:
                return Unit.a;
            case 23:
                return Long.valueOf(System.currentTimeMillis());
            case 24:
                return Boolean.FALSE;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new lf8();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cf8 cf8Var = cf8.b;
                return Boolean.valueOf(((bt9) ((nqw) cf8.f).getValue()) instanceof at9);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ze8 ze8Var = cf8.d;
                if (ze8Var != null) {
                    return Boolean.valueOf(((sg8) ze8Var.h.c).b.b.getValue() != qg8.None);
                }
                Intrinsics.l("dependencies");
                throw null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new lf8();
            default:
                y39[] y39VarArrValues = y39.values();
                y39VarArrValues.getClass();
                return new ydi(new esa("com.alltrails.infra.purchases.data.promotion.DeprecatedPromotion.Content", y39VarArrValues), gdx.a);
        }
    }
}
