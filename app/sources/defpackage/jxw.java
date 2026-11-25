package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.m;
import com.qazaqtour.qazaqtour.ui.passport.StampBookActivity;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jxw extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxw(Object obj, byte b) {
        super(0, obj, n500.class, "onRetryConnectionClicked", "onRetryConnectionClicked()V", 0);
        this.b = b;
        switch (b) {
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                super(0, obj, n500.class, "onPermitInformationSheetDismiss", "onPermitInformationSheetDismiss()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object objA;
        Object value2;
        omx omxVarC6;
        i910 i910Var;
        Integer num;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                ((lf7) this.receiver).B2();
                return Unit.a;
            case 1:
                ((lf7) this.receiver).O2();
                return Unit.a;
            case 2:
                ((lf7) this.receiver).T4();
                return Unit.a;
            case 3:
                ((StampBookActivity) this.receiver).finish();
                return Unit.a;
            case 4:
                ((y0x) this.receiver).B6();
                return Unit.a;
            case 5:
                ((y0x) this.receiver).B6();
                return Unit.a;
            case 6:
                e6x e6xVar = ((y0x) this.receiver).e;
                do {
                    value = e6xVar.getValue();
                    objA = (r0x) value;
                    if (objA instanceof q0x) {
                        objA = q0x.a((q0x) objA, null, false, null, false, 7);
                    }
                } while (!e6xVar.k(value, objA));
                return Unit.a;
            case 7:
                ((t1x) this.receiver).A2();
                return Unit.a;
            case 8:
                nmx nmxVar = (nmx) this.receiver;
                b6x b6xVar = nmxVar.c;
                e6x e6xVar2 = b6xVar.c;
                do {
                    value2 = e6xVar2.getValue();
                    ((omx) b6xVar.U4()).getClass();
                    omxVarC6 = nmxVar.U4();
                    vgc vgcVar = qmx.b;
                } while (!e6xVar2.k(value2, qmx.g(omxVarC6, omxVarC6.g)));
                return Unit.a;
            case 9:
                ((lg4) this.receiver).B6();
                return Unit.a;
            case 10:
                ((mmm) this.receiver).a.R(zby.b);
                return Unit.a;
            case 11:
                mys mysVar = ((al3) this.receiver).a;
                return Integer.valueOf((mysVar == null || (i910Var = mysVar.e) == null || (num = i910Var.b) == null) ? 100 : num.intValue());
            case 12:
                ToolboxActivity toolboxActivity = (ToolboxActivity) this.receiver;
                int i = ToolboxActivity.t;
                l lVar = toolboxActivity.p;
                g7 g7Var = toolboxActivity.q;
                if (lVar == null) {
                    Intrinsics.l("showMapOptionsBottomSheetDialog");
                    throw null;
                }
                y supportFragmentManager = toolboxActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                ((m) lVar).a(supportFragmentManager, -1L, (plm) g7Var.getValue(), null, ((qlm) ((plm) g7Var.getValue()).l.b.getValue()).i.getLayerUid(), false, false, MapPageContext.Navigator, true, MapOptionsArgs.InitialTab.BaseMap, true);
                return Unit.a;
            case 13:
                ((y3z) this.receiver).y0();
                return Unit.a;
            case 14:
                ((y3z) this.receiver).Y4();
                return Unit.a;
            case 15:
                ((ahz) this.receiver).e();
                return Unit.a;
            case 16:
                ((ooz) this.receiver).k();
                return Unit.a;
            case 17:
                ((ooz) this.receiver).c();
                return Unit.a;
            case 18:
                ((ooz) this.receiver).e();
                return Unit.a;
            case 19:
                ((ooz) this.receiver).h();
                return Unit.a;
            case 20:
                ((ooz) this.receiver).j();
                return Unit.a;
            case 21:
                ((ooz) this.receiver).b();
                return Unit.a;
            case 22:
                ((ooz) this.receiver).g();
                return Unit.a;
            case 23:
                ((ooz) this.receiver).a();
                return Unit.a;
            case 24:
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) this.receiver;
                trailDetailsFragment.U(trailDetailsFragment.getString(R.string.network_connection_required_title), trailDetailsFragment.getString(R.string.network_connection_required_text), null);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((boz) this.receiver).b();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((coz) this.receiver).a.invoke(zpz.a);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((coz) this.receiver).a.invoke(kpz.a);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                n500 n500Var = (n500) this.receiver;
                n500Var.getClass();
                ln1.f0(a930.G(n500Var), null, null, new ywz((byte) 7, n500Var, continuation), 3);
                return Unit.a;
            default:
                ((n500) this.receiver).F6();
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jxw(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
