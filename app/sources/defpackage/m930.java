package defpackage;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Handler;
import android.view.WindowManager;
import androidx.work.impl.WorkDatabase_Impl;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m930 implements g53, v0s {
    public Object b;
    public Object c;
    public final Object d;
    public Object e;

    public m930(byte b) {
        switch (b) {
            case 6:
                this.b = new ReentrantReadWriteLock(true);
                this.c = new kag((String) null, (String) null, 7);
                this.d = new Object();
                this.e = new LinkedHashSet();
                break;
            case 10:
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            default:
                this.b = new svq(10);
                this.c = new obw(0);
                this.d = new ArrayList();
                this.e = new HashSet();
                break;
        }
    }

    public void a(ke5 ke5Var) {
        ((ArrayList) this.e).add(ke5Var);
    }

    public void b(n5g n5gVar) {
        Objects.requireNonNull(n5gVar, "baseUrl == null");
        ArrayList arrayList = n5gVar.f;
        if ("".equals(arrayList.get(arrayList.size() - 1))) {
            this.c = n5gVar;
        } else {
            i1f.i(n5gVar, "baseUrl must end in /: ");
        }
    }

    @Override // defpackage.g53
    public Object c(float[] fArr, float[] fArr2) {
        int i;
        int i2;
        WindowManager windowManager = (WindowManager) this.c;
        int rotation = windowManager.getDefaultDisplay().getRotation();
        int i3 = 3;
        int i4 = 129;
        if (rotation == 1) {
            i = 129;
            i2 = 2;
        } else if (rotation == 2) {
            i2 = 129;
            i = 130;
        } else if (rotation != 3) {
            i = 2;
            i2 = 1;
        } else {
            i2 = 130;
            i = 1;
        }
        float[] fArr3 = new float[9];
        SensorManager.remapCoordinateSystem(fArr, i2, i, fArr3);
        SensorManager.getOrientation(fArr3, fArr2);
        double d = fArr2[1];
        if (d < -0.7853981633974483d) {
            int rotation2 = windowManager.getDefaultDisplay().getRotation();
            if (rotation2 != 1) {
                if (rotation2 == 2) {
                    i3 = 129;
                    i4 = 131;
                } else if (rotation2 != 3) {
                    i4 = 3;
                    i3 = 1;
                } else {
                    i4 = 1;
                    i3 = 131;
                }
            }
        } else if (d > 0.7853981633974483d) {
            int rotation3 = windowManager.getDefaultDisplay().getRotation();
            if (rotation3 == 1) {
                i3 = 131;
            } else if (rotation3 == 2) {
                i4 = 3;
                i3 = 129;
            } else if (rotation3 != 3) {
                i3 = 1;
                i4 = 131;
            } else {
                i4 = 1;
            }
        } else if (Math.abs(fArr2[2]) > 1.5707963267948966d) {
            int rotation4 = windowManager.getDefaultDisplay().getRotation();
            if (rotation4 == 1) {
                i3 = 130;
            } else if (rotation4 == 2) {
                i3 = 129;
                i4 = 2;
            } else if (rotation4 != 3) {
                i4 = 130;
                i3 = 1;
            } else {
                i3 = 2;
                i4 = 1;
            }
        } else {
            i3 = i2;
            i4 = i;
        }
        SensorManager.remapCoordinateSystem(fArr, i3, i4, fArr3);
        SensorManager.getOrientation(fArr3, fArr2);
        return Float.valueOf((float) Math.toDegrees(fArr2[0]));
    }

    public void d(String str) {
        Objects.requireNonNull(str, "baseUrl == null");
        m5g m5gVar = new m5g();
        m5gVar.f(null, str);
        b(m5gVar.c());
    }

    public yct e() {
        ArrayList arrayList = (ArrayList) this.d;
        if (((n5g) this.c) == null) {
            k530.f("Base URL required.");
            return null;
        }
        OkHttpClient okHttpClient = (OkHttpClient) this.b;
        if (okHttpClient == null) {
            okHttpClient = new OkHttpClient();
        }
        OkHttpClient okHttpClient2 = okHttpClient;
        c71 c71Var = zeq.a;
        evg evgVar = zeq.c;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.e);
        List listI = evgVar.I(c71Var);
        arrayList2.addAll(listI);
        List listJ = evgVar.J();
        ArrayList arrayList3 = new ArrayList(arrayList.size() + 1 + listJ.size());
        arrayList3.add(new po3((byte) 0));
        arrayList3.addAll(arrayList);
        arrayList3.addAll(listJ);
        n5g n5gVar = (n5g) this.c;
        List listUnmodifiableList = Collections.unmodifiableList(arrayList3);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
        listI.size();
        return new yct(okHttpClient2, n5gVar, listUnmodifiableList, listUnmodifiableList2, c71Var);
    }

    public void f(o4x o4xVar) {
        Runnable runnable;
        o4xVar.getClass();
        synchronized (this.d) {
            runnable = (Runnable) ((LinkedHashMap) this.e).remove(o4xVar);
        }
        if (runnable != null) {
            ((Handler) ((un8) this.b).c).removeCallbacks(runnable);
        }
    }

    public void g(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            k530.m("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((obw) this.c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                g(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    @Override // defpackage.p0s
    public Object getValue(Object obj, dgh dghVar) {
        obj.getClass();
        dghVar.getClass();
        return ((ozq) this.e).e(this.c, (String) this.b);
    }

    public kag h() {
        ReentrantReadWriteLock.ReadLock lock = ((ReentrantReadWriteLock) this.b).readLock();
        lock.lock();
        try {
            return (kag) this.c;
        } finally {
            lock.unlock();
        }
    }

    public ct10 i() {
        try {
            return (ct10) gn1.V(new ra0((Object) this, (Continuation) null, (byte) 17));
        } catch (InterruptedException e) {
            y.a("UserDataManagerProto", "getUserData() interrupted " + e);
            return null;
        }
    }

    public ycd j() {
        ct10 ct10Var = (ct10) this.e;
        byte b = 2;
        if (ct10Var != null) {
            return new gv6(ct10Var, b);
        }
        Context context = (Context) ((zp4) this.b).a.get();
        Object obj = null;
        ycd data = context != null ? l98.a(context).getData() : null;
        return data == null ? new gv6(obj, b) : data;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object k(long j, yk6 yk6Var) {
        hi1 hi1Var;
        Object objA;
        long j2;
        if (yk6Var instanceof hi1) {
            hi1Var = (hi1) yk6Var;
            int i = hi1Var.k;
            if ((i & Level.ALL_INT) != 0) {
                hi1Var.k = i - Level.ALL_INT;
            } else {
                hi1Var = new hi1(this, yk6Var);
            }
        } else {
            hi1Var = new hi1(this, yk6Var);
        }
        hi1 hi1Var2 = hi1Var;
        Object obj = hi1Var2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hi1Var2.k;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.b;
            byte b = 0;
            Continuation continuation = null;
            ii1 ii1Var = new ii1(this, j, continuation, b);
            ji1 ji1Var = new ji1(j, this, continuation, b);
            hi1Var2.h = j;
            hi1Var2.k = 1;
            objA = yzaVar.a(ii1Var, ji1Var, hi1Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = hi1Var2.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return ne3.a;
        }
        if (thB instanceof gi1) {
            y.h("ApiBlockUserUseCase", "Can't block user " + j2 + " if not logged in");
        } else {
            y.b("ApiBlockUserUseCase", "Failed to block user " + j2, thB);
        }
        return me3.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object l(yk6 yk6Var) {
        ys10 ys10Var;
        if (yk6Var instanceof ys10) {
            ys10Var = (ys10) yk6Var;
            int i = ys10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ys10Var.j = i - Level.ALL_INT;
            } else {
                ys10Var = new ys10(this, yk6Var);
            }
        } else {
            ys10Var = new ys10(this, yk6Var);
        }
        Object objM = ys10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ys10Var.j;
        fwx fwxVar = null;
        if (i2 == 0) {
            hzg.W(objM);
            ycd ycdVarJ = j();
            ys10Var.j = 1;
            objM = cn3.M(ycdVarJ, ys10Var);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objM);
        }
        ct10 ct10Var = (ct10) objM;
        pe peVar = (pe) this.d;
        if (ct10Var != null) {
            String strQ = ct10Var.Q();
            strQ.getClass();
            long jV0 = ct10Var.v0();
            boolean zI0 = ct10Var.i0();
            boolean zB0 = ct10Var.b0();
            String strS0 = ct10Var.s0();
            strS0.getClass();
            boolean z = !ct10Var.d0();
            String strU = ct10Var.U();
            strU.getClass();
            String strE0 = ct10Var.e0();
            strE0.getClass();
            String strR0 = ct10Var.r0();
            int iP0 = ct10Var.p0();
            int iK0 = ct10Var.k0();
            int iT0 = ct10Var.t0();
            int iR = ct10Var.R();
            Integer numValueOf = Integer.valueOf(ct10Var.W());
            Integer numValueOf2 = Integer.valueOf(ct10Var.V());
            int iF0 = ct10Var.f0();
            int iK = ct10Var.K();
            int iG0 = ct10Var.g0();
            String strL = ct10Var.L();
            strL.getClass();
            String strM = ct10Var.M();
            strM.getClass();
            fwxVar = new fwx(strQ, jV0, zI0, zB0, strS0, z, strU, strE0, strR0, iP0, iK0, iT0, iR, numValueOf, numValueOf2, iF0, iK, iG0, strL, strM);
        }
        peVar.a(fwxVar);
        return Unit.a;
    }

    public void m(kag kagVar) {
        Set setQ0;
        kag kagVarH = h();
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) this.b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.c = kagVar;
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            if (kagVar.equals(kagVarH)) {
                return;
            }
            synchronized (this.d) {
                setQ0 = CollectionsKt.Q0((LinkedHashSet) this.e);
            }
            Iterator it = setQ0.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(kagVar);
            }
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public void n(ct10 ct10Var) {
        gn1.V(new ed1(this, ct10Var, (em2) this.c, null, (byte) 14));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o(ct10 ct10Var, em2 em2Var, yk6 yk6Var) {
        zs10 zs10Var;
        xs10 xs10Var;
        xs10 xs10Var2;
        if (yk6Var instanceof zs10) {
            zs10Var = (zs10) yk6Var;
            int i = zs10Var.l;
            if ((i & Level.ALL_INT) != 0) {
                zs10Var.l = i - Level.ALL_INT;
            } else {
                zs10Var = new zs10(this, yk6Var);
            }
        } else {
            zs10Var = new zs10(this, yk6Var);
        }
        Object obj = zs10Var.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = zs10Var.l;
        Object objA = null;
        boolean z = false;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            zs10Var.h = ct10Var;
            zs10Var.i = em2Var;
            zs10Var.l = 1;
            xs10Var = em2Var;
            if (l(zs10Var) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            xs10 xs10Var3 = zs10Var.i;
            ct10Var = zs10Var.h;
            hzg.W(obj);
            xs10Var = xs10Var3;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xs10 xs10Var4 = zs10Var.i;
            hzg.W(obj);
            xs10Var2 = xs10Var4;
        }
        ((em2) xs10Var2).a.d();
        return Unit.a;
        this.e = ct10Var;
        zp4 zp4Var = (zp4) this.b;
        zs10Var.h = null;
        zs10Var.i = xs10Var;
        zs10Var.l = 2;
        Context context = (Context) zp4Var.a.get();
        if (context != null && (objA = l98.a(context).a(new rv6(ct10Var, z ? 1 : 0, b), zs10Var)) != obj2) {
            objA = (ct10) objA;
        }
        if (objA != obj2) {
            xs10Var2 = xs10Var;
            ((em2) xs10Var2).a.d();
            return Unit.a;
        }
        return obj2;
    }

    public void p(o4x o4xVar) {
        z21 z21Var = new z21(this, o4xVar, (byte) 22);
        synchronized (this.d) {
        }
        ((Handler) ((un8) this.b).c).postDelayed(z21Var, 5400000L);
    }

    @Override // defpackage.v0s
    public void setValue(Object obj, dgh dghVar, Object obj2) {
        obj.getClass();
        dghVar.getClass();
        obj2.getClass();
        ((ozq) this.e).h((String) this.b, obj2, (kzq) this.d);
    }

    public m930(yza yzaVar, hm2 hm2Var, p56 p56Var, cdo cdoVar) {
        yzaVar.getClass();
        hm2Var.getClass();
        p56Var.getClass();
        cdoVar.getClass();
        this.b = yzaVar;
        this.c = hm2Var;
        this.d = p56Var;
        this.e = cdoVar;
    }

    public m930(g0r g0rVar, m930 m930Var, ws10 ws10Var, em2 em2Var) {
        g0rVar.getClass();
        this.b = g0rVar;
        this.c = m930Var;
        this.d = ws10Var;
        this.e = em2Var;
    }

    public m930(SensorManager sensorManager, WindowManager windowManager, ofy ofyVar) {
        sensorManager.getClass();
        windowManager.getClass();
        ofyVar.getClass();
        this.b = sensorManager;
        this.c = windowManager;
        this.d = ofyVar;
        this.e = myh.b(new tck(this, (byte) 29));
    }

    public m930(hm2 hm2Var, sfk sfkVar, ti00 ti00Var, io6 io6Var) {
        hm2Var.getClass();
        sfkVar.getClass();
        ti00Var.getClass();
        io6Var.getClass();
        this.b = hm2Var;
        this.c = sfkVar;
        this.d = ti00Var;
        this.e = io6Var;
    }

    public m930(Context context, un8 un8Var, aue aueVar, b9n b9nVar) {
        b9nVar.getClass();
        this.b = context;
        this.c = un8Var;
        this.d = aueVar;
        this.e = b9nVar;
    }

    public m930(zp4 zp4Var, em2 em2Var, pe peVar) {
        this.b = zp4Var;
        this.c = em2Var;
        this.d = peVar;
    }

    public m930(un8 un8Var, s39 s39Var) {
        this.b = un8Var;
        this.c = s39Var;
        this.d = new Object();
        this.e = new LinkedHashMap();
    }

    public m930(WorkDatabase_Impl workDatabase_Impl) {
        this.b = workDatabase_Impl;
        this.c = new r39(workDatabase_Impl, false, (byte) 4);
        this.d = new p3y(workDatabase_Impl, (byte) 2);
        this.e = new p3y(workDatabase_Impl, (byte) 3);
    }

    public /* synthetic */ m930(Object obj, Object obj2, Object obj3, Object obj4) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public m930(ozq ozqVar, String str, Object obj, kzq kzqVar) {
        str.getClass();
        obj.getClass();
        kzqVar.getClass();
        this.e = ozqVar;
        this.b = str;
        this.c = obj;
        this.d = kzqVar;
    }
}
