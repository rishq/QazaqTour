package defpackage;

import android.content.Context;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Pair;
import android.view.Surface;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.internal.ads.zzabb;
import com.google.android.gms.internal.ads.zzby;
import com.google.android.gms.internal.ads.zzfcj;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xq50 implements u350 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;

    public xq50(AudioTrack audioTrack, vl40 vl40Var) {
        this.b = (byte) 4;
        this.c = audioTrack;
        this.d = vl40Var;
        this.e = new AudioRouting.OnRoutingChangedListener() { // from class: zz60
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                xq50 xq50Var = this.a;
                if (((zz60) xq50Var.e) == null || audioRouting.getRoutedDevice() == null) {
                    return;
                }
                ((vl40) xq50Var.d).l(audioRouting.getRoutedDevice());
            }
        };
        audioTrack.addOnRoutingChangedListener((zz60) this.e, new Handler(Looper.myLooper()));
    }

    @Override // defpackage.u350
    /* JADX INFO: renamed from: a */
    public void mo566a(Object obj) {
        ((n370) obj).d(0, (z270) ((m370) this.c).a, (r270) this.d, (w270) this.e);
    }

    public void b() {
        long j = ((ar30) this.e).f.c.f;
    }

    public boolean c(r670 r670Var) throws zzabb {
        ar30 ar30Var = (ar30) this.e;
        i150.f(ar30Var.k == 0);
        ur60 ur60Var = r670Var.A;
        if (ur60Var == null || !ur60Var.d()) {
            ur60Var = ur60.h;
        }
        if (ur60Var.c != 7 || vi50.a < 34) {
        }
        we50 we50Var = ar30Var.g;
        Looper looperMyLooper = Looper.myLooper();
        i150.c(looperMyLooper);
        ar30Var.i = we50Var.a(looperMyLooper, null);
        try {
            ar30Var.c.a();
            throw null;
        } catch (zzby e) {
            throw new zzabb(e, r670Var);
        }
    }

    public k860 d() throws GeneralSecurityException {
        sk40 sk40Var;
        qg60 qg60VarB;
        n860 n860Var = (n860) this.c;
        if (n860Var == null || (sk40Var = (sk40) this.d) == null) {
            vf30.h("Cannot build without parameters and/or key material");
            return null;
        }
        if (n860Var.a != ((qg60) sk40Var.b).a.length) {
            vf30.h("Key size mismatch");
            return null;
        }
        if (n860Var.a() && ((Integer) this.e) == null) {
            vf30.h("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((n860) this.c).a() && ((Integer) this.e) != null) {
            vf30.h("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        m860 m860Var = ((n860) this.c).b;
        if (m860Var == m860.f) {
            qg60VarB = gb60.a;
        } else if (m860Var == m860.e) {
            qg60VarB = gb60.a(((Integer) this.e).intValue());
        } else {
            if (m860Var != m860.d) {
                k530.f("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(m860Var)));
                return null;
            }
            qg60VarB = gb60.b(((Integer) this.e).intValue());
        }
        return new k860((n860) this.c, (sk40) this.d, qg60VarB, (Integer) this.e);
    }

    public ac60 e() throws GeneralSecurityException {
        sk40 sk40Var;
        qg60 qg60VarA;
        cc60 cc60Var = (cc60) this.c;
        if (cc60Var == null || (sk40Var = (sk40) this.d) == null) {
            vf30.h("Cannot build without parameters and/or key material");
            return null;
        }
        if (cc60Var.a != ((qg60) sk40Var.b).a.length) {
            vf30.h("Key size mismatch");
            return null;
        }
        if (cc60Var.a() && ((Integer) this.e) == null) {
            vf30.h("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((cc60) this.c).a() && ((Integer) this.e) != null) {
            vf30.h("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        i860 i860Var = ((cc60) this.c).c;
        if (i860Var == i860.i) {
            qg60VarA = gb60.a;
        } else if (i860Var == i860.h || i860Var == i860.g) {
            qg60VarA = gb60.a(((Integer) this.e).intValue());
        } else {
            if (i860Var != i860.f) {
                k530.f("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(i860Var)));
                return null;
            }
            qg60VarA = gb60.b(((Integer) this.e).intValue());
        }
        return new ac60((cc60) this.c, (sk40) this.d, qg60VarA, (Integer) this.e);
    }

    public synchronized void f(cr50 cr50Var, br50 br50Var) {
        try {
            wq50 wq50Var = (wq50) ((ConcurrentHashMap) this.c).get(cr50Var);
            g470.A.getClass();
            br50Var.d = System.currentTimeMillis();
            if (wq50Var == null) {
                zzfcj zzfcjVar = (zzfcj) this.d;
                wq50 wq50Var2 = new wq50(zzfcjVar.f, zzfcjVar.g * 1000);
                if (((ConcurrentHashMap) this.c).size() == ((zzfcj) this.d).e) {
                    int i = ((zzfcj) this.d).k;
                    int i2 = i - 1;
                    cr50 cr50Var2 = null;
                    if (i == 0) {
                        throw null;
                    }
                    long j = Long.MAX_VALUE;
                    if (i2 == 0) {
                        for (Map.Entry entry : ((ConcurrentHashMap) this.c).entrySet()) {
                            if (((wq50) entry.getValue()).d.a < j) {
                                j = ((wq50) entry.getValue()).d.a;
                                cr50Var2 = (cr50) entry.getKey();
                            }
                        }
                        if (cr50Var2 != null) {
                            ((ConcurrentHashMap) this.c).remove(cr50Var2);
                        }
                    } else if (i2 == 1) {
                        for (Map.Entry entry2 : ((ConcurrentHashMap) this.c).entrySet()) {
                            if (((wq50) entry2.getValue()).d.c < j) {
                                j = ((wq50) entry2.getValue()).d.c;
                                cr50Var2 = (cr50) entry2.getKey();
                            }
                        }
                        if (cr50Var2 != null) {
                            ((ConcurrentHashMap) this.c).remove(cr50Var2);
                        }
                    } else if (i2 == 2) {
                        int i3 = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : ((ConcurrentHashMap) this.c).entrySet()) {
                            if (((wq50) entry3.getValue()).d.d < i3) {
                                i3 = ((wq50) entry3.getValue()).d.d;
                                cr50Var2 = (cr50) entry3.getKey();
                            }
                        }
                        if (cr50Var2 != null) {
                            ((ConcurrentHashMap) this.c).remove(cr50Var2);
                        }
                    }
                    xq20 xq20Var = (xq20) this.e;
                    xq20Var.b++;
                    ((yq50) xq20Var.f).c = true;
                }
                ((ConcurrentHashMap) this.c).put(cr50Var, wq50Var2);
                xq20 xq20Var2 = (xq20) this.e;
                xq20Var2.a++;
                ((yq50) xq20Var2.f).b = true;
                wq50Var = wq50Var2;
            }
            mr50 mr50Var = wq50Var.d;
            g470.A.getClass();
            mr50Var.c = System.currentTimeMillis();
            mr50Var.d++;
            wq50Var.a();
            LinkedList linkedList = wq50Var.a;
            if (linkedList.size() != wq50Var.b) {
                linkedList.add(br50Var);
            }
            xq20 xq20Var3 = (xq20) this.e;
            xq20Var3.e++;
            yq50 yq50Var = (yq50) xq20Var3.f;
            yq50 yq50VarClone = yq50Var.clone();
            yq50Var.b = false;
            yq50Var.c = false;
            jr50 jr50Var = wq50Var.d.b;
            jr50 jr50VarClone = jr50Var.clone();
            jr50Var.b = false;
            jr50Var.c = 0;
            k940 k940VarA = q940.A();
            i940 i940VarC = j940.C();
            l940 l940Var = l940.IN_MEMORY;
            i940VarC.d();
            ((j940) i940VarC.c).z(l940Var);
            o940 o940VarC = p940.C();
            boolean z = yq50VarClone.b;
            o940VarC.d();
            ((p940) o940VarC.c).z(z);
            boolean z2 = yq50VarClone.c;
            o940VarC.d();
            ((p940) o940VarC.c).A(z2);
            int i4 = jr50VarClone.c;
            o940VarC.d();
            ((p940) o940VarC.c).B(i4);
            i940VarC.d();
            ((j940) i940VarC.c).B((p940) o940VarC.c());
            k940VarA.d();
            ((q940) k940VarA.c).z((j940) i940VarC.c());
            br50Var.a.g().f.e0((q940) k940VarA.c());
            g();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void g() {
        zzfcj zzfcjVar = (zzfcj) this.d;
        Parcelable.Creator<zzfcj> creator = zzfcj.CREATOR;
        if (((Boolean) qb40.d.c.a(xa40.W5)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            sb.append(zzfcjVar.d);
            sb.append(" PoolCollection");
            xq20 xq20Var = (xq20) this.e;
            sb.append("\n\tPool does not exist: " + xq20Var.c + "\n\tNew pools created: " + xq20Var.a + "\n\tPools removed: " + xq20Var.b + "\n\tEntries added: " + xq20Var.e + "\n\tNo entries retrieved: " + xq20Var.d + "\n");
            int i = 0;
            for (Map.Entry entry : ((ConcurrentHashMap) this.c).entrySet()) {
                i++;
                sb.append(i);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(((cr50) entry.getKey()).hashCode());
                sb.append("    ");
                int i2 = 0;
                while (true) {
                    wq50 wq50Var = (wq50) entry.getValue();
                    wq50Var.a();
                    if (i2 >= wq50Var.a.size()) {
                        break;
                    }
                    sb.append("[O]");
                    i2++;
                }
                wq50 wq50Var2 = (wq50) entry.getValue();
                wq50Var2.a();
                for (int size = wq50Var2.a.size(); size < zzfcjVar.f; size++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                mr50 mr50Var = ((wq50) entry.getValue()).d;
                sb.append("Created: " + mr50Var.a + " Last accessed: " + mr50Var.c + " Accesses: " + mr50Var.d + "\nEntries retrieved: Valid: " + mr50Var.e + " Stale: " + mr50Var.f);
                sb.append("\n");
            }
            while (i < zzfcjVar.e) {
                i++;
                sb.append(i);
                sb.append(".\n");
            }
            zvz.R(sb.toString());
        }
    }

    public void h(boolean z) {
        quy quyVar;
        ar30 ar30Var = (ar30) this.e;
        byte b = ar30Var.k;
        w670 w670Var = ar30Var.f;
        if (b == 1) {
            if (z) {
                br30 br30Var = w670Var.a;
                er30 er30Var = br30Var.b;
                er30Var.m = 0L;
                er30Var.p = -1L;
                er30Var.n = -1L;
                br30Var.g = -9223372036854775807L;
                br30Var.e = -9223372036854775807L;
                br30Var.e(1);
            }
            fr30 fr30Var = w670Var.c;
            quy quyVar2 = fr30Var.c;
            m13 m13Var = fr30Var.e;
            m13Var.a = 0;
            m13Var.b = 0;
            fr30Var.f = -9223372036854775807L;
            quy quyVar3 = fr30Var.d;
            if (quyVar3.i() > 0) {
                i150.d(quyVar3.i() > 0);
                while (quyVar3.i() > 1) {
                    quyVar3.j();
                }
                Object objJ = quyVar3.j();
                objJ.getClass();
                quyVar3.l(0L, (Long) objJ);
            }
            if (quyVar2.i() > 0) {
                i150.d(quyVar2.i() > 0);
                while (quyVar2.i() > 1) {
                    quyVar2.j();
                }
                Object objJ2 = quyVar2.j();
                objJ2.getClass();
                quyVar2.l(0L, (gs40) objJ2);
            }
            w670Var.d.clear();
            while (true) {
                quyVar = ar30Var.b;
                if (quyVar.i() <= 1) {
                    break;
                } else {
                    quyVar.j();
                }
            }
            if (quyVar.i() == 1) {
                Long l = (Long) quyVar.j();
                l.getClass();
                w670Var.a(l.longValue(), ar30Var.l, -9223372036854775807L);
            }
            ch50 ch50Var = ar30Var.i;
            i150.c(ch50Var);
            ch50Var.b(new hl30(ar30Var, (byte) 20));
        }
    }

    public void i(boolean z) {
        ((ar30) this.e).f.a.getClass();
    }

    public void j(int i) {
        er30 er30Var = ((ar30) this.e).f.a.b;
        if (er30Var.j == i) {
            return;
        }
        er30Var.j = i;
        er30Var.d(true);
    }

    public void k(Surface surface, ie50 ie50Var) {
        ar30 ar30Var = (ar30) this.e;
        Pair pair = ar30Var.j;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((ie50) ar30Var.j.second).equals(ie50Var)) {
            return;
        }
        ar30Var.j = Pair.create(surface, ie50Var);
        int i = ie50Var.a;
    }

    public void l(float f) {
        ((ar30) this.e).f.a.d(f);
    }

    public void m(long j, long j2, long j3) {
        ar30 ar30Var = (ar30) this.e;
        ar30Var.b.l(0L, Long.valueOf(j));
        ar30Var.l = j2;
        ar30Var.f.a(0L, j2, -9223372036854775807L);
    }

    public void n(List list) {
        if (((g260) this.c).equals(list)) {
            return;
        }
        l160 l160Var = new l160(4);
        l160Var.c(list);
        l160Var.c(((ar30) this.e).e);
        this.c = l160Var.f();
        r670 r670Var = (r670) this.d;
        if (r670Var == null) {
            return;
        }
        r570 r570Var = new r570(r670Var);
        ur60 ur60Var = r670Var.A;
        if (ur60Var == null || !ur60Var.d()) {
            ur60Var = ur60.h;
        }
        r570Var.z = ur60Var;
        new r670(r570Var);
        i150.c(null);
        throw null;
    }

    public void o(wp60 wp60Var) {
        ((ar30) this.e).f.i = wp60Var;
    }

    public String toString() {
        switch (this.b) {
            case 1:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.c);
                sb.append(CoreConstants.CURLY_LEFT);
                m330 m330Var = (m330) ((m330) this.d).d;
                String str = "";
                while (m330Var != null) {
                    Object obj = m330Var.c;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    m330Var = (m330) m330Var.d;
                    str = ", ";
                }
                sb.append(CoreConstants.CURLY_RIGHT);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ xq50(m370 m370Var, r270 r270Var, w270 w270Var) {
        this.b = (byte) 5;
        this.c = m370Var;
        this.d = r270Var;
        this.e = w270Var;
    }

    public /* synthetic */ xq50(byte b) {
        this.b = b;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public xq50(zzfcj zzfcjVar) {
        this.b = (byte) 0;
        this.c = new ConcurrentHashMap(zzfcjVar.f);
        this.d = zzfcjVar;
        this.e = new xq20();
    }

    public xq50(ar30 ar30Var, Context context) {
        this.b = (byte) 6;
        this.e = ar30Var;
        vi50.d(context);
        m160 m160Var = o160.c;
        this.c = g260.f;
    }

    public xq50(String str) {
        this.b = (byte) 1;
        m330 m330Var = new m330((byte) 22, false);
        this.d = m330Var;
        this.e = m330Var;
        this.c = str;
    }
}
