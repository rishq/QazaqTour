package defpackage;

import android.content.Intent;
import android.location.Location;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.track.util.MapTrackUtil;
import com.qazaqtour.qazaqtour.ui.map.TrackingSaveTrailSelectionListFragment;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ylx extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylx(Object obj) {
        super(1, obj, n500.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0);
        this.b = (byte) 22;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x03b5  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object value;
        Set set;
        g45 g45Var;
        ehh ehhVarF;
        Integer numValueOf;
        int i;
        boolean z = false;
        byte b = 23;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                hlx hlxVar = (hlx) obj;
                hlxVar.getClass();
                ((nmx) this.receiver).G6(hlxVar);
                return Unit.a;
            case 1:
                psr psrVar = (psr) obj;
                psrVar.getClass();
                nmx nmxVar = (nmx) this.receiver;
                if (psrVar instanceof osr) {
                    tfj.i(nmxVar.k, "SubscriptionManagementViewModel", "Purchase successful: " + ((osr) psrVar).a, null, 12);
                    xqr xqrVar = nmxVar.U4().e;
                    ln1.f0(a930.G(nmxVar), null, null, new mtv(nmxVar, new trr(!Intrinsics.f(xqrVar != null ? xqrVar.b : null, kjx.b)), continuation, b), 3);
                    if (nmxVar.U4().i) {
                        nmxVar.K6();
                    }
                } else {
                    nmxVar.getClass();
                    if (psrVar.equals(msr.a)) {
                        tfj.i(nmxVar.k, "SubscriptionManagementViewModel", "Purchase cancelled", null, 12);
                    } else if (!(psrVar instanceof lsr)) {
                        if (!(psrVar instanceof nsr)) {
                            k530.a();
                            return null;
                        }
                        tfj tfjVar = nmxVar.k;
                        sqr sqrVar = ((nsr) psrVar).a;
                        tfj.k(tfjVar, "SubscriptionManagementViewModel", "Purchase error: " + sqrVar, null, null, null, 28);
                        ln1.f0(a930.G(nmxVar), null, null, new mtv(nmxVar, new srr(sqrVar), continuation, b), 3);
                    }
                }
                return Unit.a;
            case 2:
                x20 x20Var = (x20) obj;
                x20Var.getClass();
                return ((j1e) this.receiver).a(x20Var);
            case 3:
                String str = (String) obj;
                ixx ixxVar = (ixx) this.receiver;
                if (str != null) {
                    ixxVar.e.a(new hce(str), a930.G(ixxVar));
                } else {
                    ixxVar.getClass();
                }
                return Unit.a;
            case 4:
                ngv ngvVar = (ngv) obj;
                ngvVar.getClass();
                lg4 lg4Var = (lg4) this.receiver;
                lg4Var.getClass();
                ln1.f0(a930.G(lg4Var), null, null, new le3((Object) lg4Var, (Object) ngvVar, continuation, (byte) 7), 3);
                return Unit.a;
            case 5:
                z8v z8vVar = (z8v) obj;
                z8vVar.getClass();
                ((lg4) this.receiver).C6(z8vVar);
                return Unit.a;
            case 6:
                h2y h2yVar = (h2y) obj;
                h2yVar.getClass();
                j2y j2yVar = (j2y) this.receiver;
                e6x e6xVar = j2yVar.d;
                if (h2yVar.equals(f2y.a)) {
                    pyx pyxVar = j2yVar.c;
                    p2y p2yVar = p2y.DebugDrawerSyncToolbox;
                    Iterable iterable = (Iterable) e6xVar.getValue();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        oz4.w(arrayList, ((g1y) it.next()).getTaskNames());
                    }
                    pyxVar.b(p2yVar, arrayList);
                } else {
                    if (!(h2yVar instanceof g2y)) {
                        k530.a();
                        return null;
                    }
                    g1y g1yVar = ((g2y) h2yVar).a;
                    do {
                        value = e6xVar.getValue();
                        set = (Set) value;
                    } while (!e6xVar.k(value, set.contains(g1yVar) ? nuv.e(g1yVar, set) : nuv.g(g1yVar, set)));
                }
                return Unit.a;
            case 7:
                long j = ((z1o) obj).a;
                ijy ijyVar = (ijy) this.receiver;
                ijyVar.getClass();
                njy njyVar = (njy) yg8.u(ijyVar, ojy.a);
                if (njyVar != null) {
                    ln1.f0(ijyVar.Q0(), null, null, new q1(ijyVar, j, njyVar, new hjy(ijyVar, j), (Continuation) null), 3);
                }
                return Unit.a;
            case 8:
                ((bjy) this.receiver).b.a((Function1) obj);
                return Unit.a;
            case 9:
                KeyEvent keyEvent = ((ihh) obj).a;
                tky tkyVar = (tky) this.receiver;
                sny snyVar = tkyVar.f;
                boolean z2 = tkyVar.d;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    g45Var = null;
                } else {
                    re8 re8Var = tkyVar.i;
                    re8Var.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        re8Var.a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        numValueOf = null;
                    } else {
                        Integer num = re8Var.a;
                        if (num != null) {
                            re8Var.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            Integer numValueOf2 = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                unicodeChar = numValueOf2.intValue();
                            }
                            numValueOf = Integer.valueOf(unicodeChar);
                        } else {
                            numValueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf != null) {
                        g45Var = new g45(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
                    } else {
                        g45Var = null;
                    }
                }
                if (g45Var != null) {
                    if (z2) {
                        tkyVar.a(a.c(g45Var));
                        snyVar.a = null;
                        z = true;
                    }
                } else if (ta20.L(keyEvent) == 2 && (ehhVarF = yg8.a.f(keyEvent)) != null && (!ehhVarF.getEditsText() || z2)) {
                    zks zksVar = new zks();
                    zksVar.b = true;
                    qks qksVar = new qks(ehhVarF, tkyVar, zksVar, (byte) 26);
                    vly vlyVar = tkyVar.c;
                    aly alyVar = new aly(vlyVar, tkyVar.g, tkyVar.a.h(), snyVar);
                    qksVar.invoke(alyVar);
                    if (!tny.b(alyVar.f, vlyVar.b) || !Intrinsics.f(alyVar.g, vlyVar.a)) {
                        tkyVar.j.invoke(alyVar.h());
                    }
                    tkyVar.h.e = true;
                    z = zksVar.b;
                }
                return Boolean.valueOf(z);
            case 10:
                String str2 = (String) obj;
                str2.getClass();
                ((rny) this.receiver).getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                intent.putExtra("android.intent.extra.TEXT", str2);
                intent.setPackage("com.facebook.orca");
                return intent;
            case 11:
                String str3 = (String) obj;
                str3.getClass();
                ((rny) this.receiver).getClass();
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                intent2.putExtra("android.intent.extra.TEXT", str3);
                intent2.setPackage("com.whatsapp");
                return intent2;
            case 12:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((ox8) this.receiver).getClass();
                e6x e6xVar2 = ox8.b;
                e6xVar2.getClass();
                e6xVar2.m(null, bool);
                return Unit.a;
            case 13:
                Tooltip tooltip = (Tooltip) obj;
                tooltip.getClass();
                ((y3z) this.receiver).l4(tooltip);
                return Unit.a;
            case 14:
                Tooltip tooltip2 = (Tooltip) obj;
                tooltip2.getClass();
                ((y3z) this.receiver).v2(tooltip2);
                return Unit.a;
            case 15:
                n2f n2fVar = (n2f) obj;
                n2fVar.getClass();
                sez sezVar = (sez) this.receiver;
                sezVar.getClass();
                y.a("TrackRecorderWatcher", "newGpsStatus = " + n2fVar);
                dez dezVar = sezVar.D;
                if (dezVar == null || dezVar.getTrackRecorderStatus() != eez.RECORDING) {
                    n2f n2fVar2 = n2f.WAITING;
                    if (n2fVar != n2fVar2) {
                        sezVar.d().B6(new szl(n2f.NO_STATUS));
                    } else {
                        sezVar.d().B6(new szl(n2fVar2));
                    }
                } else if (sezVar.H != n2fVar) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - sezVar.I;
                    int i2 = lez.c[n2fVar.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            sezVar.d().B6(new szl(n2fVar));
                        } else if (jCurrentTimeMillis < 3000) {
                            sezVar.c(3000 - jCurrentTimeMillis);
                        } else {
                            sezVar.d().B6(new szl(n2f.OK));
                        }
                    } else if (jCurrentTimeMillis < 3000) {
                        sezVar.c(3000 - jCurrentTimeMillis);
                    } else {
                        sezVar.d().B6(new szl(n2f.NO_STATUS));
                    }
                    sezVar.I = System.currentTimeMillis();
                    sezVar.H = n2fVar;
                }
                return Unit.a;
            case 16:
                Throwable th = (Throwable) obj;
                th.getClass();
                ((sez) this.receiver).getClass();
                y.b("TrackRecorderWatcher", "onTrackRecordingError", th);
                return Unit.a;
            case 17:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragment = (TrackingSaveTrailSelectionListFragment) this.receiver;
                kdw kdwVar = TrackingSaveTrailSelectionListFragment.t;
                trackingSaveTrailSelectionListFragment.i = b40Var;
                MapTrackUtil mapTrackUtil = MapTrackUtil.INSTANCE;
                ffz ffzVar = trackingSaveTrailSelectionListFragment.m;
                if (ffzVar == null) {
                    Intrinsics.l("dataManager");
                    throw null;
                }
                Location firstPointLocation = mapTrackUtil.getFirstPointLocation(ffzVar, b40Var);
                if (firstPointLocation != null) {
                    y.a("TrackingSaveTrailSelectionListFragment", "TrailSelectionListFragment getTrails checkCache:");
                    ene eneVar = trackingSaveTrailSelectionListFragment.p;
                    if (eneVar == null) {
                        Intrinsics.l("getCurrentNetworkConstraintTierUseCase");
                        throw null;
                    }
                    lxm lxmVarA = eneVar.a();
                    al5 al5VarW = trackingSaveTrailSelectionListFragment.W();
                    mnb mnbVar = new mnb(firstPointLocation, null);
                    kx50 kx50Var = trackingSaveTrailSelectionListFragment.l;
                    if (kx50Var == null) {
                        Intrinsics.l("fetchTrailsSearch");
                        throw null;
                    }
                    al5VarW.a(cn1.k0(qgn.i(new usu((byte) 5), oo3.S(h.b, new a47(mnbVar, kx50Var, 50, new n3l(TrackingSaveTrailSelectionListFragment.v), (Continuation) null)).m(), (qgn) trackingSaveTrailSelectionListFragment.s.getValue()).E(tvu.a).w(tvu.e), new fmy((byte) 21), null, new mdw(trackingSaveTrailSelectionListFragment, lxmVarA, b), 2));
                }
                return Unit.a;
            case 18:
                ((u3z) obj).getClass();
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) this.receiver;
                wtz wtzVar = TrailDetailsFragment.A2;
                trailDetailsFragment.O0(ppz.a);
                return Unit.a;
            case 19:
                etz etzVar = (etz) obj;
                etzVar.getClass();
                TrailDetailsFragment trailDetailsFragment2 = (TrailDetailsFragment) this.receiver;
                wtz wtzVar2 = TrailDetailsFragment.A2;
                trailDetailsFragment2.O0(etzVar);
                return Unit.a;
            case 20:
                Long l = (Long) obj;
                TrailDetailsFragment trailDetailsFragment3 = (TrailDetailsFragment) this.receiver;
                wtz wtzVar3 = TrailDetailsFragment.A2;
                if (trailDetailsFragment3.getView() != null) {
                    l8i viewLifecycleOwner = trailDetailsFragment3.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new sey((Object) trailDetailsFragment3, (Object) l, continuation, (byte) 18), 3);
                }
                return Unit.a;
            case 21:
                x20 x20Var2 = (x20) obj;
                x20Var2.getClass();
                i1e i1eVar = (i1e) this.receiver;
                i1eVar.getClass();
                tfj.i(i1eVar.a, "FreeTrialCopyEngine.GetTdpInlineUpsellText", "Getting pricing text for " + x20Var2, null, 12);
                n20 n20Var = x20Var2.c;
                if (coi.v(2, n20Var.a)) {
                    i = R.string.mini_sheet_upsell_trial14_pricing_text;
                } else {
                    i = yqk.s(n20Var.a, new t10(1)) ? R.string.mini_sheet_upsell_trial1m_pricing_text : R.string.mini_sheet_upsell_trial_pricing_text;
                }
                return new voy(i, new apy(x20Var2.b.b.c));
            case 22:
                aa9.a(((n500) this.receiver).A, ((Boolean) obj).booleanValue());
                return Unit.a;
            case 23:
                hhq hhqVar = (hhq) obj;
                hhqVar.getClass();
                j9z j9zVar = (j9z) this.receiver;
                j9zVar.getClass();
                j9zVar.d.a(hhqVar);
                return Unit.a;
            case 24:
                em00 em00Var = (em00) obj;
                em00Var.getClass();
                ((hoz) this.receiver).a.invoke(new ysz(em00Var));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((hoz) this.receiver).a.invoke(new xsz(((Number) obj).intValue()));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((hoz) this.receiver).a.invoke(new wsz(((Number) obj).intValue()));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                String str4 = (String) obj;
                str4.getClass();
                ((iu00) this.receiver).d(str4);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str5 = (String) obj;
                str5.getClass();
                ((iu00) this.receiver).d(str5);
                return Unit.a;
            default:
                ((iu00) this.receiver).d1((guy) obj);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ylx(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
