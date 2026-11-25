package defpackage;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Rational;
import android.view.View;
import android.view.autofill.AutofillManager;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.settings.contacts.remove.RemoveContactsFragment;
import com.google.android.material.button.MaterialButtonToggleGroup;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ymg implements rct, dlk, hu5, cm9, dr4, qcg, g4r, mzn, hfw, sjj, icw, zzw, t5e, gb30 {
    public final /* synthetic */ byte b;
    public Object c;

    public ymg(byte b) {
        this.b = b;
        byte b2 = 1;
        switch (b) {
            case 3:
                this.c = new ktg((byte) 20);
                break;
            case 12:
                this.c = al6.O(y9a.b);
                break;
            case 24:
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                this.c = new kdw(b2);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                this.c = myh.b(new e3z((byte) 3));
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                this.c = new px9((byte) 0);
                break;
            default:
                goj gojVar = new goj();
                this.c = gojVar;
                if (!gojVar.c) {
                    if (gojVar.d) {
                        gyq.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    gojVar.a();
                    gojVar.d = true;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        byte b = this.b;
        str.getClass();
        str2.getClass();
        switch (b) {
            case 10:
                q06.a(((ObservationsActivity) this.c).t, "ObservationsActivity", str, str2);
                return;
            default:
                q06 q06Var = ((RecordingDetailFragment) this.c).O;
                if (q06Var != null) {
                    q06.a(q06Var, "RecordingDetailFragment", str, str2);
                    return;
                } else {
                    Intrinsics.l("connectionDialogDelegate");
                    throw null;
                }
        }
    }

    @Override // defpackage.hu5
    public void Q() {
        switch (this.b) {
            case 8:
                ((dsm) this.c).a.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                break;
            default:
                c1t c1tVar = (c1t) ((RemoveContactsFragment) this.c).c.getValue();
                y.a("RemoveContactsViewModel", "Removing contacts from API");
                ln1.f0(a930.G(c1tVar), null, null, new b1t(c1tVar, null, (byte) 1), 3);
                break;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        ((mzn) this.c).a();
    }

    @Override // defpackage.sjj
    public sjj b() {
        ((ftg) this.c).d = "The number of created spans with recording=true for which the end operation has not been called yet.";
        return this;
    }

    public rjj build() {
        return (rjj) ((ftg) this.c).f(new p7t((byte) 6));
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        switch (this.b) {
            case 18:
                ((mzn) this.c).c(cj9Var);
                break;
            default:
                ((d74) this.c).i(new vz(cj9Var, (byte) 25));
                break;
        }
    }

    @Override // defpackage.dr4
    public long d() {
        return ((xp30) this.c).E();
    }

    @Override // defpackage.sjj
    public sjj e() {
        ((ftg) this.c).e = "{span}";
        return this;
    }

    @Override // defpackage.hu5
    public void e0() {
        byte b = this.b;
    }

    @Override // defpackage.g4r
    public void f(cux cuxVar) {
        v4r rvxVar;
        if (!egj.S()) {
            ((u4r) this.c).getContext().getMainExecutor().execute(new c9i(this, cuxVar, (byte) 23));
            return;
        }
        chj.D("PreviewView", "Surface requested by Preview.");
        k34 k34Var = cuxVar.d;
        ((u4r) this.c).j = k34Var.g();
        w4r w4rVar = ((u4r) this.c).i;
        Rect rectE = k34Var.g().e();
        w4rVar.getClass();
        w4rVar.a = new Rational(rectE.width(), rectE.height());
        synchronized (w4rVar) {
            w4rVar.c = rectE;
        }
        cuxVar.b(((u4r) this.c).getContext().getMainExecutor(), new v90(this, k34Var, cuxVar, (byte) 16));
        u4r u4rVar = (u4r) this.c;
        v4r v4rVar = u4rVar.c;
        r4r r4rVar = u4rVar.b;
        if (!(v4rVar instanceof rvx) || u4r.b(cuxVar, r4rVar)) {
            u4r u4rVar2 = (u4r) this.c;
            boolean zB = u4r.b(cuxVar, u4rVar2.b);
            u4r u4rVar3 = (u4r) this.c;
            p4r p4rVar = u4rVar3.e;
            if (zB) {
                tpy tpyVar = new tpy(u4rVar3, p4rVar);
                tpyVar.i = false;
                tpyVar.k = new AtomicReference();
                rvxVar = tpyVar;
            } else {
                rvxVar = new rvx(u4rVar3, p4rVar);
            }
            u4rVar2.c = rvxVar;
        }
        i34 i34VarG = k34Var.g();
        u4r u4rVar4 = (u4r) this.c;
        n4r n4rVar = new n4r(i34VarG, u4rVar4.g, u4rVar4.c);
        ((u4r) this.c).h.set(n4rVar);
        k34Var.getCameraState().f(((u4r) this.c).getContext().getMainExecutor(), n4rVar);
        ((u4r) this.c).c.e(cuxVar, new v90(this, n4rVar, k34Var, (byte) 17));
        u4r u4rVar5 = (u4r) this.c;
        if (u4rVar5.indexOfChild(u4rVar5.d) == -1) {
            u4r u4rVar6 = (u4r) this.c;
            u4rVar6.addView(u4rVar6.d);
        }
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        lbt lbtVar = (lbt) obj;
        mzn mznVar = (mzn) this.c;
        if (lbtVar != null) {
            mznVar.g(new hct((byte) 0));
        } else {
            k530.j("response == null");
        }
    }

    public x9z h() {
        return (x9z) ((v2y) this.c).getValue();
    }

    @Override // defpackage.cm9
    public void i(String str) {
        switch (this.b) {
            case 10:
                try {
                    ErrorDialog errorDialog = new ErrorDialog();
                    Bundle bundle = new Bundle();
                    bundle.putString("ERROR_MESSAGE", str);
                    errorDialog.setArguments(bundle);
                    errorDialog.b0(((ObservationsActivity) this.c).getSupportFragmentManager(), "ErrorDialog");
                } catch (IllegalStateException e) {
                    y.i("ObservationsActivity", "Unable to display error: " + str, e);
                }
                break;
            default:
                try {
                    ErrorDialog errorDialog2 = new ErrorDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("ERROR_MESSAGE", str);
                    errorDialog2.setArguments(bundle2);
                    errorDialog2.b0(((RecordingDetailFragment) this.c).getChildFragmentManager(), "ErrorDialog");
                } catch (IllegalStateException e2) {
                    y.i("MapLayerMenuSheetFragment", "Unable to display error: " + str, e2);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.icw
    public os5 j(String str, lp3 lp3Var) {
        yop yopVar = (yop) ((unm) this.c).c;
        if (qr5.f()) {
            qr5.e("Looking for '" + str + "' relative to " + yopVar);
        }
        os5 os5VarP = yopVar.p(str);
        if (os5VarP != null) {
            return os5VarP;
        }
        String strB = d6e.B("include was not found: '", str, "'");
        t0b t0bVar = yop.d;
        return new top(str, strB, lp3Var);
    }

    @Override // defpackage.gb30
    public cc3 k(String str, l13 l13Var, EnumMap enumMap) {
        if (l13Var == l13.UPC_A) {
            return ((px9) this.c).k("0".concat(String.valueOf(str)), l13.EAN_13, enumMap);
        }
        k530.l("Can only encode UPC-A, but got ".concat(String.valueOf(l13Var)));
        return null;
    }

    public List l() {
        id8 id8Var = (id8) this.c;
        List list = (List) khg.x0(id8Var.a, true, true, new z64(id8Var, (byte) 25));
        ArrayList<aqa> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((b8h) it.next()).c);
        }
        ArrayList<Pair> arrayList2 = new ArrayList();
        for (aqa aqaVar : arrayList) {
            String str = aqaVar.q;
            Pair pair = str != null ? new Pair(str, aqaVar) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair2 : arrayList2) {
            String str2 = (String) pair2.b;
            Object arrayList3 = linkedHashMap.get(str2);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(str2, arrayList3);
            }
            ((List) arrayList3).add((aqa) pair2.c);
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            List<aqa> listB0 = CollectionsKt.B0((List) entry.getValue(), ed5.a(new r3j((byte) 7), new r3j((byte) 8), new r3j((byte) 9)));
            ArrayList arrayList5 = new ArrayList(jz4.q(10, listB0));
            for (aqa aqaVar2 : listB0) {
                arrayList5.add(new pgs(aqaVar2.e, aqaVar2.f, aqaVar2.g, aqaVar2.d, aqaVar2.r));
            }
            arrayList4.add(new ogs(str3, arrayList5));
        }
        return CollectionsKt.B0(arrayList4, new lff((byte) 17));
    }

    @Override // defpackage.qcg
    public void m(rcg rcgVar, eua euaVar) {
        ((uhl) this.c).setValue(Boolean.TRUE);
    }

    public boolean n() {
        return ((Boolean) ((eik) this.c).a.getValue()).booleanValue();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        switch (this.b) {
            case 18:
                mzn mznVar = (mzn) this.c;
                try {
                    if (th == null) {
                        throw new NullPointerException("error == null");
                    }
                    mznVar.g(new hct((byte) 0));
                    mznVar.a();
                    return;
                } catch (Throwable th2) {
                    try {
                        mznVar.onError(th2);
                        return;
                    } catch (Throwable th3) {
                        hvo.K(th3);
                        eo1.E(new CompositeException(th2, th3));
                        return;
                    }
                }
            default:
                d74 d74Var = (d74) this.c;
                ect ectVar = gct.c;
                d74Var.resumeWith(hzg.p(th));
                return;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 19:
                d74 d74Var = (d74) this.c;
                ect ectVar = gct.c;
                d74Var.resumeWith(obj);
                break;
            default:
                ((ktx) this.c).run();
                break;
        }
    }

    public nok p(qzg qzgVar, xn8 xn8Var, long j) {
        return ((suh) this.c).c(qzgVar, xn8Var, j);
    }

    @Override // defpackage.hu5
    public void p0() {
        byte b = this.b;
    }

    public void q(View view, int i, boolean z) {
        ((AutofillManager) this.c).notifyViewVisibilityChanged(view, i, z);
    }

    @Override // defpackage.dr4
    public long s() {
        return ((xp30) this.c).E();
    }

    public String toString() {
        switch (this.b) {
            case 20:
                return ((ftg) this.c).r(getClass().getSimpleName());
            default:
                return super.toString();
        }
    }

    @Override // defpackage.zzw
    public yzw u() {
        return (kdw) this.c;
    }

    public void x() {
        ((MaterialButtonToggleGroup) this.c).invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[LOOP:0: B:22:0x0051->B:34:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0099 A[EDGE_INSN: B:53:0x0099->B:35:0x0099 BREAK  A[LOOP:0: B:22:0x0051->B:34:0x0096], SYNTHETIC] */
    public Object y(ch4 ch4Var, Function0 function0) {
        mgw mgwVar;
        yiv yivVar;
        if (((zpw) this.c) == null) {
            fyq.b("Called runAndWatch on a manager that has been disposed of");
        }
        zpw zpwVar = (zpw) this.c;
        if ((zpwVar instanceof mgw) && (yivVar = (mgwVar = (mgw) zpwVar).g) != null && !yivVar.equals(ch4Var)) {
            nfl nflVar = new nfl();
            yiv yivVar2 = mgwVar.g;
            if (yivVar2 == null) {
                fyq.b("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            ohl ohlVar = mgwVar.e;
            ArrayList arrayList = nflVar.d;
            if (ohlVar != null) {
                Object[] objArr = ohlVar.b;
                long[] jArr = ohlVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8;
                            int i3 = 8 - ((~(i - length)) >>> 31);
                            int i4 = 0;
                            while (i4 < i3) {
                                if ((j & 255) < 128) {
                                    arrayList.add(new kfl(yivVar2, objArr[(i << 3) + i4]));
                                }
                                j >>= i2;
                                i4++;
                                i2 = i2;
                            }
                            if (i3 != i2) {
                                break;
                            }
                            if (i != length) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else {
                Object obj = mgwVar.c;
                obj.getClass();
                arrayList.add(new kfl(yivVar2, obj));
            }
            nflVar.b();
            mgwVar.c();
            this.c = nflVar;
        }
        zpw zpwVar2 = (zpw) this.c;
        zpwVar2.getClass();
        wpw wpwVarU = cqw.h().u(zpwVar2.d(ch4Var));
        zpwVar2.a(ch4Var);
        try {
            wpw wpwVarJ = wpwVarU.j();
            try {
                Object objInvoke = function0.invoke();
                wpw.q(wpwVarJ);
                wpwVarU.c();
                zpwVar2.b();
                return objInvoke;
            } catch (Throwable th) {
                wpw.q(wpwVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            wpwVarU.c();
            throw th2;
        }
    }

    private final void r() {
    }

    private final void t() {
    }

    private final void v() {
    }

    private final void w() {
    }

    @Override // defpackage.qcg
    public void onCancel() {
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
    }

    @Override // defpackage.qcg
    public void o(rcg rcgVar, rox roxVar) {
    }

    public ymg(wk3 wk3Var) {
        this.b = (byte) 28;
        wk3Var.getClass();
        this.c = wk3Var;
    }

    public ymg(xp30 xp30Var) {
        this.b = (byte) 11;
        xp30Var.getClass();
        this.c = xp30Var;
    }

    public ymg(s7s s7sVar) {
        this.b = (byte) 21;
        s7sVar.getClass();
        this.c = s7sVar;
    }

    public ymg(id8 id8Var) {
        this.b = (byte) 4;
        id8Var.getClass();
        this.c = id8Var;
    }

    public ymg(h1v h1vVar, String str) {
        this.b = (byte) 20;
        this.c = new ftg(str, ltg.UP_DOWN_COUNTER, mtg.LONG, h1vVar);
    }

    public /* synthetic */ ymg(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
