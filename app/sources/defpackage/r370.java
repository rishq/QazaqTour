package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.ads.zzup;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r370 extends m270 {
    public static final o040 r;
    public final v170[] k;
    public final ArrayList l;
    public final ci40[] m;
    public final ArrayList n;
    public int o = -1;
    public long[][] p;
    public zzup q;

    static {
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        List list = Collections.EMPTY_LIST;
        ez30 ez30Var = ez30.a;
        r = new o040("MergingMediaSource", new av30(), null, new ex30(), b340.B);
    }

    public r370(bz50 bz50Var, v170... v170VarArr) {
        this.k = v170VarArr;
        this.n = new ArrayList(Arrays.asList(v170VarArr));
        this.l = new ArrayList(v170VarArr.length);
        int i = 0;
        while (true) {
            int length = v170VarArr.length;
            if (i >= length) {
                this.m = new ci40[length];
                this.p = new long[0][];
                new HashMap();
                oz50.i(new c160().isEmpty());
                return;
            }
            this.l.add(new ArrayList());
            i++;
        }
    }

    @Override // defpackage.v170
    public final void a(y270 y270Var) {
        p370 p370Var = (p370) y270Var;
        int i = 0;
        while (true) {
            v170[] v170VarArr = this.k;
            if (i >= v170VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (((q370) list.get(i2)).b.equals(y270Var)) {
                    list.remove(i2);
                    break;
                }
            }
            v170 v170Var = v170VarArr[i];
            y270 y270Var2 = p370Var.b[i];
            if (y270Var2 instanceof d570) {
                y270Var2 = ((d570) y270Var2).b;
            }
            v170Var.a(y270Var2);
            i++;
        }
    }

    @Override // defpackage.v170
    public final y270 b(z270 z270Var, m670 m670Var, long j) {
        v170[] v170VarArr = this.k;
        int length = v170VarArr.length;
        y270[] y270VarArr = new y270[length];
        ci40[] ci40VarArr = this.m;
        int iA = ci40VarArr[0].a(z270Var.a);
        for (int i = 0; i < length; i++) {
            z270 z270VarA = z270Var.a(ci40VarArr[i].f(iA));
            y270VarArr[i] = v170VarArr[i].b(z270VarA, m670Var, j - this.p[iA][i]);
            ((List) this.l.get(i)).add(new q370(z270VarA, y270VarArr[i]));
        }
        return new p370(this.p[iA], y270VarArr);
    }

    @Override // defpackage.v170
    public final o040 c() {
        v170[] v170VarArr = this.k;
        return v170VarArr.length > 0 ? v170VarArr[0].c() : r;
    }

    @Override // defpackage.v170
    public final void j(qe60 qe60Var) {
        this.j = qe60Var;
        int i = vi50.a;
        Looper looperMyLooper = Looper.myLooper();
        i150.c(looperMyLooper);
        this.i = new Handler(looperMyLooper, null);
        int i2 = 0;
        while (true) {
            v170[] v170VarArr = this.k;
            if (i2 >= v170VarArr.length) {
                return;
            }
            t(Integer.valueOf(i2), v170VarArr[i2]);
            i2++;
        }
    }

    @Override // defpackage.m270, defpackage.v170
    public final void m() {
        super.m();
        Arrays.fill(this.m, (Object) null);
        this.o = -1;
        this.q = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // defpackage.v170
    public final void p(o040 o040Var) {
        this.k[0].p(o040Var);
    }

    @Override // defpackage.v170
    public final void r() throws zzup {
        zzup zzupVar = this.q;
        if (zzupVar != null) {
            throw zzupVar;
        }
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((l270) it.next()).a.r();
        }
    }

    @Override // defpackage.m270
    public final void s(Object obj, v170 v170Var, ci40 ci40Var) {
        int iB;
        Integer num = (Integer) obj;
        if (this.q != null) {
            return;
        }
        if (this.o == -1) {
            iB = ci40Var.b();
            this.o = iB;
        } else {
            int iB2 = ci40Var.b();
            int i = this.o;
            if (iB2 != i) {
                this.q = new zzup();
                return;
            }
            iB = i;
        }
        int length = this.p.length;
        ci40[] ci40VarArr = this.m;
        if (length == 0) {
            this.p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iB, ci40VarArr.length);
        }
        ArrayList arrayList = this.n;
        arrayList.remove(v170Var);
        ci40VarArr[num.intValue()] = ci40Var;
        if (arrayList.isEmpty()) {
            k(ci40VarArr[0]);
        }
    }

    @Override // defpackage.m270
    public final /* bridge */ /* synthetic */ z270 w(Object obj, z270 z270Var) {
        int iIntValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(iIntValue);
        for (int i = 0; i < list.size(); i++) {
            if (((q370) list.get(i)).a.equals(z270Var)) {
                return ((q370) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }
}
