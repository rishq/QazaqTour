package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.ExploreOfflineDialog;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z7b extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z7b(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Float f;
        Object value;
        byte b = this.b;
        o7d o7dVar = o7d.a;
        byte b2 = 4;
        byte b3 = 1;
        char c = 1;
        byte b4 = 3;
        Continuation continuation = null;
        byte b5 = 0;
        switch (b) {
            case 0:
                ((q3c) this.receiver).f7();
                return Unit.a;
            case 1:
                ((q3c) this.receiver).t2();
                return Unit.a;
            case 2:
                ((uab) this.receiver).A1();
                return Unit.a;
            case 3:
                ((uab) this.receiver).Z0();
                return Unit.a;
            case 4:
                ((uab) this.receiver).B3();
                return Unit.a;
            case 5:
                ((uab) this.receiver).A1();
                return Unit.a;
            case 6:
                ((uab) this.receiver).B3();
                return Unit.a;
            case 7:
                ((uab) this.receiver).Z0();
                return Unit.a;
            case 8:
                ExploreFragment exploreFragment = (ExploreFragment) this.receiver;
                dgh[] dghVarArr = ExploreFragment.O;
                exploreFragment.g0();
                return Unit.a;
            case 9:
                ((ogb) this.receiver).a.J4(new p7d(kl0.Explore));
                return Unit.a;
            case 10:
                ((ogb) this.receiver).a.J4(o7dVar);
                return Unit.a;
            case 11:
                ExploreFragment exploreFragment2 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr2 = ExploreFragment.O;
                q3c q3cVarW = exploreFragment2.W();
                q3cVarW.d.I4(new n0c(q3cVarW, c == true ? 1 : 0, b5));
                return Unit.a;
            case 12:
                tfb tfbVar = (tfb) this.receiver;
                uad uadVar = tfbVar.a;
                cik cikVar = uadVar.p;
                cikVar.getClass();
                efb efbVar = new efb(a930.p(new yhk(cikVar, continuation, b5)), (byte) 0);
                cik cikVar2 = uadVar.p;
                cikVar2.getClass();
                ycd[] ycdVarArr = {efbVar, new efb(a930.p(new yhk(cikVar2, continuation, b4)), (byte) 1), new efb(a930.p(new yhk(cikVar2, continuation, b3)), (byte) 2)};
                int i = ued.a;
                return new w8b(new nfd(new cgu(new t36((Object) new dm(ued.b(w52.r(ycdVarArr)), (byte) 12), (Object) new wn7(o41.t(uadVar.d.c, 100L), (byte) 22), continuation, (byte) 29)), new h96(tfbVar.d.a, (byte) 2), new a21(tfbVar, continuation, b2)), (byte) 3);
            case 13:
                ogb ogbVar = (ogb) this.receiver;
                ogbVar.a.J4(t7d.a);
                ogbVar.b.E6(es0.ExploreMapView);
                return Unit.a;
            case 14:
                ((ogb) this.receiver).a.J4(o7dVar);
                return Unit.a;
            case 15:
                ((ogb) this.receiver).a.J4(new p7d(kl0.Explore));
                return Unit.a;
            case 16:
                ogb ogbVar2 = (ogb) this.receiver;
                ogbVar2.d.b(new hd5());
                ogbVar2.a.J4(q7d.a);
                return Unit.a;
            case 17:
                ExploreFragment exploreFragment3 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr3 = ExploreFragment.O;
                Object value2 = ((xvh) exploreFragment3.U().L).getValue();
                value2.getClass();
                q qVarRequireActivity = exploreFragment3.requireActivity();
                qVarRequireActivity.getClass();
                ((car) ((baw) value2)).c(qVarRequireActivity, UpsellTrigger.Feature.Paywall.ExploreOfflineNullStateCta, null);
                return Unit.a;
            case 18:
                ExploreFragment exploreFragment4 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr4 = ExploreFragment.O;
                q qVarRequireActivity2 = exploreFragment4.requireActivity();
                qVarRequireActivity2.getClass();
                gn.j(qVarRequireActivity2, nqu.DownloadedMaps);
                return Unit.a;
            case 19:
                return ((ExploreFragment) this.receiver).d0();
            case 20:
                ExploreFragment exploreFragment5 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr5 = ExploreFragment.O;
                if (((swp) ((twp) exploreFragment5.U().b)).b()) {
                    nbb nbbVar = exploreFragment5.k;
                    if (nbbVar != null && (f = nbbVar.s) != null) {
                        float fFloatValue = f.floatValue();
                        nbbVar.s = null;
                        ln1.f0(a930.G(nbbVar), nbbVar.k, null, new kbb(nbbVar, fFloatValue, continuation, b5), 2);
                    }
                } else {
                    twp twpVar = (twp) exploreFragment5.U().b;
                    swp swpVar = twpVar instanceof swp ? (swp) twpVar : null;
                    if (swpVar != null) {
                        swpVar.f = new owm((Object) exploreFragment5, (byte) 21);
                    }
                    twp twpVar2 = (twp) exploreFragment5.U().b;
                    String string = exploreFragment5.getString(R.string.permission_rationale_location_title);
                    string.getClass();
                    String string2 = exploreFragment5.getString(R.string.permission_rationale_location);
                    string2.getClass();
                    vyr vyrVar = new vyr(string, string2, (String) null, 12);
                    String string3 = exploreFragment5.getString(R.string.permission_rejected_location_title);
                    string3.getClass();
                    String string4 = exploreFragment5.getString(R.string.permission_rejected_location);
                    string4.getClass();
                    ((swp) twpVar2).j(vyrVar, new vyr(string3, string4, (String) null, 12), (8 & 4) == 0, zwp.Unknown);
                }
                return Unit.a;
            case 21:
                qkb qkbVar = (qkb) this.receiver;
                ln1.f0((to6) qkbVar.f.invoke(), null, null, new gw(qkbVar, continuation, (byte) 27), 3);
                return Unit.a;
            case 22:
                return ((ExploreFragment) this.receiver).d0();
            case 23:
                ExploreFragment exploreFragment6 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr6 = ExploreFragment.O;
                hvb hvbVarV = exploreFragment6.V();
                v7b v7bVar = hvbVarV.f;
                ai0 ai0Var = ai0.List;
                v7bVar.d(ai0Var, qej.W(((s5w) hvbVarV.n.b.getValue()).f), u3c.Click);
                hvbVarV.l = ai0Var;
                if (((Number) exploreFragment6.W().R1.b.getValue()).intValue() == 4) {
                    exploreFragment6.e0().b(f7w.Expanded, false);
                }
                return Unit.a;
            case 24:
                ExploreFragment exploreFragment7 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr7 = ExploreFragment.O;
                exploreFragment7.g0();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                q3c q3cVar = (q3c) this.receiver;
                q3cVar.getClass();
                b6x b6xVar = q3cVar.d;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((r3c) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value, q3cVar.U4().n(new rjb(HttpConstants.CR))));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((q3c) this.receiver).G6(false);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((q3c) this.receiver).Q6();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((hjb) this.receiver).getClass();
                return new ExploreOfflineDialog();
            default:
                ((ExploreOfflineDialog) this.receiver).V(false, false);
                return Unit.a;
        }
    }
}
