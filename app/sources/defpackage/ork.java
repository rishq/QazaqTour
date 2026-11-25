package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.internal.ads.zzcec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ork implements d550 {
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public Object l;
    public Object m;

    public ork(v2b v2bVar, cl8 cl8Var, n3y n3yVar, tiq tiqVar, nl8 nl8Var) {
        this.c = tiqVar;
        this.d = nl8Var;
        this.i = v2bVar;
        this.m = new daw();
        this.f = new IdentityHashMap();
        this.g = new HashMap();
        this.e = new ArrayList();
        this.k = cl8Var;
        this.l = n3yVar;
        this.h = new HashMap();
        this.j = new HashSet();
    }

    public avy a(int i, ArrayList arrayList, daw dawVar) {
        ArrayList arrayList2 = (ArrayList) this.e;
        if (!arrayList.isEmpty()) {
            this.m = dawVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                nrk nrkVar = (nrk) arrayList.get(i2 - i);
                if (i2 > 0) {
                    nrk nrkVar2 = (nrk) arrayList2.get(i2 - 1);
                    nrkVar.d = nrkVar2.a.o.b.o() + nrkVar2.d;
                    nrkVar.e = false;
                    nrkVar.c.clear();
                } else {
                    nrkVar.d = 0;
                    nrkVar.e = false;
                    nrkVar.c.clear();
                }
                int iO = nrkVar.a.o.b.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((nrk) arrayList2.get(i3)).d += iO;
                }
                arrayList2.add(i2, nrkVar);
                ((HashMap) this.g).put(nrkVar.b, nrkVar);
                if (this.b) {
                    e(nrkVar);
                    if (((IdentityHashMap) this.f).isEmpty()) {
                        ((HashSet) this.j).add(nrkVar);
                    } else {
                        mrk mrkVar = (mrk) ((HashMap) this.h).get(nrkVar);
                        if (mrkVar != null) {
                            mrkVar.a.b(mrkVar.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public avy b() {
        ArrayList arrayList = (ArrayList) this.e;
        if (arrayList.isEmpty()) {
            return avy.a;
        }
        int iO = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            nrk nrkVar = (nrk) arrayList.get(i);
            nrkVar.d = iO;
            iO += nrkVar.a.o.b.o();
        }
        return new kjq(arrayList, (daw) this.m);
    }

    public void c() {
        Iterator it = ((HashSet) this.j).iterator();
        while (it.hasNext()) {
            nrk nrkVar = (nrk) it.next();
            if (nrkVar.c.isEmpty()) {
                mrk mrkVar = (mrk) ((HashMap) this.h).get(nrkVar);
                if (mrkVar != null) {
                    mrkVar.a.b(mrkVar.b);
                }
                it.remove();
            }
        }
    }

    public void d(nrk nrkVar) {
        if (nrkVar.e && nrkVar.c.isEmpty()) {
            mrk mrkVar = (mrk) ((HashMap) this.h).remove(nrkVar);
            mrkVar.getClass();
            lrk lrkVar = mrkVar.c;
            d53 d53Var = mrkVar.a;
            d53Var.n(mrkVar.b);
            d53Var.q(lrkVar);
            d53Var.p(lrkVar);
            ((HashSet) this.j).remove(nrkVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [brk, grk] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void e(nrk nrkVar) {
        vkk vkkVar = nrkVar.a;
        ?? r1 = new brk() { // from class: grk
            @Override // defpackage.brk
            public final void a(d53 d53Var, avy avyVar) {
                n3y n3yVar = ((v2b) this.a.i).h;
                n3yVar.g(2);
                n3yVar.h(22);
            }
        };
        lrk lrkVar = new lrk(this, nrkVar);
        ((HashMap) this.h).put(nrkVar, new mrk(vkkVar, r1, lrkVar));
        Handler handler = new Handler(va20.x(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = vkkVar.c.c;
        drk drkVar = new drk();
        drkVar.a = handler;
        drkVar.b = lrkVar;
        copyOnWriteArrayList.add(drkVar);
        new Handler(va20.x(), null);
        CopyOnWriteArrayList copyOnWriteArrayList2 = vkkVar.d.c;
        jt9 jt9Var = new jt9();
        jt9Var.a = lrkVar;
        copyOnWriteArrayList2.add(jt9Var);
        vkkVar.j(r1, (tiq) this.c, (nl8) this.d);
    }

    public void f(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            nrk nrkVar = (nrk) arrayList.remove(i3);
            ((HashMap) this.g).remove(nrkVar.b);
            int i4 = -nrkVar.a.o.b.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((nrk) arrayList.get(i5)).d += i4;
            }
            nrkVar.e = true;
            if (this.b) {
                d(nrkVar);
            }
        }
    }

    public ci40 g() {
        ArrayList arrayList = (ArrayList) this.e;
        if (arrayList.isEmpty()) {
            return ci40.a;
        }
        int iC = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            ys60 ys60Var = (ys60) arrayList.get(i);
            ys60Var.d = iC;
            iC += ys60Var.a.o.b.c();
        }
        return new ht60(arrayList, (q470) this.m);
    }

    public ci40 h(int i, int i2, List list) {
        ArrayList arrayList = (ArrayList) this.e;
        i150.d(i >= 0 && i <= i2 && i2 <= arrayList.size());
        i150.d(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((ys60) arrayList.get(i3)).a.p((o040) list.get(i3 - i));
        }
        return g();
    }

    public void i(qe60 qe60Var) {
        ArrayList arrayList = (ArrayList) this.e;
        i150.f(!this.b);
        this.l = qe60Var;
        for (int i = 0; i < arrayList.size(); i++) {
            ys60 ys60Var = (ys60) arrayList.get(i);
            q(ys60Var);
            ((HashSet) this.j).add(ys60Var);
        }
        this.b = true;
    }

    public void j(y270 y270Var) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.f;
        ys60 ys60Var = (ys60) identityHashMap.remove(y270Var);
        ys60Var.getClass();
        ys60Var.a.a(y270Var);
        ys60Var.c.remove(((s270) y270Var).b);
        if (!identityHashMap.isEmpty()) {
            o();
        }
        p(ys60Var);
    }

    public ci40 k(int i, ArrayList arrayList, q470 q470Var) {
        ArrayList arrayList2 = (ArrayList) this.e;
        if (!arrayList.isEmpty()) {
            this.m = q470Var;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                ys60 ys60Var = (ys60) arrayList.get(i2 - i);
                if (i2 > 0) {
                    ys60 ys60Var2 = (ys60) arrayList2.get(i2 - 1);
                    ys60Var.d = ys60Var2.a.o.b.c() + ys60Var2.d;
                    ys60Var.e = false;
                    ys60Var.c.clear();
                } else {
                    ys60Var.d = 0;
                    ys60Var.e = false;
                    ys60Var.c.clear();
                }
                int iC = ys60Var.a.o.b.c();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((ys60) arrayList2.get(i3)).d += iC;
                }
                arrayList2.add(i2, ys60Var);
                ((HashMap) this.g).put(ys60Var.b, ys60Var);
                if (this.b) {
                    q(ys60Var);
                    if (((IdentityHashMap) this.f).isEmpty()) {
                        ((HashSet) this.j).add(ys60Var);
                    } else {
                        xs60 xs60Var = (xs60) ((HashMap) this.h).get(ys60Var);
                        if (xs60Var != null) {
                            xs60Var.a.e(xs60Var.b);
                        }
                    }
                }
            }
        }
        return g();
    }

    public ci40 l(int i, int i2, q470 q470Var) {
        boolean z = false;
        if (i >= 0 && i <= i2 && i2 <= ((ArrayList) this.e).size()) {
            z = true;
        }
        i150.d(z);
        this.m = q470Var;
        r(i, i2);
        return g();
    }

    public ci40 m(ArrayList arrayList, q470 q470Var) {
        ArrayList arrayList2 = (ArrayList) this.e;
        r(0, arrayList2.size());
        return k(arrayList2.size(), arrayList, q470Var);
    }

    public ci40 n(q470 q470Var) {
        int size = ((ArrayList) this.e).size();
        if (q470Var.b.length != size) {
            q470Var = new q470(new Random(q470Var.a.nextLong())).a(size);
        }
        this.m = q470Var;
        return g();
    }

    public void o() {
        Iterator it = ((HashSet) this.j).iterator();
        while (it.hasNext()) {
            ys60 ys60Var = (ys60) it.next();
            if (ys60Var.c.isEmpty()) {
                xs60 xs60Var = (xs60) ((HashMap) this.h).get(ys60Var);
                if (xs60Var != null) {
                    xs60Var.a.e(xs60Var.b);
                }
                it.remove();
            }
        }
    }

    public void p(ys60 ys60Var) {
        if (ys60Var.e && ys60Var.c.isEmpty()) {
            xs60 xs60Var = (xs60) ((HashMap) this.h).remove(ys60Var);
            xs60Var.getClass();
            ws60 ws60Var = xs60Var.c;
            v170 v170Var = xs60Var.a;
            v170Var.l(xs60Var.b);
            v170Var.o(ws60Var);
            v170Var.n(ws60Var);
            ((HashSet) this.j).remove(ys60Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [a370, qs60] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void q(ys60 ys60Var) {
        v270 v270Var = ys60Var.a;
        ?? r1 = new a370() { // from class: qs60
            @Override // defpackage.a370
            public final void a(v170 v170Var, ci40 ci40Var) {
                ch50 ch50Var = ((gr60) this.a.d).i;
                ch50Var.a.removeMessages(2);
                ch50Var.c(22);
            }
        };
        ws60 ws60Var = new ws60(this, ys60Var);
        ((HashMap) this.h).put(ys60Var, new xs60(v270Var, r1, ws60Var));
        int i = vi50.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        m370 m370Var = v270Var.c;
        ((CopyOnWriteArrayList) m370Var.b).add(new l370(handler, ws60Var));
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        m330 m330Var = v270Var.d;
        ((CopyOnWriteArrayList) m330Var.d).add(new u070(ws60Var));
        v270Var.i(r1, (qe60) this.l, (ix60) this.c);
    }

    public void r(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        while (true) {
            i2--;
            if (i2 < i) {
                return;
            }
            ys60 ys60Var = (ys60) arrayList.remove(i2);
            ((HashMap) this.g).remove(ys60Var.b);
            int i3 = -ys60Var.a.o.b.c();
            for (int i4 = i2; i4 < arrayList.size(); i4++) {
                ((ys60) arrayList.get(i4)).d += i3;
            }
            ys60Var.e = true;
            if (this.b) {
                p(ys60Var);
            }
        }
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) {
        float f;
        dq50 dq50Var = (dq50) this.e;
        gt40 gt40VarA = (gt40) this.i;
        fp50 fp50Var = (fp50) this.g;
        lf40 lf40Var = (lf40) this.j;
        boolean z2 = this.b;
        jv40 jv40Var = (jv40) ha50.k((sp40) this.h);
        try {
            if (gt40VarA.v0()) {
                if (((Boolean) qb40.d.c.a(xa40.O0)).booleanValue()) {
                    gt40VarA = ((i950) this.d).a(dq50Var.e, null, null);
                    gt40VarA.c1("/reward", new we40((r450) jv40Var.w.g(), (byte) 2));
                    kmu kmuVar = new kmu((byte) 24);
                    ((h950) jv40Var.x.g()).a(gt40VarA, true, z2 ? lf40Var : null, ((ia50) this.l).c);
                    gt40VarA.W().h = new ug10((Object) kmuVar, (Object) gt40VarA, (byte) 16);
                    gt40VarA.W().i = new hf40(gt40VarA);
                    ip50 ip50Var = fp50Var.s;
                    gt40VarA.c0(ip50Var.b, ip50Var.a);
                }
            }
            gt40 gt40Var = gt40VarA;
            gt40Var.S0(true);
            boolean z3 = false;
            boolean zA = z2 ? lf40Var.a(false) : false;
            m170 m170Var = g470.A.c;
            boolean zH = m170.h((Context) this.c);
            if (z2) {
                synchronized (lf40Var) {
                    z3 = lf40Var.b;
                }
            }
            boolean z4 = z3;
            if (z2) {
                synchronized (lf40Var) {
                    f = lf40Var.c;
                }
            } else {
                f = 0.0f;
            }
            zzl zzlVar = new zzl(zA, zH, z4, f, z, fp50Var.O, fp50Var.P);
            if (d150Var != null) {
                d150Var.d();
            }
            c550 c550Var = (c550) jv40Var.v.g();
            VersionInfoParcel versionInfoParcel = (VersionInfoParcel) this.f;
            int i = fp50Var.Q;
            String str = fp50Var.B;
            ip50 ip50Var2 = fp50Var.s;
            r760.c(context, new AdOverlayInfoParcel(c550Var, gt40Var, i, versionInfoParcel, str, zzlVar, ip50Var2.b, ip50Var2.a, dq50Var.f, d150Var, fp50Var.b() ? (cg50) this.k : null, gt40Var.E()), true, (pa50) this.m);
        } catch (zzcec e) {
            zvz.U("", e);
        }
    }

    public ork(gr60 gr60Var, ow60 ow60Var, ch50 ch50Var, ix60 ix60Var) {
        this.c = ix60Var;
        this.d = gr60Var;
        this.m = new q470();
        this.f = new IdentityHashMap();
        this.g = new HashMap();
        this.e = new ArrayList();
        this.i = ow60Var;
        this.k = ch50Var;
        this.h = new HashMap();
        this.j = new HashSet();
    }

    public ork(Context context, i950 i950Var, dq50 dq50Var, VersionInfoParcel versionInfoParcel, fp50 fp50Var, sp40 sp40Var, gt40 gt40Var, lf40 lf40Var, boolean z, cg50 cg50Var, ia50 ia50Var, pa50 pa50Var) {
        this.c = context;
        this.d = i950Var;
        this.e = dq50Var;
        this.f = versionInfoParcel;
        this.g = fp50Var;
        this.h = sp40Var;
        this.i = gt40Var;
        this.j = lf40Var;
        this.b = z;
        this.k = cg50Var;
        this.l = ia50Var;
        this.m = pa50Var;
    }
}
