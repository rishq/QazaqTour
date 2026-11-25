package defpackage;

import com.alltrails.byot.ui.CustomRouteEditorActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h87 extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h87(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        byte b = this.b;
        sxt sxtVar = sxt.a;
        Continuation continuation = null;
        switch (b) {
            case 0:
                ((t77) this.receiver).onRefresh();
                return Unit.a;
            case 1:
                ((t77) this.receiver).O1();
                return Unit.a;
            case 2:
                ((t77) this.receiver).H3();
                return Unit.a;
            case 3:
                ((t77) this.receiver).u();
                return Unit.a;
            case 4:
                ((t77) this.receiver).i0();
                return Unit.a;
            case 5:
                ((t77) this.receiver).s6();
                return Unit.a;
            case 6:
                ((t77) this.receiver).S3();
                return Unit.a;
            case 7:
                ((t77) this.receiver).B4();
                return Unit.a;
            case 8:
                ((t77) this.receiver).O0();
                return Unit.a;
            case 9:
                ((t77) this.receiver).u4();
                return Unit.a;
            case 10:
                ((t77) this.receiver).H5();
                return Unit.a;
            case 11:
                ((t77) this.receiver).S0();
                return Unit.a;
            case 12:
                ((t77) this.receiver).K3();
                return Unit.a;
            case 13:
                yq7 yq7Var = (yq7) this.receiver;
                e6x e6xVar = yq7Var.A1;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, sxtVar));
                ln1.f0(a930.G(yq7Var), null, null, new tl7(yq7Var, continuation, (byte) 10), 3);
                return Unit.a;
            case 14:
                e6x e6xVar2 = ((yq7) this.receiver).A1;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, sxtVar));
                return Unit.a;
            case 15:
                CustomRouteEditorActivity customRouteEditorActivity = (CustomRouteEditorActivity) this.receiver;
                int i = CustomRouteEditorActivity.z;
                dol dolVar = customRouteEditorActivity.y;
                if (dolVar != null) {
                    dolVar.e();
                    return Unit.a;
                }
                Intrinsics.l("navController");
                throw null;
            case 16:
                ((yq7) this.receiver).R6();
                return Unit.a;
            case 17:
                ((yq7) this.receiver).k.b();
                return Unit.a;
            case 18:
                ((lf7) this.receiver).c5();
                return Unit.a;
            case 19:
                ((zq1) this.receiver).t2();
                return Unit.a;
            case 20:
                ((lf7) this.receiver).a5();
                return Unit.a;
            case 21:
                ((lf7) this.receiver).u0();
                return Unit.a;
            case 22:
                ((lf7) this.receiver).K1();
                return Unit.a;
            case 23:
                ((lf7) this.receiver).u0();
                return Unit.a;
            case 24:
                ((lf7) this.receiver).K1();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((lf7) this.receiver).u0();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((lf7) this.receiver).K1();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((lf7) this.receiver).v0();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((lf7) this.receiver).p3();
                return Unit.a;
            default:
                ((lf7) this.receiver).i4();
                return Unit.a;
        }
    }
}
