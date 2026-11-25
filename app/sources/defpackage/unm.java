package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.track.service.TrackRecorderService;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import io.ktor.client.engine.okhttp.OkHttpSSESession;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class unm implements m9k, f74, zn4, vrr, rya, jw3, hu5, hfw, t5e {
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;

    public unm(byte b) {
        this.b = b;
        switch (b) {
            case 22:
                this.c = (ImageCaptureFailedForSpecificCombinationQuirk) jb9.a.d(ImageCaptureFailedForSpecificCombinationQuirk.class);
                this.d = (PreviewGreenTintQuirk) jb9.a.d(PreviewGreenTintQuirk.class);
                break;
            default:
                this.c = new nhl();
                this.d = new nhl();
                break;
        }
    }

    @Override // defpackage.vrr
    public void A() {
        ((Function1) this.c).invoke(msr.a);
    }

    @Override // defpackage.n410
    public s210 A0(r210 r210Var, int i) {
        r210Var.getClass();
        if (r210Var instanceof xcw) {
            return d0f.U((zmh) r210Var, i);
        }
        if (r210Var instanceof d42) {
            E e = ((d42) r210Var).get(i);
            e.getClass();
            return (s210) e;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(r210Var);
        ziq.h(sb, ", ", tos.a.b(r210Var.getClass()));
        return null;
    }

    @Override // defpackage.n410
    public /* bridge */ v310 B(z210 z210Var) {
        return d0f.d0(z210Var);
    }

    @Override // defpackage.n410
    public boolean B0(zmh zmhVar) {
        zmhVar.getClass();
        return !Intrinsics.f(d0f.a1(d0(zmhVar)), d0f.a1(E(zmhVar)));
    }

    @Override // defpackage.n410
    public /* bridge */ void C(cut cutVar) {
        d0f.G0(cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean C0(zmh zmhVar) {
        return d0f.x0(zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ int D(z210 z210Var) {
        return d0f.P0(z210Var);
    }

    public boolean D0(ccl cclVar) {
        return ((nhl) this.c).b(cclVar);
    }

    @Override // defpackage.n410
    public cut E(zmh zmhVar) {
        vcw vcwVarB1;
        zmhVar.getClass();
        zad zadVarY = d0f.y(zmhVar);
        if (zadVarY != null && (vcwVarB1 = d0f.b1(zadVarY)) != null) {
            return vcwVarB1;
        }
        vcw vcwVarZ = d0f.z(zmhVar);
        vcwVarZ.getClass();
        return vcwVarZ;
    }

    @Override // defpackage.m9k
    public boolean F(k9k k9kVar) {
        Integer num = k9kVar.g;
        if (num == null) {
            return false;
        }
        if (k9kVar.c != l9k.Tap || !((Boolean) ((n7m) this.c).invoke()).booleanValue()) {
            num = null;
        }
        if (num == null) {
            return false;
        }
        ((j7m) this.d).invoke(num);
        return true;
    }

    @Override // defpackage.zn4
    public /* bridge */ od10 F0(xcw xcwVar, xcw xcwVar2) {
        return d0f.O(this, xcwVar, xcwVar2);
    }

    @Override // defpackage.n410
    public zmh G(ArrayList arrayList) {
        vcw vcwVar;
        int size = arrayList.size();
        if (size == 0) {
            k530.f("Expected some types");
            return null;
        }
        if (size == 1) {
            return (od10) CollectionsKt.w0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            od10 od10Var = (od10) it.next();
            z = z || hzg.D(od10Var);
            if (od10Var instanceof vcw) {
                vcwVar = (vcw) od10Var;
            } else {
                if (!(od10Var instanceof zad)) {
                    k530.a();
                    return null;
                }
                vcwVar = ((zad) od10Var).c;
                z2 = true;
            }
            arrayList2.add(vcwVar);
        }
        if (z) {
            return oua.c(mua.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        o310 o310Var = o310.a;
        if (!z2) {
            return o310Var.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(bb20.O0((od10) it2.next()));
        }
        return isg.A(o310Var.b(arrayList2), o310Var.b(arrayList3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object G0(gf00 gf00Var, long j, yk6 yk6Var) {
        zev zevVar;
        Object fctVar;
        String name;
        if (yk6Var instanceof zev) {
            zevVar = (zev) yk6Var;
            int i = zevVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zevVar.k = i - Level.ALL_INT;
            } else {
                zevVar = new zev(this, yk6Var);
            }
        } else {
            zevVar = new zev(this, yk6Var);
        }
        Object objC = zevVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zevVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objC);
                ect ectVar = gct.c;
                zfk zfkVar = (zfk) this.d;
                zevVar.h = gf00Var;
                zevVar.k = 1;
                objC = zfkVar.c(j, zevVar);
                if (objC == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gf00Var = zevVar.h;
                hzg.W(objC);
            }
            zjk zjkVar = objC instanceof zjk ? (zjk) objC : null;
            fctVar = zjkVar != null ? zjkVar.a : null;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        b40 b40Var = (b40) (fctVar instanceof fct ? null : fctVar);
        return (b40Var == null || (name = b40Var.getName()) == null) ? new oev(zfj.W(gf00Var.b())) : new rev(zfj.W(gf00Var.b()), gf00Var.c(), name, null);
    }

    @Override // defpackage.n410
    public /* bridge */ s210 H(zmh zmhVar) {
        return d0f.A(zmhVar);
    }

    public long H0(b40 b40Var, ekk ekkVar) {
        b40Var.getClass();
        String strI = d6e.i(b40Var.getRemoteId(), "fakeMapDbUpdateReplaceChildren - ");
        new s5d((byte) 2);
        gvp gvpVar = new gvp("DataManager", strI);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        lgjVar.f(gvpVar);
        long localId = b40Var.getLocalId();
        e3t e3tVar = (e3t) this.c;
        v78 v78Var = (v78) e3tVar;
        rz1 rz1Var = v78Var.l;
        rz1Var.getClass();
        osx osxVar = new osx("map_photos");
        osxVar.b = rz1.j;
        String[] strArr = {String.valueOf(localId)};
        osxVar.c = "local_path IS NOT NULL AND map_id = ? AND isMarkedForDeletion= 0";
        osxVar.d = strArr;
        ArrayList arrayListH = rz1.h(rz1Var.b.o(osxVar.a()));
        v78Var.e.a();
        try {
            ((gv8) this.d).a(ekkVar.a);
            long jE = ((v78) e3tVar).e(b40Var);
            ((v78) e3tVar).P(localId, arrayListH, ekkVar.j);
            ((v78) e3tVar).e.w();
            v78Var.e.f();
            String str = StringsKt.T("") ? null : "";
            if (str != null) {
                ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
            }
            lgjVar.c(gvpVar);
            return jE;
        } catch (Throwable th) {
            v78Var.e.f();
            throw th;
        }
    }

    @Override // defpackage.n410
    public /* bridge */ s210 I(b94 b94Var) {
        return d0f.R0(b94Var);
    }

    public ddw I0(List list, ogk ogkVar, boolean z, s0k s0kVar, njk njkVar) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((u0k) next).c, ogkVar.toString()));
        u0k u0kVar = (u0k) next;
        if (u0kVar != null) {
            return ddw.f(new Pair(njkVar, Float.valueOf(u0kVar.e)));
        }
        if (njkVar == njk.DETAIL && !z) {
            return ddw.f(new Pair(njkVar, null));
        }
        y.e("CheckXorSaveMapLayerDownloadBundle", "createMapLayerDownloadBundle for " + s0kVar.a + " key " + ogkVar);
        ya30 ya30Var = (ya30) this.d;
        u0k u0kVar2 = new u0k(0L, s0kVar.a, ogkVar.toString(), t0k.Pending, 0.0f, null);
        qty qtyVar = (qty) ya30Var;
        qtyVar.getClass();
        return new de5(new o63(qtyVar, u0kVar2, (byte) 8), (byte) 2).l(new Pair(njkVar, Float.valueOf(0.0f)));
    }

    @Override // defpackage.n410
    public /* bridge */ v310 J(z210 z210Var, int i) {
        return d0f.Y(z210Var, i);
    }

    public void J0(long j, mr4 mr4Var, Function1 function1) {
        wnd wndVar;
        crt crtVarB0;
        wr10 wr10Var = (wr10) this.d;
        xr10 xr10Var = (xr10) wr10Var.a.d.b.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(xr10Var.b.size()));
        for (Map.Entry entry : xr10Var.b.entrySet()) {
            linkedHashMap.put(entry.getKey(), j3i.a((uz5) entry.getValue()));
        }
        lr10 lr10Var = (lr10) linkedHashMap.get(Long.valueOf(j));
        if (lr10Var == null || (crtVarB0 = szi.b0(lr10Var)) == null) {
            wndVar = null;
        } else {
            int i = ugt.a[crtVarB0.ordinal()];
            wndVar = i != 1 ? i != 2 ? null : wnd.Follow : wnd.Unfollow;
        }
        if (lr10Var == null || wndVar == null) {
            return;
        }
        wr10Var.a(j, true);
        ln1.f0(mr4Var, null, null, new qb6(this, j, wndVar, lr10Var, function1, null, (byte) 7), 3);
    }

    @Override // defpackage.n410
    public boolean K(zmh zmhVar) {
        zmhVar.getClass();
        return zmhVar instanceof y6n;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x0112 A[LOOP:0: B:49:0x00e3->B:54:0x0112, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object K0(pz00 pz00Var, yk6 yk6Var) {
        thu thuVar;
        Object objB;
        ArrayList arrayList;
        j020 j020Var;
        Iterator it;
        Object obj;
        w120 w120Var;
        long j;
        long jE;
        x120 x120Var;
        thu thuVar2;
        if (yk6Var instanceof thu) {
            thuVar = (thu) yk6Var;
            int i = thuVar.n;
            if ((i & Level.ALL_INT) != 0) {
                thuVar.n = i - Level.ALL_INT;
            } else {
                thuVar = new thu(this, yk6Var);
            }
        } else {
            thuVar = new thu(this, yk6Var);
        }
        Object obj2 = thuVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = thuVar.n;
        if (i2 != 0) {
            if (i2 == 1) {
                arrayList = thuVar.h;
                hzg.W(obj2);
                objB = ((gct) obj2).b;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = thuVar.k;
                j020Var = thuVar.j;
                obj = thuVar.i;
                hzg.W(obj2);
            }
            while (it.hasNext()) {
                oz00 oz00Var = (oz00) it.next();
                w120Var = (w120) this.d;
                j = oz00Var.a.b;
                jE = j020Var.e();
                x120Var = x120.Trail;
                thuVar.h = null;
                thuVar.i = obj;
                thuVar.j = j020Var;
                thuVar.k = it;
                thuVar.n = 2;
                thuVar2 = thuVar;
                if (w120Var.a(j, jE, 0L, thuVar2, x120Var) == vo6Var) {
                    return vo6Var;
                }
                thuVar = thuVar2;
            }
            return obj;
        }
        hzg.W(obj2);
        String str = pz00Var.b;
        String string = str != null ? StringsKt.r0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (StringsKt.T(string) && (string = pz00Var.c) == null) {
            string = "";
        }
        String str2 = pz00Var.d;
        String str3 = str2 != null ? str2 : "";
        List listV0 = CollectionsKt.v0(pz00Var.e);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listV0.iterator();
        while (it2.hasNext()) {
            oz4.w(arrayList2, ((nz00) it2.next()).d);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (hashSet.add(new v30(((oz00) obj3).a.b))) {
                arrayList3.add(obj3);
            }
        }
        o220 o220Var = (o220) this.c;
        thuVar.h = arrayList3;
        thuVar.n = 1;
        objB = ((p320) o220Var).b(string, str3, thuVar);
        if (objB != vo6Var) {
            arrayList = arrayList3;
        }
        return vo6Var;
        ect ectVar = gct.c;
        if (objB instanceof fct) {
            return objB;
        }
        j020Var = (j020) objB;
        it = arrayList.iterator();
        obj = objB;
        while (it.hasNext()) {
            oz00 oz00Var2 = (oz00) it.next();
            w120Var = (w120) this.d;
            j = oz00Var2.a.b;
            jE = j020Var.e();
            x120Var = x120.Trail;
            thuVar.h = null;
            thuVar.i = obj;
            thuVar.j = j020Var;
            thuVar.k = it;
            thuVar.n = 2;
            thuVar2 = thuVar;
            if (w120Var.a(j, jE, 0L, thuVar2, x120Var) == vo6Var) {
                return vo6Var;
            }
            thuVar = thuVar2;
        }
        return obj;
    }

    @Override // defpackage.n410
    public /* bridge */ void L(cut cutVar) {
        d0f.H0(cutVar);
    }

    public void L0(csu csuVar) {
        int size;
        ih0 ih0Var;
        this.d = csuVar.b();
        if (csuVar instanceof asu) {
            size = ((asu) csuVar).a.size();
        } else {
            if (!(csuVar instanceof bsu)) {
                k530.a();
                return;
            }
            size = 0;
        }
        hz0 hz0Var = (hz0) this.c;
        String strValueOf = String.valueOf(size);
        int i = oqu.a[csuVar.b().ordinal()];
        if (i == 1) {
            ih0Var = ih0.Trail;
        } else if (i == 2) {
            ih0Var = ih0.Park;
        } else {
            if (i != 3) {
                k530.a();
                return;
            }
            ih0Var = ih0.Area;
        }
        hz0Var.b(new cn9(strValueOf, ih0Var, mh0.List));
    }

    @Override // defpackage.vrr
    public void M(yqr yqrVar) {
        yqrVar.getClass();
        ((Function1) this.c).invoke(new osr(yqrVar));
    }

    public vz3 M0() {
        return new vz3(true, true, true, this, anh.d, bnh.k);
    }

    @Override // defpackage.n410
    public /* bridge */ cut N(zmh zmhVar) {
        return d0f.z(zmhVar);
    }

    public xcw N0(cut cutVar) {
        vcw vcwVar;
        kt8 kt8VarX = d0f.x(cutVar);
        return (kt8VarX == null || (vcwVar = kt8VarX.c) == null) ? (xcw) cutVar : vcwVar;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean O(z210 z210Var) {
        return d0f.z0(z210Var);
    }

    public evm O0(ccl cclVar) {
        nhl nhlVar = (nhl) this.c;
        evm evmVar = (evm) rfl.f(nhlVar, cclVar);
        if (nhlVar.i()) {
            ((nhl) this.d).a();
        }
        return evmVar;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean P(z210 z210Var) {
        return d0f.p0(z210Var);
    }

    public void P0(final d6q d6qVar) {
        z5q z5qVar = (z5q) this.c;
        final byte b = 0;
        z5qVar.v.setOnClickListener(new View.OnClickListener() { // from class: c6q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                d6q d6qVar2 = d6qVar;
                switch (b2) {
                    case 0:
                        d6qVar2.e();
                        break;
                    default:
                        d6qVar2.e();
                        break;
                }
            }
        });
        final byte b2 = 1;
        z5qVar.y.setOnClickListener(new View.OnClickListener() { // from class: c6q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                d6q d6qVar2 = d6qVar;
                switch (b3) {
                    case 0:
                        d6qVar2.e();
                        break;
                    default:
                        d6qVar2.e();
                        break;
                }
            }
        });
    }

    @Override // defpackage.hu5
    public void Q() {
        RecordingShareFragment recordingShareFragment = (RecordingShareFragment) this.c;
        a aVar = (a) this.d;
        q qVarRequireActivity = recordingShareFragment.requireActivity();
        qVarRequireActivity.getClass();
        y childFragmentManager = recordingShareFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || childFragmentManager.F("PrivacyPreferenceChooserBottomSheetFragment") != null) {
            return;
        }
        androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(childFragmentManager);
        us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
        PrivacyPreferenceChooserConfiguration.Default r4 = new PrivacyPreferenceChooserConfiguration.Default(new PrivacyPreferenceType.Recording(recordingShareFragment.a0()), aVar, Long.valueOf(recordingShareFragment.a0()));
        us5Var.getClass();
        aVar2.j(0, us5.i(r4), "PrivacyPreferenceChooserBottomSheetFragment", 1);
        aVar2.h(true, true);
    }

    public void Q0(Context context, b9m b9mVar) {
        Context context2;
        b9mVar.getClass();
        boolean z = szr.n(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
        if (!z) {
            tfj.h((tfj) this.c, "TrackRecorderServiceUseCase", "Not calling context.startForegroundService() because Location permission is not granted", null, null, null, 28);
        }
        if (!z || (context2 = (Context) ((WeakReference) this.d).get()) == null) {
            return;
        }
        Intent intent = new Intent(context2, (Class<?>) TrackRecorderService.class);
        intent.putExtra("Key_Start_Command_Location", b9mVar.ordinal());
        context2.startForegroundService(intent);
    }

    @Override // defpackage.n410
    public /* bridge */ s210 R(zmh zmhVar, int i) {
        return d0f.U(zmhVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object R0(gf00 gf00Var, long j, yk6 yk6Var) {
        afv afvVar;
        gf00 gf00Var2;
        Object objB;
        Object fctVar;
        String str;
        String str2;
        String strB0;
        String str3;
        String str4;
        if (yk6Var instanceof afv) {
            afvVar = (afv) yk6Var;
            int i = afvVar.k;
            if ((i & Level.ALL_INT) != 0) {
                afvVar.k = i - Level.ALL_INT;
            } else {
                afvVar = new afv(this, yk6Var);
            }
        } else {
            afvVar = new afv(this, yk6Var);
        }
        Object obj = afvVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = afvVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                ect ectVar = gct.c;
                ti00 ti00Var = (ti00) this.c;
                yh00 yh00Var = new yh00(j, null, null, null, 30);
                gf00Var2 = gf00Var;
                try {
                    afvVar.h = gf00Var2;
                    afvVar.k = 1;
                    objB = ti00Var.b(yh00Var, afvVar);
                    if (objB == vo6Var) {
                        return vo6Var;
                    }
                    fctVar = aij.O((xkz) objB);
                    ect ectVar2 = gct.c;
                } catch (Throwable th) {
                    th = th;
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
            } catch (Throwable th2) {
                th = th2;
                gf00Var2 = gf00Var;
                ect ectVar4 = gct.c;
                fctVar = new fct(th);
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gf00 gf00Var3 = afvVar.h;
            try {
                hzg.W(obj);
                objB = obj;
                gf00Var2 = gf00Var3;
                fctVar = aij.O((xkz) objB);
                ect ectVar5 = gct.c;
            } catch (Throwable th3) {
                th = th3;
                gf00Var2 = gf00Var3;
                ect ectVar6 = gct.c;
                fctVar = new fct(th);
            }
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        t60 t60Var = (t60) fctVar;
        if (t60Var == null) {
            return new oev(zfj.W(gf00Var2.b()));
        }
        pev pevVarW = zfj.W(gf00Var2.b());
        long jC = gf00Var2.c();
        String str5 = t60Var.c.c;
        k60 k60Var = t60Var.b;
        h70 h70Var = t60Var.g.a;
        if (k60Var == null || (str4 = k60Var.e) == null) {
            str = h70Var.b;
            if (str != null || StringsKt.T(str)) {
                str = null;
            }
            str2 = h70Var.f;
            if (str2 != null || StringsKt.T(str2)) {
                str2 = null;
            }
            strB0 = CollectionsKt.b0(w52.v(new String[]{str, str2}), ", ", null, null, null, 62);
            if (StringsKt.T(strB0)) {
                str3 = null;
            } else {
                str3 = strB0;
            }
        } else {
            if (StringsKt.T(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                str = h70Var.b;
                if (str != null) {
                    str = null;
                } else {
                    str = null;
                }
                str2 = h70Var.f;
                if (str2 != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                strB0 = CollectionsKt.b0(w52.v(new String[]{str, str2}), ", ", null, null, null, 62);
                if (StringsKt.T(strB0)) {
                    str3 = strB0;
                } else {
                    str3 = null;
                }
            } else {
                str3 = str4;
            }
        }
        return new rev(pevVarW, jC, str5, str3);
    }

    @Override // defpackage.n410
    public /* bridge */ r210 S(cut cutVar) {
        return d0f.v(cutVar);
    }

    public void S0(ecl eclVar) {
        nhl nhlVar = (nhl) this.c;
        Object objG = ((nhl) this.d).g(eclVar);
        if (objG != null) {
            byte b = 27;
            if (!(objG instanceof ygl)) {
                rfl.g(nhlVar, (ccl) objG, new qyj(eclVar, b));
                return;
            }
            ygl yglVar = (ygl) objG;
            Object[] objArr = yglVar.a;
            int i = yglVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                obj.getClass();
                rfl.g(nhlVar, (ccl) obj, new qyj(eclVar, b));
            }
        }
    }

    @Override // defpackage.n410
    public /* bridge */ boolean T(zmh zmhVar) {
        return d0f.A0(zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ zmh U(zmh zmhVar) {
        return d0f.c1(this, zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean V(zmh zmhVar) {
        return d0f.r0(zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean W(v310 v310Var, z210 z210Var) {
        return d0f.j0(v310Var, z210Var);
    }

    @Override // defpackage.n410
    public /* bridge */ int X(zmh zmhVar) {
        return d0f.u(zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean Y(s210 s210Var) {
        return d0f.F0(s210Var);
    }

    @Override // defpackage.n410
    public /* bridge */ v410 Z(s210 s210Var) {
        return d0f.g0(s210Var);
    }

    public void a(ccl cclVar, evm evmVar) {
        rfl.a((nhl) this.c, cclVar, evmVar);
        rfl.a((nhl) this.d, evmVar.b, cclVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean a0(zmh zmhVar) {
        return d0f.D0(zmhVar);
    }

    public void b(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.c).add(u.q(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    @Override // defpackage.n410
    public /* bridge */ b94 b0(c94 c94Var) {
        return d0f.Z0(c94Var);
    }

    @Override // defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.replace((AtomicReference) this.c, cj9Var);
    }

    @Override // defpackage.n410
    public /* bridge */ cut c0(cut cutVar, q84 q84Var) {
        return d0f.D(cutVar, q84Var);
    }

    @Override // defpackage.f74
    public void cancel() {
        if (((a92) this.d).compareAndSet(1, 1)) {
            return;
        }
        ((ga) this.c).invoke();
    }

    @Override // defpackage.zn4
    public zkh d() {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // defpackage.n410
    public cut d0(zmh zmhVar) {
        vcw vcwVarJ0;
        zmhVar.getClass();
        zad zadVarY = d0f.y(zmhVar);
        if (zadVarY != null && (vcwVarJ0 = d0f.J0(zadVarY)) != null) {
            return vcwVarJ0;
        }
        vcw vcwVarZ = d0f.z(zmhVar);
        vcwVarZ.getClass();
        return vcwVarZ;
    }

    @Override // defpackage.n410
    public /* bridge */ cut e(cbd cbdVar) {
        return d0f.J0(cbdVar);
    }

    @Override // defpackage.hu5
    public void e0() {
        ((RecordingShareFragment) this.c).requireActivity().finish();
    }

    @Override // defpackage.n410
    public /* bridge */ cut f(cbd cbdVar) {
        return d0f.b1(cbdVar);
    }

    @Override // defpackage.n410
    public /* bridge */ Collection f0(z210 z210Var) {
        return d0f.X0(z210Var);
    }

    @Override // defpackage.n410
    public boolean g(c94 c94Var) {
        return c94Var instanceof v84;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean g0(z210 z210Var) {
        return d0f.q0(z210Var);
    }

    @Override // defpackage.n410
    public int h(r210 r210Var) {
        r210Var.getClass();
        if (r210Var instanceof cut) {
            return d0f.u((zmh) r210Var);
        }
        if (r210Var instanceof d42) {
            return ((d42) r210Var).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(r210Var);
        ziq.h(sb, ", ", tos.a.b(r210Var.getClass()));
        return 0;
    }

    @Override // defpackage.n410
    public /* bridge */ z210 h0(cut cutVar) {
        return d0f.a1(cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ List i(v310 v310Var) {
        return d0f.e0(v310Var);
    }

    @Override // defpackage.n410
    public boolean i0(cut cutVar) {
        return d0f.u0(d0f.a1(cutVar));
    }

    @Override // defpackage.n410
    public void j(zmh zmhVar) {
        zmhVar.getClass();
        d0f.y(zmhVar);
    }

    @Override // defpackage.n410
    public zmh j0(zmh zmhVar) {
        return d0f.L0(zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ zmh k(s210 s210Var) {
        return d0f.c0(this, s210Var);
    }

    @Override // defpackage.n410
    public Function2 k0() {
        return null;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean l(z210 z210Var) {
        return d0f.v0(z210Var);
    }

    @Override // defpackage.n410
    public /* bridge */ t2j l0(cut cutVar) {
        return d0f.W0(this, cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean m(z210 z210Var) {
        return d0f.o0(z210Var);
    }

    @Override // defpackage.n410
    public /* bridge */ Collection m0(cut cutVar) {
        return d0f.Q0(this, cutVar);
    }

    @Override // defpackage.n410
    public boolean n(cut cutVar) {
        cutVar.getClass();
        return d0f.z0(u0(cutVar)) && !d0f.A0(cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ c94 n0(xcw xcwVar) {
        return d0f.w(this, xcwVar);
    }

    @Override // defpackage.n410
    public boolean o(cut cutVar) {
        cutVar.getClass();
        return d0f.o0(d0f.a1(cutVar));
    }

    @Override // defpackage.zn4
    public /* bridge */ vcw o0(cut cutVar) {
        return d0f.d1(cutVar, true);
    }

    @Override // defpackage.hfw
    public void onError(Throwable th) {
        ((hfw) this.d).onError(th);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 24:
                if (!(th instanceof aux)) {
                    oo3.D(null, ((tw3) obj).a(null));
                } else {
                    oo3.D(null, ((ww3) this.d).cancel(false));
                }
                break;
            default:
                oay oayVar = (oay) this.d;
                tb60 tb60Var = (tb60) obj;
                if (!((y7t) tb60Var.d).g) {
                    int iB = ((y74) ((ArrayList) tb60Var.c).get(0)).b();
                    boolean z = th instanceof ImageCaptureException;
                    skd skdVar = oayVar.d;
                    if (z) {
                        mv2 mv2Var = new mv2(iB, (ImageCaptureException) th);
                        skdVar.getClass();
                        egj.R();
                        ((br2) skdVar.e).k.accept(mv2Var);
                    } else {
                        mv2 mv2Var2 = new mv2(iB, new ImageCaptureException("Failed to submit capture request", th));
                        skdVar.getClass();
                        egj.R();
                        ((br2) skdVar.e).k.accept(mv2Var2);
                    }
                    oayVar.c.v();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.jw3
    public void onResponse(xv3 xv3Var, kbt kbtVar) {
        OkHttpSSESession okHttpSSESession = (OkHttpSSESession) this.c;
        try {
            if (!kbtVar.b()) {
                okHttpSSESession.onFailure(this, null, kbtVar);
                kbtVar.close();
                return;
            }
            pbt pbtVar = kbtVar.h;
            pbtVar.getClass();
            usk uskVarContentType = pbtVar.contentType();
            if (uskVarContentType != null && Intrinsics.f(uskVarContentType.b, ContentType.Text.TYPE) && Intrinsics.f(uskVarContentType.c, "event-stream")) {
                n1s n1sVar = (n1s) this.d;
                if (n1sVar == null) {
                    Intrinsics.l("call");
                    throw null;
                }
                n1sVar.j();
                jbt jbtVarC = kbtVar.c();
                jbtVarC.g = ua20.c;
                kbt kbtVarA = jbtVarC.a();
                snv snvVar = new snv(pbtVar.source(), this);
                try {
                    okHttpSSESession.onOpen(this, kbtVarA);
                    do {
                    } while (snvVar.a());
                    okHttpSSESession.onClosed(this);
                    Unit unit = Unit.a;
                    kbtVar.close();
                    return;
                } catch (Exception e) {
                    okHttpSSESession.onFailure(this, e, kbtVarA);
                    kbtVar.close();
                    return;
                }
            }
            okHttpSSESession.onFailure(this, new IllegalStateException("Invalid content-type: " + pbtVar.contentType()), kbtVar);
            kbtVar.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(kbtVar, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 12:
                ((hfw) this.d).onSuccess(obj);
                break;
            case 24:
                oo3.D(null, ((tw3) this.c).a(null));
                break;
            default:
                ((oay) this.d).c.v();
                break;
        }
    }

    @Override // defpackage.n410
    public s210 p(cut cutVar, int i) {
        if (i < 0 || i >= d0f.u(cutVar)) {
            return null;
        }
        return d0f.U(cutVar, i);
    }

    @Override // defpackage.hu5
    public void p0() {
        ((RecordingShareFragment) this.c).requireActivity().finish();
    }

    @Override // defpackage.n410
    public /* bridge */ v410 q(v310 v310Var) {
        return d0f.h0(v310Var);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean q0(cut cutVar, cut cutVar2) {
        return d0f.k0(cutVar, cutVar2);
    }

    @Override // defpackage.vrr
    public void r(sqr sqrVar) {
        ((Function1) this.c).invoke(new nsr(sqrVar));
    }

    @Override // defpackage.n410
    public boolean r0(z210 z210Var, z210 z210Var2) {
        z210Var.getClass();
        z210Var2.getClass();
        if (!(z210Var instanceof y210)) {
            k530.l("Failed requirement.");
            return false;
        }
        if (!(z210Var2 instanceof y210)) {
            k530.l("Failed requirement.");
            return false;
        }
        if (d0f.t(z210Var, z210Var2)) {
            return true;
        }
        y210 y210Var = (y210) z210Var;
        y210 y210Var2 = (y210) z210Var2;
        Map map = (Map) this.c;
        if (((wmh) this.d).a(y210Var, y210Var2)) {
            return true;
        }
        if (map != null) {
            y210 y210Var3 = (y210) map.get(y210Var);
            y210 y210Var4 = (y210) map.get(y210Var2);
            if (y210Var3 != null && y210Var3.equals(y210Var2)) {
                return true;
            }
            if (y210Var4 != null && y210Var4.equals(y210Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.n410
    public /* bridge */ zmh s(c94 c94Var) {
        return d0f.K0(c94Var);
    }

    @Override // defpackage.n410
    public boolean s0(cut cutVar) {
        vcw vcwVarZ = d0f.z(cutVar);
        return (vcwVarZ != null ? d0f.w(this, N0(vcwVarZ)) : null) != null;
    }

    @Override // defpackage.n410
    public /* bridge */ cut t(cut cutVar, boolean z) {
        return d0f.d1(cutVar, false);
    }

    @Override // defpackage.n410
    public /* bridge */ cbd t0(zmh zmhVar) {
        return d0f.y(zmhVar);
    }

    public String toString() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 2:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.d.getClass().getSimpleName());
                sb.append(CoreConstants.CURLY_LEFT);
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append(CoreConstants.CURLY_RIGHT);
                return sb.toString();
            case 11:
                return "ResultWithPath(result=" + ((l9t) obj) + ", pathFromRoot=" + ((dgn) this.d) + ")";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.n410
    public /* bridge */ q84 u(c94 c94Var) {
        return d0f.E(c94Var);
    }

    @Override // defpackage.n410
    public z210 u0(zmh zmhVar) {
        zmhVar.getClass();
        cut cutVarZ = d0f.z(zmhVar);
        if (cutVarZ == null) {
            cutVarZ = d0(zmhVar);
        }
        return d0f.a1(cutVarZ);
    }

    @Override // defpackage.vrr
    public void v() {
        ((Function0) this.d).invoke();
    }

    @Override // defpackage.n410
    public /* bridge */ boolean v0(z210 z210Var) {
        return d0f.u0(z210Var);
    }

    @Override // defpackage.n410
    public boolean w(zmh zmhVar) {
        zmhVar.getClass();
        return d0f.x0(d0(zmhVar)) != d0f.x0(E(zmhVar));
    }

    public void w0() {
        ((nhl) this.c).a();
        ((nhl) this.d).a();
    }

    @Override // defpackage.n410
    public boolean x(zmh zmhVar) {
        zmhVar.getClass();
        vcw vcwVarZ = d0f.z(zmhVar);
        return (vcwVarZ != null ? d0f.x(vcwVarZ) : null) != null;
    }

    @Override // defpackage.n410
    public c94 x0(cut cutVar) {
        return d0f.w(this, N0(cutVar));
    }

    @Override // defpackage.zn4
    public /* bridge */ vcw y(vmh vmhVar) {
        return d0f.z(vmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean y0(z210 z210Var) {
        return d0f.l0(z210Var);
    }

    @Override // defpackage.n410
    public boolean z(cut cutVar) {
        cutVar.getClass();
        return d0f.x(cutVar) != null;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean z0(c94 c94Var) {
        return d0f.C0(c94Var);
    }

    @Override // defpackage.zn4, defpackage.n410
    public /* bridge */ vcw e(cbd cbdVar) {
        return d0f.J0(cbdVar);
    }

    @Override // defpackage.zn4, defpackage.n410
    public /* bridge */ vcw f(cbd cbdVar) {
        return d0f.b1(cbdVar);
    }

    public /* synthetic */ unm(Object obj) {
        this.b = (byte) 2;
        this.d = obj;
        this.c = new ArrayList();
    }

    public unm(xp30 xp30Var, mys mysVar) {
        this.b = (byte) 15;
        xp30Var.getClass();
        this.c = xp30Var;
        this.d = mysVar;
    }

    @Override // defpackage.n410
    public void E0(cut cutVar, z210 z210Var) {
    }

    public unm(tfj tfjVar, io6 io6Var) {
        this.b = (byte) 19;
        tfjVar.getClass();
        io6Var.getClass();
        this.c = tfjVar;
        this.d = io6Var;
    }

    public unm(g830 g830Var, ynn ynnVar) {
        this.b = (byte) 17;
        g830Var.getClass();
        this.c = g830Var;
        this.d = ynnVar;
    }

    public unm(hm2 hm2Var, mhv mhvVar) {
        this.b = (byte) 6;
        hm2Var.getClass();
        this.c = hm2Var;
        this.d = mhvVar;
    }

    public unm(cdo cdoVar, i710 i710Var) {
        this.b = (byte) 23;
        cdoVar.getClass();
        i710Var.getClass();
        this.c = cdoVar;
        this.d = i710Var;
    }

    public unm(tgt tgtVar, wr10 wr10Var) {
        this.b = (byte) 26;
        tgtVar.getClass();
        wr10Var.getClass();
        this.c = tgtVar;
        this.d = wr10Var;
    }

    public unm(hz0 hz0Var) {
        this.b = (byte) 14;
        hz0Var.getClass();
        this.c = hz0Var;
    }

    public unm(Context context, r110 r110Var, ez6 ez6Var) {
        this.b = (byte) 29;
        r110Var.getClass();
        this.c = context;
        g1s g1sVar = r110Var.k;
        hgc hgcVar = ez6Var.a;
        Continuation continuation = null;
        this.d = new nfd(g1sVar, new nfd(hgcVar.a(ggc.WatchTurnByTurn), hgcVar.a(ggc.TrexTurnByTurnLiveActivity), new x00(3, continuation, (byte) 17)), new a21((Object) this, continuation, (byte) 10));
    }

    public unm(tfj tfjVar, Context context) {
        this.b = (byte) 27;
        tfjVar.getClass();
        this.c = tfjVar;
        this.d = new WeakReference(context);
    }

    public unm(yop yopVar) {
        this.b = (byte) 18;
        this.c = yopVar;
        this.d = yopVar.b.w(null).u(null).s(true);
    }

    public unm(o220 o220Var, w120 w120Var) {
        this.b = HttpConstants.CR;
        o220Var.getClass();
        this.c = o220Var;
        this.d = w120Var;
    }

    public unm(HashMap map, wmh wmhVar) {
        this.b = (byte) 4;
        wmhVar.getClass();
        this.c = map;
        this.d = wmhVar;
    }

    public unm(z5q z5qVar) {
        this.b = (byte) 5;
        z5qVar.getClass();
        this.c = z5qVar;
        this.d = new b6q(this, (byte) 0);
    }

    public unm(ti00 ti00Var, zfk zfkVar) {
        this.b = (byte) 16;
        ti00Var.getClass();
        this.c = ti00Var;
        this.d = zfkVar;
    }

    public unm(e3t e3tVar, gv8 gv8Var) {
        this.b = (byte) 10;
        e3tVar.getClass();
        gv8Var.getClass();
        this.c = e3tVar;
        this.d = gv8Var;
    }

    public unm(n6t n6tVar, OkHttpSSESession okHttpSSESession) {
        this.b = (byte) 8;
        this.c = okHttpSSESession;
    }

    public unm(ga gaVar) {
        this.b = (byte) 3;
        this.c = gaVar;
        this.d = new a92(0);
    }

    public unm(vok vokVar, Set set) {
        this.b = (byte) 28;
        vokVar.getClass();
        set.getClass();
        this.c = vokVar;
        this.d = set;
    }

    public unm(oay oayVar, tb60 tb60Var) {
        this.b = (byte) 25;
        this.d = oayVar;
        this.c = tb60Var;
    }

    public unm(un8 un8Var, ya30 ya30Var) {
        this.b = (byte) 21;
        ya30Var.getClass();
        this.c = un8Var;
        this.d = ya30Var;
    }

    public /* synthetic */ unm(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.jw3
    public void onFailure(xv3 xv3Var, IOException iOException) {
        ((OkHttpSSESession) this.c).onFailure(this, iOException, null);
    }
}
