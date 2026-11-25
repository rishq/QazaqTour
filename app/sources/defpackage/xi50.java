package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.camera.core.internal.CameraUseCaseAdapter$CameraException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import com.qazaqtour.denali.compose.dialog.ComposeHostBottomSheetDialogFragment;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xi50 implements hoi, k33, x3o, ewq, yzg, x4g, f9c, x3e, xjc {
    public final /* synthetic */ byte b;
    public Object c;

    public xi50(byte b) {
        this.b = b;
        switch (b) {
            case 5:
                this.c = new AtomicBoolean(false);
                break;
            case 14:
                this.c = new HashSet();
                break;
            default:
                this.c = new x42();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    public static tgc x(f8f f8fVar, List list) {
        boolean z;
        String string;
        List<iq10> list2 = list;
        boolean z2 = list2 instanceof Collection;
        boolean z3 = false;
        if (!z2 || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((iq10) it.next()) instanceof dbg) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!z2 || !list2.isEmpty()) {
            for (iq10 iq10Var : list2) {
                if ((iq10Var instanceof h4r) || i54.y(iq10Var)) {
                    z3 = true;
                    break;
                }
            }
        }
        int i = an8.a[f8fVar.a().ordinal()];
        if (i == 1) {
            string = uq10.IMAGE_CAPTURE.toString();
            if (z) {
                string = null;
            }
        } else {
            if (i != 2 && i != 3 && i != 4) {
                k530.a();
                return null;
            }
            string = uq10.PREVIEW + " or " + uq10.VIDEO_CAPTURE;
            if (z3) {
                string = null;
            }
        }
        if (string != null) {
            return new tgc(string, f8fVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r6 == r11) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object A(defpackage.pau r7, defpackage.vie r8, defpackage.vie r9, defpackage.dnw r10, defpackage.yk6 r11) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.c
            zxm r0 = (defpackage.zxm) r0
            boolean r1 = r11 instanceof defpackage.jwe
            if (r1 == 0) goto L17
            r1 = r11
            jwe r1 = (defpackage.jwe) r1
            int r2 = r1.j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.j = r2
            goto L1c
        L17:
            jwe r1 = new jwe
            r1.<init>(r6, r11)
        L1c:
            java.lang.Object r6 = r1.h
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r1.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            defpackage.hzg.W(r6)
            goto L53
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L35:
            defpackage.hzg.W(r6)
            return r6
        L39:
            defpackage.hzg.W(r6)
            int[] r6 = defpackage.iwe.a
            int r10 = r10.ordinal()
            r6 = r6[r10]
            if (r6 == r5) goto L6a
            if (r6 != r4) goto L66
            if (r9 == 0) goto L59
            r1.j = r4
            java.lang.Object r6 = r0.A(r9, r8, r7, r1)
            if (r6 != r11) goto L53
            goto L72
        L53:
            gnw r6 = (defpackage.gnw) r6
            if (r6 != 0) goto L58
            goto L59
        L58:
            return r6
        L59:
            enw r6 = new enw
            kue r7 = defpackage.oue.a
            r7.getClass()
            mue r7 = defpackage.kue.b
            r6.<init>(r7)
            return r6
        L66:
            defpackage.k530.a()
            return r3
        L6a:
            r1.j = r5
            java.lang.Object r6 = r0.y(r8, r7, r1)
            if (r6 != r11) goto L73
        L72:
            return r11
        L73:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi50.A(pau, vie, vie, dnw, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object B(long j, yk6 yk6Var) {
        nuc nucVar;
        if (yk6Var instanceof nuc) {
            nucVar = (nuc) yk6Var;
            int i = nucVar.j;
            if ((i & Level.ALL_INT) != 0) {
                nucVar.j = i - Level.ALL_INT;
            } else {
                nucVar = new nuc(this, yk6Var);
            }
        } else {
            nucVar = new nuc(this, yk6Var);
        }
        Object obj = nucVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nucVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        zdk zdkVar = (zdk) this.c;
        nucVar.j = 1;
        Object objI = zdkVar.i(j, nucVar);
        return objI == vo6Var ? vo6Var : objI;
    }

    public String C(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : ((Resources) this.c).getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    public void D(db3 db3Var, ptr ptrVar) {
        ge5 ge5Var = (ge5) this.c;
        db3Var.getClass();
        ge5Var.S(new hcr(db3Var, ptrVar.a));
    }

    public void E(lvw lvwVar, Context context, List list) throws Throwable {
        tfj tfjVar = (tfj) this.c;
        lvwVar.getClass();
        list.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            plg plgVarA = ((qlg) obj).a();
            Object arrayList = linkedHashMap.get(plgVarA);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(plgVarA, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Pair pair : CollectionsKt.B0(ujk.o(linkedHashMap), new gp6((byte) 21))) {
            tfj.i(tfjVar, "AppStartupInitializerApplicator", rr4.j(pair.b, "Phase: "), null, 12);
            Unit unit = Unit.a;
            tfj.i(tfjVar, "AppStartupInitializerApplicator", "Initializers: [\n   " + CollectionsKt.b0((Iterable) pair.c, ",\n   ", null, null, new gq3((byte) 17), 30) + "\n]", null, 12);
            pi9 pi9Var = pi9.a;
            gn1.U(yn8.b, new o34(pair, this, lvwVar, context, null));
        }
    }

    public void F(List list) {
        if (list != null) {
            this.c = list;
        } else {
            k530.j("Null rolloutAssignments");
        }
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        ai3 ai3Var = (ai3) this.c;
        zh3 zh3Var = ai3Var.o;
        if (zh3Var != null) {
            ai3Var.h.T.remove(zh3Var);
        }
        zh3 zh3Var2 = new zh3(i530Var, ai3Var.k);
        ai3Var.o = zh3Var2;
        ArrayList arrayList = ai3Var.h.T;
        if (!arrayList.contains(zh3Var2)) {
            arrayList.add(zh3Var2);
        }
        return i530Var;
    }

    @Override // defpackage.k33
    public void a(ConnectionResult connectionResult) {
        boolean zIsSuccess = connectionResult.isSuccess();
        m33 m33Var = (m33) this.c;
        if (zIsSuccess) {
            m33Var.getRemoteService(null, m33Var.getScopes());
        } else if (m33Var.zzl() != null) {
            m33Var.zzl().l0(connectionResult);
        }
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        switch (this.b) {
            case 20:
                return ((Function1) this.c).invoke(obj);
            default:
                List list = (List) obj;
                Collections.sort(list, (Comparator) this.c);
                return list;
        }
    }

    @Override // defpackage.ewq
    public long b(qug qugVar, long j, huh huhVar, long j2) {
        long j3 = ((mug) ((Function0) this.c).invoke()).a;
        int iN = sm30.n(qugVar.a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), huhVar == huh.Ltr);
        return (((long) sm30.n(qugVar.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L) | (((long) iN) << 32);
    }

    @Override // defpackage.x4g
    public String c(String str) {
        str.getClass();
        m5g m5gVarF = ((n6t) this.c).a.f();
        if (c.t(str, "/", false)) {
            m5gVarF.h(0, str.length(), str);
            return m5gVarF.c().i;
        }
        wg3.l("unexpected encodedPath: ".concat(str));
        return null;
    }

    @Override // defpackage.x4g
    public String d() {
        return ((n6t) this.c).a.i;
    }

    @Override // defpackage.f9c
    public Object e() {
        t040 t040Var = (t040) this.c;
        return new rh8((yna) t040Var.c, (ko40) t040Var.e);
    }

    @Override // defpackage.x4g
    public String f() {
        return ((n6t) this.c).c.f("x-emb-path");
    }

    public os2 g() {
        List list = (List) this.c;
        if (list != null) {
            return new os2(list);
        }
        k530.f("Missing required properties: rolloutAssignments");
        return null;
    }

    @Override // defpackage.xjc
    public void h(View view) {
        view.getClass();
        npd npdVar = (npd) this.c;
        rjc rjcVar = npdVar.e;
        mnc mncVar = npdVar.f;
        a aVar = npdVar.h;
        if (aVar != null) {
            wic wicVar = mncVar.i;
            long j = ((qjc) rjcVar).b.f;
            int i = npdVar.i;
            int i2 = npdVar.j;
            wicVar.getClass();
            if (aVar.getSectionType() == znc.FollowSuggestion) {
                wicVar.a.b(new d55(i2, i, j));
            }
        }
        a36 a36Var = ((qjc) rjcVar).b;
        sdi sdiVar = a36Var.j;
        if (sdiVar != null) {
            mncVar.f.K(new wz5(a36Var.f, sdiVar, npdVar.i, npdVar.j, rjcVar instanceof qjc ? ((qjc) rjcVar).b.d : null));
        }
    }

    @Override // defpackage.xjc
    public void i(View view) {
        view.getClass();
        npd npdVar = (npd) this.c;
        mnc mncVar = npdVar.f;
        wic wicVar = mncVar.i;
        int i = npdVar.i;
        rjc rjcVar = npdVar.e;
        a36 a36Var = ((qjc) rjcVar).b;
        wicVar.d(i, a36Var.f, sf0.SuggestedMembersCarousel, npdVar.j, a36Var.d);
        pic picVar = mncVar.c;
        ((b55) picVar.a).a.D(((qjc) rjcVar).b.f, null);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    public String j(androidx.media3.common.a aVar) {
        String displayName;
        String str = aVar.d;
        String str2 = aVar.b;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            displayName = "";
        } else {
            Locale localeForLanguageTag = Locale.forLanguageTag(str);
            String str3 = va20.a;
            Locale locale = Locale.getDefault(Locale.Category.DISPLAY);
            displayName = localeForLanguageTag.getDisplayName(locale);
            if (TextUtils.isEmpty(displayName)) {
                displayName = "";
            } else {
                try {
                    int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
                    displayName = displayName.substring(0, iOffsetByCodePoints).toUpperCase(locale) + displayName.substring(iOffsetByCodePoints);
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
        String strC = C(displayName, k(aVar));
        if (!TextUtils.isEmpty(strC)) {
            return strC;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    public String k(androidx.media3.common.a aVar) {
        Resources resources = (Resources) this.c;
        int i = aVar.f;
        String string = (i & 2) != 0 ? resources.getString(R.string.exo_track_role_alternate) : "";
        if ((i & 4) != 0) {
            string = C(string, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i & 8) != 0) {
            string = C(string, resources.getString(R.string.exo_track_role_commentary));
        }
        return (i & 1088) != 0 ? C(string, resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    @Override // defpackage.hoi
    public void l(int i, int i2) {
        ((androidx.recyclerview.widget.c) this.c).notifyItemRangeInserted(i, i2);
    }

    @Override // defpackage.hoi
    public void m(int i, int i2) {
        ((androidx.recyclerview.widget.c) this.c).notifyItemRangeRemoved(i, i2);
    }

    public boolean n() {
        ComposeHostBottomSheetDialogFragment composeHostBottomSheetDialogFragment = (ComposeHostBottomSheetDialogFragment) ((WeakReference) this.c).get();
        Dialog dialog = composeHostBottomSheetDialogFragment != null ? composeHostBottomSheetDialogFragment.m : null;
        if (dialog == null || !(dialog instanceof ai3)) {
            return false;
        }
        BottomSheetBehavior bottomSheetBehaviorG = ((ai3) dialog).g();
        bottomSheetBehaviorG.getClass();
        if (bottomSheetBehaviorG.H) {
            return false;
        }
        bottomSheetBehaviorG.F(4);
        return true;
    }

    @Override // defpackage.hoi
    public void o(int i, int i2, Object obj) {
        ((androidx.recyclerview.widget.c) this.c).notifyItemRangeChanged(i, i2, obj);
    }

    public boolean p() {
        ComposeHostBottomSheetDialogFragment composeHostBottomSheetDialogFragment = (ComposeHostBottomSheetDialogFragment) ((WeakReference) this.c).get();
        if (composeHostBottomSheetDialogFragment == null) {
            return false;
        }
        composeHostBottomSheetDialogFragment.T();
        Unit unit = Unit.a;
        return true;
    }

    @Override // defpackage.hoi
    public void q(int i, int i2) {
        ((androidx.recyclerview.widget.c) this.c).notifyItemMoved(i, i2);
    }

    public rew r() {
        return new rew(new k8c(this, (byte) 26), (byte) 0);
    }

    @Override // defpackage.yzg
    public void s() {
        fz9 fz9Var = (fz9) this.c;
        String strR = x9j.R(fz9Var.s);
        i60 i60Var = fz9Var.y;
        if (i60Var != null) {
            ((mgl) i60Var.e).k(strR);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object t(Bitmap bitmap, File file, yk6 yk6Var) {
        pud pudVar;
        if (yk6Var instanceof pud) {
            pudVar = (pud) yk6Var;
            int i = pudVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pudVar.j = i - Level.ALL_INT;
            } else {
                pudVar = new pud(this, yk6Var);
            }
        } else {
            pudVar = new pud(this, yk6Var);
        }
        Object objI = pudVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pudVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objI);
                ect ectVar = gct.c;
                if (bitmap == null) {
                    throw new IllegalStateException("Unable to share overlay.");
                }
                zxm zxmVar = (zxm) this.c;
                yhu yhuVar = yhu.PNG;
                pudVar.j = 1;
                objI = zxmVar.I(bitmap, file, yhuVar, pudVar);
                if (objI == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objI);
            }
            Uri uri = (Uri) objI;
            ect ectVar2 = gct.c;
            return uri;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }

    public String toString() {
        switch (this.b) {
            case 1:
                return "ResolvedFeatureGroup(features=" + ((LinkedHashSet) this.c) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            default:
                return super.toString();
        }
    }

    public boolean u() {
        ComposeHostBottomSheetDialogFragment composeHostBottomSheetDialogFragment = (ComposeHostBottomSheetDialogFragment) ((WeakReference) this.c).get();
        Dialog dialog = composeHostBottomSheetDialogFragment != null ? composeHostBottomSheetDialogFragment.m : null;
        if (dialog == null || !(dialog instanceof ai3)) {
            return false;
        }
        BottomSheetBehavior bottomSheetBehaviorG = ((ai3) dialog).g();
        bottomSheetBehaviorG.getClass();
        bottomSheetBehaviorG.F(3);
        return true;
    }

    public ugc v(ov9 ov9Var, ArrayList arrayList, int i, List list) {
        if (i < arrayList.size()) {
            int i2 = i + 1;
            ugc ugcVarV = v(ov9Var, arrayList, i2, CollectionsKt.t0(list, arrayList.get(i)));
            return ugcVarV instanceof qgc ? ugcVarV : v(ov9Var, arrayList, i2, list);
        }
        LinkedHashSet<f8f> linkedHashSetH = nuv.h((Set) ov9Var.d, list);
        chj.D("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + linkedHashSetH + ", useCases = " + ((List) ov9Var.g));
        i34 i34Var = (i34) this.c;
        byte b = 1;
        xi50 xi50Var = new xi50(linkedHashSetH, b);
        for (f8f f8fVar : linkedHashSetH) {
            if (!f8fVar.b(i34Var, ov9Var)) {
                chj.D("CameraInfoInternal", f8fVar + " is not supported.");
                return rgc.a;
            }
        }
        try {
            u2j.P(i34Var, ov9Var, xi50Var);
            return new qgc(new xi50(linkedHashSetH, b));
        } catch (CameraUseCaseAdapter$CameraException | IllegalArgumentException e) {
            chj.E("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Enum w(long j, yk6 yk6Var) {
        wqe wqeVar;
        if (yk6Var instanceof wqe) {
            wqeVar = (wqe) yk6Var;
            int i = wqeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wqeVar.j = i - Level.ALL_INT;
            } else {
                wqeVar = new wqe(this, yk6Var);
            }
        } else {
            wqeVar = new wqe(this, yk6Var);
        }
        Object objI = wqeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wqeVar.j;
        if (i2 == 0) {
            hzg.W(objI);
            ybp ybpVar = (ybp) this.c;
            wqeVar.j = 1;
            objI = ybpVar.i(j, wqeVar);
            if (objI == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objI);
        }
        if (((e60) objI) != null) {
            return y50.QazaqTour;
        }
        return null;
    }

    public boolean y() {
        ComposeHostBottomSheetDialogFragment composeHostBottomSheetDialogFragment = (ComposeHostBottomSheetDialogFragment) ((WeakReference) this.c).get();
        Dialog dialog = composeHostBottomSheetDialogFragment != null ? composeHostBottomSheetDialogFragment.m : null;
        if (dialog == null || !(dialog instanceof ai3)) {
            return false;
        }
        BottomSheetBehavior bottomSheetBehaviorG = ((ai3) dialog).g();
        bottomSheetBehaviorG.getClass();
        bottomSheetBehaviorG.F(6);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object z(qlg qlgVar, lvw lvwVar, Context context, yk6 yk6Var) {
        x54 x54Var;
        tfj tfjVar = (tfj) this.c;
        if (yk6Var instanceof x54) {
            x54Var = (x54) yk6Var;
            int i = x54Var.k;
            if ((i & Level.ALL_INT) != 0) {
                x54Var.k = i - Level.ALL_INT;
            } else {
                x54Var = new x54(this, yk6Var);
            }
        } else {
            x54Var = new x54(this, yk6Var);
        }
        Object obj = x54Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x54Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.i(tfjVar, "AppStartupInitializerApplicator", qlgVar.getClass().getSimpleName().concat(" Initializing"), null, 12);
            x54Var.h = qlgVar;
            x54Var.k = 1;
            if (qlgVar.b(lvwVar, context, x54Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qlgVar = x54Var.h;
            hzg.W(obj);
        }
        tfj.i(tfjVar, "AppStartupInitializerApplicator", qlgVar.getClass().getSimpleName().concat(" Initialized"), null, 12);
        return Unit.a;
    }

    public /* synthetic */ xi50(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public xi50(m33 m33Var) {
        this.b = (byte) 7;
        Objects.requireNonNull(m33Var);
        this.c = m33Var;
    }

    public xi50(n6t n6tVar) {
        this.b = (byte) 18;
        n6tVar.getClass();
        this.c = n6tVar;
    }

    public xi50(ole oleVar) {
        this.b = (byte) 26;
        oleVar.getClass();
        this.c = oleVar;
    }

    public xi50(s9 s9Var) {
        this.b = (byte) 4;
        s9Var.getClass();
        this.c = s9Var;
    }

    public xi50(io6 io6Var) {
        this.b = (byte) 11;
        io6Var.getClass();
        this.c = io6Var;
    }

    public xi50(ybp ybpVar) {
        this.b = (byte) 27;
        ybpVar.getClass();
        this.c = ybpVar;
    }

    public xi50(tfj tfjVar) {
        this.b = (byte) 10;
        tfjVar.getClass();
        this.c = tfjVar;
    }

    public xi50(Resources resources) {
        this.b = (byte) 16;
        resources.getClass();
        this.c = resources;
    }

    public xi50(p2a p2aVar, npd npdVar) {
        this.b = (byte) 23;
        this.c = npdVar;
    }

    public /* synthetic */ xi50(byte b, boolean z) {
        this.b = b;
    }
}
