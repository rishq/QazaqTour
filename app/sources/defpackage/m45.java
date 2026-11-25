package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import androidx.recyclerview.widget.h;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import com.qazaqtour.model.MapIdentifier;
import com.google.android.material.datepicker.MaterialCalendar;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m45 implements ryj {
    public static final t1p j = new t1p();
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public m45(Context context, byte b) {
        String fctVar;
        Object fctVar2;
        switch (b) {
            case 13:
                this.b = context;
                this.c = String.valueOf(Process.myPid());
                try {
                    ect ectVar = gct.c;
                    fctVar = Application.getProcessName();
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                this.d = (String) (fctVar instanceof fct ? "unknown" : fctVar);
                this.e = jwo.j(Build.VERSION.SDK_INT, "Android ", Build.VERSION.RELEASE, " (API ", ")");
                String str = Build.MANUFACTURER;
                str.getClass();
                this.f = str;
                String str2 = Build.MODEL;
                str2.getClass();
                this.g = str2;
                this.h = String.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) * 1000);
                try {
                    Object systemService = ((Context) this.b).getSystemService(ggz.ACTIVITY);
                    systemService.getClass();
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    fctVar2 = String.valueOf(memoryInfo.totalMem);
                } catch (Throwable th2) {
                    ect ectVar3 = gct.c;
                    fctVar2 = new fct(th2);
                }
                this.i = (String) (fctVar2 instanceof fct ? "unknown" : fctVar2);
                break;
            default:
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(bb20.x0(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), uvr.u);
                this.b = uy2.c(typedArrayObtainStyledAttributes.getResourceId(3, 0), context);
                this.h = uy2.c(typedArrayObtainStyledAttributes.getResourceId(1, 0), context);
                this.c = uy2.c(typedArrayObtainStyledAttributes.getResourceId(2, 0), context);
                this.d = uy2.c(typedArrayObtainStyledAttributes.getResourceId(4, 0), context);
                ColorStateList colorStateListA = j740.A(context, typedArrayObtainStyledAttributes, 6);
                this.e = uy2.c(typedArrayObtainStyledAttributes.getResourceId(8, 0), context);
                this.f = uy2.c(typedArrayObtainStyledAttributes.getResourceId(7, 0), context);
                this.g = uy2.c(typedArrayObtainStyledAttributes.getResourceId(9, 0), context);
                Paint paint = new Paint();
                this.i = paint;
                paint.setColor(colorStateListA.getDefaultColor());
                typedArrayObtainStyledAttributes.recycle();
                break;
        }
    }

    public static r7i a(m45 m45Var, l8i l8iVar, t44 t44Var, ov9 ov9Var) {
        r7i r7iVarF;
        Collection collectionUnmodifiableCollection;
        boolean zContains;
        tb60 tb60Var = tb60.e;
        Trace.beginSection(u9z.f("CX:bindToLifecycle-internal"));
        try {
            egj.R();
            n54 n54Var = (n54) m45Var.f;
            n54Var.getClass();
            k34 k34VarC = t44Var.c(n54Var.a.c());
            k34VarC.getClass();
            k34VarC.o(true);
            aq aqVarN = m45Var.n(t44Var);
            gt2 gt2Var = ((j24) aqVarN.c).b;
            String strC = aqVarN.a.c();
            strC.getClass();
            h34 h34Var = new h34(iz4.l(strC), gt2Var);
            xs4 xs4Var = (xs4) m45Var.e;
            synchronized (xs4Var.d) {
                r7iVarF = (r7i) ((HashMap) xs4Var.c).get(new wt2(System.identityHashCode(l8iVar), h34Var));
            }
            xs4 xs4Var2 = (xs4) m45Var.e;
            synchronized (xs4Var2.d) {
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(((HashMap) xs4Var2.c).values());
            }
            for (iq10 iq10Var : (List) ov9Var.g) {
                for (Object obj : collectionUnmodifiableCollection) {
                    obj.getClass();
                    r7i r7iVar = (r7i) obj;
                    synchronized (r7iVar.b) {
                        zContains = ((ArrayList) r7iVar.d.w()).contains(iq10Var);
                    }
                    if (zContains && !Intrinsics.f(r7iVar.i(), l8iVar)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{iq10Var}, 1)));
                    }
                }
            }
            if (r7iVarF == null) {
                xs4 xs4Var3 = (xs4) m45Var.e;
                n54 n54Var2 = (n54) m45Var.f;
                n54Var2.getClass();
                n640 n640Var = n54Var2.k;
                if (n640Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                r7iVarF = xs4Var3.f(l8iVar, new i54(k34VarC, null, aqVarN, null, tb60Var, tb60Var, (ly3) n640Var.d, (zxm) n640Var.f, (pq10) n640Var.e));
            }
            if (!((List) ov9Var.g).isEmpty()) {
                xs4 xs4Var4 = (xs4) m45Var.e;
                n54 n54Var3 = (n54) m45Var.f;
                n54Var3.getClass();
                oy3 oy3Var = n54Var3.g;
                if (oy3Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                xs4Var4.c(r7iVarF, ov9Var, oy3Var.b);
                ((HashSet) m45Var.i).add(new wt2(System.identityHashCode(l8iVar), h34Var));
            }
            Trace.endSection();
            return r7iVarF;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // defpackage.ryj
    public void B(syj syjVar) {
        tmk tmkVar = new tmk(new api(syjVar, HttpConstants.CR));
        ftg ftgVar = (ftg) this.c;
        y50 y50Var = (y50) this.d;
        olw olwVar = (olw) this.e;
        byte b = 14;
        au6 au6Var = new au6(new ai((Object) ftgVar, (Object) y50Var, (Object) olwVar, this.f, (byte) 12), b);
        byte b2 = 0;
        gnk gnkVarE = new ank(tmkVar, au6Var, b2).e(tvu.a);
        gif gifVar = tvu.e;
        cn1.d0(gifVar, "scheduler is null");
        gnk gnkVar = new gnk(gnkVarE, gifVar, b2);
        MapIdentifier mapIdentifier = (MapIdentifier) this.g;
        l8i l8iVar = (l8i) this.b;
        ut3.l0(gnkVar.b(new m00(new ai(ftgVar, mapIdentifier, olwVar, l8iVar, HttpConstants.CR), b), new m00(new yb8(ftgVar, (Context) this.h, (cm9) this.i), (byte) 15), new i8c((byte) 1)), l8iVar);
    }

    public void b() {
        njs njsVar;
        zm5 zm5Var = (zm5) this.b;
        Iterator it = ((ArrayList) this.f).iterator();
        while (true) {
            if (!it.hasNext()) {
                njsVar = njs.ALLOW;
                break;
            }
            cvm cvmVar = (cvm) it.next();
            njs stateRestorationPolicy = cvmVar.c.getStateRestorationPolicy();
            njsVar = njs.PREVENT;
            if (stateRestorationPolicy == njsVar || (stateRestorationPolicy == njs.PREVENT_WHEN_EMPTY && cvmVar.e == 0)) {
                break;
            }
        }
        if (njsVar != zm5Var.getStateRestorationPolicy()) {
            zm5Var.a(njsVar);
        }
    }

    public int c(cvm cvmVar) {
        cvm cvmVar2;
        Iterator it = ((ArrayList) this.f).iterator();
        int i = 0;
        while (it.hasNext() && (cvmVar2 = (cvm) it.next()) != cvmVar) {
            i += cvmVar2.e;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object d(b40 b40Var, t4i t4iVar, yk6 yk6Var) {
        pme pmeVar;
        t4i t4iVar2;
        b1a b1aVar;
        if (yk6Var instanceof pme) {
            pmeVar = (pme) yk6Var;
            int i = pmeVar.l;
            if ((i & Level.ALL_INT) != 0) {
                pmeVar.l = i - Level.ALL_INT;
            } else {
                pmeVar = new pme(this, yk6Var);
            }
        } else {
            pmeVar = new pme(this, yk6Var);
        }
        Object objA = pmeVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pmeVar.l;
        byte b = 2;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objA);
            if (t4iVar != null) {
                dz2 dz2Var = (dz2) this.d;
                pmeVar.h = b40Var;
                pmeVar.i = t4iVar;
                pmeVar.l = 1;
                objA = dz2Var.a(pmeVar);
                if (objA != vo6Var) {
                }
                return vo6Var;
            }
            return null;
        }
        if (i2 == 1) {
            t4iVar = pmeVar.i;
            b40Var = pmeVar.h;
            hzg.W(objA);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t4iVar2 = pmeVar.i;
            hzg.W(objA);
        }
        b1aVar = (b1a) objA;
        if (b1aVar != null) {
            return new xa4(b1aVar, t4iVar2);
        }
        return null;
        if (((Boolean) objA).booleanValue()) {
            d1a d1aVar = (d1a) this.e;
            pmeVar.h = null;
            pmeVar.i = t4iVar;
            pmeVar.l = 2;
            objA = ln1.K0(d1aVar.c, new mf9(b40Var, d1aVar, continuation, b), pmeVar);
            if (objA != vo6Var) {
                t4iVar2 = t4iVar;
                b1aVar = (b1a) objA;
                if (b1aVar != null) {
                    return new xa4(b1aVar, t4iVar2);
                }
            }
            return vo6Var;
        }
        return null;
    }

    public zd5 e(fdk fdkVar, s0k s0kVar, olw olwVar, cx0 cx0Var) {
        fdkVar.getClass();
        s0kVar.getClass();
        return new zd5(new rew(new ve(fdkVar, HttpConstants.CR), (byte) 1), new bis(new gk(this, s0kVar, fdkVar, olwVar, cx0Var, (byte) 17), (byte) 28), (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0194  */
    /* JADX WARN: Code duplicated, block: B:42:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0247  */
    /* JADX WARN: Code duplicated, block: B:54:0x0279  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Serializable f(b40 b40Var, List list, t4i t4iVar, yk6 yk6Var) {
        qme qmeVar;
        ab4 ab4Var;
        List list2;
        b40 b40Var2;
        t4i t4iVar2;
        ya4 ya4Var;
        List list3;
        List list4;
        y3q y3qVar;
        List listK;
        b40 b40Var3;
        List listK2;
        Object objX;
        List list5;
        List list6;
        List list7;
        List listK3;
        Object objW;
        List list8;
        List list9;
        List list10;
        List list11;
        List list12;
        if (yk6Var instanceof qme) {
            qmeVar = (qme) yk6Var;
            int i = qmeVar.r;
            if ((i & Level.ALL_INT) != 0) {
                qmeVar.r = i - Level.ALL_INT;
            } else {
                qmeVar = new qme(this, yk6Var);
            }
        } else {
            qmeVar = new qme(this, yk6Var);
        }
        Object objD = qmeVar.p;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qmeVar.r;
        if (i2 == 0) {
            hzg.W(objD);
            ri1 ri1Var = ri1.a;
            Context context = (Context) this.b;
            ri1Var.getClass();
            String strA = ri1.a(context);
            String strValueOf = String.valueOf(b40Var.getRemoteId());
            String strA2 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
            vdx vdxVar = vdx.Combo;
            String strC = dl5.C(strA, strValueOf, strA2, vdxVar.getOuterWidthPx(), vdxVar.getInnerWidthPx());
            String strValueOf2 = String.valueOf(b40Var.getRemoteId());
            String strA3 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
            vdx vdxVar2 = vdx.Polyline;
            String strC2 = dl5.C(strA, strValueOf2, strA3, vdxVar2.getOuterWidthPx(), vdxVar2.getInnerWidthPx());
            strC.getClass();
            strC2.getClass();
            List listC = a.c(new wa4(strC));
            List listC2 = a.c(new cb4(strC2));
            wq10 user = b40Var.getUser();
            if (user != null) {
                long remoteId = user.getRemoteId();
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        y3qVar = null;
                        break;
                    }
                    y3qVar = ((a4q) it.next()).d;
                } while (y3qVar == null);
                if (y3qVar != null) {
                    feg fegVar = feg.c;
                    ydg ydgVar = null;
                    boolean z = false;
                    k92 k92Var = null;
                    boolean z2 = false;
                    Boolean bool = null;
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    String str4 = null;
                    String str5 = new oeg(strA, d6e.j(remoteId, "v3/profile_photos/", "/image"), fegVar, null, null, z, k92Var, true, z2, bool, str, str2, str3, str4, ydgVar, 65400).p;
                    str5.getClass();
                    String str6 = new oeg(strA, d6e.j(y3qVar.a, "photos/", "/image"), fegVar, tdg.b, "", z, k92Var, false, z2, bool, str, str2, str3, str4, ydgVar, 65504).p;
                    str6.getClass();
                    ab4Var = new ab4(str5, str6);
                } else {
                    ab4Var = null;
                }
            } else {
                ab4Var = null;
            }
            List listK4 = iz4.k(ab4Var);
            ki8 ki8Var = (ki8) this.c;
            qmeVar.h = b40Var;
            qmeVar.i = t4iVar;
            qmeVar.j = listC;
            qmeVar.k = listC2;
            qmeVar.l = listK4;
            ya4 ya4Var2 = ya4.a;
            qmeVar.m = ya4Var2;
            qmeVar.n = null;
            qmeVar.r = 1;
            Object objB = ki8Var.a.b(ggc.FallFoliageShareAsset, qmeVar);
            if (objB != vo6Var) {
                list2 = listC2;
                b40Var2 = b40Var;
                t4iVar2 = t4iVar;
                ya4Var = ya4Var2;
                list3 = listC;
                list4 = listK4;
                objD = objB;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            ya4Var = (ya4) qmeVar.m;
            List list13 = qmeVar.l;
            List list14 = qmeVar.k;
            List list15 = qmeVar.j;
            t4iVar2 = qmeVar.i;
            b40Var2 = qmeVar.h;
            hzg.W(objD);
            list4 = list13;
            list2 = list14;
            list3 = list15;
        } else {
            if (i2 == 2) {
                listK = (List) qmeVar.m;
                list4 = qmeVar.l;
                list2 = qmeVar.k;
                list3 = qmeVar.j;
                b40Var3 = qmeVar.h;
                hzg.W(objD);
                listK2 = iz4.k(objD);
                qmeVar.h = b40Var3;
                qmeVar.i = null;
                qmeVar.j = list3;
                qmeVar.k = list2;
                qmeVar.l = list4;
                qmeVar.m = listK;
                qmeVar.n = listK2;
                qmeVar.r = 3;
                objX = x(b40Var3, qmeVar);
                if (objX != vo6Var) {
                    list5 = listK;
                    list6 = listK2;
                    objD = objX;
                    list7 = list4;
                    listK3 = iz4.k(objD);
                    qmeVar.h = null;
                    qmeVar.i = null;
                    qmeVar.j = list3;
                    qmeVar.k = list2;
                    qmeVar.l = list7;
                    qmeVar.m = list5;
                    qmeVar.n = list6;
                    qmeVar.o = listK3;
                    qmeVar.r = 4;
                    objW = w(b40Var3, qmeVar);
                    if (objW != vo6Var) {
                        objD = objW;
                        list8 = listK3;
                        list9 = list6;
                        list10 = list5;
                        list11 = list2;
                        list12 = list3;
                    }
                }
                return vo6Var;
            }
            if (i2 == 3) {
                list6 = qmeVar.n;
                list5 = (List) qmeVar.m;
                list4 = qmeVar.l;
                list2 = qmeVar.k;
                list3 = qmeVar.j;
                b40Var3 = qmeVar.h;
                hzg.W(objD);
                list7 = list4;
                listK3 = iz4.k(objD);
                qmeVar.h = null;
                qmeVar.i = null;
                qmeVar.j = list3;
                qmeVar.k = list2;
                qmeVar.l = list7;
                qmeVar.m = list5;
                qmeVar.n = list6;
                qmeVar.o = listK3;
                qmeVar.r = 4;
                objW = w(b40Var3, qmeVar);
                if (objW != vo6Var) {
                    objD = objW;
                    list8 = listK3;
                    list9 = list6;
                    list10 = list5;
                    list11 = list2;
                    list12 = list3;
                }
                return vo6Var;
            }
            if (i2 != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list8 = qmeVar.o;
            list9 = qmeVar.n;
            list10 = (List) qmeVar.m;
            list7 = qmeVar.l;
            list11 = qmeVar.k;
            list12 = qmeVar.j;
            hzg.W(objD);
        }
        return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list10, list9), list8), iz4.k(objD)), list12), list7), a.c(eb4.a)), list11);
        if (((Boolean) objD).booleanValue()) {
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            locale.getClass();
            if (!Intrinsics.f(locale.getCountry(), "US")) {
                ya4Var = null;
            }
        } else {
            ya4Var = null;
        }
        listK = iz4.k(ya4Var);
        qmeVar.h = b40Var2;
        qmeVar.i = null;
        qmeVar.j = list3;
        qmeVar.k = list2;
        qmeVar.l = list4;
        qmeVar.m = listK;
        qmeVar.n = null;
        qmeVar.r = 2;
        objD = d(b40Var2, t4iVar2, qmeVar);
        if (objD != vo6Var) {
            b40Var3 = b40Var2;
            listK2 = iz4.k(objD);
            qmeVar.h = b40Var3;
            qmeVar.i = null;
            qmeVar.j = list3;
            qmeVar.k = list2;
            qmeVar.l = list4;
            qmeVar.m = listK;
            qmeVar.n = listK2;
            qmeVar.r = 3;
            objX = x(b40Var3, qmeVar);
            if (objX != vo6Var) {
                list5 = listK;
                list6 = listK2;
                objD = objX;
                list7 = list4;
                listK3 = iz4.k(objD);
                qmeVar.h = null;
                qmeVar.i = null;
                qmeVar.j = list3;
                qmeVar.k = list2;
                qmeVar.l = list7;
                qmeVar.m = list5;
                qmeVar.n = list6;
                qmeVar.o = listK3;
                qmeVar.r = 4;
                objW = w(b40Var3, qmeVar);
                if (objW != vo6Var) {
                    objD = objW;
                    list8 = listK3;
                    list9 = list6;
                    list10 = list5;
                    list11 = list2;
                    list12 = list3;
                    return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list10, list9), list8), iz4.k(objD)), list12), list7), a.c(eb4.a)), list11);
                }
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r9 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r9 == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(defpackage.tev r8, defpackage.yk6 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.zve
            if (r0 == 0) goto L13
            r0 = r9
            zve r0 = (defpackage.zve) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            zve r0 = new zve
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L40
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.hzg.W(r9)
            goto L89
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r6
        L34:
            tev r8 = r0.h
            defpackage.hzg.W(r9)
            goto L7a
        L3a:
            tev r8 = r0.h
            defpackage.hzg.W(r9)
            goto L56
        L40:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r7.b
            yif r9 = (defpackage.yif) r9
            tfe r2 = defpackage.tfe.b
            r0.h = r8
            r0.k = r5
            zif r9 = (defpackage.zif) r9
            java.lang.Object r9 = r9.b(r2, r0)
            if (r9 != r1) goto L56
            goto L88
        L56:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L60
        L5e:
            r9 = r6
            goto L7c
        L60:
            java.lang.Object r9 = r7.c
            s0o r9 = (defpackage.s0o) r9
            boolean r9 = r9.isConnected()
            if (r9 != 0) goto L6b
            goto L5e
        L6b:
            java.lang.Object r9 = r7.d
            anc r9 = (defpackage.anc) r9
            r0.h = r8
            r0.k = r4
            java.lang.Object r9 = r9.t(r0)
            if (r9 != r1) goto L7a
            goto L88
        L7a:
            vie r9 = (defpackage.vie) r9
        L7c:
            if (r9 == 0) goto L8e
            r0.h = r6
            r0.k = r3
            java.lang.Object r9 = r7.u(r9, r8, r0)
            if (r9 != r1) goto L89
        L88:
            return r1
        L89:
            efv r9 = (defpackage.efv) r9
            if (r9 == 0) goto L8e
            return r9
        L8e:
            dfv r7 = defpackage.dfv.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.g(tev, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object h(lvw lvwVar, yh00 yh00Var, yk6 yk6Var) throws Throwable {
        iye iyeVar;
        lvw lvwVar2;
        xkz xkzVar;
        String str;
        if (yk6Var instanceof iye) {
            iyeVar = (iye) yk6Var;
            int i = iyeVar.l;
            if ((i & Level.ALL_INT) != 0) {
                iyeVar.l = i - Level.ALL_INT;
            } else {
                iyeVar = new iye(this, yk6Var);
            }
        } else {
            iyeVar = new iye(this, yk6Var);
        }
        iye iyeVar2 = iyeVar;
        Object objI = iyeVar2.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = iyeVar2.l;
        if (i2 == 0) {
            hzg.W(objI);
            tfj.b(lvwVar.d, "GetTrailViaCanonicalId", "ID=" + v30.d(yh00Var.d) + ", Caller=" + yh00Var.e, null, 12);
            long j2 = yh00Var.d;
            iyeVar2.h = lvwVar;
            iyeVar2.i = yh00Var;
            iyeVar2.l = 1;
            objI = i(lvwVar, j2, iyeVar2);
            if (objI != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            yh00Var = iyeVar2.i;
            lvwVar = iyeVar2.h;
            hzg.W(objI);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar2 = iyeVar2.h;
            hzg.W(objI);
        }
        xkzVar = (xkz) objI;
        if (xkzVar != null) {
            if (xkzVar instanceof wkz) {
                tfj.b(lvwVar2.d, "GetTrailViaCanonicalId", "onTrailFetchSuccess", null, 12);
                return xkzVar;
            }
            if (xkzVar instanceof skz) {
                tfj.b(lvwVar2.d, "GetTrailViaCanonicalId", "No network available to fetch trail", null, 12);
                return xkzVar;
            }
            if (xkzVar instanceof rkz) {
                kvw kvwVar = lvwVar2.d;
                str = ((rkz) xkzVar).a;
                if (str == null) {
                    str = "Unknown error";
                }
                tfj.b(kvwVar, "GetTrailViaCanonicalId", "onTrailFetchError: ".concat(str), null, 12);
                return xkzVar;
            }
        }
        k530.a();
        return null;
        yh00 yh00Var2 = yh00Var;
        g6j g6jVar = (g6j) objI;
        boolean zIsConnected = ((s0o) this.i).isConnected();
        kpc kpcVar = yh00Var2.f;
        thj thjVar = yh00Var2.h;
        f6j f6jVarA = g6jVar.a(kpcVar, thjVar);
        if (!(f6jVarA instanceof d6j)) {
            lvw lvwVar3 = lvwVar;
            if (!(f6jVarA instanceof e6j)) {
                k530.a();
                return null;
            }
            tfj.b(lvwVar3.d, "GetTrailViaCanonicalId", "No need to fetch trail from network", null, 12);
            kpc kpcVar2 = yh00Var2.f;
            t60 t60Var = g6jVar.a;
            if (t60Var == null) {
                return new rkz("LocalResult: trail could not convert");
            }
            f6j f6jVarA2 = g6jVar.a(kpcVar2, thjVar);
            if (f6jVarA2 instanceof e6j) {
                return new ukz(t60Var);
            }
            if (f6jVarA2 instanceof d6j) {
                return new vkz(t60Var);
            }
            k530.a();
            return null;
        }
        iyeVar2.h = lvwVar;
        iyeVar2.i = null;
        iyeVar2.l = 2;
        lvw lvwVar4 = lvwVar;
        objI = j(lvwVar4, yh00Var2, (d6j) f6jVarA, g6jVar, zIsConnected, iyeVar2);
        if (objI != obj) {
            lvwVar2 = lvwVar4;
            xkzVar = (xkz) objI;
            if (xkzVar != null) {
                if (xkzVar instanceof wkz) {
                    tfj.b(lvwVar2.d, "GetTrailViaCanonicalId", "onTrailFetchSuccess", null, 12);
                    return xkzVar;
                }
                if (xkzVar instanceof skz) {
                    tfj.b(lvwVar2.d, "GetTrailViaCanonicalId", "No network available to fetch trail", null, 12);
                    return xkzVar;
                }
                if (xkzVar instanceof rkz) {
                    kvw kvwVar2 = lvwVar2.d;
                    str = ((rkz) xkzVar).a;
                    if (str == null) {
                        str = "Unknown error";
                    }
                    tfj.b(kvwVar2, "GetTrailViaCanonicalId", "onTrailFetchError: ".concat(str), null, 12);
                    return xkzVar;
                }
            }
            k530.a();
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(lvw lvwVar, long j2, yk6 yk6Var) throws Throwable {
        jye jyeVar;
        String str;
        Throwable th;
        lvw lvwVar2;
        if (yk6Var instanceof jye) {
            jyeVar = (jye) yk6Var;
            int i = jyeVar.m;
            if ((i & Level.ALL_INT) != 0) {
                jyeVar.m = i - Level.ALL_INT;
            } else {
                jyeVar = new jye(this, yk6Var);
            }
        } else {
            jyeVar = new jye(this, yk6Var);
        }
        Object objK0 = jyeVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jyeVar.m;
        if (i2 == 0) {
            hzg.W(objK0);
            ofy ofyVar = lvwVar.a;
            eaz eazVar = lvwVar.b;
            str = "fetchFromDatabase";
            ruw ruwVar = new ruw("fetchFromDatabase", lvwVar.c);
            lvw lvwVar3 = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("fetchFromDatabase", lvwVar.a.o(), eazVar, ruwVar);
            try {
                io6 io6Var = (io6) this.f;
                try {
                    pb6 pb6Var = new pb6(lvwVar3, this, j2, null);
                    jyeVar.h = lvwVar;
                    jyeVar.i = "fetchFromDatabase";
                    jyeVar.j = lvwVar3;
                    jyeVar.m = 1;
                    objK0 = ln1.K0(io6Var, pb6Var, jyeVar);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                    lvwVar2 = lvwVar3;
                    g6j g6jVar = (g6j) objK0;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return g6jVar;
                } catch (Throwable th2) {
                    th = th2;
                    lvwVar2 = lvwVar3;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar2 = jyeVar.j;
            String str2 = jyeVar.i;
            lvw lvwVar4 = jyeVar.h;
            try {
                hzg.W(objK0);
                str = str2;
                lvwVar = lvwVar4;
                try {
                    g6j g6jVar2 = (g6j) objK0;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return g6jVar2;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                str = str2;
                lvwVar = lvwVar4;
            }
        }
        phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public Object j(lvw lvwVar, yh00 yh00Var, d6j d6jVar, g6j g6jVar, boolean z, yk6 yk6Var) throws Throwable {
        kye kyeVar;
        String str;
        lvw lvwVar2;
        if (yk6Var instanceof kye) {
            kyeVar = (kye) yk6Var;
            int i = kyeVar.m;
            if ((i & Level.ALL_INT) != 0) {
                kyeVar.m = i - Level.ALL_INT;
            } else {
                kyeVar = new kye(this, yk6Var);
            }
        } else {
            kyeVar = new kye(this, yk6Var);
        }
        Object objK0 = kyeVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kyeVar.m;
        if (i2 == 0) {
            hzg.W(objK0);
            ofy ofyVar = lvwVar.a;
            eaz eazVar = lvwVar.b;
            str = "fetchFromNetwork";
            ruw ruwVar = new ruw("fetchFromNetwork", lvwVar.c);
            lvw lvwVar3 = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("fetchFromNetwork", lvwVar.a.o(), eazVar, ruwVar);
            try {
                io6 io6Var = (io6) this.f;
                try {
                    lye lyeVar = new lye(d6jVar, z, this, lvwVar3, yh00Var, g6jVar, null);
                    kyeVar.h = lvwVar;
                    kyeVar.i = "fetchFromNetwork";
                    kyeVar.j = lvwVar3;
                    kyeVar.m = 1;
                    objK0 = ln1.K0(io6Var, lyeVar, kyeVar);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                    lvwVar2 = lvwVar3;
                    xkz xkzVar = (xkz) objK0;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return xkzVar;
                } catch (Throwable th) {
                    th = th;
                    lvwVar2 = lvwVar3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar2 = kyeVar.j;
            String str2 = kyeVar.i;
            lvw lvwVar4 = kyeVar.h;
            try {
                hzg.W(objK0);
                str = str2;
                lvwVar = lvwVar4;
                try {
                    xkz xkzVar2 = (xkz) objK0;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return xkzVar2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                str = str2;
                lvwVar = lvwVar4;
            }
        }
        phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object k(tev tevVar, yk6 yk6Var) throws Throwable {
        awe aweVar;
        bfv bfvVar;
        if (yk6Var instanceof awe) {
            aweVar = (awe) yk6Var;
            int i = aweVar.k;
            if ((i & Level.ALL_INT) != 0) {
                aweVar.k = i - Level.ALL_INT;
            } else {
                aweVar = new awe(this, yk6Var);
            }
        } else {
            aweVar = new awe(this, yk6Var);
        }
        Object obj = aweVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = aweVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            Pair pair = (Pair) this.h;
            if (pair == null) {
                bfvVar = null;
            } else {
                if (!Intrinsics.f((tev) pair.b, tevVar)) {
                    pair = null;
                }
                if (pair != null) {
                    bfvVar = (bfv) pair.c;
                } else {
                    bfvVar = null;
                }
            }
            this.h = bfvVar != null ? new Pair(tevVar, bfvVar) : null;
            if (bfvVar != null) {
                return bfvVar;
            }
            aweVar.h = tevVar;
            aweVar.k = 1;
            if (cn1.I(1000L, aweVar) != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tevVar = aweVar.h;
        hzg.W(obj);
        aweVar.h = null;
        aweVar.k = 2;
        Object objG = g(tevVar, aweVar);
        return objG == obj2 ? obj2 : objG;
    }

    public an5 l(int i) {
        an5 an5Var = (an5) this.g;
        if (an5Var.a) {
            an5Var = new an5();
        } else {
            an5Var.a = true;
        }
        int i2 = i;
        for (cvm cvmVar : (ArrayList) this.f) {
            int i3 = cvmVar.e;
            if (i3 > i2) {
                an5Var.c = cvmVar;
                an5Var.b = i2;
                break;
            }
            i2 -= i3;
        }
        if (((cvm) an5Var.c) != null) {
            return an5Var;
        }
        k530.l(fbu.f(i, "Cannot find wrapper for "));
        return null;
    }

    public j24 m(t44 t44Var) {
        Iterator it = t44Var.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            gt2 gt2Var = a7i.b;
            if (!Intrinsics.f(gt2Var, gt2Var)) {
                synchronized (d5c.a) {
                }
                ((Context) this.g).getClass();
            }
        }
        return k24.a;
    }

    public aq n(t44 t44Var) {
        Object aqVar;
        Trace.beginSection(u9z.f("CX:getCameraInfo"));
        try {
            n54 n54Var = (n54) this.f;
            n54Var.getClass();
            i34 i34VarG = t44Var.c(n54Var.a.c()).g();
            i34VarG.getClass();
            j24 j24VarM = m(t44Var);
            String strC = i34VarG.c();
            strC.getClass();
            h34 h34Var = new h34(iz4.l(strC), j24VarM.b);
            synchronized (this.b) {
                try {
                    aqVar = ((HashMap) this.h).get(h34Var);
                    if (aqVar == null) {
                        aqVar = new aq(i34VarG, j24VarM);
                        ((HashMap) this.h).put(h34Var, aqVar);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            aq aqVar2 = (aq) aqVar;
            Trace.endSection();
            return aqVar2;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ba A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:13:0x002f, B:26:0x00b4, B:28:0x00ba, B:29:0x00c2, B:31:0x00c6, B:33:0x00ca), top: B:47:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:13:0x002f, B:26:0x00b4, B:28:0x00ba, B:29:0x00c2, B:31:0x00c6, B:33:0x00ca), top: B:47:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c6 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:13:0x002f, B:26:0x00b4, B:28:0x00ba, B:29:0x00c2, B:31:0x00c6, B:33:0x00ca), top: B:47:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #2 {all -> 0x0038, blocks: (B:13:0x002f, B:26:0x00b4, B:28:0x00ba, B:29:0x00c2, B:31:0x00c6, B:33:0x00ca), top: B:47:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public Object o(lvw lvwVar, long j2, oxe oxeVar, kpc kpcVar, yk6 yk6Var) throws Throwable {
        mye myeVar;
        lvw lvwVar2;
        lvw lvwVar3;
        String str;
        Object objA;
        lvw lvwVar4;
        Throwable thB;
        Object rkzVar;
        Object ukzVar;
        lvw lvwVar5 = lvwVar;
        if (yk6Var instanceof mye) {
            myeVar = (mye) yk6Var;
            int i = myeVar.m;
            if ((i & Level.ALL_INT) != 0) {
                myeVar.m = i - Level.ALL_INT;
            } else {
                myeVar = new mye(this, yk6Var);
            }
        } else {
            myeVar = new mye(this, yk6Var);
        }
        mye myeVar2 = myeVar;
        Object obj = myeVar2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = myeVar2.m;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar3 = myeVar2.j;
            str = myeVar2.i;
            lvwVar4 = myeVar2.h;
            try {
                hzg.W(obj);
                objA = ((gct) obj).b;
                thB = gct.b(objA);
                if (thB == null) {
                    ukzVar = new ukz((t60) objA);
                } else {
                    if (thB instanceof NetworkDisconnectedException) {
                        rkzVar = skz.a;
                    } else {
                        rkzVar = new rkz(thB.getMessage());
                    }
                    ukzVar = rkzVar;
                }
                phd.l(str, str, lvwVar4.a.o(), lvwVar4.b, lvwVar3.c);
                return ukzVar;
            } catch (Throwable th) {
                th = th;
                lvwVar5 = lvwVar4;
                phd.l(str, str, lvwVar5.a.o(), lvwVar5.b, lvwVar3.c);
                throw th;
            }
        }
        hzg.W(obj);
        ofy ofyVar = lvwVar5.a;
        eaz eazVar = lvwVar5.b;
        ruw ruwVar = new ruw("getTrailFromNetworkByCanonicalId", lvwVar5.c);
        lvw lvwVar6 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("getTrailFromNetworkByCanonicalId", lvwVar5.a.o(), eazVar, ruwVar);
        try {
            tfj.c(lvwVar6.d, "GetTrailViaCanonicalId", oxeVar.getKey() + " - retrieveTrailFromNetworkIfNecessary", luv.b(pfj.a), 4);
            yza yzaVar = (yza) this.c;
            ii1 ii1Var = new ii1(this, j2, null, (byte) 12);
            lvwVar2 = lvwVar6;
            try {
                so8 so8Var = new so8((byte) 2, j2, (Object) this, (Object) lvwVar2, (Object) kpcVar, (Continuation) null);
                myeVar2.h = lvwVar5;
                myeVar2.i = "getTrailFromNetworkByCanonicalId";
                myeVar2.j = lvwVar2;
                myeVar2.m = 1;
                objA = yzaVar.a(ii1Var, so8Var, myeVar2);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                lvwVar3 = lvwVar2;
                lvwVar4 = lvwVar5;
                str = "getTrailFromNetworkByCanonicalId";
                thB = gct.b(objA);
                if (thB == null) {
                    ukzVar = new ukz((t60) objA);
                } else {
                    if (thB instanceof NetworkDisconnectedException) {
                        rkzVar = skz.a;
                    } else {
                        rkzVar = new rkz(thB.getMessage());
                    }
                    ukzVar = rkzVar;
                }
                phd.l(str, str, lvwVar4.a.o(), lvwVar4.b, lvwVar3.c);
                return ukzVar;
            } catch (Throwable th2) {
                th = th2;
                lvwVar3 = lvwVar2;
                str = "getTrailFromNetworkByCanonicalId";
                phd.l(str, str, lvwVar5.a.o(), lvwVar5.b, lvwVar3.c);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lvwVar2 = lvwVar6;
        }
    }

    public cvm p(h hVar) {
        cvm cvmVar = (cvm) ((IdentityHashMap) this.e).get(hVar);
        if (cvmVar != null) {
            return cvmVar;
        }
        wg3.o("Cannot find wrapper for ", hVar, ", seems like it is not bound by this adapter: ", this);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r8 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(defpackage.r1p r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.k45
            if (r0 == 0) goto L13
            r0 = r8
            k45 r0 = (defpackage.k45) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            k45 r0 = new k45
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)     // Catch: java.lang.Exception -> L79
            goto L76
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            defpackage.hzg.W(r8)     // Catch: java.lang.Exception -> L79
            goto L5f
        L35:
            defpackage.hzg.W(r8)
            java.lang.Object r8 = r6.g
            java.util.concurrent.atomic.AtomicInteger r8 = (java.util.concurrent.atomic.AtomicInteger) r8
            int r8 = r8.get()
            r2 = -1
            if (r8 != r2) goto L6d
            r0.j = r5     // Catch: java.lang.Exception -> L79
            java.lang.Object r8 = r6.e     // Catch: java.lang.Exception -> L79
            bvt r8 = (defpackage.bvt) r8     // Catch: java.lang.Exception -> L79
            to6 r8 = r8.j()     // Catch: java.lang.Exception -> L79
            mj6 r8 = (defpackage.mj6) r8     // Catch: java.lang.Exception -> L79
            kotlin.coroutines.CoroutineContext r8 = r8.b     // Catch: java.lang.Exception -> L79
            le3 r2 = new le3     // Catch: java.lang.Exception -> L79
            r4 = 14
            r2.<init>(r6, r7, r3, r4)     // Catch: java.lang.Exception -> L79
            java.lang.Object r8 = defpackage.ln1.K0(r8, r2, r0)     // Catch: java.lang.Exception -> L79
            if (r8 != r1) goto L5f
            goto L75
        L5f:
            r7 = r8
            v1p r7 = (defpackage.v1p) r7     // Catch: java.lang.Exception -> L79
            java.lang.Object r6 = r6.h     // Catch: java.lang.Exception -> L79
            java.util.concurrent.atomic.AtomicBoolean r6 = (java.util.concurrent.atomic.AtomicBoolean) r6     // Catch: java.lang.Exception -> L79
            r7 = 0
            r6.compareAndSet(r7, r5)     // Catch: java.lang.Exception -> L79
            v1p r8 = (defpackage.v1p) r8     // Catch: java.lang.Exception -> L79
            return r8
        L6d:
            r0.j = r4     // Catch: java.lang.Exception -> L79
            java.lang.Object r8 = r6.t(r7, r8, r0)     // Catch: java.lang.Exception -> L79
            if (r8 != r1) goto L76
        L75:
            return r1
        L76:
            v1p r8 = (defpackage.v1p) r8     // Catch: java.lang.Exception -> L79
            return r8
        L79:
            r6 = move-exception
            s1p r7 = new s1p
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.q(r1p, yk6):java.lang.Object");
    }

    public ycd r() {
        kzi kziVar = (kzi) this.b;
        long j2 = kziVar.d;
        long j3 = kziVar.f;
        long j4 = kziVar.g;
        hm2 hm2Var = (hm2) this.c;
        byte b = 0;
        byte b2 = 1;
        Continuation continuation = null;
        if (!hm2Var.k.t() && !StringsKt.T(kziVar.i)) {
            return new xdd(new cgu(new q0j(this, continuation, b)), new r0j(this, continuation, b), b2);
        }
        if (!hm2Var.k.r(j2) || j3 == 0) {
            return new xdd(new cgu(new s0j(this, j4, j2, null, (byte) 0)), new r0j(this, continuation, b2), b2);
        }
        p320 p320Var = (p320) ((o220) this.i);
        py10 py10Var = p320Var.d;
        return new x220(p45.G(mwr.F(py10Var.a, false, new String[]{"userlists"}, new ny10(j3, py10Var, b2)), p320Var.c), p320Var, (byte) 2);
    }

    public xdd s() {
        m45 m45Var;
        cgu cguVar;
        ycd ycdVarI;
        kzi kziVar = (kzi) this.b;
        long j2 = kziVar.d;
        long j3 = kziVar.f;
        long j4 = kziVar.g;
        hm2 hm2Var = (hm2) this.c;
        byte b = 2;
        byte b2 = 1;
        Continuation continuation = null;
        if (hm2Var.k.t() || StringsKt.T(kziVar.i)) {
            if (!hm2Var.k.r(j2) || j3 == 0) {
                if (!hm2Var.k.r(j2) || j4 == 0) {
                    m45Var = this;
                    cguVar = new cgu(new s0j(m45Var, j4, j2, null, (byte) 2));
                } else {
                    m45Var = this;
                    cguVar = new cgu(new s0j(m45Var, j4, j2, null, (byte) 1));
                }
                ycdVarI = cguVar;
            } else {
                jpi jpiVar = (jpi) this.d;
                ycdVarI = cn1.i(jpiVar.f0(j3).s(new qni(new loi(jpiVar, b), (byte) 23), Integer.MAX_VALUE));
            }
            return new xdd(new p2d(p45.G(ycdVarI, (io6) m45Var.g), (byte) 20), new r0j(m45Var, continuation, b), b2);
        }
        ycdVarI = new cgu(new q0j(this, continuation, b2));
        m45Var = this;
        return new xdd(new p2d(p45.G(ycdVarI, (io6) m45Var.g), (byte) 20), new r0j(m45Var, continuation, b), b2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (defpackage.ln1.K0(r8, r9, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object t(defpackage.r1p r7, int r8, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.l45
            if (r0 == 0) goto L13
            r0 = r9
            l45 r0 = (defpackage.l45) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            l45 r0 = new l45
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            v1p r7 = r0.h
            defpackage.hzg.W(r9)
            goto L6a
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L33:
            defpackage.hzg.W(r9)
            goto L4b
        L37:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r6.f
            hvt r9 = (defpackage.hvt) r9
            java.lang.Object r2 = r6.d
            q31 r2 = (defpackage.q31) r2
            r0.k = r5
            java.lang.Object r9 = defpackage.f6j.R(r7, r9, r8, r2, r0)
            if (r9 != r1) goto L4b
            goto L69
        L4b:
            r7 = r9
            v1p r7 = (defpackage.v1p) r7
            java.lang.Object r8 = r6.e
            bvt r8 = (defpackage.bvt) r8
            to6 r8 = r8.j()
            mj6 r8 = (defpackage.mj6) r8
            kotlin.coroutines.CoroutineContext r8 = r8.b
            j45 r9 = new j45
            r9.<init>(r6, r3, r5)
            r0.h = r7
            r0.k = r4
            java.lang.Object r8 = defpackage.ln1.K0(r8, r9, r0)
            if (r8 != r1) goto L6a
        L69:
            return r1
        L6a:
            java.lang.Object r6 = r6.c
            cc8 r6 = (defpackage.cc8) r6
            rc2 r6 = r6.a
            boolean r6 = r6.b
            if (r6 == 0) goto L77
            t1p r6 = defpackage.m45.j
            return r6
        L77:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.t(r1p, int, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(vie vieVar, tev tevVar, yk6 yk6Var) throws Throwable {
        bwe bweVar;
        Object fctVar;
        if (yk6Var instanceof bwe) {
            bweVar = (bwe) yk6Var;
            int i = bweVar.k;
            if ((i & Level.ALL_INT) != 0) {
                bweVar.k = i - Level.ALL_INT;
            } else {
                bweVar = new bwe(this, yk6Var);
            }
        } else {
            bweVar = new bwe(this, yk6Var);
        }
        Object objB = bweVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bweVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objB);
                ect ectVar = gct.c;
                may mayVar = (may) this.e;
                vie vieVar2 = tevVar.c().a;
                bweVar.h = tevVar;
                bweVar.k = 1;
                objB = mayVar.b(vieVar, vieVar2, bweVar);
                if (objB == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tevVar = bweVar.h;
                hzg.W(objB);
            }
            fctVar = (fay) objB;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        dfv dfvVar = dfv.a;
        if (thB != null) {
            if (thB instanceof CancellationException) {
                throw thB;
            }
            tfj.k(((ofy) this.f).a(), "GetSelectedPointStats", "Failed to fetch stats for " + tevVar, thB, null, null, 24);
            return dfvVar;
        }
        fay fayVar = (fay) fctVar;
        if (fayVar instanceof eay) {
            eay eayVar = (eay) fayVar;
            bfv bfvVar = new bfv(eayVar.a, eayVar.b);
            this.h = new Pair(tevVar, bfvVar);
            return bfvVar;
        }
        if (Intrinsics.f(fayVar, day.a)) {
            return dfvVar;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void v(int i) {
        n54 n54Var = (n54) this.f;
        if (n54Var == null) {
            return;
        }
        oy3 oy3Var = n54Var.g;
        if (oy3Var == null) {
            k530.f("CameraX not initialized yet.");
            return;
        }
        ly3 ly3Var = oy3Var.b;
        synchronized (ly3Var.a) {
            try {
                boolean z = ly3Var.g;
                if (i == z) {
                    return;
                }
                ly3Var.g = i;
                ArrayList<a54> arrayList = new ArrayList(ly3Var.c);
                if (z == 2 && i != 2) {
                    ly3Var.f.clear();
                }
                for (a54 a54Var : arrayList) {
                    synchronized (a54Var.b) {
                        boolean z2 = true;
                        a54Var.c = i == 2 ? 2 : 1;
                        boolean z3 = z != 2 && i == 2;
                        if (z != 2 || i == 2) {
                            z2 = false;
                        }
                        if (z3 || z2) {
                            a54Var.b();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(b40 b40Var, yk6 yk6Var) {
        rme rmeVar;
        qb10[] imperial;
        gyw gywVar;
        if (yk6Var instanceof rme) {
            rmeVar = (rme) yk6Var;
            int i = rmeVar.k;
            if ((i & Level.ALL_INT) != 0) {
                rmeVar.k = i - Level.ALL_INT;
            } else {
                rmeVar = new rme(this, yk6Var);
            }
        } else {
            rmeVar = new rme(this, yk6Var);
        }
        Object objB = rmeVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rmeVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            wv wvVar = (wv) this.h;
            rmeVar.h = b40Var;
            rmeVar.k = 1;
            objB = wvVar.a.b(ggc.SplitsShareAsset, rmeVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b40Var = rmeVar.h;
            hzg.W(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            hyw hywVar = (hyw) this.i;
            hywVar.getClass();
            b40Var.getClass();
            boolean z = hywVar.a.k() == vok.Metric;
            yxw splits = b40Var.getSplits();
            if (z) {
                if (splits != null) {
                    imperial = splits.getMetric();
                } else {
                    imperial = null;
                }
            } else if (splits != null) {
                imperial = splits.getImperial();
            } else {
                imperial = null;
            }
            if (imperial == null || imperial.length < 2) {
                gywVar = null;
            } else {
                bpy bpyVar = new bpy(z ? R.string.share_memory_splits_kilometers_header : R.string.share_memory_splits_miles_header);
                List<qb10> listR = w52.R(27, imperial);
                ArrayList arrayList = new ArrayList(jz4.q(10, listR));
                for (qb10 qb10Var : listR) {
                    String str = hyw.b.format(qb10Var.getDistance());
                    str.getClass();
                    apy apyVar = new apy(str);
                    String strE = ec10.e((int) qb10Var.getPace());
                    apy apyVarG = yjx.g(strE, strE);
                    float fC = ixr.c((float) qb10Var.getBar(), 0.0f, 1.0f);
                    int i3 = z ? R.string.elevation_meters_label : R.string.elevation_feet_label;
                    String strC = ec10.c(qb10Var.getElevation());
                    strC.getClass();
                    arrayList.add(new fyw(apyVar, apyVarG, fC, dpy.e(i3, new apy(strC))));
                }
                gywVar = new gyw(bpyVar, isg.c0(arrayList));
            }
            if (gywVar != null) {
                return new db4(gywVar);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r8 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(defpackage.b40 r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.sme
            if (r0 == 0) goto L13
            r0 = r8
            sme r0 = (defpackage.sme) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            sme r0 = new sme
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r8)
            goto L65
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            b40 r7 = r0.h
            defpackage.hzg.W(r8)
            goto L4d
        L37:
            defpackage.hzg.W(r8)
            java.lang.Object r8 = r6.f
            ez6 r8 = (defpackage.ez6) r8
            r0.h = r7
            r0.k = r4
            hgc r8 = r8.a
            ggc r2 = defpackage.ggc.TrailActivityShareAsset
            java.lang.Object r8 = r8.b(r2, r0)
            if (r8 != r1) goto L4d
            goto L64
        L4d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L56
            goto L6f
        L56:
            java.lang.Object r6 = r6.g
            tfz r6 = (defpackage.tfz) r6
            r0.h = r5
            r0.k = r3
            java.lang.Object r8 = r6.a(r7, r0)
            if (r8 != r1) goto L65
        L64:
            return r1
        L65:
            qfz r8 = (defpackage.qfz) r8
            if (r8 == 0) goto L6f
            fb4 r6 = new fb4
            r6.<init>(r8)
            return r6
        L6f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.x(b40, yk6):java.lang.Object");
    }

    public void y() {
        Trace.beginSection(u9z.f("CX:unbindAll"));
        try {
            egj.R();
            v(0);
            ((xs4) this.e).N((HashSet) this.i);
            Unit unit = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x013a A[Catch: all -> 0x011a, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x011a, blocks: (B:12:0x0109, B:14:0x010f, B:16:0x0116, B:20:0x011c, B:22:0x0127, B:24:0x012b, B:26:0x0136, B:28:0x013a), top: B:41:0x0109 }] */
    public HashMap z() {
        long j2;
        HashMap map = new HashMap();
        mv50 mv50Var = (mv50) this.b;
        w470 w470Var = (w470) ((gi40) this.c).f;
        m240 m240Var = tv50.a;
        if (w470Var.isSuccessful()) {
            m240Var = (m240) w470Var.getResult();
        }
        map.put("v", mv50Var.a);
        map.put("gms", Boolean.valueOf(((mv50) this.b).c));
        map.put("int", m240Var.r0());
        map.put("attts", Long.valueOf(m240Var.q0().z()));
        map.put("att", m240Var.q0().B());
        map.put("attkid", m240Var.q0().C());
        map.put("up", Boolean.valueOf(((c440) this.e).a));
        map.put("t", new Throwable());
        gb3 gb3Var = (gb3) this.h;
        if (gb3Var != null) {
            map.put("tcq", Long.valueOf(gb3Var.a));
            map.put("tpq", Long.valueOf(((gb3) this.h).b));
            map.put("tcv", Long.valueOf(((gb3) this.h).c));
            map.put("tpv", Long.valueOf(((gb3) this.h).d));
            map.put("tchv", Long.valueOf(((gb3) this.h).e));
            map.put("tphv", Long.valueOf(((gb3) this.h).f));
            map.put("tcc", Long.valueOf(((gb3) this.h).g));
            map.put("tpc", Long.valueOf(((gb3) this.h).h));
            z340 z340Var = (z340) this.f;
            if (z340Var != null) {
                synchronized (z340.class) {
                    try {
                        NetworkCapabilities networkCapabilities = (NetworkCapabilities) z340Var.c;
                        if (networkCapabilities != null) {
                            if (networkCapabilities.hasTransport(4)) {
                                j2 = 2;
                            } else if (((NetworkCapabilities) z340Var.c).hasTransport(1)) {
                                j2 = 1;
                            } else {
                                j2 = ((NetworkCapabilities) z340Var.c).hasTransport(0) ? 0L : -1L;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                map.put("nt", Long.valueOf(j2));
            }
            p440 p440Var = (p440) this.g;
            if (p440Var != null) {
                map.put("vs", Long.valueOf(p440Var.d ? p440Var.b - p440Var.a : -1L));
                p440 p440Var2 = (p440) this.g;
                long j3 = p440Var2.c;
                p440Var2.c = -1L;
                map.put("vf", Long.valueOf(j3));
            }
        }
        return map;
    }

    public /* synthetic */ m45(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
        this.h = obj7;
        this.i = obj8;
    }

    public m45(oy5 oy5Var, oy5 oy5Var2, ve6 ve6Var, ve6 ve6Var2, oy5 oy5Var3, oy5 oy5Var4, jv1 jv1Var, oy5 oy5Var5, int i) {
        Object a7fVar = (i & 1) != 0 ? new a7f((byte) 6) : oy5Var;
        Object a7fVar2 = (i & 2) != 0 ? new a7f((byte) 7) : oy5Var2;
        Object bxeVar = (i & 4) != 0 ? new bxe((byte) 12) : ve6Var;
        Object bxeVar2 = (i & 8) != 0 ? new bxe(HttpConstants.CR) : ve6Var2;
        Object a7fVar3 = (i & 16) != 0 ? new a7f((byte) 8) : oy5Var3;
        Object a7fVar4 = (i & 32) != 0 ? new a7f((byte) 9) : oy5Var4;
        Object iqcVar = (i & 64) != 0 ? new iqc((byte) 17) : jv1Var;
        Object a7fVar5 = (i & 128) != 0 ? new a7f((byte) 10) : oy5Var5;
        this.b = a7fVar;
        this.c = a7fVar2;
        this.d = bxeVar;
        this.e = bxeVar2;
        this.f = a7fVar3;
        this.g = a7fVar4;
        this.h = iqcVar;
        this.i = a7fVar5;
    }
}
