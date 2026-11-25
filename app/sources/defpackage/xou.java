package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xou extends lwx implements Function2 {
    public long h;
    public long i;
    public List j;
    public Set k;
    public Set l;
    public List m;
    public List n;
    public List o;
    public Set p;
    public byte q;
    public final /* synthetic */ ftg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xou(ftg ftgVar, Continuation continuation) {
        super(2, continuation);
        this.r = ftgVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new xou(this.r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((xou) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0190 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x021e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0124 A[LOOP:8: B:17:0x011e->B:19:0x0124, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x015a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0171  */
    /* JADX WARN: Code duplicated, block: B:29:0x0187  */
    /* JADX WARN: Code duplicated, block: B:36:0x01aa A[LOOP:5: B:34:0x01a4->B:36:0x01aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x021d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0256  */
    /* JADX WARN: Code duplicated, block: B:60:0x026b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0293  */
    /* JADX WARN: Code duplicated, block: B:68:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x0309  */
    /* JADX WARN: Code duplicated, block: B:82:0x0336 A[PHI: r2 r3 r4 r6 r8 r11 r14
  0x0336: PHI (r2v3 java.lang.Object) = (r2v2 java.lang.Object), (r2v7 java.lang.Object) binds: [B:80:0x0333, B:7:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0336: PHI (r3v31 java.util.List) = (r3v39 java.util.List), (r3v32 java.util.List) binds: [B:80:0x0333, B:7:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0336: PHI (r4v30 java.util.List) = (r4v28 java.util.List), (r4v33 java.util.List) binds: [B:80:0x0333, B:7:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0336: PHI (r6v35 java.util.List) = (r6v32 java.util.List), (r6v38 java.util.List) binds: [B:80:0x0333, B:7:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0336: PHI (r8v12 long) = (r8v8 long), (r8v16 long) binds: [B:80:0x0333, B:7:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0336: PHI (r11v16 java.util.Set) = (r11v12 java.util.Set), (r11v20 java.util.Set) binds: [B:80:0x0333, B:7:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0336: PHI (r14v27 long) = (r14v23 long), (r14v28 long) binds: [B:80:0x0333, B:7:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x034e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0398  */
    /* JADX WARN: Code duplicated, block: B:95:0x03b2 A[LOOP:0: B:93:0x03ac->B:95:0x03b2, LOOP_END] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long jP;
        long jN;
        Object objM;
        List list;
        ArrayList arrayList;
        Iterator it;
        Set setQ0;
        Object objM2;
        Set set;
        long j;
        List list2;
        long j2;
        Iterator it2;
        ArrayList arrayList2;
        Iterator it3;
        Set setQ1;
        ArrayList<j020> arrayList3;
        ArrayList arrayList4;
        Set set2;
        Object objZ0;
        Set set3;
        long j3;
        List list3;
        long jD;
        xty xtyVar;
        j020 j020Var;
        e120 e120Var;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Iterator it4;
        Set set4;
        Object objM3;
        long j4;
        List list4;
        Set set5;
        long j5;
        long j6;
        String str;
        boolean z;
        boolean z2;
        String str2;
        qou mouVar;
        List list5;
        List list6;
        Object objL;
        List list7;
        Set set6;
        ArrayList arrayList7;
        Object objK0;
        Set set7;
        List list8;
        List list9;
        List list10;
        ArrayList arrayList8;
        ftg ftgVar = this.r;
        tnt tntVar = (tnt) ftgVar.f;
        o220 o220Var = (o220) ftgVar.c;
        s9 s9Var = (s9) ftgVar.g;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        switch (this.q) {
            case 0:
                hzg.W(obj);
                s9Var.getClass();
                jP = s9Var.a.k.p();
                s9Var.getClass();
                jN = s9Var.a.k.n();
                xdd xddVarE = ((p320) o220Var).e(jP);
                this.h = jP;
                this.i = jN;
                this.q = (byte) 1;
                objM = cn3.M(xddVarE, this);
                if (objM != vo6Var) {
                    Object obj2 = ((gct) objM).b;
                    hzg.W(obj2);
                    list = (List) obj2;
                    List list11 = list;
                    arrayList = new ArrayList(jz4.q(10, list11));
                    it = list11.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new l220(((j020) it.next()).b()));
                    }
                    setQ0 = CollectionsKt.Q0(arrayList);
                    x220 x220VarD = ((p320) o220Var).d(jP);
                    this.j = list;
                    this.k = setQ0;
                    this.h = jP;
                    this.i = jN;
                    this.q = (byte) 2;
                    objM2 = cn3.M(x220VarD, this);
                    if (objM2 != vo6Var) {
                        long j7 = jN;
                        set = setQ0;
                        j = j7;
                        list2 = list;
                        j2 = jP;
                        ArrayList arrayList9 = new ArrayList();
                        it2 = ((Iterable) objM2).iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            e120Var = (e120) next;
                            Iterator it5 = it2;
                            if (!set.contains(new l220(e120Var.d)) && e120Var.c == x120.Trail) {
                                arrayList9.add(next);
                            }
                            it2 = it5;
                        }
                        arrayList2 = new ArrayList(jz4.q(10, arrayList9));
                        it3 = arrayList9.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(new v30(((e120) it3.next()).a));
                        }
                        setQ1 = CollectionsKt.Q0(arrayList2);
                        arrayList3 = new ArrayList();
                        for (Object obj3 : list2) {
                            j020Var = (j020) obj3;
                            if (!j020Var.h() || j020Var.getType() == s320.Custom) {
                                arrayList3.add(obj3);
                            }
                        }
                        arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                        for (j020 j020Var2 : arrayList3) {
                            pou pouVar = new pou(j020Var2);
                            jD = j020Var2.d();
                            xtyVar = new xty(jD);
                            Set set8 = setQ1;
                            if (wu9.c(jD, 0L) <= 0) {
                                xtyVar = null;
                            }
                            arrayList4.add(new vou(pouVar, xtyVar, 4));
                            setQ1 = set8;
                        }
                        set2 = setQ1;
                        wou wouVar = (wou) ftgVar.e;
                        this.j = null;
                        this.k = null;
                        this.l = set2;
                        this.m = arrayList4;
                        this.h = j2;
                        this.i = j;
                        this.q = (byte) 3;
                        objZ0 = khg.z0(wouVar.a, true, false, new lb8((byte) 4, j, j2), this);
                        if (objZ0 != vo6Var) {
                            set3 = set2;
                            j3 = j2;
                            list3 = arrayList4;
                            arrayList5 = new ArrayList();
                            for (Object obj4 : (Iterable) objZ0) {
                                if (!StringsKt.T(((y9k) obj4).c)) {
                                    arrayList5.add(obj4);
                                }
                            }
                            arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                            it4 = arrayList5.iterator();
                            while (it4.hasNext()) {
                                y9k y9kVar = (y9k) it4.next();
                                Set set9 = set3;
                                j5 = y9kVar.a;
                                j6 = y9kVar.b;
                                str = y9kVar.c;
                                Iterator it6 = it4;
                                z = y9kVar.d;
                                z2 = y9kVar.e;
                                str2 = y9kVar.f;
                                str.getClass();
                                str2.getClass();
                                if (z) {
                                    mouVar = new jou(j5, j6, str, str2);
                                } else if (z2) {
                                    mouVar = new lou(j5, j6, str, str2);
                                } else {
                                    mouVar = new mou(j5, j6, str, str2);
                                }
                                arrayList6.add(new vou(mouVar, (xty) null, 6));
                                set3 = set9;
                                it4 = it6;
                            }
                            set4 = set3;
                            this.j = null;
                            this.k = null;
                            this.l = set4;
                            this.m = list3;
                            this.n = arrayList6;
                            this.h = j3;
                            this.i = j;
                            this.q = (byte) 4;
                            objM3 = tntVar.m(this);
                            if (objM3 != vo6Var) {
                                j4 = j3;
                                list4 = list3;
                                set5 = set4;
                                list5 = arrayList6;
                                list6 = (List) objM3;
                                this.j = null;
                                this.k = null;
                                this.l = set5;
                                this.m = list4;
                                this.n = list5;
                                this.o = list6;
                                this.h = j4;
                                this.i = j;
                                this.q = (byte) 5;
                                objL = tntVar.l(list6, this);
                                list7 = list5;
                                if (objL != vo6Var) {
                                    set6 = (Set) objL;
                                    LinkedHashSet linkedHashSetH = nuv.h(set5, set6);
                                    arrayList7 = new ArrayList();
                                    for (Object obj5 : linkedHashSetH) {
                                        if (((v30) obj5).a > 0) {
                                            arrayList7.add(obj5);
                                        }
                                    }
                                    hqe hqeVar = (hqe) ftgVar.d;
                                    this.j = null;
                                    this.k = null;
                                    this.l = null;
                                    this.m = list4;
                                    this.n = list7;
                                    this.o = list6;
                                    this.p = set6;
                                    this.h = j4;
                                    this.i = j;
                                    this.q = (byte) 6;
                                    objK0 = ln1.K0(hqeVar.b, new hkd(arrayList7, hqeVar, null, (byte) 19), this);
                                    if (objK0 != vo6Var) {
                                        set7 = set6;
                                        list8 = list6;
                                        list9 = list4;
                                        list10 = list7;
                                        Iterable<nj00> iterable = (Iterable) objK0;
                                        arrayList8 = new ArrayList(jz4.q(10, iterable));
                                        for (nj00 nj00Var : iterable) {
                                            arrayList8.add(new vou(new oou(nj00Var.a, nj00Var.b, nj00Var.c), (xty) null, set7.contains(new v30(nj00Var.a))));
                                        }
                                        return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list9, arrayList8), list10), list8);
                                    }
                                }
                            }
                        }
                    }
                }
                return vo6Var;
            case 1:
                long j8 = this.i;
                long j9 = this.h;
                hzg.W(obj);
                jN = j8;
                jP = j9;
                objM = obj;
                Object obj6 = ((gct) objM).b;
                hzg.W(obj6);
                list = (List) obj6;
                List list12 = list;
                arrayList = new ArrayList(jz4.q(10, list12));
                it = list12.iterator();
                while (it.hasNext()) {
                    arrayList.add(new l220(((j020) it.next()).b()));
                }
                setQ0 = CollectionsKt.Q0(arrayList);
                x220 x220VarD2 = ((p320) o220Var).d(jP);
                this.j = list;
                this.k = setQ0;
                this.h = jP;
                this.i = jN;
                this.q = (byte) 2;
                objM2 = cn3.M(x220VarD2, this);
                if (objM2 != vo6Var) {
                    long j10 = jN;
                    set = setQ0;
                    j = j10;
                    list2 = list;
                    j2 = jP;
                    ArrayList arrayList10 = new ArrayList();
                    it2 = ((Iterable) objM2).iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        e120Var = (e120) next2;
                        Iterator it7 = it2;
                        if (!set.contains(new l220(e120Var.d))) {
                        }
                        it2 = it7;
                    }
                    arrayList2 = new ArrayList(jz4.q(10, arrayList10));
                    it3 = arrayList10.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(new v30(((e120) it3.next()).a));
                    }
                    setQ1 = CollectionsKt.Q0(arrayList2);
                    arrayList3 = new ArrayList();
                    while (r4.hasNext()) {
                        j020Var = (j020) obj3;
                        if (!j020Var.h()) {
                        }
                        arrayList3.add(obj3);
                    }
                    arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                    while (r3.hasNext()) {
                        pou pouVar2 = new pou(j020Var2);
                        jD = j020Var2.d();
                        xtyVar = new xty(jD);
                        Set set10 = setQ1;
                        if (wu9.c(jD, 0L) <= 0) {
                            xtyVar = null;
                        }
                        arrayList4.add(new vou(pouVar2, xtyVar, 4));
                        setQ1 = set10;
                    }
                    set2 = setQ1;
                    wou wouVar2 = (wou) ftgVar.e;
                    this.j = null;
                    this.k = null;
                    this.l = set2;
                    this.m = arrayList4;
                    this.h = j2;
                    this.i = j;
                    this.q = (byte) 3;
                    objZ0 = khg.z0(wouVar2.a, true, false, new lb8((byte) 4, j, j2), this);
                    if (objZ0 != vo6Var) {
                        set3 = set2;
                        j3 = j2;
                        list3 = arrayList4;
                        arrayList5 = new ArrayList();
                        while (r3.hasNext()) {
                            if (!StringsKt.T(((y9k) obj4).c)) {
                                arrayList5.add(obj4);
                            }
                        }
                        arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                        it4 = arrayList5.iterator();
                        while (it4.hasNext()) {
                            y9k y9kVar2 = (y9k) it4.next();
                            Set set11 = set3;
                            j5 = y9kVar2.a;
                            j6 = y9kVar2.b;
                            str = y9kVar2.c;
                            Iterator it8 = it4;
                            z = y9kVar2.d;
                            z2 = y9kVar2.e;
                            str2 = y9kVar2.f;
                            str.getClass();
                            str2.getClass();
                            if (z) {
                                mouVar = new jou(j5, j6, str, str2);
                            } else if (z2) {
                                mouVar = new lou(j5, j6, str, str2);
                            } else {
                                mouVar = new mou(j5, j6, str, str2);
                            }
                            arrayList6.add(new vou(mouVar, (xty) null, 6));
                            set3 = set11;
                            it4 = it8;
                        }
                        set4 = set3;
                        this.j = null;
                        this.k = null;
                        this.l = set4;
                        this.m = list3;
                        this.n = arrayList6;
                        this.h = j3;
                        this.i = j;
                        this.q = (byte) 4;
                        objM3 = tntVar.m(this);
                        if (objM3 != vo6Var) {
                            j4 = j3;
                            list4 = list3;
                            set5 = set4;
                            list5 = arrayList6;
                            list6 = (List) objM3;
                            this.j = null;
                            this.k = null;
                            this.l = set5;
                            this.m = list4;
                            this.n = list5;
                            this.o = list6;
                            this.h = j4;
                            this.i = j;
                            this.q = (byte) 5;
                            objL = tntVar.l(list6, this);
                            list7 = list5;
                            if (objL != vo6Var) {
                                set6 = (Set) objL;
                                LinkedHashSet linkedHashSetH2 = nuv.h(set5, set6);
                                arrayList7 = new ArrayList();
                                while (r7.hasNext()) {
                                    if (((v30) obj5).a > 0) {
                                        arrayList7.add(obj5);
                                    }
                                }
                                hqe hqeVar2 = (hqe) ftgVar.d;
                                this.j = null;
                                this.k = null;
                                this.l = null;
                                this.m = list4;
                                this.n = list7;
                                this.o = list6;
                                this.p = set6;
                                this.h = j4;
                                this.i = j;
                                this.q = (byte) 6;
                                objK0 = ln1.K0(hqeVar2.b, new hkd(arrayList7, hqeVar2, null, (byte) 19), this);
                                if (objK0 != vo6Var) {
                                    set7 = set6;
                                    list8 = list6;
                                    list9 = list4;
                                    list10 = list7;
                                    Iterable<nj00> iterable2 = (Iterable) objK0;
                                    arrayList8 = new ArrayList(jz4.q(10, iterable2));
                                    while (r0.hasNext()) {
                                        arrayList8.add(new vou(new oou(nj00Var.a, nj00Var.b, nj00Var.c), (xty) null, set7.contains(new v30(nj00Var.a))));
                                    }
                                    return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list9, arrayList8), list10), list8);
                                }
                            }
                        }
                    }
                }
                return vo6Var;
            case 2:
                long j11 = this.i;
                jP = this.h;
                set = this.k;
                list2 = this.j;
                hzg.W(obj);
                j = j11;
                objM2 = obj;
                j2 = jP;
                ArrayList arrayList11 = new ArrayList();
                it2 = ((Iterable) objM2).iterator();
                while (it2.hasNext()) {
                    Object next3 = it2.next();
                    e120Var = (e120) next3;
                    Iterator it9 = it2;
                    if (!set.contains(new l220(e120Var.d))) {
                    }
                    it2 = it9;
                }
                arrayList2 = new ArrayList(jz4.q(10, arrayList11));
                it3 = arrayList11.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(new v30(((e120) it3.next()).a));
                }
                setQ1 = CollectionsKt.Q0(arrayList2);
                arrayList3 = new ArrayList();
                while (r4.hasNext()) {
                    j020Var = (j020) obj3;
                    if (!j020Var.h()) {
                    }
                    arrayList3.add(obj3);
                }
                arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                while (r3.hasNext()) {
                    pou pouVar3 = new pou(j020Var2);
                    jD = j020Var2.d();
                    xtyVar = new xty(jD);
                    Set set12 = setQ1;
                    if (wu9.c(jD, 0L) <= 0) {
                        xtyVar = null;
                    }
                    arrayList4.add(new vou(pouVar3, xtyVar, 4));
                    setQ1 = set12;
                }
                set2 = setQ1;
                wou wouVar3 = (wou) ftgVar.e;
                this.j = null;
                this.k = null;
                this.l = set2;
                this.m = arrayList4;
                this.h = j2;
                this.i = j;
                this.q = (byte) 3;
                objZ0 = khg.z0(wouVar3.a, true, false, new lb8((byte) 4, j, j2), this);
                if (objZ0 != vo6Var) {
                    set3 = set2;
                    j3 = j2;
                    list3 = arrayList4;
                    arrayList5 = new ArrayList();
                    while (r3.hasNext()) {
                        if (!StringsKt.T(((y9k) obj4).c)) {
                            arrayList5.add(obj4);
                        }
                    }
                    arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                    it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        y9k y9kVar3 = (y9k) it4.next();
                        Set set13 = set3;
                        j5 = y9kVar3.a;
                        j6 = y9kVar3.b;
                        str = y9kVar3.c;
                        Iterator it10 = it4;
                        z = y9kVar3.d;
                        z2 = y9kVar3.e;
                        str2 = y9kVar3.f;
                        str.getClass();
                        str2.getClass();
                        if (z) {
                            mouVar = new jou(j5, j6, str, str2);
                        } else if (z2) {
                            mouVar = new lou(j5, j6, str, str2);
                        } else {
                            mouVar = new mou(j5, j6, str, str2);
                        }
                        arrayList6.add(new vou(mouVar, (xty) null, 6));
                        set3 = set13;
                        it4 = it10;
                    }
                    set4 = set3;
                    this.j = null;
                    this.k = null;
                    this.l = set4;
                    this.m = list3;
                    this.n = arrayList6;
                    this.h = j3;
                    this.i = j;
                    this.q = (byte) 4;
                    objM3 = tntVar.m(this);
                    if (objM3 != vo6Var) {
                        j4 = j3;
                        list4 = list3;
                        set5 = set4;
                        list5 = arrayList6;
                        list6 = (List) objM3;
                        this.j = null;
                        this.k = null;
                        this.l = set5;
                        this.m = list4;
                        this.n = list5;
                        this.o = list6;
                        this.h = j4;
                        this.i = j;
                        this.q = (byte) 5;
                        objL = tntVar.l(list6, this);
                        list7 = list5;
                        if (objL != vo6Var) {
                            set6 = (Set) objL;
                            LinkedHashSet linkedHashSetH3 = nuv.h(set5, set6);
                            arrayList7 = new ArrayList();
                            while (r7.hasNext()) {
                                if (((v30) obj5).a > 0) {
                                    arrayList7.add(obj5);
                                }
                            }
                            hqe hqeVar3 = (hqe) ftgVar.d;
                            this.j = null;
                            this.k = null;
                            this.l = null;
                            this.m = list4;
                            this.n = list7;
                            this.o = list6;
                            this.p = set6;
                            this.h = j4;
                            this.i = j;
                            this.q = (byte) 6;
                            objK0 = ln1.K0(hqeVar3.b, new hkd(arrayList7, hqeVar3, null, (byte) 19), this);
                            if (objK0 != vo6Var) {
                                set7 = set6;
                                list8 = list6;
                                list9 = list4;
                                list10 = list7;
                                Iterable<nj00> iterable3 = (Iterable) objK0;
                                arrayList8 = new ArrayList(jz4.q(10, iterable3));
                                while (r0.hasNext()) {
                                    arrayList8.add(new vou(new oou(nj00Var.a, nj00Var.b, nj00Var.c), (xty) null, set7.contains(new v30(nj00Var.a))));
                                }
                                return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list9, arrayList8), list10), list8);
                            }
                        }
                    }
                }
                return vo6Var;
            case 3:
                long j12 = this.i;
                j3 = this.h;
                list3 = this.m;
                set3 = this.l;
                Set set14 = this.k;
                List list13 = this.j;
                hzg.W(obj);
                j = j12;
                objZ0 = obj;
                arrayList5 = new ArrayList();
                while (r3.hasNext()) {
                    if (!StringsKt.T(((y9k) obj4).c)) {
                        arrayList5.add(obj4);
                    }
                }
                arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    y9k y9kVar4 = (y9k) it4.next();
                    Set set15 = set3;
                    j5 = y9kVar4.a;
                    j6 = y9kVar4.b;
                    str = y9kVar4.c;
                    Iterator it11 = it4;
                    z = y9kVar4.d;
                    z2 = y9kVar4.e;
                    str2 = y9kVar4.f;
                    str.getClass();
                    str2.getClass();
                    if (z) {
                        mouVar = new jou(j5, j6, str, str2);
                    } else if (z2) {
                        mouVar = new lou(j5, j6, str, str2);
                    } else {
                        mouVar = new mou(j5, j6, str, str2);
                    }
                    arrayList6.add(new vou(mouVar, (xty) null, 6));
                    set3 = set15;
                    it4 = it11;
                }
                set4 = set3;
                this.j = null;
                this.k = null;
                this.l = set4;
                this.m = list3;
                this.n = arrayList6;
                this.h = j3;
                this.i = j;
                this.q = (byte) 4;
                objM3 = tntVar.m(this);
                if (objM3 != vo6Var) {
                    j4 = j3;
                    list4 = list3;
                    set5 = set4;
                    list5 = arrayList6;
                    list6 = (List) objM3;
                    this.j = null;
                    this.k = null;
                    this.l = set5;
                    this.m = list4;
                    this.n = list5;
                    this.o = list6;
                    this.h = j4;
                    this.i = j;
                    this.q = (byte) 5;
                    objL = tntVar.l(list6, this);
                    list7 = list5;
                    if (objL != vo6Var) {
                        set6 = (Set) objL;
                        LinkedHashSet linkedHashSetH4 = nuv.h(set5, set6);
                        arrayList7 = new ArrayList();
                        while (r7.hasNext()) {
                            if (((v30) obj5).a > 0) {
                                arrayList7.add(obj5);
                            }
                        }
                        hqe hqeVar4 = (hqe) ftgVar.d;
                        this.j = null;
                        this.k = null;
                        this.l = null;
                        this.m = list4;
                        this.n = list7;
                        this.o = list6;
                        this.p = set6;
                        this.h = j4;
                        this.i = j;
                        this.q = (byte) 6;
                        objK0 = ln1.K0(hqeVar4.b, new hkd(arrayList7, hqeVar4, null, (byte) 19), this);
                        if (objK0 != vo6Var) {
                            set7 = set6;
                            list8 = list6;
                            list9 = list4;
                            list10 = list7;
                            Iterable<nj00> iterable4 = (Iterable) objK0;
                            arrayList8 = new ArrayList(jz4.q(10, iterable4));
                            while (r0.hasNext()) {
                                arrayList8.add(new vou(new oou(nj00Var.a, nj00Var.b, nj00Var.c), (xty) null, set7.contains(new v30(nj00Var.a))));
                            }
                            return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list9, arrayList8), list10), list8);
                        }
                    }
                }
                return vo6Var;
            case 4:
                long j13 = this.i;
                long j14 = this.h;
                List list14 = this.n;
                List list15 = this.m;
                Set set16 = this.l;
                Set set17 = this.k;
                List list16 = this.j;
                hzg.W(obj);
                list5 = list14;
                j = j13;
                list4 = list15;
                set5 = set16;
                j4 = j14;
                objM3 = obj;
                list6 = (List) objM3;
                this.j = null;
                this.k = null;
                this.l = set5;
                this.m = list4;
                this.n = list5;
                this.o = list6;
                this.h = j4;
                this.i = j;
                this.q = (byte) 5;
                objL = tntVar.l(list6, this);
                list7 = list5;
                if (objL != vo6Var) {
                    set6 = (Set) objL;
                    LinkedHashSet linkedHashSetH5 = nuv.h(set5, set6);
                    arrayList7 = new ArrayList();
                    while (r7.hasNext()) {
                        if (((v30) obj5).a > 0) {
                            arrayList7.add(obj5);
                        }
                    }
                    hqe hqeVar5 = (hqe) ftgVar.d;
                    this.j = null;
                    this.k = null;
                    this.l = null;
                    this.m = list4;
                    this.n = list7;
                    this.o = list6;
                    this.p = set6;
                    this.h = j4;
                    this.i = j;
                    this.q = (byte) 6;
                    objK0 = ln1.K0(hqeVar5.b, new hkd(arrayList7, hqeVar5, null, (byte) 19), this);
                    if (objK0 != vo6Var) {
                        set7 = set6;
                        list8 = list6;
                        list9 = list4;
                        list10 = list7;
                        Iterable<nj00> iterable5 = (Iterable) objK0;
                        arrayList8 = new ArrayList(jz4.q(10, iterable5));
                        while (r0.hasNext()) {
                            arrayList8.add(new vou(new oou(nj00Var.a, nj00Var.b, nj00Var.c), (xty) null, set7.contains(new v30(nj00Var.a))));
                        }
                        return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list9, arrayList8), list10), list8);
                    }
                }
                return vo6Var;
            case 5:
                long j15 = this.i;
                j4 = this.h;
                list6 = this.o;
                List list17 = this.n;
                List list18 = this.m;
                set5 = this.l;
                Set set18 = this.k;
                List list19 = this.j;
                hzg.W(obj);
                list7 = list17;
                list4 = list18;
                j = j15;
                objL = obj;
                set6 = (Set) objL;
                LinkedHashSet linkedHashSetH6 = nuv.h(set5, set6);
                arrayList7 = new ArrayList();
                while (r7.hasNext()) {
                    if (((v30) obj5).a > 0) {
                        arrayList7.add(obj5);
                    }
                }
                hqe hqeVar6 = (hqe) ftgVar.d;
                this.j = null;
                this.k = null;
                this.l = null;
                this.m = list4;
                this.n = list7;
                this.o = list6;
                this.p = set6;
                this.h = j4;
                this.i = j;
                this.q = (byte) 6;
                objK0 = ln1.K0(hqeVar6.b, new hkd(arrayList7, hqeVar6, null, (byte) 19), this);
                if (objK0 != vo6Var) {
                    set7 = set6;
                    list8 = list6;
                    list9 = list4;
                    list10 = list7;
                    Iterable<nj00> iterable6 = (Iterable) objK0;
                    arrayList8 = new ArrayList(jz4.q(10, iterable6));
                    while (r0.hasNext()) {
                        arrayList8.add(new vou(new oou(nj00Var.a, nj00Var.b, nj00Var.c), (xty) null, set7.contains(new v30(nj00Var.a))));
                    }
                    return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list9, arrayList8), list10), list8);
                }
                return vo6Var;
            case 6:
                set7 = this.p;
                list8 = this.o;
                List list20 = this.n;
                list9 = this.m;
                Set set19 = this.l;
                Set set20 = this.k;
                List list21 = this.j;
                hzg.W(obj);
                objK0 = obj;
                list10 = list20;
                Iterable<nj00> iterable7 = (Iterable) objK0;
                arrayList8 = new ArrayList(jz4.q(10, iterable7));
                while (r0.hasNext()) {
                    arrayList8.add(new vou(new oou(nj00Var.a, nj00Var.b, nj00Var.c), (xty) null, set7.contains(new v30(nj00Var.a))));
                }
                return CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list9, arrayList8), list10), list8);
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
