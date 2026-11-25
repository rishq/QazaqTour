package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import androidx.fragment.app.Fragment;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.user.profile.photo.FullProfilePhotoFragment;
import com.google.android.gms.internal.ads.zzazt;
import com.google.android.gms.internal.ads.zzazw;
import com.mapbox.maps.TransitionOptions;
import dagger.android.support.a;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sb60 implements vb60, p61, oex, n560 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public sb60(g1s g1sVar, ums umsVar, w7i w7iVar) {
        int i;
        this.b = (byte) 14;
        umsVar.getClass();
        t4x t4xVarA = i5w.a(2);
        rwj rwjVar = new rwj(g1sVar, (byte) 18);
        c6x c6xVar = g1sVar.b;
        this.c = oo3.U(rwjVar, w7iVar, t4xVarA, String.valueOf(((ams) c6xVar.getValue()).a.c));
        t4x t4xVarA2 = i5w.a(2);
        rwj rwjVar2 = new rwj(g1sVar, (byte) 19);
        gm3 gm3Var = ((ams) c6xVar.getValue()).a;
        if (gm3Var instanceof y58) {
            i = R.string.refer_invite_your_friends;
        } else {
            if (!(gm3Var instanceof x58)) {
                k530.a();
                throw null;
            }
            i = R.string.refer_invite_more_friends;
        }
        this.d = oo3.U(rwjVar2, w7iVar, t4xVarA2, Integer.valueOf(i));
        this.e = oo3.U(new rwj(g1sVar, (byte) 20), w7iVar, i5w.a(2), Integer.valueOf(doy.c(((ams) c6xVar.getValue()).a instanceof y58)));
        this.f = oo3.U(new rwj(g1sVar, (byte) 21), w7iVar, i5w.a(2), Integer.valueOf(doy.c(((ams) c6xVar.getValue()).a instanceof x58)));
        this.g = oo3.U(new rwj(g1sVar, (byte) 22), w7iVar, i5w.a(2), Integer.valueOf(doy.c(((ams) c6xVar.getValue()).a instanceof x58)));
        this.h = new zqi(new ngr(g1sVar, umsVar, (byte) 5));
    }

    public static sb60 D(String str, bh60 bh60Var, te60 te60Var, qf60 qf60Var, Integer num) throws GeneralSecurityException {
        if (qf60Var == qf60.RAW) {
            if (num != null) {
                vf30.h("Keys with output prefix type raw should not have an id requirement.");
                return null;
            }
        } else if (num == null) {
            vf30.h("Keys with output prefix type different from raw should have an id requirement.");
            return null;
        }
        return new sb60(str, zb60.a(str), bh60Var, te60Var, qf60Var, num, (byte) 0);
    }

    public static /* bridge */ /* synthetic */ void H(sb60 sb60Var) {
        synchronized (sb60Var.e) {
            try {
                z640 z640Var = (z640) sb60Var.f;
                if (z640Var == null) {
                    return;
                }
                if (z640Var.isConnected() || ((z640) sb60Var.f).isConnecting()) {
                    ((z640) sb60Var.f).disconnect();
                }
                sb60Var.f = null;
                sb60Var.h = null;
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object A(long j, String str, o0o o0oVar, yk6 yk6Var) {
        i4q i4qVar;
        if (yk6Var instanceof i4q) {
            i4qVar = (i4q) yk6Var;
            int i = i4qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                i4qVar.j = i - Level.ALL_INT;
            } else {
                i4qVar = new i4q(this, yk6Var);
            }
        } else {
            i4qVar = new i4q(this, yk6Var);
        }
        i4q i4qVar2 = i4qVar;
        Object obj = i4qVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i4qVar2.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.c;
        xtf xtfVar = new xtf(this, j, o0oVar, str, null);
        j4q j4qVar = j4q.b;
        i4qVar2.j = 1;
        Object objA = yzaVar.a(xtfVar, j4qVar, i4qVar2);
        return objA == vo6Var ? vo6Var : objA;
    }

    public w120 B() {
        pk5 pk5Var = (pk5) ((sx7) this.d).c;
        p28 p28Var = (p28) this.c;
        return gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qr50 C() {
        wr50 wr50Var = (wr50) this.h;
        Object obj = this.d;
        String str = (String) this.c;
        if (str == null) {
            wr50Var.getClass();
            str = ((ur50) obj).b;
        }
        qr50 qr50Var = new qr50(obj, str, (lpi) this.g);
        byte b = 25;
        wr50Var.c.R1(new gfz(qr50Var, b));
        lpi lpiVar = (lpi) this.e;
        l650 l650Var = new l650(this, qr50Var, (byte) 8);
        pp40 pp40Var = qp40.g;
        lpiVar.k(l650Var, pp40Var);
        qr50Var.k(new d660(qr50Var, new g620(this, qr50Var, false, b), 0 == true ? 1 : 0), pp40Var);
        return qr50Var;
    }

    public zzazt E(zzazw zzazwVar) {
        synchronized (this.e) {
            if (((b740) this.h) == null) {
                return new zzazt();
            }
            try {
                boolean zB = ((z640) this.f).b();
                b740 b740Var = (b740) this.h;
                if (zB) {
                    Parcel parcelL0 = b740Var.l0();
                    m540.c(parcelL0, zzazwVar);
                    Parcel parcelI1 = b740Var.i1(2, parcelL0);
                    zzazt zzaztVar = (zzazt) m540.a(parcelI1, zzazt.CREATOR);
                    parcelI1.recycle();
                    return zzaztVar;
                }
                Parcel parcelL1 = b740Var.l0();
                m540.c(parcelL1, zzazwVar);
                Parcel parcelI2 = b740Var.i1(1, parcelL1);
                zzazt zzaztVar2 = (zzazt) m540.a(parcelI2, zzazt.CREATOR);
                parcelI2.recycle();
                return zzaztVar2;
            } catch (RemoteException e) {
                zvz.U("Unable to call into cache service.", e);
                return new zzazt();
            }
        }
    }

    public sb60 F(or50 or50Var) {
        return G(new jg40((Object) or50Var, (byte) 17));
    }

    public sb60 G(g560 g560Var) {
        wr50 wr50Var = (wr50) this.h;
        pp40 pp40Var = wr50Var.a;
        return new sb60(wr50Var, this.d, (String) this.c, (lpi) this.e, (List) this.f, ha50.h((lpi) this.g, g560Var, pp40Var));
    }

    public sb60 I(long j) {
        return new sb60((wr50) this.h, this.d, (String) this.c, (lpi) this.e, (List) this.f, ha50.i((lpi) this.g, j, TimeUnit.SECONDS, ((wr50) this.h).b));
    }

    public void J(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.e) {
            try {
                if (((Context) this.g) != null) {
                    return;
                }
                this.g = context.getApplicationContext();
                qa40 qa40Var = xa40.e4;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    K();
                } else {
                    if (((Boolean) qb40Var.c.a(xa40.d4)).booleanValue()) {
                        g470.A.f.z(new x640(this, (byte) 0));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void K() {
        z640 z640Var;
        synchronized (this.e) {
            if (((Context) this.g) != null && ((z640) this.f) == null) {
                yg20 yg20Var = new yg20(this, (byte) 7);
                vwh vwhVar = new vwh((Object) this, (byte) 19);
                synchronized (this) {
                    z640Var = new z640((Context) this.g, g470.A.r.q(), yg20Var, vwhVar);
                }
                this.f = z640Var;
                z640Var.checkAvailabilityAndConnect();
            }
        }
    }

    public File a(String str) {
        String strB = "sprig";
        if (str != null) {
            if ((str.length() > 0 ? str : null) != null) {
                strB = d6e.B("sprig", File.separator, str);
            }
        }
        File file = new File(((Context) this.c).getFilesDir(), strB);
        if (file.exists() || file.mkdir()) {
            return file;
        }
        return null;
    }

    public void b(String str, String str2) {
        c((AtomicBoolean) this.f, str, str2);
    }

    public void c(AtomicBoolean atomicBoolean, String str, String str2) {
        boolean zCompareAndSet = atomicBoolean.compareAndSet(false, true);
        dl30 dl30Var = (dl30) this.d;
        if (zCompareAndSet) {
            dl30.g(dl30Var, str, null, str2, 26);
        } else {
            dl30.i(dl30Var, str, null, str2, null, 58);
        }
    }

    public void d(String str, String str2) {
        HashMap map = (HashMap) this.h;
        if (str.startsWith("oauth_") || str.equals(Action.SCOPE_ATTRIBUTE) || str.equals(HttpAuthHeader.Parameters.Realm)) {
            map.put(str, str2);
        } else {
            k530.l("OAuth parameters must either be 'scope', 'realm' or start with 'oauth_'");
        }
    }

    public cu e() {
        sx7 sx7Var = (sx7) this.d;
        pk5 pk5Var = (pk5) sx7Var.c;
        p28 p28Var = (p28) this.c;
        return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (ObservationsActivity) sx7Var.C, (u8h) p28Var.p4.get());
    }

    @Override // defpackage.n560
    public synchronized void f(View view) {
        if (((AtomicBoolean) this.h).compareAndSet(false, true)) {
            ((mx40) this.g).L();
            ((j450) this.f).V1(view);
        }
    }

    @Override // defpackage.n560
    public void g() {
        if (((AtomicBoolean) this.h).get()) {
            ((w050) this.c).f0();
        }
    }

    public iu h() {
        sx7 sx7Var = (sx7) this.d;
        pk5 pk5Var = (pk5) sx7Var.c;
        ObservationsActivity observationsActivity = (ObservationsActivity) sx7Var.C;
        cu cuVarE = e();
        p28 p28Var = sx7Var.d;
        w9t w9tVar = new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get()));
        w120 w120VarB = B();
        p28 p28Var2 = (p28) this.c;
        return gzs.b(pk5Var, observationsActivity, cuVarE, w9tVar, w120VarB, (to6) p28Var2.L2.get(), (baw) p28Var2.S8.get());
    }

    @Override // defpackage.n560
    public void i() {
        if (((AtomicBoolean) this.h).get()) {
            ((f150) this.d).i();
            ((p450) this.e).i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(String str, o0o o0oVar, yk6 yk6Var) {
        c4q c4qVar;
        if (yk6Var instanceof c4q) {
            c4qVar = (c4q) yk6Var;
            int i = c4qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                c4qVar.j = i - Level.ALL_INT;
            } else {
                c4qVar = new c4q(this, yk6Var);
            }
        } else {
            c4qVar = new c4q(this, yk6Var);
        }
        Object obj = c4qVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c4qVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.c;
        x11 x11Var = new x11(this, o0oVar, str, null, (byte) 11);
        d4q d4qVar = d4q.b;
        c4qVar.j = 1;
        Object objA = yzaVar.a(x11Var, d4qVar, c4qVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object k(long j, yk6 yk6Var, String str) {
        zu8 zu8Var;
        ogk ogkVar;
        ofy ofyVar = (ofy) this.e;
        if (yk6Var instanceof zu8) {
            zu8Var = (zu8) yk6Var;
            int i = zu8Var.k;
            if ((i & Level.ALL_INT) != 0) {
                zu8Var.k = i - Level.ALL_INT;
            } else {
                zu8Var = new zu8(this, yk6Var);
            }
        } else {
            zu8Var = new zu8(this, yk6Var);
        }
        Object obj = zu8Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zu8Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.b(ofyVar.a(), "DeleteAreaDownloadUseCase", d6e.i(j, "Deleting map data for area "), null, 12);
            if (StringsKt.T(str)) {
                tfj.b(ofyVar.a(), "DeleteAreaDownloadUseCase", d6e.j(j, "No downloaded map tiles found for area ", ", skipping deletion attempt"), null, 12);
                return Unit.a;
            }
            try {
                ogk ogkVarM = thj.M(str);
                tfj.b(ofyVar.a(), "DeleteAreaDownloadUseCase", "Deleting map tiles for area " + j + ", download key " + ogkVarM, null, 12);
                rgk rgkVar = (rgk) this.f;
                zu8Var.h = ogkVarM;
                zu8Var.k = 1;
                rgkVar.i.c(ogkVarM, false);
                if (Unit.a == vo6Var) {
                    return vo6Var;
                }
                ogkVar = ogkVarM;
            } catch (Exception unused) {
                tfj tfjVarA = ofyVar.a();
                StringBuilder sb = new StringBuilder(d6e.j(j, "MapboxDownloadRegionKey could not be parsed correctly for area ", ", "));
                sb.append("skipping deletion attempt. ");
                sb.append("Key was: '" + str + "'");
                Unit unit = Unit.a;
                tfj.k(tfjVarA, "DeleteAreaDownloadUseCase", sb.toString(), null, null, null, 28);
                return Unit.a;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ogkVar = zu8Var.h;
            hzg.W(obj);
        }
        ((qty) ((ya30) this.g)).a(ogkVar.a, ogkVar.c).d();
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(long j, yk6 yk6Var) {
        e4q e4qVar;
        if (yk6Var instanceof e4q) {
            e4qVar = (e4q) yk6Var;
            int i = e4qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                e4qVar.j = i - Level.ALL_INT;
            } else {
                e4qVar = new e4q(this, yk6Var);
            }
        } else {
            e4qVar = new e4q(this, yk6Var);
        }
        Object obj = e4qVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = e4qVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.c;
        f4q f4qVar = new f4q(this, j, null, (byte) 0);
        e4qVar.j = 1;
        Object objC = yzaVar.c(f4qVar, e4qVar);
        return objC == vo6Var ? vo6Var : objC;
    }

    public Object m(long j, boolean z, boolean z2, yk6 yk6Var) {
        pi9 pi9Var = pi9.a;
        Object objK0 = ln1.K0(yn8.b, new av8(this, j, z2, z, null), yk6Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public int n() {
        int iJ;
        egj.R();
        oo3.D("The ImageReader is not initialized.", ((wfu) this.d) != null);
        wfu wfuVar = (wfu) this.d;
        synchronized (wfuVar.b) {
            iJ = wfuVar.e.j() - wfuVar.c;
        }
        return iJ;
    }

    public File o() {
        File file = (File) this.h;
        if (file != null) {
            return file;
        }
        File fileA = a(null);
        this.h = fileA;
        return fileA;
    }

    public List p() {
        return (List) this.e;
    }

    public List q() {
        return (List) this.g;
    }

    public List r() {
        return (List) this.f;
    }

    public List s() {
        return (List) this.d;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 4:
                ((FullProfilePhotoFragment) obj).b = (aqu) ((dor) this.h).get();
                break;
            case 5:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA = xfg.a(13);
                sx7 sx7Var = (sx7) this.d;
                pl1VarA.g(g5q.class, (e08) sx7Var.E);
                pl1VarA.g(ihs.class, (e08) sx7Var.F);
                pl1VarA.g(iet.class, (e08) sx7Var.G);
                pl1VarA.g(mgt.class, (e08) sx7Var.H);
                pl1VarA.g(art.class, (e08) sx7Var.I);
                pl1VarA.g(net.class, (e08) sx7Var.J);
                pl1VarA.g(xcp.class, (e08) sx7Var.K);
                pl1VarA.g(b9y.class, (e08) sx7Var.L);
                pl1VarA.g(htn.class, (z38) this.f);
                pl1VarA.g(emn.class, (e08) sx7Var.O);
                pl1VarA.g(wpn.class, (e08) sx7Var.P);
                pl1VarA.g(jrn.class, (e08) sx7Var.Q);
                pl1VarA.g(bju.class, (z38) this.g);
                saveToListBottomSheetFragment.s = new el20(pl1VarA.d(true));
                p28 p28Var = (p28) this.c;
                p28Var.o2();
                saveToListBottomSheetFragment.v = h();
                saveToListBottomSheetFragment.w = (tfj) p28Var.D2.get();
                saveToListBottomSheetFragment.x = new xcj((hz0) p28Var.T2.get(), (byte) 0);
                saveToListBottomSheetFragment.y = (ys00) ((dor) this.h).get();
                break;
            default:
                MapDisplayFragment mapDisplayFragment = (MapDisplayFragment) obj;
                zz7 zz7Var = (zz7) this.d;
                a.a(mapDisplayFragment, zz7Var.b());
                mapDisplayFragment.viewModelFactory = zz7Var.E();
                p28 p28Var2 = (p28) this.c;
                mapDisplayFragment.telemetry = (ofy) p28Var2.c3.get();
                mapDisplayFragment.overlayFactory = new kho((nx7) ((dor) this.e).get(), (ox7) ((dor) this.f).get(), (px7) ((dor) this.g).get(), (g48) this.h, p28Var2.e(), p28Var2.q1(), (ofy) p28Var2.c3.get(), (gmf) p28Var2.s9.get());
                mapDisplayFragment.mapSelectionSource = (xak) p28Var2.la.get();
                mapDisplayFragment.showMapOptionsBottomSheetDialog = (l) p28Var2.qa.get();
                mapDisplayFragment.showUpsellLazy = il9.a(p28Var2.S8);
                mapDisplayFragment.applyMapCameraBounds = new kr1((ofy) p28Var2.c3.get(), new ov3(), new lr1((ofy) p28Var2.c3.get()));
                mapDisplayFragment.applyMapFlyToAnimation = new lr1((ofy) p28Var2.c3.get());
                mapDisplayFragment.getClickableFeaturesUseCase = new vme();
                mapDisplayFragment.getTappedRouteSegmentIndexUseCase = new zwe();
                mapDisplayFragment.cancelInFlightLongPressPanUseCase = new n64();
                mapDisplayFragment.mapViewBoundInsetsFlow = (iek) zz7Var.D1.get();
                mapDisplayFragment.ioDispatcher = (io6) p28Var2.M2.get();
                mapDisplayFragment.mainDispatcher = (io6) p28Var2.x8.get();
                mapDisplayFragment.nonNorthOrientedBoundsChange = cn1.c(0, 0, null, 7);
                mapDisplayFragment.systemTimeProvider = (g4y) p28Var2.I3.get();
                mapDisplayFragment.debugZoomLevelEnabledFlowUseCase = p28Var2.E();
                mapDisplayFragment.overlaySelectedTimeProvider = (cko) p28Var2.Rb.get();
                mapDisplayFragment.heatmapFilterProvider = (gmf) p28Var2.s9.get();
                mapDisplayFragment.mapCameraStatePreferenceDelegate = new nrj((ozq) p28Var2.u3.get(), (ofy) p28Var2.c3.get());
                p28 p28Var3 = zz7Var.e;
                mapDisplayFragment.mapLayerMenuExtrasRepository = new g2k((k98) p28Var3.o3.get(), (tfj) p28Var3.D2.get());
                mapDisplayFragment.setMapContentProvider$ui((itj) zz7Var.V1.get());
                break;
        }
    }

    public String toString() {
        switch (this.b) {
            case 12:
                return "@Request(" + ((ye20) this.d) + ServerSentEventKt.SPACE + ((String) this.c) + ")";
            default:
                return super.toString();
        }
    }

    public String u() {
        return (String) this.c;
    }

    public TransitionOptions v() {
        return (TransitionOptions) this.h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(long j, yk6 yk6Var) {
        g4q g4qVar;
        if (yk6Var instanceof g4q) {
            g4qVar = (g4q) yk6Var;
            int i = g4qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                g4qVar.j = i - Level.ALL_INT;
            } else {
                g4qVar = new g4q(this, yk6Var);
            }
        } else {
            g4qVar = new g4q(this, yk6Var);
        }
        Object obj = g4qVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g4qVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.c;
        f4q f4qVar = new f4q(this, j, null, (byte) 1);
        h4q h4qVar = h4q.b;
        g4qVar.j = 1;
        Object objA = yzaVar.a(f4qVar, h4qVar, g4qVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006d  */
    public void x(icg icgVar) throws Exception {
        boolean z;
        ubr ubrVar;
        ubr ubrVar2;
        egj.R();
        if (((ubr) this.c) == null) {
            chj.c0("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + icgVar);
            icgVar.close();
            return;
        }
        if (((Integer) icgVar.S0().e().a.get(((ubr) this.c).h)) == null) {
            chj.c0("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            icgVar.close();
            return;
        }
        egj.R();
        ku2 ku2Var = (ku2) this.f;
        Objects.requireNonNull(ku2Var);
        ku2Var.a.accept(new lu2((ubr) this.c, icgVar));
        ubr ubrVar3 = (ubr) this.c;
        br2 br2Var = (br2) this.g;
        if (br2Var != null) {
            z = br2Var.h.size() > 1;
        }
        if (z && (ubrVar2 = (ubr) this.c) != null) {
            ubrVar2.b.b(icgVar.getFormat());
        }
        if (!z || ((ubrVar = (ubr) this.c) != null && ubrVar.b.a())) {
            this.c = null;
        }
        y7t y7tVar = ubrVar3.g;
        int i = ubrVar3.k;
        if (i != -1 && i != 100) {
            ubrVar3.k = 100;
            egj.R();
            if (!y7tVar.g) {
                nv2 nv2Var = y7tVar.a;
                nv2Var.c.execute(new ovx(nv2Var, (byte) 3));
            }
        }
        egj.R();
        if (y7tVar.g) {
            return;
        }
        if (!y7tVar.h) {
            y7tVar.b();
        }
        y7tVar.e.a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void y(ubr ubrVar) {
        egj.R();
        boolean z = false;
        Object[] objArr = 0;
        oo3.D("only one capture stage is supported.", ubrVar.i.size() == 1);
        oo3.D("Too many acquire images. Close image to be able to process next.", n() > 0);
        this.c = ubrVar;
        lpi lpiVar = ubrVar.j;
        lpiVar.k(new b6e(lpiVar, new lng(this, ubrVar, z, HttpConstants.CR), objArr == true ? 1 : 0), pg9.b());
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[Catch: Exception -> 0x0128, TRY_LEAVE, TryCatch #2 {Exception -> 0x0128, blocks: (B:32:0x0098, B:45:0x00fb, B:19:0x0050, B:21:0x0056, B:23:0x0063, B:25:0x006b, B:29:0x007b, B:30:0x007d), top: B:59:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: Exception -> 0x00dd, TryCatch #1 {Exception -> 0x00dd, blocks: (B:33:0x009a, B:35:0x00a9, B:37:0x00af, B:40:0x00df), top: B:57:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f4 -> B:44:0x00f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0121 -> B:47:0x0123). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object z(long r17, long r19, defpackage.yk6 r21) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb60.z(long, long, yk6):java.lang.Object");
    }

    public /* synthetic */ sb60(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
    }

    public sb60(wr50 wr50Var, Object obj, String str, lpi lpiVar, List list, lpi lpiVar2) {
        this.b = (byte) 21;
        this.h = wr50Var;
        this.d = obj;
        this.c = str;
        this.e = lpiVar;
        this.f = list;
        this.g = lpiVar2;
    }

    public sb60(Context context, String str) {
        String strConcat;
        this.b = (byte) 22;
        this.d = context.getApplicationContext();
        this.c = str;
        this.e = new TreeMap();
        String packageName = context.getPackageName();
        try {
            strConcat = packageName + "-" + va30.a(context).c(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            zvz.U("Unable to get package version name for reporting", e);
            strConcat = String.valueOf(packageName).concat("-missing");
        }
        this.h = strConcat;
    }

    public sb60(w050 w050Var, f150 f150Var, p450 p450Var, j450 j450Var, mx40 mx40Var) {
        this.b = (byte) 20;
        this.h = new AtomicBoolean(false);
        this.c = w050Var;
        this.d = f150Var;
        this.e = p450Var;
        this.f = j450Var;
        this.g = mx40Var;
    }

    public sb60(Context context) {
        this.b = (byte) 18;
        pi9 pi9Var = pi9.a;
        yn8 yn8Var = yn8.b;
        yn8Var.getClass();
        this.c = context.getApplicationContext();
        this.d = new dl30();
        this.e = al6.J(yn8Var.plus(ln1.f()));
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
    }

    public sb60(byte b) {
        this.b = b;
        switch (b) {
            case 15:
                e6x e6xVarO = al6.O("");
                this.c = e6xVarO;
                this.d = oo3.s(e6xVarO);
                e6x e6xVarO2 = al6.O("");
                this.e = e6xVarO2;
                this.f = oo3.s(e6xVarO2);
                e6x e6xVarO3 = al6.O(y9a.b);
                this.g = e6xVarO3;
                this.h = oo3.s(e6xVarO3);
                break;
            case 19:
                this.c = null;
                this.d = new o340(this, (byte) 5);
                this.e = new Object();
                break;
        }
    }

    public sb60(skd skdVar, zdk zdkVar, xme xmeVar, mpd mpdVar, ofy ofyVar, io6 io6Var) {
        this.b = (byte) 10;
        ofyVar.getClass();
        io6Var.getClass();
        this.c = skdVar;
        this.d = zdkVar;
        this.e = xmeVar;
        this.f = mpdVar;
        this.g = ofyVar;
        this.h = io6Var;
    }

    public sb60(Fragment fragment, prj prjVar, ygz ygzVar, jjc jjcVar, hm2 hm2Var, tb60 tb60Var) {
        this.b = (byte) 8;
        fragment.getClass();
        prjVar.getClass();
        ygzVar.getClass();
        jjcVar.getClass();
        this.c = fragment;
        this.d = prjVar;
        this.e = ygzVar;
        this.f = jjcVar;
        this.g = hm2Var;
        this.h = tb60Var;
    }

    public sb60(yza yzaVar, sca scaVar, tfa tfaVar, lna lnaVar, wca wcaVar, nga ngaVar) {
        this.b = HttpConstants.CR;
        yzaVar.getClass();
        scaVar.getClass();
        tfaVar.getClass();
        lnaVar.getClass();
        wcaVar.getClass();
        ngaVar.getClass();
        this.c = yzaVar;
        this.d = scaVar;
        this.e = tfaVar;
        this.f = lnaVar;
        this.g = wcaVar;
        this.h = ngaVar;
    }

    public sb60(ta2 ta2Var, rle rleVar, ast astVar, s9 s9Var, fn3 fn3Var, io6 io6Var) {
        this.b = (byte) 9;
        ta2Var.getClass();
        rleVar.getClass();
        astVar.getClass();
        s9Var.getClass();
        io6Var.getClass();
        this.c = ta2Var;
        this.d = rleVar;
        this.e = astVar;
        this.f = s9Var;
        this.g = fn3Var;
        this.h = io6Var;
    }

    public sb60(dc8 dc8Var, lc8 lc8Var, ofy ofyVar, rgk rgkVar, ya30 ya30Var, es00 es00Var) {
        this.b = (byte) 7;
        dc8Var.getClass();
        ofyVar.getClass();
        ya30Var.getClass();
        es00Var.getClass();
        this.c = dc8Var;
        this.d = lc8Var;
        this.e = ofyVar;
        this.f = rgkVar;
        this.g = ya30Var;
        this.h = es00Var;
    }

    public sb60(sex sexVar) {
        this.b = (byte) 16;
        this.c = sexVar.a;
        this.d = CollectionsKt.M0(sexVar.c);
        this.e = CollectionsKt.M0(sexVar.d);
        this.f = CollectionsKt.M0(sexVar.e);
        this.g = CollectionsKt.M0(sexVar.b);
        this.h = sexVar.f;
    }

    public sb60(ft4 ft4Var) {
        this.b = (byte) 3;
        this.c = ft4Var;
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        this.d = m4wVarC;
        this.e = oo3.r(m4wVarC);
        m4w m4wVarC2 = cn1.c(1, 0, null, 6);
        this.f = m4wVarC2;
        this.g = oo3.r(m4wVarC2);
        this.h = new AtomicBoolean(false);
    }

    public sb60(ye20 ye20Var, String str) {
        this.b = (byte) 12;
        this.e = new jkh((byte) 1);
        this.f = new jkh((byte) 1);
        this.g = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        this.h = new HashMap();
        this.d = ye20Var;
        this.c = str;
    }

    public sb60(mgl mglVar, Resources resources, Resources.Theme theme, ac10 ac10Var) {
        final byte b = 1;
        this.b = (byte) 1;
        resources.getClass();
        theme.getClass();
        ac10Var.getClass();
        this.c = ac10Var;
        ThreadLocal threadLocal = gbt.a;
        this.d = resources.getDrawable(R.drawable.ic_activity_select_checked, theme);
        this.e = resources.getDrawable(R.drawable.ic_activity_select_unchecked, theme);
        final byte b2 = 0;
        this.f = l3j.J(mglVar, new Function1(this) { // from class: zb3
            public final /* synthetic */ sb60 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b2;
                sb60 sb60Var = this.c;
                an20 an20Var = (an20) obj;
                switch (b3) {
                    case 0:
                        an20Var.getClass();
                        return (Drawable) (an20Var.a ? sb60Var.e : sb60Var.d);
                    default:
                        an20Var.getClass();
                        return (Drawable) (an20Var.a ? sb60Var.d : sb60Var.e);
                }
            }
        });
        this.g = l3j.J(mglVar, new Function1(this) { // from class: zb3
            public final /* synthetic */ sb60 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b;
                sb60 sb60Var = this.c;
                an20 an20Var = (an20) obj;
                switch (b3) {
                    case 0:
                        an20Var.getClass();
                        return (Drawable) (an20Var.a ? sb60Var.e : sb60Var.d);
                    default:
                        an20Var.getClass();
                        return (Drawable) (an20Var.a ? sb60Var.d : sb60Var.e);
                }
            }
        });
        this.h = l3j.J(mglVar, new y92((byte) 14));
    }

    public sb60(p28 p28Var, zz7 zz7Var, c56 c56Var) {
        this.b = (byte) 6;
        this.c = p28Var;
        this.d = zz7Var;
        byte b = 1;
        this.e = gdw.a(new g48(p28Var, this, 0, b));
        this.f = gdw.a(new g48(p28Var, this, 1, b));
        this.g = gdw.a(new g48(p28Var, this, 2, b));
        this.h = new g48(p28Var, this, 3, b);
    }

    public sb60(p28 p28Var, q18 q18Var, vo5 vo5Var, vo5 vo5Var2) {
        this.b = (byte) 4;
        this.d = p28Var;
        this.c = vo5Var2;
        byte b = 21;
        this.e = new rx7(p28Var, this, 2, b);
        this.f = gdw.a(new rx7(p28Var, this, 3, b));
        this.g = gdw.a(new rx7(p28Var, this, 1, b));
        this.h = gdw.a(new rx7(p28Var, this, 0, b));
    }

    public sb60(p28 p28Var, sx7 sx7Var) {
        this.b = (byte) 5;
        this.c = p28Var;
        this.d = sx7Var;
        this.e = new z38(p28Var, sx7Var, this, 1, (byte) 3);
        byte b = 3;
        this.f = new z38(p28Var, sx7Var, this, 0, b);
        this.g = new z38(p28Var, sx7Var, this, 2, b);
        this.h = gdw.a(new z38(p28Var, sx7Var, this, 3, b));
    }
}
