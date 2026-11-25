package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.alltrails.alltrails.ui.trail.reviews.TrailReviewEditBottomSheet;
import com.userleap.internal.sessions.util.ViewRedactor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j3h implements hnk, thy, quf, yzg, hoi, v1j, t5e, c1g, ov8, ViewRedactor, l7o, qs50 {
    public final /* synthetic */ byte b;
    public Object c;

    public j3h(byte b) {
        this.b = b;
        switch (b) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                this.c = new EnumMap(xp60.class);
                break;
            default:
                this.c = al6.L(u8h.d, new pu10((byte) 12));
                break;
        }
    }

    public static yzh A(j3h j3hVar, int i) {
        e1i e1iVar = (e1i) j3hVar.c;
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            s0i s0iVar = (s0i) ((nqw) e1iVar.f).getValue();
            eo1.H(wpwVarV, wpwVarC, function1E);
            zzh zzhVar = e1iVar.q;
            long j = s0iVar.j;
            boolean z = e1iVar.d;
            cpg cpgVar = new cpg(i, s0iVar);
            rc2 rc2Var = zzhVar.c;
            return rc2Var != null ? rc2Var.k(i, j, zzhVar.b, z, cpgVar) : uu9.a;
        } catch (Throwable th) {
            eo1.H(wpwVarV, wpwVarC, function1E);
            throw th;
        }
    }

    public static String x(String str, List list) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.f(((h4c) obj).b, str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j = ((h4c) next).d;
                do {
                    Object next2 = it.next();
                    long j2 = ((h4c) next2).d;
                    if (j < j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        h4c h4cVar = (h4c) next;
        if (h4cVar != null) {
            return h4cVar.c;
        }
        return null;
    }

    public void B(a2l a2lVar) {
        this.c = a2lVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public void C(xp60 xp60Var, int i) {
        zx30 zx30Var = zx30.UNSET;
        if (i == -30) {
            zx30Var = zx30.TCF;
        } else if (i == -20) {
            zx30Var = zx30.API;
        } else if (i == -10) {
            zx30Var = zx30.MANIFEST;
        } else if (i == 0) {
            zx30Var = zx30.API;
        } else if (i == 30) {
            zx30Var = zx30.INITIALIZATION;
        }
        ((EnumMap) this.c).put(xp60Var, zx30Var);
    }

    public void D(xp60 xp60Var, zx30 zx30Var) {
        ((EnumMap) this.c).put(xp60Var, zx30Var);
    }

    @Override // defpackage.thy
    public String G() {
        vpm vpmVar = (vpm) this.c;
        return thy.H(rr4.l("unit_", vpmVar.c()), rr4.l("label_", vpmVar.getLabel()));
    }

    @Override // defpackage.hnk
    public void a() {
        ((hnk) ((rmk) this.c).c).a();
    }

    @Override // defpackage.v1j
    public void b(x1j x1jVar, long j, long j2, boolean z) {
        hpp hppVar = (hpp) x1jVar;
        vl40 vl40Var = (vl40) this.c;
        if (vl40Var.b) {
            yzi yziVarA = vl40.a(hppVar, j, j2);
            kt9 kt9Var = (kt9) vl40Var.h;
            kt9Var.getClass();
            kt9Var.b(yziVarA, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.setOnce((rmk) this.c, cj9Var);
    }

    @Override // defpackage.quf
    public void d(bo20 bo20Var) {
        pxm pxmVar = ((sto) this.c).i;
        pxmVar.getClass();
        skd skdVar = (skd) pxmVar.b;
        yn20 yn20Var = bo20Var instanceof yn20 ? (yn20) bo20Var : null;
        pbf pbfVar = new pbf(bo20Var, (byte) 5);
        synchronized (((iyu) skdVar.e)) {
            if (yn20Var != null) {
                try {
                    skdVar.d = yn20Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            pbfVar.invoke((ouf) skdVar.b, (ouf) skdVar.c);
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.ov8
    public void e() {
        ((f420) this.c).c.A.B6();
    }

    @Override // defpackage.c1g
    public String f() {
        return null;
    }

    @Override // defpackage.v1j
    public void g(x1j x1jVar, long j, long j2) {
        hpp hppVar = (hpp) x1jVar;
        if (((vl40) this.c).b) {
            k9x k9xVar = (k9x) hppVar.f;
            k9xVar.getClass();
            vl40 vl40Var = (vl40) this.c;
            vl40Var.i = k9xVar;
            ((n3y) vl40Var.e).e(new w0v(this, k9xVar, (byte) 3));
            vl40 vl40Var2 = (vl40) this.c;
            Uri uriA0 = (Uri) vl40Var2.f;
            uriA0.getClass();
            Uri uri = k9xVar.c;
            byte b = 0;
            if (uri != null) {
                String string = uri.toString();
                uriA0 = (string == null || t2j.Q(string)[0] == -1) ? t2j.a0(uriA0.toString(), uri.toString()) : uri;
            }
            vl40Var2.f = uriA0;
            long j3 = k9xVar.b;
            if (j3 == -9223372036854775807L) {
                j3 = 300000;
            }
            n3y n3yVar = (n3y) ((vl40) this.c).j;
            n3yVar.getClass();
            n3yVar.a.postDelayed(new l9x((vl40) this.c, b), j3);
            yzi yziVarA = vl40.a(hppVar, j, j2);
            kt9 kt9Var = (kt9) ((vl40) this.c).h;
            kt9Var.getClass();
            kt9Var.c(yziVarA, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    @Override // defpackage.thy
    public String getName() {
        return "statInfo";
    }

    @Override // defpackage.qs50
    public void h(long j, rd50 rd50Var) {
        q2j.Z(j, rd50Var, (xs30[]) ((mxt) this.c).c);
    }

    public b2l i() {
        return new b2l((a2l) this.c);
    }

    @Override // defpackage.c1g
    public void j(String str) {
        ((t4w) ((aih) this.c)).b(new agy(str, (byte) 15));
    }

    @Override // defpackage.c1g
    public void k(sxs sxsVar) {
        ((t4w) ((aih) this.c)).a(sxsVar);
    }

    @Override // defpackage.hoi
    public void l(int i, int i2) {
        d8v d8vVar = (d8v) this.c;
        d8vVar.s(d8vVar.p() + i, i2);
    }

    @Override // defpackage.hoi
    public void m(int i, int i2) {
        d8v d8vVar = (d8v) this.c;
        d8vVar.b.g(d8vVar, d8vVar.p() + i, i2);
    }

    @Override // defpackage.c1g
    public void n(String str) {
        ((t4w) ((aih) this.c)).b(new agy(str, (byte) 14));
    }

    @Override // defpackage.hoi
    public void o(int i, int i2, Object obj) {
        d8v d8vVar = (d8v) this.c;
        d8vVar.b.e(d8vVar, d8vVar.p() + i, i2, obj);
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        ((hnk) ((rmk) this.c).c).onError(th);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        u2y u2yVar;
        u2y u2yVar2 = (u2y) this.c;
        synchronized (u2yVar2.a) {
            try {
                List list = u2yVar2.j;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((bt8) it.next()).b();
                    }
                    u2yVar2.j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        u2yVar2.t.e();
        ftg ftgVar = u2yVar2.b;
        Iterator it2 = ftgVar.m().iterator();
        while (it2.hasNext() && (u2yVar = (u2y) it2.next()) != u2yVar2) {
            synchronized (u2yVar.a) {
                try {
                    List list2 = u2yVar.j;
                    if (list2 != null) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            ((bt8) it3.next()).b();
                        }
                        u2yVar.j = null;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            u2yVar.t.e();
        }
        synchronized (ftgVar.d) {
            ((LinkedHashSet) ftgVar.g).remove(u2yVar2);
        }
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 4:
                ((hnk) ((rmk) this.c).c).onSuccess(obj);
                break;
            case 18:
                break;
            default:
                ((o7o) this.c).e();
                break;
        }
    }

    @Override // defpackage.v1j
    public void p(x1j x1jVar, long j, long j2, int i) {
        hpp hppVar = (hpp) x1jVar;
        vl40 vl40Var = (vl40) this.c;
        if (vl40Var.b) {
            yzi yziVarA = vl40.a(hppVar, j, j2);
            kt9 kt9Var = (kt9) vl40Var.h;
            kt9Var.getClass();
            kt9Var.f(yziVarA, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
        }
    }

    @Override // defpackage.hoi
    public void q(int i, int i2) {
        d8v d8vVar = (d8v) this.c;
        int iP = d8vVar.p();
        d8vVar.b.d(d8vVar, i + iP, iP + i2);
    }

    @Override // defpackage.c1g
    public String r() {
        return ((t4w) ((aih) this.c)).e("io.embrace.unity.build.id");
    }

    @Override // defpackage.yzg
    public void s() {
        phs phsVar = (phs) this.c;
        String strR = x9j.R(phsVar.t);
        art artVar = phsVar.s;
        if (artVar != null) {
            artVar.g.k(strR);
        }
    }

    @Override // com.userleap.internal.sessions.util.ViewRedactor
    public boolean shouldRedact(View view) {
        view.getClass();
        List list = (List) this.c;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.L(view.getClass().getName(), (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.c1g
    public String t() {
        return ((t4w) ((aih) this.c)).e("io.embrace.unity.version");
    }

    public String toString() {
        switch (this.b) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                StringBuilder sb = new StringBuilder("1");
                for (xp60 xp60Var : xp60.values()) {
                    zx30 zx30Var = (zx30) ((EnumMap) this.c).get(xp60Var);
                    if (zx30Var == null) {
                        zx30Var = zx30.UNSET;
                    }
                    sb.append(zx30Var.b);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.v1j
    public tsg u(x1j x1jVar, long j, long j2, IOException iOException, int i) {
        long j3;
        hpp hppVar = (hpp) x1jVar;
        tsg tsgVar = mq50.h;
        vl40 vl40Var = (vl40) this.c;
        if (!vl40Var.b) {
            return tsgVar;
        }
        int i2 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? ((HttpDataSource$InvalidResponseCodeException) iOException).d : Integer.MAX_VALUE;
        if (i2 == 410) {
            mq50 mq50Var = (mq50) vl40Var.k;
            mq50Var.getClass();
            mq50Var.z(null);
            n3y n3yVar = (n3y) vl40Var.j;
            n3yVar.getClass();
            n3yVar.f();
            j3 = -9223372036854775807L;
        } else {
            j3 = 300000;
            if (i2 == 429) {
                List list = (List) hppVar.d.e.get("Retry-After");
                if (list != null) {
                    try {
                        j3 = 1000 * Long.parseLong((String) list.get(0));
                    } catch (NumberFormatException unused) {
                        sm30.I("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                    }
                }
            } else {
                k9x k9xVar = (k9x) vl40Var.i;
                if (k9xVar != null) {
                    long j4 = k9xVar.b;
                    if (j4 != -9223372036854775807L) {
                        j3 = j4;
                    }
                }
            }
        }
        byte b = 1;
        if (j3 != -9223372036854775807L) {
            n3y n3yVar2 = (n3y) vl40Var.j;
            n3yVar2.getClass();
            n3yVar2.a.postDelayed(new l9x(vl40Var, b), j3);
        }
        boolean z = j3 == -9223372036854775807L;
        ((n3y) vl40Var.e).e(new pd2(this, iOException, z));
        yzi yziVarA = vl40.a(hppVar, j, j2);
        kt9 kt9Var = (kt9) vl40Var.h;
        kt9Var.getClass();
        kt9Var.e(yziVarA, 8, iOException, z);
        return tsgVar;
    }

    @Override // defpackage.c1g
    public String v() {
        return ((t4w) ((aih) this.c)).e("io.embrace.unity.sdk.version");
    }

    @Override // defpackage.c1g
    public void w(String str) {
        ((t4w) ((aih) this.c)).b(new agy(str, (byte) 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void y(uhf uhfVar) {
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) this.c;
        Object obj = null;
        Object[] objArr = 0;
        if (!(uhfVar instanceof shf)) {
            if (!(uhfVar instanceof thf)) {
                k530.a();
                return;
            }
            ln1.f0(vbh.B(trailDetailsFragment.getLifecycle()), null, null, new lhy((Object) uhfVar, (Object) trailDetailsFragment, (Continuation) (objArr == true ? 1 : 0), (byte) 5), 3);
            return;
        }
        shf shfVar = (shf) uhfVar;
        wtz wtzVar = TrailDetailsFragment.A2;
        List listF = trailDetailsFragment.getChildFragmentManager().c.f();
        listF.getClass();
        for (Object obj2 : listF) {
            if (((Fragment) obj2) instanceof kj00) {
                obj = obj2;
                break;
            }
        }
        Fragment fragment = (Fragment) obj;
        if (fragment != null) {
            q qVarRequireActivity = trailDetailsFragment.requireActivity();
            qVarRequireActivity.getClass();
            y childFragmentManager = fragment.getChildFragmentManager();
            childFragmentManager.getClass();
            if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || childFragmentManager.F("TrailReviewEditBottomSheet") != null) {
                return;
            }
            a aVar = new a(childFragmentManager);
            long localId = shfVar.a.getLocalId();
            pjt pjtVar = pjt.EditViaTrailDetails;
            pjtVar.getClass();
            TrailReviewEditBottomSheet trailReviewEditBottomSheet = new TrailReviewEditBottomSheet();
            Bundle bundle = new Bundle();
            bundle.putLong("KEY_REVIEW_LOCAL_ID", localId);
            bundle.putString("KEY_REVIEW_FORM_SOURCE", pjtVar.name());
            trailReviewEditBottomSheet.setArguments(bundle);
            aVar.j(0, trailReviewEditBottomSheet, "TrailReviewEditBottomSheet", 1);
            aVar.h(true, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [j3h] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public Object z(int i, Function1 function1, yk6 yk6Var) {
        yfw yfwVar;
        if (yk6Var instanceof yfw) {
            yfwVar = (yfw) yk6Var;
            int i2 = yfwVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                yfwVar.j = i2 - Level.ALL_INT;
            } else {
                yfwVar = new yfw(this, yk6Var);
            }
        } else {
            yfwVar = new yfw(this, yk6Var);
        }
        Object obj = yfwVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = yfwVar.j;
        try {
            if (i3 == 0) {
                hzg.W(obj);
                zfw zfwVar = new zfw(this, i, function1, null);
                yfwVar.j = 1;
                Object objA0 = al6.a0(zfwVar, yfwVar);
                this = objA0;
                if (objA0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (ufw e) {
            if (e.b != this) {
                throw e;
            }
        }
        return Unit.a;
    }

    @Override // defpackage.c1g
    public void setJavaScriptPatchNumber(String str) {
    }

    public /* synthetic */ j3h(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public j3h(List list) {
        this.b = (byte) 25;
        list.getClass();
        this.c = list;
    }

    public j3h(s740 s740Var, o7o o7oVar) {
        this.b = (byte) 26;
        this.c = o7oVar;
    }

    public j3h(aih aihVar) {
        this.b = (byte) 21;
        aihVar.getClass();
        this.c = aihVar;
    }

    public j3h(m3w m3wVar) {
        this.b = (byte) 15;
        m3wVar.getClass();
        this.c = m3wVar;
    }

    public j3h(qx4 qx4Var) {
        this.b = (byte) 0;
        qx4Var.getClass();
        this.c = qx4Var;
    }

    public /* synthetic */ j3h(byte b, boolean z) {
        this.b = b;
    }

    public j3h(ozq ozqVar) {
        this.b = (byte) 6;
        ozqVar.getClass();
        this.c = ozqVar;
    }

    public j3h(skd skdVar, sfk sfkVar, l8i l8iVar, q0b q0bVar) {
        this.b = (byte) 9;
        sfkVar.getClass();
        l8iVar.getClass();
        this.c = skdVar;
        m7i lifecycle = l8iVar.getLifecycle();
        lifecycle.getClass();
        lifecycle.a((o7i) skdVar.b);
    }

    public j3h(EnumMap enumMap) {
        this.b = (byte) 27;
        EnumMap enumMap2 = new EnumMap(xp60.class);
        this.c = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public j3h(dmv dmvVar) {
        this.b = (byte) 23;
        this.c = new AtomicInteger(0);
    }

    public j3h(boolean z) {
        this.b = (byte) 16;
        this.c = new xfw(this, z);
    }

    public j3h(UUID uuid, int i, byte[] bArr, UUID[] uuidArr) {
        this.b = (byte) 12;
        this.c = uuid;
    }
}
