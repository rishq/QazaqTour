package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class lkh {
    public static final /* synthetic */ dgh[] q = {new khl(lkh.class, "_hasSetter", "get_hasSetter()Z", 0), new khl(lkh.class, "_hasGetter", "get_hasGetter()Z", 0)};
    public int a;
    public final String b;
    public final mkh c;
    public final mkh d;
    public final ArrayList e;
    public nkh f;
    public final ArrayList g;
    public final ArrayList h;
    public rkh i;
    public nkh j;
    public final ArrayList k;
    public final LinkedHashMap l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;

    public lkh(int i, int i2, int i3, String str) {
        int i4;
        str.getClass();
        this.a = i;
        this.b = str;
        j6d j6dVar = m6d.D;
        j6dVar.getClass();
        c6d c6dVar = new c6d(j6dVar, 1);
        z5d z5dVar = z5d.b;
        int i5 = c6dVar.b;
        if (i5 != 1 || (i4 = c6dVar.c) != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar, " was passed"));
            throw null;
        }
        j6d j6dVar2 = m6d.C;
        j6dVar2.getClass();
        c6d c6dVar2 = new c6d(j6dVar2, 1);
        if (c6dVar2.b != 1 || c6dVar2.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar2, " was passed"));
            throw null;
        }
        int i6 = 1 << c6dVar2.a;
        mkh mkhVar = new mkh(i2);
        dgh[] dghVarArr = q;
        dghVarArr[1].getClass();
        z5dVar.set(this, Integer.valueOf(i6 | this.a));
        this.c = mkhVar;
        dghVarArr[0].getClass();
        this.d = ((((Number) z5dVar.get(this)).intValue() >>> c6dVar.a) & ((1 << i5) - 1)) == i4 ? new mkh(i3) : null;
        this.e = new ArrayList(0);
        this.g = new ArrayList(0);
        new ArrayList(0);
        this.h = new ArrayList();
        this.k = new ArrayList(0);
        this.l = new LinkedHashMap(0);
        this.m = new ArrayList(0);
        this.n = new ArrayList(0);
        this.o = new ArrayList(0);
        q2l.a.getClass();
        List listA = p2l.a();
        ArrayList arrayList = new ArrayList(jz4.q(10, listA));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((mch) ((q2l) it.next())).getClass();
            arrayList.add(new wch());
        }
        this.p = arrayList;
    }

    public final String a() {
        return this.b;
    }

    public final nkh b() {
        return this.f;
    }

    public final nkh c() {
        nkh nkhVar = this.j;
        if (nkhVar != null) {
            return nkhVar;
        }
        Intrinsics.l("returnType");
        throw null;
    }
}
