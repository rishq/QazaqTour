package defpackage;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ijc implements b5o, bwf, bhx, hfw {
    public Object b;
    public Object c;

    public ijc(zkg zkgVar, a9o a9oVar, ka30 ka30Var, xs5 xs5Var, qua quaVar, n640 n640Var, zt9 zt9Var, ilg ilgVar, ilg ilgVar2) {
        zkgVar.getClass();
        a9oVar.getClass();
        ka30Var.getClass();
        xs5Var.getClass();
        quaVar.getClass();
        n640Var.getClass();
        blg blgVar = (blg) zkgVar;
        xxg xxgVar = blgVar.a;
        this.b = new stg(xxgVar);
        cr4 cr4Var = blgVar.b;
        Context context = (Context) n640Var.c;
        context.getClass();
        rua ruaVar = (rua) quaVar;
        ufy ufyVar = ruaVar.f;
        t7a t7aVarB = blgVar.b();
        swf swfVar = blgVar.d;
        zsv zsvVar = ruaVar.d;
        kbo kboVar = (kbo) ((v2y) n640Var.e).getValue();
        h620 h620Var = ruaVar.g;
        this.c = new qtg(xs5Var, ufyVar, xxgVar, cr4Var, context, (Application) context, new ym6(n640Var, (byte) 6), t7aVarB, swfVar, kboVar, (String) ((d9o) a9oVar).a().m.getValue(), ruaVar.a, ruaVar.b, blgVar.f, ka30Var, zsvVar, h620Var, ilgVar, ilgVar2, new c8a(zt9Var, (byte) 3));
    }

    public static y1x f(ijc ijcVar, to6 to6Var, jld jldVar) {
        ijcVar.getClass();
        to6Var.getClass();
        jldVar.getClass();
        return ln1.f0(to6Var, null, null, new wc1(0L, (Object) ijcVar, (Object) jldVar, (Continuation) null, (byte) 6), 3);
    }

    @Override // defpackage.bhx
    public boolean a(qoi qoiVar) {
        hvh hvhVarJ = j();
        asp aspVar = hvhVarJ != null ? hvhVarJ.f : null;
        if (aspVar == null || aspVar.f()) {
            return true;
        }
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            boolean zJ = aspVar.j(qoiVar);
            eo1.H(wpwVarV, wpwVarC, function1E);
            return zJ;
        } catch (Throwable th) {
            try {
                hvhVarJ.getClass();
                throw th;
            } catch (Throwable th2) {
                eo1.H(wpwVarV, wpwVarC, function1E);
                throw th2;
            }
        }
    }

    @Override // defpackage.bhx
    public chx apply() {
        pvh pvhVar = (pvh) this.b;
        hvh hvhVarJ = j();
        if (hvhVarJ != null) {
            pvhVar.b(hvhVarJ, false);
        }
        return pvhVar.d(this.c);
    }

    @Override // defpackage.bhx
    public boolean b() {
        asp aspVar;
        hvh hvhVarJ = j();
        if (hvhVarJ == null || (aspVar = hvhVarJ.f) == null) {
            return true;
        }
        return aspVar.f();
    }

    @Override // defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.replace((ae5) this.b, cj9Var);
    }

    @Override // defpackage.bhx
    public void cancel() {
        hvh hvhVarJ = j();
        if ((hvhVarJ != null ? hvhVarJ.f : null) != null) {
            ((pvh) this.b).h(this.c);
        }
    }

    @Override // defpackage.bwf
    public gpp d(yvf yvfVar, uvf uvfVar) {
        return new anc((Object) ((bwf) this.b).d(yvfVar, uvfVar), this.c, (byte) 2);
    }

    @Override // defpackage.bwf
    public gpp e() {
        return new anc((Object) ((bwf) this.b).e(), this.c, (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object g(long j, double d, yk6 yk6Var) {
        ehm ehmVar;
        long j2;
        double d2;
        if (yk6Var instanceof ehm) {
            ehmVar = (ehm) yk6Var;
            int i = ehmVar.l;
            if ((i & Level.ALL_INT) != 0) {
                ehmVar.l = i - Level.ALL_INT;
            } else {
                ehmVar = new ehm(this, yk6Var);
            }
        } else {
            ehmVar = new ehm(this, yk6Var);
        }
        Object objB = ehmVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ehmVar.l;
        if (i2 == 0) {
            hzg.W(objB);
            ti00 ti00Var = (ti00) this.b;
            j2 = j;
            yh00 yh00Var = new yh00(j2, null, null, null, 30);
            ehmVar.h = j2;
            ehmVar.i = d;
            ehmVar.l = 1;
            objB = ti00Var.b(yh00Var, ehmVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            d2 = d;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d3 = ehmVar.i;
            long j3 = ehmVar.h;
            hzg.W(objB);
            d2 = d3;
            j2 = j3;
        }
        t60 t60VarO = aij.O((xkz) objB);
        if (t60VarO == null) {
            return null;
        }
        s60 s60Var = t60VarO.c;
        ws10 ws10Var = ((s9) this.c).a.k;
        ws10Var.getClass();
        boolean zU = ws10Var.u();
        l80 l80Var = t60VarO.l.b;
        uoy uoyVarE = dpy.e(R.string.navigator_mtac_title, dpy.f(s60Var.c));
        k70 k70Var = s60Var.f;
        String str = k70Var != null ? k70Var.f : null;
        double d4 = l80Var.a;
        lb10 xihVar = zU ? new xih(n3l.i(d4)) : new w3l(n3l.j(d4));
        double d5 = l80Var.b.b;
        return new dhm(j2, uoyVarE, str, xihVar, zU ? new n3l(d5) : new lqc(n3l.h(d5)), d2);
    }

    public qtg h() {
        return (qtg) this.c;
    }

    public stg i() {
        return (stg) this.b;
    }

    public hvh j() {
        pvh pvhVar = (pvh) this.b;
        bvh bvhVar = (bvh) pvhVar.k.g(this.c);
        if (bvhVar != null) {
            return (hvh) pvhVar.g.g(bvhVar);
        }
        return null;
    }

    public List k() {
        return (ArrayList) this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(Long l, ContentResolver contentResolver, ihm ihmVar, yk6 yk6Var) throws IOException {
        use useVar;
        Object obj;
        if (yk6Var instanceof use) {
            useVar = (use) yk6Var;
            int i = useVar.l;
            if ((i & Level.ALL_INT) != 0) {
                useVar.l = i - Level.ALL_INT;
            } else {
                useVar = new use(this, yk6Var);
            }
        } else {
            useVar = new use(this, yk6Var);
        }
        Object objL = useVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = useVar.l;
        Object sseVar = null;
        if (i2 == 0) {
            hzg.W(objL);
            if (l == null) {
                return qse.a;
            }
            long jLongValue = l.longValue();
            anc ancVar = (anc) this.b;
            useVar.h = contentResolver;
            useVar.i = ihmVar;
            useVar.l = 1;
            objL = ancVar.l(jLongValue, useVar);
            if (objL == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ihmVar = useVar.i;
            contentResolver = useVar.h;
            hzg.W(objL);
        }
        ContentResolver contentResolver2 = contentResolver;
        jbk jbkVar = (jbk) objL;
        if (jbkVar != null) {
            long j = jbkVar.a;
            long j2 = jbkVar.b;
            if (j2 - j > 6.048E8d) {
                obj = pse.a;
            } else {
                Cursor cursorQuery = contentResolver2.query(ihmVar.a(), new String[]{"_id"}, "date_added >= ? AND date_added <= ?", new String[]{String.valueOf(j / 1000), String.valueOf(j2 / 1000)}, null);
                ofy ofyVar = (ofy) this.c;
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() <= 100) {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                            tfj.i(ofyVar.a(), "GetPhotosTakenOnRecordingUseCase", "Photo start time " + j + ", end time " + j2 + ", total photos " + cursorQuery.getCount(), null, 12);
                            vei veiVarB = a.b();
                            while (cursorQuery.moveToNext()) {
                                Uri uriWithAppendedId = ContentUris.withAppendedId(ihmVar.a(), cursorQuery.getLong(columnIndexOrThrow));
                                uriWithAppendedId.getClass();
                                veiVarB.add(uriWithAppendedId);
                            }
                            sseVar = new sse(a.a(veiVarB));
                        } else {
                            tfj.i(ofyVar.a(), "GetPhotosTakenOnRecordingUseCase", "Found " + cursorQuery.getCount() + " photos taken during activity time, disallowing auto upload", null, 12);
                            sseVar = rse.a;
                        }
                        cursorQuery.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                obj = sseVar;
            }
            if (obj != null) {
                return obj;
            }
        }
        return new sse(y9a.b);
    }

    public Class m() {
        return (Class) this.c;
    }

    public List n(String str, List list) {
        try {
            String strB = ((j4d) this.c).b(str);
            y.a("GetShareTargetDataItems", "shareTargetPriority raw: ".concat(strB));
            List listB0 = StringsKt.b0(StringsKt.Z(StringsKt.Y("[", strB), "]"), new char[]{','});
            ArrayList arrayList = new ArrayList(jz4.q(10, listB0));
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.r0((String) it.next()).toString());
            }
            y.a("GetShareTargetDataItems", "shareTargetPriority: " + arrayList);
            return arrayList;
        } catch (Exception e) {
            y.b("GetShareTargetDataItems", "couldn't get share target priority", e);
            return list;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o(long j, yk6 yk6Var) {
        zmi zmiVar;
        if (yk6Var instanceof zmi) {
            zmiVar = (zmi) yk6Var;
            int i = zmiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zmiVar.k = i - Level.ALL_INT;
            } else {
                zmiVar = new zmi(this, yk6Var);
            }
        } else {
            zmiVar = new zmi(this, yk6Var);
        }
        Object objM = zmiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zmiVar.k;
        boolean zBooleanValue = false;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = ((k98) this.b).getData();
                zmiVar.h = j;
                zmiVar.k = 1;
                objM = cn3.M(data, zmiVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = zmiVar.h;
                hzg.W(objM);
            }
            Boolean bool = (Boolean) ((ghl) objM).c(new d0r("list_completion_sheet_shown_" + j));
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } catch (Exception e) {
            tfj.k(((ofy) this.c).a(), "ListProgressVisibilityDataStoreRepository", "Failed to read list completion sheet visibility from DataStore", e, null, null, 24);
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @Override // defpackage.hfw
    public void onError(Throwable th) {
        ((hfw) this.c).onError(th);
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        ((hfw) this.c).onSuccess(obj);
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        exc.getClass();
        tfj.k(((ksc) this.b).a, "GetPlayStoreAgeRestrictionInfo", rr4.l("Received age restriction error: ", exc.getMessage()), exc, null, luv.b(pfj.a), 8);
        d74 d74Var = (d74) this.c;
        if (d74Var.p() instanceof q6n) {
            ect ectVar = gct.c;
            d74Var.resumeWith(new fct(exc));
        }
    }

    public void q(Long l) {
        HashMap map = (HashMap) this.c;
        if (((HashMap) this.b).containsKey(l)) {
            Integer num = (Integer) map.get(l);
            map.put(l, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object r(yk6 yk6Var, pau pauVar, List list) {
        xqe xqeVar;
        cuq cuqVar;
        if (yk6Var instanceof xqe) {
            xqeVar = (xqe) yk6Var;
            int i = xqeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                xqeVar.j = i - Level.ALL_INT;
            } else {
                xqeVar = new xqe(this, yk6Var);
            }
        } else {
            xqeVar = new xqe(this, yk6Var);
        }
        Object objD = xqeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xqeVar.j;
        char c = 1;
        if (i2 == 0) {
            hzg.W(objD);
            ecf ecfVar = (ecf) this.c;
            Double dValueOf = Double.valueOf(100000.0d);
            list.getClass();
            if (list.size() <= 2) {
                List<vie> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (vie vieVar : list2) {
                    arrayList.add(new double[]{vieVar.b, vieVar.c});
                }
                cuqVar = new cuq((double[][]) arrayList.toArray(new double[0][]), new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
            } else {
                List<vie> list3 = list;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                for (vie vieVar2 : list3) {
                    double d = vieVar2.b;
                    char c2 = c;
                    double d2 = vieVar2.c;
                    double[] dArr = new double[2];
                    dArr[0] = d;
                    dArr[c2] = d2;
                    arrayList2.add(dArr);
                    c = c2;
                }
                char c3 = c;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Double.valueOf(((double[]) it.next())[0]));
                }
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Double.valueOf(((double[]) it2.next())[c3]));
                }
                double dMax = Math.max(CollectionsKt.i0(arrayList3) - CollectionsKt.m0(arrayList3), CollectionsKt.i0(arrayList4) - CollectionsKt.m0(arrayList4));
                double d3 = 0.05d * dMax;
                double d4 = dMax * 0.3d;
                double d5 = (d4 - d3) / 10.0d;
                ArrayList arrayListW = zi3.w(d3, arrayList2);
                while (d3 < d4 && arrayListW.size() > 100) {
                    d3 += d5;
                    arrayListW = zi3.w(d3, arrayList2);
                }
                tfj.b(((ofy) ecfVar.c).a(), "SimplifyPolylineForSmartDrawUseCase", u.p(d6e.s(list.size(), arrayListW.size(), "Simplify: ", " > ", " pts (epsilon="), String.format("%.6f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1)), ")"), null, 12);
                cuqVar = new cuq((double[][]) arrayListW.toArray(new double[0][]), new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
            }
            wu7 wu7Var = (wu7) this.b;
            xqeVar.j = 1;
            objD = ((jv7) wu7Var).d(cuqVar, pauVar, xqeVar);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        uue uueVar = (uue) objD;
        if (uueVar != null) {
            if (uueVar instanceof tue) {
                Object obj = ((tue) uueVar).a;
                ArrayList arrayList5 = ((tyt) obj).a;
                ArrayList arrayList6 = new ArrayList();
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    oz4.w(arrayList6, a3j.K(((cci) it3.next()).a.a));
                }
                return new p5k(arrayList6, ((tyt) obj).c);
            }
            if (uueVar instanceof sue) {
                return new o5k(((sue) uueVar).a);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r15 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object s(defpackage.a6f r14, defpackage.yk6 r15) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijc.s(a6f, yk6):java.lang.Object");
    }

    public ArrayList t(v0r v0rVar, boolean z, boolean z2) {
        Object next;
        Context context = (Context) this.b;
        v0rVar.getClass();
        List listA = v0rVar.a();
        ArrayList<Pair> arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            u0r u0rVar = (u0r) it.next();
            PackageManager packageManager = context.getPackageManager();
            packageManager.getClass();
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(u0rVar.b, 0);
            Pair pair = resolveInfoResolveActivity != null ? new Pair(resolveInfoResolveActivity, u0rVar) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (Pair pair2 : arrayList) {
            ResolveInfo resolveInfo = (ResolveInfo) pair2.b;
            u0r u0rVar2 = (u0r) pair2.c;
            String str = u0rVar2.a;
            String string = context.getString(u0rVar2.c);
            string.getClass();
            PackageManager packageManager2 = context.getPackageManager();
            packageManager2.getClass();
            arrayList2.add(new u2w(str, string, resolveInfo.loadIcon(packageManager2), 0, z2));
        }
        if (z) {
            String string2 = context.getString(R.string.share_clipboard);
            string2.getClass();
            arrayList2 = CollectionsKt.t0(arrayList2, new u2w("copy_link", string2, cn1.Q(context, R.drawable.ic_denali_link), context.getResources().getDimensionPixelSize(R.dimen.space_12), z2));
        }
        List<String> listN = (!(v0rVar instanceof rny) && (v0rVar instanceof ubx)) ? n("share_destinations_android", dzs.a) : n("text_share_destinations_android", dzs.b);
        ArrayList arrayList3 = new ArrayList();
        for (String str2 : listN) {
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((u2w) next).a.equals(str2));
            u2w u2wVar = (u2w) next;
            if (u2wVar != null) {
                arrayList3.add(u2wVar);
            }
        }
        List listF0 = CollectionsKt.F0(3, arrayList3);
        String string3 = context.getString(R.string.menu_share);
        string3.getClass();
        return CollectionsKt.t0(listF0, new u2w("native", string3, cn1.Q(context, R.drawable.ic_denali_share), context.getResources().getDimensionPixelSize(R.dimen.space_12), z2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(long j, yk6 yk6Var) {
        ani aniVar;
        if (yk6Var instanceof ani) {
            aniVar = (ani) yk6Var;
            int i = aniVar.k;
            if ((i & Level.ALL_INT) != 0) {
                aniVar.k = i - Level.ALL_INT;
            } else {
                aniVar = new ani(this, yk6Var);
            }
        } else {
            aniVar = new ani(this, yk6Var);
        }
        Object objM = aniVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aniVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = ((k98) this.b).getData();
                aniVar.h = j;
                aniVar.k = 1;
                objM = cn3.M(data, aniVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = aniVar.h;
                hzg.W(objM);
            }
            return (Boolean) ((ghl) objM).c(new d0r("list_progress_hidden_" + j));
        } catch (Exception e) {
            tfj.k(((ofy) this.c).a(), "ListProgressVisibilityDataStoreRepository", "Failed to read list progress visibility from DataStore", e, null, null, 24);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(long j, yk6 yk6Var) {
        bni bniVar;
        ijc ijcVar;
        Exception exc;
        if (yk6Var instanceof bni) {
            bniVar = (bni) yk6Var;
            int i = bniVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bniVar.j = i - Level.ALL_INT;
            } else {
                bniVar = new bni(this, yk6Var);
            }
        } else {
            bniVar = new bni(this, yk6Var);
        }
        Object obj = bniVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bniVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                k98 k98Var = (k98) this.b;
                try {
                    ijcVar = this;
                    try {
                        b22 b22Var = new b22(ijcVar, j, null, (byte) 4);
                        bniVar.j = 1;
                        if (jq6.x(k98Var, b22Var, bniVar) == vo6Var) {
                            return vo6Var;
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        tfj.k(((ofy) ijcVar.c).a(), "ListProgressVisibilityDataStoreRepository", "Failed to save list completion sheet visibility to DataStore", exc, null, null, 24);
                    }
                } catch (Exception e2) {
                    e = e2;
                    ijcVar = this;
                }
            } catch (Exception e3) {
                ijcVar = this;
                exc = e3;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                hzg.W(obj);
            } catch (Exception e4) {
                exc = e4;
                ijcVar = this;
                tfj.k(((ofy) ijcVar.c).a(), "ListProgressVisibilityDataStoreRepository", "Failed to save list completion sheet visibility to DataStore", exc, null, null, 24);
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(gqh gqhVar, File file, yk6 yk6Var) {
        q0l q0lVar;
        Object fctVar;
        if (yk6Var instanceof q0l) {
            q0lVar = (q0l) yk6Var;
            int i = q0lVar.j;
            if ((i & Level.ALL_INT) != 0) {
                q0lVar.j = i - Level.ALL_INT;
            } else {
                q0lVar = new q0l(this, yk6Var);
            }
        } else {
            q0lVar = new q0l(this, yk6Var);
        }
        Object objK0 = q0lVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q0lVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = (io6) this.c;
                n0j n0jVar = new n0j(this, gqhVar, file, null, (byte) 22);
                q0lVar.j = 1;
                objK0 = ln1.K0(io6Var, n0jVar, q0lVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objK0);
            }
            fctVar = (Uri) objK0;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            y.b("MergeImagesUseCase", "MergeImages - Failed to merge images", thB);
        }
        return fctVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(long j, boolean z, yk6 yk6Var) {
        cni cniVar;
        ijc ijcVar;
        Exception exc;
        if (yk6Var instanceof cni) {
            cniVar = (cni) yk6Var;
            int i = cniVar.j;
            if ((i & Level.ALL_INT) != 0) {
                cniVar.j = i - Level.ALL_INT;
            } else {
                cniVar = new cni(this, yk6Var);
            }
        } else {
            cniVar = new cni(this, yk6Var);
        }
        Object obj = cniVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cniVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                k98 k98Var = (k98) this.b;
                try {
                    ijcVar = this;
                    try {
                        ji1 ji1Var = new ji1(ijcVar, j, z, (Continuation) null);
                        cniVar.j = 1;
                        if (jq6.x(k98Var, ji1Var, cniVar) == vo6Var) {
                            return vo6Var;
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        tfj.k(((ofy) ijcVar.c).a(), "ListProgressVisibilityDataStoreRepository", "Failed to save list progress visibility to DataStore", exc, null, null, 24);
                    }
                } catch (Exception e2) {
                    e = e2;
                    ijcVar = this;
                }
            } catch (Exception e3) {
                ijcVar = this;
                exc = e3;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                hzg.W(obj);
            } catch (Exception e4) {
                exc = e4;
                ijcVar = this;
                tfj.k(((ofy) ijcVar.c).a(), "ListProgressVisibilityDataStoreRepository", "Failed to save list progress visibility to DataStore", exc, null, null, 24);
            }
        }
        return Unit.a;
    }

    public ijc(dc8 dc8Var, io6 io6Var) {
        dc8Var.getClass();
        io6Var.getClass();
        this.b = dc8Var;
        this.c = io6Var;
    }

    public ijc(sb60 sb60Var, wic wicVar) {
        wicVar.getClass();
        this.b = sb60Var;
        this.c = wicVar;
    }

    public ijc(z zVar) {
        this.b = new xi50(zVar);
        this.c = iz4.j(new olg((byte) 0), xlg.a, new olg((byte) 1), new olg((byte) 2));
    }

    public /* synthetic */ ijc(Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
    }

    public ijc(byte b) {
        switch (b) {
            case 18:
                this.b = new ArrayList(0);
                this.c = new ArrayList(0);
                break;
            case 19:
            default:
                m4w m4wVarC = cn1.c(0, 0, null, 7);
                this.b = m4wVarC;
                this.c = oo3.r(m4wVarC);
                break;
            case 20:
                this.b = new HashMap(3);
                this.c = new HashMap(3);
                break;
        }
    }

    public ijc(k98 k98Var, ofy ofyVar) {
        k98Var.getClass();
        ofyVar.getClass();
        this.b = k98Var;
        this.c = ofyVar;
    }

    public ijc(Context context, j4d j4dVar) {
        context.getClass();
        this.b = context;
        this.c = j4dVar;
    }

    public ijc(anc ancVar, ofy ofyVar) {
        ofyVar.getClass();
        this.b = ancVar;
        this.c = ofyVar;
    }
}
