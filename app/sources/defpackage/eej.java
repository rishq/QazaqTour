package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import com.qazaqtour.qazaqtour.ui.trail.MapAlreadyDownloadedDialog;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eej extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eej(t6m t6mVar, byte b) {
        super(0, t6mVar, t6m.class, "handleChangePrivacyLevelForShare", "handleChangePrivacyLevelForShare()V", 0);
        this.b = b;
        switch (b) {
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                super(0, t6mVar, t6m.class, "handleDismissSharePrivacyAlert", "handleDismissSharePrivacyAlert()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer num;
        Object value;
        h4k h4kVarF6;
        Object value2;
        h4k h4kVarF7;
        Object value3;
        byte b = this.b;
        byte b2 = 7;
        dxl dxlVar = dxl.b;
        byte b3 = 3;
        byte b4 = 0;
        Continuation continuation = null;
        switch (b) {
            case 0:
                dfj dfjVar = ((pej) this.receiver).a;
                return Integer.valueOf((dfjVar == null || (num = dfjVar.d) == null) ? 500 : num.intValue());
            case 1:
                ((roj) this.receiver).getClass();
                return new MapAlreadyDownloadedDialog();
            case 2:
                ((MapAlreadyDownloadedDialog) this.receiver).V(false, false);
                return Unit.a;
            case 3:
                ((MapAlreadyDownloadedDialog) this.receiver).V(false, false);
                return Unit.a;
            case 4:
                xrj xrjVar = (xrj) this.receiver;
                ksj ksjVar = xrjVar.e;
                isj isjVar = ksjVar.u;
                isj isjVar2 = isj.Failure;
                if (isjVar != isjVar2) {
                    isjVar2.getClass();
                    ksjVar.u = isjVar2;
                    y7f y7fVar = xrjVar.b;
                    if (y7fVar != null) {
                        y7fVar.e(xrjVar, 0);
                    }
                }
                return Unit.a;
            case 5:
                gxj gxjVar = (gxj) this.receiver;
                dgh[] dghVarArr = gxj.M1;
                if (((Boolean) gxjVar.i1.b.getValue()).booleanValue()) {
                    ((hxj) gxjVar.J.b.getValue()).getClass();
                    gxjVar.J6(wqj.a);
                }
                return Unit.a;
            case 6:
                ((syj) this.receiver).b();
                return Unit.a;
            case 7:
                ((syj) this.receiver).b();
                return Unit.a;
            case 8:
                ((syj) this.receiver).b();
                return Unit.a;
            case 9:
                g4k g4kVar = (g4k) ((a2k) this.receiver);
                g4kVar.getClass();
                b6x b6xVar = g4kVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((h4k) b6xVar.U4()).getClass();
                    j4k j4kVar = g4kVar.e;
                    h4kVarF6 = g4kVar.U4();
                    j4kVar.getClass();
                } while (!e6xVar.k(value, j4k.e(h4kVarF6, false)));
                return Unit.a;
            case 10:
                ((g4k) ((a2k) this.receiver)).P6();
                return Unit.a;
            case 11:
                ((a2k) this.receiver).getClass();
                return Unit.a;
            case 12:
                ((g4k) ((a2k) this.receiver)).R6();
                return Unit.a;
            case 13:
                g4k g4kVar2 = (g4k) ((a2k) this.receiver);
                b6x b6xVar2 = g4kVar2.c;
                b6xVar2.getClass();
                e6x e6xVar2 = b6xVar2.c;
                do {
                    value2 = e6xVar2.getValue();
                    ((h4k) b6xVar2.U4()).getClass();
                    j4k j4kVar2 = g4kVar2.e;
                    h4kVarF7 = g4kVar2.U4();
                    j4kVar2.getClass();
                } while (!e6xVar2.k(value2, j4k.d(h4kVarF7, false)));
                return Unit.a;
            case 14:
                g4k g4kVar3 = (g4k) ((a2k) this.receiver);
                g4kVar3.getClass();
                ln1.f0(a930.G(g4kVar3), null, null, new s3k(g4kVar3, continuation, b2), 3);
                return Unit.a;
            case 15:
                g4k g4kVar4 = (g4k) ((a2k) this.receiver);
                g4kVar4.getClass();
                ln1.f0(a930.G(g4kVar4), null, null, new s3k(g4kVar4, continuation, b3), 3);
                return Unit.a;
            case 16:
                ((a2k) this.receiver).getClass();
                return Unit.a;
            case 17:
                ((g4k) ((a2k) this.receiver)).O6();
                return Unit.a;
            case 18:
                e6x e6xVar3 = (e6x) ((rwk) this.receiver).c.j;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, Integer.valueOf(((Number) value3).intValue() + 1)));
                return Unit.a;
            case 19:
                rwk rwkVar = (rwk) this.receiver;
                rwkVar.getClass();
                ln1.f0(a930.G(rwkVar), null, null, new wdj(rwkVar, continuation, b2), 3);
                return Unit.a;
            case 20:
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) this.receiver;
                itj itjVar = navigatorComposeFragment.e;
                if (itjVar == null) {
                    Intrinsics.l("mapContentProvider");
                    throw null;
                }
                ut3.l0(ln1.D0(new phn(((jtj) itjVar).a().w(tvu.e), new moi(new j7m(navigatorComposeFragment, b4), (byte) 25), cn1.f, cn1.e), "NavigatorComposeFragment", null, null, new j7m(navigatorComposeFragment, (byte) 4), 6), navigatorComposeFragment);
                l8i viewLifecycleOwner = navigatorComposeFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new q1d(navigatorComposeFragment, continuation, (byte) 24), 3);
                l8i viewLifecycleOwner2 = navigatorComposeFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new z7m(navigatorComposeFragment, null), 3);
                return Unit.a;
            case 21:
                dol dolVar = ((NavigatorComposeFragment) this.receiver).O1;
                if (dolVar != null) {
                    dolVar.e();
                    return Unit.a;
                }
                Intrinsics.l("navController");
                throw null;
            case 22:
                NavigatorComposeFragment navigatorComposeFragment2 = (NavigatorComposeFragment) this.receiver;
                b9d b9dVarM0 = navigatorComposeFragment2.m0();
                if (b9dVarM0 != null) {
                    b9dVarM0.d.m(null, Boolean.TRUE);
                }
                dvp dvpVar = new dvp("user_cancelled", Boolean.FALSE);
                l24 l24Var = navigatorComposeFragment2.m;
                if (l24Var == null) {
                    Intrinsics.l("cameraConfigurationFromActivity");
                    throw null;
                }
                for (eaz eazVar : l24Var.e) {
                    navigatorComposeFragment2.getTelemetry().m(dvpVar, eazVar);
                    navigatorComposeFragment2.getTelemetry().c(eazVar);
                }
                return Unit.a;
            case 23:
                ((aum) this.receiver).C6();
                return Unit.a;
            case 24:
                gyi gyiVar = (gyi) this.receiver;
                gyiVar.getClass();
                ln1.f0(a930.G(gyiVar), null, null, new dyi(gyiVar, null), 3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                gyi gyiVar2 = (gyi) this.receiver;
                gyiVar2.getClass();
                ln1.f0(a930.G(gyiVar2), null, null, new zxi(gyiVar2, continuation, (byte) 2), 3);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                s2d s2dVar = ((aum) this.receiver).l;
                s2dVar.z.setValue(s2dVar, s2d.A[0], Boolean.TRUE);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                a aVar = ((s6m) ((t6m) this.receiver)).e;
                aVar.B6(dxlVar);
                aVar.B6(uyl.b);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((s6m) ((t6m) this.receiver)).e.B6(dxlVar);
                return Unit.a;
            default:
                w07 w07Var = ((aum) this.receiver).B;
                e6x e6xVar4 = w07Var.c;
                Object value4 = e6xVar4.getValue();
                pa00 pa00Var = value4 instanceof pa00 ? (pa00) value4 : null;
                if (pa00Var != null) {
                    xib xibVar = (xib) w07Var.f;
                    ta00 ta00Var = pa00Var.a;
                    long j = pa00Var.d;
                    ta00Var.getClass();
                    xibVar.a.b(new opm(xib.b(ta00Var), xib.c(ta00Var), Long.valueOf(j)));
                }
                e6xVar4.m(null, oa00.a);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eej(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eej(aum aumVar, byte b) {
        super(0, aumVar, aum.class, "markFirstNavPromptShown", "markFirstNavPromptShown()V", 0);
        this.b = b;
        switch (b) {
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                super(0, aumVar, aum.class, "onTrailInfoMaybeLaterClicked", "onTrailInfoMaybeLaterClicked()V", 0);
                break;
            default:
                break;
        }
    }
}
