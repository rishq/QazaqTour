package defpackage;

import android.net.Uri;
import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class np8 implements zqk {
    public static final /* synthetic */ int j = 0;
    public final xs4 a;
    public final dm8 b;
    public ir5 c;
    public final long d;
    public final long e;
    public final long f;
    public final float g;
    public final float h;
    public boolean i;

    public np8(dm8 dm8Var, zm8 zm8Var) {
        ir5 ir5Var = new ir5();
        this.b = dm8Var;
        this.c = ir5Var;
        xs4 xs4Var = new xs4(zm8Var, ir5Var);
        this.a = xs4Var;
        if (dm8Var != ((dm8) xs4Var.f)) {
            xs4Var.f = dm8Var;
            ((HashMap) xs4Var.c).clear();
            ((HashMap) xs4Var.e).clear();
        }
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = -9223372036854775807L;
        this.g = -3.4028235E38f;
        this.h = -3.4028235E38f;
        this.i = true;
    }

    public static zqk e(Class cls, a98 a98Var) {
        try {
            return (zqk) cls.getConstructor(a98.class).newInstance(a98Var);
        } catch (Exception e) {
            bwm.r(e);
            return null;
        }
    }

    @Override // defpackage.zqk
    public final void a() {
        this.i = true;
        xs4 xs4Var = this.a;
        synchronized (((zm8) xs4Var.d)) {
        }
        Iterator it = ((HashMap) xs4Var.e).values().iterator();
        while (it.hasNext()) {
            ((zqk) it.next()).a();
        }
    }

    @Override // defpackage.zqk
    public final void b(ir5 ir5Var) {
        this.c = ir5Var;
        xs4 xs4Var = this.a;
        xs4Var.g = ir5Var;
        zm8 zm8Var = (zm8) xs4Var.d;
        synchronized (zm8Var) {
            zm8Var.c = ir5Var;
        }
        Iterator it = ((HashMap) xs4Var.e).values().iterator();
        while (it.hasNext()) {
            ((zqk) it.next()).b(ir5Var);
        }
    }

    @Override // defpackage.zqk
    public final d53 c(hqk hqkVar) {
        hqk hqkVar2;
        List list;
        Uri uri;
        String str;
        long j2;
        hqkVar.b.getClass();
        String scheme = hqkVar.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean zEquals = Objects.equals(hqkVar.b.b, "application/x-image-uri");
        eqk eqkVar = hqkVar.b;
        if (zEquals) {
            long j3 = eqkVar.e;
            String str2 = va20.a;
            throw null;
        }
        int iJ = va20.J(eqkVar.a, eqkVar.b);
        if (hqkVar.b.e != -9223372036854775807L) {
            zm8 zm8Var = (zm8) this.a.d;
            synchronized (zm8Var) {
                zm8Var.d = true;
            }
            zm8 zm8Var2 = (zm8) this.a.d;
            synchronized (zm8Var2) {
                zm8Var2.e = true;
            }
        }
        try {
            xs4 xs4Var = this.a;
            HashMap map = (HashMap) xs4Var.e;
            zqk zqkVar = (zqk) map.get(Integer.valueOf(iJ));
            if (zqkVar == null) {
                zqkVar = (zqk) xs4Var.s(iJ).get();
                zqkVar.b((ir5) xs4Var.g);
                zqkVar.a();
                zqkVar.d();
                map.put(Integer.valueOf(iJ), zqkVar);
            }
            cqk cqkVarA = hqkVar.c.a();
            dqk dqkVar = hqkVar.c;
            if (dqkVar.a == -9223372036854775807L) {
                cqkVarA.a = this.d;
            }
            if (dqkVar.d == -3.4028235E38f) {
                cqkVarA.d = this.g;
            }
            if (dqkVar.e == -3.4028235E38f) {
                cqkVarA.e = this.h;
            }
            if (dqkVar.b == -9223372036854775807L) {
                cqkVarA.b = this.e;
            }
            if (dqkVar.c == -9223372036854775807L) {
                cqkVarA.c = this.f;
            }
            dqk dqkVar2 = new dqk(cqkVarA);
            if (dqkVar2.equals(hqkVar.c)) {
                hqkVar2 = hqkVar;
            } else {
                new pv5();
                List list2 = Collections.EMPTY_LIST;
                ofg ofgVar = sfg.c;
                sfg sfgVar = cqs.f;
                fqk fqkVar = fqk.a;
                s5d s5dVarA = hqkVar.e.a();
                String str3 = hqkVar.a;
                pqk pqkVar = hqkVar.d;
                hqkVar.c.a();
                fqk fqkVar2 = hqkVar.f;
                eqk eqkVar2 = hqkVar.b;
                if (eqkVar2 != null) {
                    String str4 = eqkVar2.b;
                    Uri uri2 = eqkVar2.a;
                    List list3 = eqkVar2.c;
                    sfgVar = eqkVar2.d;
                    new pv5();
                    str = str4;
                    uri = uri2;
                    list = list3;
                    j2 = eqkVar2.e;
                } else {
                    list = list2;
                    uri = null;
                    str = null;
                    j2 = -9223372036854775807L;
                }
                sfg sfgVar2 = sfgVar;
                cqk cqkVarA2 = dqkVar2.a();
                eqk eqkVar3 = uri != null ? new eqk(uri, str, null, list, sfgVar2, j2) : null;
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = str3;
                bqk bqkVar = new bqk(s5dVarA);
                dqk dqkVar3 = new dqk(cqkVarA2);
                if (pqkVar == null) {
                    pqkVar = pqk.C;
                }
                hqkVar2 = new hqk(str5, bqkVar, eqkVar3, dqkVar3, pqkVar, fqkVar2);
            }
            d53 d53VarC = zqkVar.c(hqkVar2);
            sfg sfgVar3 = hqkVar2.b.d;
            if (!sfgVar3.isEmpty()) {
                d53[] d53VarArr = new d53[sfgVar3.size() + 1];
                d53VarArr[0] = d53VarC;
                if (sfgVar3.size() > 0) {
                    if (!this.i) {
                        this.b.getClass();
                        gqk gqkVar = (gqk) sfgVar3.get(0);
                        new ArrayList(1);
                        new HashSet(1);
                        new CopyOnWriteArrayList();
                        new CopyOnWriteArrayList();
                        new pv5();
                        List list4 = Collections.EMPTY_LIST;
                        ofg ofgVar2 = sfg.c;
                        cqs cqsVar = cqs.f;
                        fqk fqkVar3 = fqk.a;
                        Uri uri3 = Uri.EMPTY;
                        gqkVar.getClass();
                        throw null;
                    }
                    nud nudVar = new nud();
                    ((gqk) sfgVar3.get(0)).getClass();
                    ArrayList arrayList = b4l.a;
                    nudVar.o = null;
                    ((gqk) sfgVar3.get(0)).getClass();
                    nudVar.d = null;
                    ((gqk) sfgVar3.get(0)).getClass();
                    nudVar.e = 0;
                    ((gqk) sfgVar3.get(0)).getClass();
                    nudVar.f = 0;
                    ((gqk) sfgVar3.get(0)).getClass();
                    nudVar.b = null;
                    ((gqk) sfgVar3.get(0)).getClass();
                    nudVar.a = null;
                    a aVar = new a(nudVar);
                    if (this.c.i(aVar)) {
                        nud nudVarA = aVar.a();
                        nudVarA.o = b4l.n("application/x-media3-cues");
                        nudVarA.k = aVar.p;
                        nudVarA.P = this.c.c(aVar);
                        new a(nudVarA);
                    }
                    ((gqk) sfgVar3.get(0)).getClass();
                    throw null;
                }
                d53VarC = new h1l(d53VarArr);
            }
            if (hqkVar2.e.a != Long.MIN_VALUE) {
                wgw wgwVar = new wgw(d53VarC);
                bqk bqkVar2 = hqkVar2.e;
                ln1.F(!wgwVar.c);
                wgwVar.e = bqkVar2.a();
                ln1.F(!wgwVar.c);
                wgwVar.c = true;
                d53VarC = new br4(wgwVar);
            }
            hqkVar2.b.getClass();
            hqkVar2.b.getClass();
            return d53VarC;
        } catch (ClassNotFoundException e) {
            bwm.r(e);
            return null;
        }
    }

    @Override // defpackage.zqk
    public final void d() {
        synchronized (((zm8) this.a.d)) {
        }
    }
}
