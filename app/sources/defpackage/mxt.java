package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Parcel;
import android.telephony.TelephonyManager;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import ch.qos.logback.classic.Level;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class mxt implements tl6, wnx, OnCompleteListener, iys, tp40 {
    public static mxt e;
    public Object b;
    public Object c;
    public Object d;

    public mxt(i34 i34Var, Size size) {
        Rational rational;
        this.b = i34Var;
        i34Var.b();
        i34Var.f();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List listJ = i34Var.j(256);
            if (listJ.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listJ, new zc5(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.c = rational;
        sgf sgfVar = new sgf();
        sgfVar.b = i34Var.b();
        sgfVar.c = i34Var.f();
        sgfVar.d = rational;
        sgfVar.a = rational == null || rational.getNumerator() >= rational.getDenominator();
        this.d = sgfVar;
    }

    public static mxt o(Context context) {
        mxt mxtVar = e;
        if (mxtVar != null) {
            return mxtVar;
        }
        Context applicationContext = context.getApplicationContext();
        LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
        mxt mxtVar2 = new mxt();
        mxtVar2.d = new jox();
        mxtVar2.b = applicationContext;
        mxtVar2.c = locationManager;
        e = mxtVar2;
        return mxtVar2;
    }

    public static ArrayList p(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(p62.a);
        arrayList2.add(p62.c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList2.contains(rational)) {
                Iterator it2 = arrayList2.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList2.add(rational);
                        break;
                    }
                } while (!p62.a((Rational) it2.next(), size));
            }
        }
        return arrayList2;
    }

    public static Rational s(int i, boolean z) {
        if (i == -1) {
            return null;
        }
        if (i == 0) {
            return z ? p62.a : p62.b;
        }
        if (i == 1) {
            return z ? p62.c : p62.d;
        }
        chj.F("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i);
        return null;
    }

    public static HashMap t(ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = p(arrayList).iterator();
        while (it.hasNext()) {
            map.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : map.keySet()) {
                if (p62.a(rational, size)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static void x(List list, Size size) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        list.addAll(arrayList);
    }

    public void A(String str, double d, double d2) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.b;
        int i = 0;
        while (i < arrayList3.size()) {
            double dDoubleValue = ((Double) arrayList2.get(i)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(i)).doubleValue();
            if (d < dDoubleValue || (dDoubleValue == d && d2 < dDoubleValue2)) {
                break;
            } else {
                i++;
            }
        }
        arrayList3.add(i, str);
        arrayList2.add(i, Double.valueOf(d));
        arrayList.add(i, Double.valueOf(d2));
    }

    public void B(String str) {
        this.c = str;
    }

    public synchronized void C(zzm zzmVar, int i) {
        this.d = null;
        vj50 vj50Var = new vj50(i);
        vo30 vo30Var = new vo30((Object) this, (byte) 18);
        ((ftg) this.b).w(zzmVar, (String) this.c, vj50Var, vo30Var);
    }

    public void D(String str) {
        this.d = str;
    }

    public void E(es30 es30Var, a010 a010Var) {
        xs30[] xs30VarArr = (xs30[]) this.c;
        for (int i = 0; i < xs30VarArr.length; i++) {
            a010Var.c();
            a010Var.d();
            xs30 xs30VarV = es30Var.v(a010Var.d, 3);
            r670 r670Var = (r670) ((List) this.b).get(i);
            String str = r670Var.m;
            boolean z = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                z = false;
            }
            i150.e("Invalid closed caption MIME type provided: ".concat(String.valueOf(str)), z);
            String str2 = r670Var.a;
            if (str2 == null) {
                a010Var.d();
                str2 = a010Var.e;
            }
            r570 r570Var = new r570();
            r570Var.a = str2;
            r570Var.a("video/mp2t");
            r570Var.c(str);
            r570Var.e = r670Var.e;
            r570Var.d = r670Var.d;
            r570Var.G = r670Var.H;
            r570Var.o = r670Var.p;
            xs30VarV.f(new r670(r570Var));
            xs30VarArr[i] = xs30VarV;
        }
    }

    public bf50 F() {
        Activity activity = (Activity) this.b;
        if (activity != null) {
            return new bf50(activity, null, (String) this.c, (String) this.d);
        }
        k530.f("Missing required properties: activity");
        return null;
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        hni hniVar = (hni) this.d;
        usk uskVar = (usk) this.b;
        String strC = hniVar.a.c((egh) this.c, obj);
        t6t.Companion.getClass();
        return s6t.b(strC, uskVar);
    }

    @Override // defpackage.wnx
    public int a(long j) {
        long[] jArr = (long[]) this.d;
        int iB = va20.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.tp40, defpackage.pr50
    /* JADX INFO: renamed from: b */
    public void mo425b() {
        is50 is50Var;
        zvz.N("loadNewJavascriptEngine (failure): Trying to acquire lock");
        synchronized (((wh40) this.d).a) {
            try {
                zvz.N("loadNewJavascriptEngine (failure): Lock acquired");
                ((wh40) this.d).g = (byte) 1;
                zvz.N("Failed loading new engine. Marking new engine destroyable.");
                ((vh40) this.b).F();
                if (((Boolean) xb40.d.e()).booleanValue() && (is50Var = ((wh40) this.d).e) != null) {
                    ds50 ds50Var = (ds50) this.c;
                    ds50Var.t("Failed loading new engine");
                    ds50Var.d(false);
                    is50Var.b(ds50Var.o());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zvz.N("loadNewJavascriptEngine (failure): Lock released");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r7 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(com.alltrails.shared.tooltips.domain.Tooltip r6, defpackage.yk6 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.u5z
            if (r0 == 0) goto L13
            r0 = r7
            u5z r0 = (defpackage.u5z) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            u5z r0 = new u5z
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            com.alltrails.shared.tooltips.domain.Tooltip r6 = r0.h
            defpackage.hzg.W(r7)
            goto L62
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L33:
            com.alltrails.shared.tooltips.domain.Tooltip r6 = r0.h
            defpackage.hzg.W(r7)
            goto L4b
        L39:
            defpackage.hzg.W(r7)
            java.lang.Object r7 = r5.c
            ok9 r7 = (defpackage.ok9) r7
            r0.h = r6
            r0.k = r4
            java.lang.Object r7 = r7.a(r6, r0)
            if (r7 != r1) goto L4b
            goto L61
        L4b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L88
            java.lang.Object r7 = r5.d
            zk9 r7 = (defpackage.zk9) r7
            r0.h = r6
            r0.k = r3
            java.lang.Object r7 = r7.a(r6, r0)
            if (r7 != r1) goto L62
        L61:
            return r1
        L62:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L6b
            goto L88
        L6b:
            bg8 r6 = defpackage.h4z.a(r6)
            if (r6 == 0) goto L83
            java.lang.Object r5 = r5.b
            ozq r5 = (defpackage.ozq) r5
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            kzq r0 = defpackage.kzq.Apply
            java.lang.Object r5 = r5.a(r6, r7, r0)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
        L83:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            return r5
        L88:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mxt.c(com.alltrails.shared.tooltips.domain.Tooltip, yk6):java.lang.Object");
    }

    @Override // defpackage.wnx
    public List d(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                v130 v130Var = (v130) list.get(i);
                yz6 yz6Var = v130Var.a;
                if (yz6Var.e == -3.4028235E38f) {
                    arrayList2.add(v130Var);
                } else {
                    arrayList.add(yz6Var);
                }
            }
        }
        Collections.sort(arrayList2, new e420((byte) 2));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            wz6 wz6VarA = ((v130) arrayList2.get(i3)).a.a();
            wz6VarA.e = (-1) - i3;
            wz6VarA.f = 1;
            arrayList.add(wz6VarA.a());
        }
        return arrayList;
    }

    public void e() {
        Object value;
        e6x e6xVar = (e6x) this.b;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, nxt.a));
    }

    public Object f() {
        long jF = zfj.F();
        if (jF == vry.a) {
            return this.d;
        }
        pry pryVar = (pry) ((AtomicReference) this.b).get();
        int iA = pryVar.a(jF);
        if (iA >= 0) {
            return pryVar.c[iA];
        }
        return null;
    }

    public cpy g() {
        return (cpy) this.c;
    }

    public String h() {
        if (((Boolean) ((ozq) this.c).a(c0r.b, Boolean.FALSE, kzq.Apply)).booleanValue()) {
            return "T-Mobile";
        }
        String networkOperatorName = ((TelephonyManager) this.d).getNetworkOperatorName();
        networkOperatorName.getClass();
        return networkOperatorName;
    }

    public Integer i() {
        return (Integer) this.d;
    }

    @Override // defpackage.wnx
    public long j(int i) {
        long[] jArr = (long[]) this.d;
        ln1.w(i >= 0);
        ln1.w(i < jArr.length);
        return jArr[i];
    }

    @Override // defpackage.wnx
    public int k() {
        return ((long[]) this.d).length;
    }

    public cpy l() {
        return (cpy) this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object m(long j, yk6 yk6Var) {
        ca00 ca00Var;
        Object objA;
        if (yk6Var instanceof ca00) {
            ca00Var = (ca00) yk6Var;
            int i = ca00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ca00Var.j = i - Level.ALL_INT;
            } else {
                ca00Var = new ca00(this, yk6Var);
            }
        } else {
            ca00Var = new ca00(this, yk6Var);
        }
        Object obj = ca00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ca00Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            Continuation continuation = null;
            ii1 ii1Var = new ii1(this, j, continuation, (byte) 28);
            lpn lpnVar = new lpn(2, continuation, (byte) 20);
            ca00Var.j = 1;
            objA = yzaVar.a(ii1Var, lpnVar, ca00Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        return thB == null ? new oyi((t900) objA) : new lyi(thB);
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        cv30 cv30Var = new cv30((b040) this.b, heyVar);
        d270 d270Var = (d270) ((mp50) mh1Var).getService();
        PendingIntent pendingIntent = (PendingIntent) this.c;
        SleepSegmentRequest sleepSegmentRequest = (SleepSegmentRequest) this.d;
        Parcel parcelE1 = d270Var.E1();
        rq40.b(parcelE1, pendingIntent);
        rq40.b(parcelE1, sleepSegmentRequest);
        parcelE1.writeStrongBinder(cv30Var);
        d270Var.n3(79, parcelE1);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ldu lduVar = (ldu) this.b;
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        synchronized (lduVar.a) {
            lduVar.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[LOOP:5: B:63:0x0158->B:167:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:60:0x014a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0150  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:71:0x017e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0193  */
    /* JADX WARN: Code duplicated, block: B:76:0x0198  */
    /* JADX WARN: Code duplicated, block: B:78:0x019c  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b0 A[LOOP:2: B:81:0x01aa->B:83:0x01b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0206  */
    public ArrayList q(mq10 mq10Var) {
        Size[] sizeArr;
        Size size;
        Size size2;
        er2 er2Var;
        Size sizeA;
        Rational rational;
        Iterator it;
        Rational rational2;
        ArrayList arrayList;
        HashMap mapT;
        Iterator it2;
        Iterator it3;
        i34 i34Var = (i34) this.b;
        dcg dcgVar = (dcg) mq10Var;
        List list = (List) dcgVar.b(dcg.K0, null);
        ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
        if (arrayList2 != null) {
            return arrayList2;
        }
        i8t i8tVar = (i8t) dcgVar.b(dcg.J0, null);
        List list2 = (List) dcgVar.b(dcg.I0, null);
        int iM = mq10Var.m();
        if (list2 == null) {
            sizeArr = null;
            break;
        }
        Iterator it4 = list2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                sizeArr = null;
                break;
            }
            Pair pair = (Pair) it4.next();
            if (((Integer) pair.first).intValue() == iM) {
                sizeArr = (Size[]) pair.second;
                break;
            }
        }
        List listAsList = sizeArr == null ? null : Arrays.asList(sizeArr);
        if (listAsList == null) {
            listAsList = i34Var.j(iM);
        }
        ArrayList arrayList3 = new ArrayList(listAsList);
        boolean z = true;
        Collections.sort(arrayList3, new zc5(true));
        if (arrayList3.isEmpty()) {
            chj.c0("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + iM + ".");
        }
        if (i8tVar != null) {
            Size size3 = (Size) ((dcg) mq10Var).b(dcg.H0, null);
            dcgVar.x();
            if (!((Boolean) mq10Var.b(mq10.f1, Boolean.FALSE)).booleanValue()) {
                int iM2 = mq10Var.m();
                if (i8tVar.c == 1) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(arrayList3);
                    arrayList4.addAll(i34Var.g(iM2));
                    Collections.sort(arrayList4, new zc5(true));
                    arrayList3 = arrayList4;
                }
            }
            chj.D("SupportedOutputSizesCollector", "useCaseConfig = " + mq10Var + ", candidateSizes = " + arrayList3);
            i8t i8tVar2 = (i8t) dcgVar.g(dcg.J0);
            Rational rational3 = (Rational) this.c;
            gjk gjkVar = i8tVar2.a;
            HashMap mapT2 = t(arrayList3);
            if (rational3 != null && rational3.getNumerator() < rational3.getDenominator()) {
                z = false;
            }
            gjkVar.getClass();
            Rational rationalS = s(0, z);
            ArrayList<Rational> arrayList5 = new ArrayList(mapT2.keySet());
            Collections.sort(arrayList5, new cw1(rationalS, rational3));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Rational rational4 : arrayList5) {
                linkedHashMap.put(rational4, (List) mapT2.get(rational4));
            }
            if (size3 != null) {
                Size size4 = uhw.a;
                int height = size3.getHeight() * size3.getWidth();
                Iterator it5 = linkedHashMap.keySet().iterator();
                while (it5.hasNext()) {
                    List<Size> list3 = (List) linkedHashMap.get((Rational) it5.next());
                    ArrayList arrayList6 = new ArrayList();
                    for (Size size5 : list3) {
                        if (uhw.a(size5) <= height) {
                            arrayList6.add(size5);
                        }
                    }
                    list3.clear();
                    list3.addAll(arrayList6);
                }
            }
            s2l s2lVar = i8tVar2.b;
            if (s2lVar != null) {
                Iterator it6 = linkedHashMap.keySet().iterator();
                while (it6.hasNext()) {
                    List list4 = (List) linkedHashMap.get((Rational) it6.next());
                    if (!list4.isEmpty() && s2lVar != s2l.r) {
                        boolean zContains = list4.contains(null);
                        list4.clear();
                        if (zContains) {
                            list4.add(null);
                        }
                    }
                }
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it7 = linkedHashMap.values().iterator();
            while (it7.hasNext()) {
                for (Size size6 : (List) it7.next()) {
                    if (!arrayList7.contains(size6)) {
                        arrayList7.add(size6);
                    }
                }
            }
            return arrayList7;
        }
        sgf sgfVar = (sgf) this.d;
        if (arrayList3.isEmpty()) {
            return arrayList3;
        }
        ArrayList<Size> arrayList8 = new ArrayList(arrayList3);
        Collections.sort(arrayList8, new zc5(true));
        ArrayList arrayList9 = new ArrayList();
        dcg dcgVar2 = (dcg) mq10Var;
        Size size7 = (Size) dcgVar2.b(dcg.H0, null);
        Size size8 = (Size) arrayList8.get(0);
        if (size7 == null) {
            size = size8;
        } else if (uhw.a(size8) < size7.getHeight() * size7.getWidth()) {
            size = size8;
        } else {
            size = size7;
        }
        Size sizeA2 = sgfVar.a(dcgVar2);
        Size size9 = uhw.b;
        int iA = uhw.a(size9);
        if (uhw.a(size) >= iA) {
            if (sizeA2 != null) {
                if (sizeA2.getHeight() * sizeA2.getWidth() < iA) {
                    size2 = sizeA2;
                }
            }
            for (Size size10 : arrayList8) {
                if (uhw.a(size10) <= size.getHeight() * size.getWidth()) {
                    if (size10.getHeight() * size10.getWidth() < uhw.a(size2) && !arrayList9.contains(size10)) {
                        arrayList9.add(size10);
                    }
                }
            }
            if (!arrayList9.isEmpty()) {
                vaz.n("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = ", size2, "\nmaxSize = ", size, "\ninitial size list: ", arrayList8);
                return null;
            }
            er2Var = dcg.B0;
            if (dcgVar2.e(er2Var)) {
                rational = s(((Integer) dcgVar2.g(er2Var)).intValue(), sgfVar.a);
            } else {
                sizeA = sgfVar.a(dcgVar2);
                if (sizeA != null) {
                    it = p(arrayList9).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            rational = new Rational(sizeA.getWidth(), sizeA.getHeight());
                            break;
                        }
                        rational2 = (Rational) it.next();
                        if (p62.a(rational2, sizeA)) {
                            rational = rational2;
                            break;
                        }
                    }
                } else {
                    rational = null;
                }
            }
            if (sizeA2 == null) {
                sizeA2 = (Size) dcgVar2.b(dcg.G0, null);
            }
            arrayList = new ArrayList();
            new HashMap();
            if (rational == null) {
                arrayList.addAll(arrayList9);
                if (sizeA2 != null) {
                    x(arrayList, sizeA2);
                    return arrayList;
                }
            } else {
                mapT = t(arrayList9);
                if (sizeA2 != null) {
                    it3 = mapT.keySet().iterator();
                    while (it3.hasNext()) {
                        x((List) mapT.get((Rational) it3.next()), sizeA2);
                    }
                }
                ArrayList arrayList10 = new ArrayList(mapT.keySet());
                Collections.sort(arrayList10, new cw1(rational, (Rational) sgfVar.d));
                it2 = arrayList10.iterator();
                while (it2.hasNext()) {
                    for (Size size11 : (List) mapT.get((Rational) it2.next())) {
                        if (!arrayList.contains(size11)) {
                            arrayList.add(size11);
                        }
                    }
                }
            }
            return arrayList;
        }
        size9 = uhw.a;
        size2 = size9;
        while (r2.hasNext()) {
            if (uhw.a(size10) <= size.getHeight() * size.getWidth()) {
                if (size10.getHeight() * size10.getWidth() < uhw.a(size2)) {
                }
            }
        }
        if (!arrayList9.isEmpty()) {
            vaz.n("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = ", size2, "\nmaxSize = ", size, "\ninitial size list: ", arrayList8);
            return null;
        }
        er2Var = dcg.B0;
        if (dcgVar2.e(er2Var)) {
            rational = s(((Integer) dcgVar2.g(er2Var)).intValue(), sgfVar.a);
        } else {
            sizeA = sgfVar.a(dcgVar2);
            if (sizeA != null) {
                it = p(arrayList9).iterator();
                while (true) {
                    if (it.hasNext()) {
                        rational = new Rational(sizeA.getWidth(), sizeA.getHeight());
                        break;
                    }
                    rational2 = (Rational) it.next();
                    if (p62.a(rational2, sizeA)) {
                        rational = rational2;
                        break;
                    }
                }
            } else {
                rational = null;
            }
        }
        if (sizeA2 == null) {
            sizeA2 = (Size) dcgVar2.b(dcg.G0, null);
        }
        arrayList = new ArrayList();
        new HashMap();
        if (rational == null) {
            arrayList.addAll(arrayList9);
            if (sizeA2 != null) {
                x(arrayList, sizeA2);
                return arrayList;
            }
        } else {
            mapT = t(arrayList9);
            if (sizeA2 != null) {
                it3 = mapT.keySet().iterator();
                while (it3.hasNext()) {
                    x((List) mapT.get((Rational) it3.next()), sizeA2);
                }
            }
            ArrayList arrayList11 = new ArrayList(mapT.keySet());
            Collections.sort(arrayList11, new cw1(rational, (Rational) sgfVar.d));
            it2 = arrayList11.iterator();
            while (it2.hasNext()) {
                while (r1.hasNext()) {
                    if (!arrayList.contains(size11)) {
                        arrayList.add(size11);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(long j, boolean z, yk6 yk6Var) {
        mvx mvxVar;
        mxt mxtVar;
        Object objA;
        long j2;
        if (yk6Var instanceof mvx) {
            mvxVar = (mvx) yk6Var;
            int i = mvxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                mvxVar.k = i - Level.ALL_INT;
            } else {
                mvxVar = new mvx(this, yk6Var);
            }
        } else {
            mvxVar = new mvx(this, yk6Var);
        }
        Object obj = mvxVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mvxVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            mxtVar = this;
            nvx nvxVar = new nvx(mxtVar, j, z, null);
            lpn lpnVar = new lpn(2, continuation, (byte) 15);
            mvxVar.h = j;
            mvxVar.k = 1;
            objA = yzaVar.a(nvxVar, lpnVar, mvxVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = mvxVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            mxtVar = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new oyi((wux) objA);
        }
        tfj.k(((ofy) mxtVar.d).a(), "SurfaceTypesRepositoryImpl", d6e.i(j2, "Failed to getSurfaceTypes for trailId "), thB, null, null, 24);
        return new lyi(thB);
    }

    public void u(mk1 mk1Var, g3w g3wVar, azv azvVar) throws Exception {
        g3wVar.getClass();
        azvVar.getClass();
        Class<azv> cls = azv.class;
        djv djvVar = new djv(0, azvVar, cls, "onLinkCopied", "onLinkCopied()V", 0, (byte) 19);
        int i = 0;
        int i2 = 0;
        djv djvVar2 = new djv(i2, azvVar, cls, "onAssetCopied", "onAssetCopied()V", i, (byte) 20);
        djv djvVar3 = new djv(i2, azvVar, cls, "onAssetSaved", "onAssetSaved()V", i, (byte) 21);
        djv djvVar4 = new djv(i2, azvVar, cls, "onAssetShareFailed", "onAssetShareFailed()V", i, (byte) 22);
        djv djvVar5 = new djv(i2, azvVar, cls, "onAssetShareFinished", "onAssetShareFinished()V", i, (byte) 23);
        djv djvVar6 = new djv(i2, azvVar, cls, "onShareCancelled", "onShareCancelled()V", i, (byte) 24);
        esu esuVar = new esu(1, azvVar, cls, "onChannelSelected", "onChannelSelected(Lcom/alltrails/infra/file/sharing/ui/ChannelValues;)V", i, HttpConstants.CR);
        if (g3wVar.equals(z2w.a)) {
            mk1Var.finish();
            return;
        }
        if (g3wVar instanceof b3w) {
            b3w b3wVar = (b3w) g3wVar;
            Object objD = tb20.D(mk1Var, b3wVar.b, b3wVar.a);
            ect ectVar = gct.c;
            if (!(objD instanceof fct)) {
                esuVar.invoke(new uh4(null, null, z7j.G(gyv.Link), oyv.e.d));
                djvVar.invoke();
            }
            Throwable thB = gct.b(objD);
            if (thB != null) {
                v("Failed to copy trail share link", thB);
                djvVar4.invoke();
                return;
            }
            return;
        }
        if (g3wVar instanceof a3w) {
            ln1.f0(vbh.B(mk1Var.getLifecycle()), null, null, new fu((Object) this, g3wVar, (Object) mk1Var, (Object) esuVar, (Object) djvVar2, (Object) djvVar4, (Continuation) null, (byte) 16), 3);
            return;
        }
        if (g3wVar instanceof d3w) {
            ln1.f0(vbh.B(mk1Var.getLifecycle()), null, null, new wxo((Object) this, g3wVar, (Object) esuVar, (Object) djvVar3, (Object) djvVar4, (Continuation) null, (byte) 12), 3);
            return;
        }
        if (g3wVar instanceof e3w) {
            ln1.f0(vbh.B(mk1Var.getLifecycle()), null, null, new zc6(this, (e3w) g3wVar, mk1Var, djvVar6, esuVar, djvVar5, djvVar4, (Continuation) null), 3);
            return;
        }
        if (g3wVar instanceof f3w) {
            ln1.f0(vbh.B(mk1Var.getLifecycle()), null, null, new fu((Object) this, g3wVar, (Object) mk1Var, (Object) esuVar, (Object) djvVar5, (Object) djvVar4, (Continuation) null, (byte) 17), 3);
        } else if (g3wVar.equals(c3w.a)) {
            mk1Var.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
        } else {
            k530.a();
        }
    }

    public void v(String str, Throwable th) throws Exception {
        ofy ofyVar = (ofy) this.d;
        daz dazVar = eaz.V0;
        Set setB = luv.b(s2l.u);
        dazVar.getClass();
        setB.getClass();
        caz cazVar = new caz("ShareUiEffectHandler", setB);
        ofyVar.f(cazVar);
        try {
            tfj.k(new laz(ofyVar, cazVar).d, "ShareUiEffectHandler", str, th, null, null, 24);
            ofyVar.c(cazVar);
        } catch (Exception e2) {
            ofyVar.e(cazVar);
            throw e2;
        }
    }

    public void w(Object obj) {
        long jF = zfj.F();
        if (jF == vry.a) {
            this.d = obj;
            return;
        }
        synchronized (this.c) {
            pry pryVar = (pry) ((AtomicReference) this.b).get();
            int iA = pryVar.a(jF);
            if (iA >= 0) {
                pryVar.c[iA] = obj;
            } else {
                ((AtomicReference) this.b).set(pryVar.b(jF, obj));
                Unit unit = Unit.a;
            }
        }
    }

    public void y(boolean z) {
        bqj bqjVar = new bqj();
        if (z) {
        }
        ((hz0) this.b).a(bqjVar.b());
        z3d z3dVarA = z3d.a();
        z3dVarA.getClass();
        z3dVarA.b("satellite_mode", String.valueOf(z));
    }

    public void z(Activity activity) {
        if (activity != null) {
            this.b = activity;
        } else {
            k530.j("Null activity");
        }
    }

    public mxt(List list) {
        this.b = list;
        this.c = new xs30[list.size()];
        this.d = new uy2(new j3h((Object) this, (byte) 28));
    }

    public mxt(vgu vguVar, ub2 ub2Var, maz mazVar) {
        vguVar.getClass();
        mazVar.getClass();
        this.b = vguVar;
        this.c = ub2Var;
        this.d = mazVar;
    }

    public mxt(hz0 hz0Var, ozq ozqVar, TelephonyManager telephonyManager) {
        hz0Var.getClass();
        ozqVar.getClass();
        telephonyManager.getClass();
        this.b = hz0Var;
        this.c = ozqVar;
        this.d = telephonyManager;
    }

    public mxt(nq00 nq00Var, s0o s0oVar, io6 io6Var) {
        nq00Var.getClass();
        s0oVar.getClass();
        io6Var.getClass();
        this.b = nq00Var;
        this.c = s0oVar;
        this.d = io6Var;
    }

    public mxt(zt9 zt9Var, f2w f2wVar, ofy ofyVar) {
        ofyVar.getClass();
        this.b = zt9Var;
        this.c = f2wVar;
        this.d = ofyVar;
    }

    public mxt(byte b) {
        switch (b) {
            case 23:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                break;
            default:
                this.b = new AtomicReference(coj.h);
                this.c = new Object();
                break;
        }
    }

    public /* synthetic */ mxt(Object obj, Object obj2, Object obj3) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ mxt(cpy cpyVar, cpy cpyVar2, int i) {
        this(cpyVar, (i & 2) != 0 ? null : cpyVar2, (Integer) null);
    }

    public mxt(cpy cpyVar, cpy cpyVar2, Integer num) {
        cpyVar.getClass();
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = num;
    }
}
