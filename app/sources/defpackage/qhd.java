package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qhd extends AtomicInteger implements vid, bix {
    public static final ohd[] r = new ohd[0];
    public static final ohd[] s = new ohd[0];
    public final xhx b;
    public final x3e c;
    public final int d;
    public final int e;
    public volatile ocw f;
    public volatile boolean g;
    public final c92 h = new c92();
    public volatile boolean i;
    public final AtomicReference j;
    public final AtomicLong k;
    public bix l;
    public long m;
    public long n;
    public int o;
    public int p;
    public final int q;

    public qhd(xhx xhxVar, x3e x3eVar, int i, int i2) {
        AtomicReference atomicReference = new AtomicReference();
        this.j = atomicReference;
        this.k = new AtomicLong();
        this.b = xhxVar;
        this.c = x3eVar;
        this.d = i;
        this.e = i2;
        this.q = Math.max(1, i >> 1);
        atomicReference.lazySet(r);
    }

    @Override // defpackage.xhx
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        c();
    }

    public final boolean b() {
        if (this.i) {
            ocw ocwVar = this.f;
            if (ocwVar != null) {
                ocwVar.clear();
                return true;
            }
        } else {
            if (this.h.get() == null) {
                return false;
            }
            ocw ocwVar2 = this.f;
            if (ocwVar2 != null) {
                ocwVar2.clear();
            }
            Throwable thB = jza.b(this.h);
            if (thB != jza.a) {
                this.b.onError(thB);
            }
        }
        return true;
    }

    public final void c() {
        if (getAndIncrement() == 0) {
            d();
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        ocw ocwVar;
        ohd[] ohdVarArr;
        if (this.i) {
            return;
        }
        this.i = true;
        this.l.cancel();
        AtomicReference atomicReference = this.j;
        ohd[] ohdVarArr2 = (ohd[]) atomicReference.get();
        ohd[] ohdVarArr3 = s;
        if (ohdVarArr2 != ohdVarArr3 && (ohdVarArr = (ohd[]) atomicReference.getAndSet(ohdVarArr3)) != ohdVarArr3) {
            for (ohd ohdVar : ohdVarArr) {
                ohdVar.getClass();
                zjx.cancel(ohdVar);
            }
            Throwable thB = jza.b(this.h);
            if (thB != null && thB != jza.a) {
                eo1.E(thB);
            }
        }
        if (getAndIncrement() != 0 || (ocwVar = this.f) == null) {
            return;
        }
        ocwVar.clear();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0173  */
    /* JADX WARN: Code duplicated, block: B:115:0x017d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0181  */
    /* JADX WARN: Code duplicated, block: B:133:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x017b A[EDGE_INSN: B:153:0x017b->B:114:0x017b BREAK  A[LOOP:3: B:65:0x00d9->B:118:0x0182], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0136 A[EDGE_INSN: B:160:0x0136->B:91:0x0136 BREAK  A[LOOP:5: B:77:0x00f9->B:85:0x010f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:85:0x010f A[LOOP:5: B:77:0x00f9->B:85:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0145  */
    /* JADX WARN: Code duplicated, block: B:97:0x014f  */
    public final void d() {
        boolean z;
        long j;
        long j2;
        boolean z2;
        long j3;
        int i;
        boolean z3;
        int i2;
        ohd ohdVar;
        Object objPoll;
        rcw rcwVar;
        boolean z4;
        Object obj;
        xhx xhxVar = this.b;
        int iAddAndGet = 1;
        while (!b()) {
            ocw ocwVar = this.f;
            long jAddAndGet = this.k.get();
            boolean z5 = jAddAndGet == Long.MAX_VALUE;
            long j4 = 0;
            if (ocwVar != null) {
                j = 0;
                do {
                    long j5 = 0;
                    obj = null;
                    while (true) {
                        if (jAddAndGet == 0) {
                            z = true;
                            break;
                        }
                        z = true;
                        Object objPoll2 = ocwVar.poll();
                        if (b()) {
                            return;
                        }
                        if (objPoll2 == null) {
                            obj = objPoll2;
                            break;
                        }
                        xhxVar.g(objPoll2);
                        j++;
                        j5++;
                        jAddAndGet--;
                        obj = objPoll2;
                    }
                    if (j5 != 0) {
                        jAddAndGet = z5 ? Long.MAX_VALUE : this.k.addAndGet(-j5);
                    }
                    if (jAddAndGet == 0) {
                        break;
                    }
                } while (obj != null);
            } else {
                z = true;
                j = 0;
            }
            boolean z6 = this.g;
            ocw ocwVar2 = this.f;
            ohd[] ohdVarArr = (ohd[]) this.j.get();
            int length = ohdVarArr.length;
            if (z6 && ((ocwVar2 == null || ocwVar2.isEmpty()) && length == 0)) {
                Throwable thB = jza.b(this.h);
                if (thB != jza.a) {
                    if (thB == null) {
                        xhxVar.a();
                        return;
                    } else {
                        xhxVar.onError(thB);
                        return;
                    }
                }
                return;
            }
            if (length != 0) {
                long j6 = this.n;
                int i3 = this.o;
                if (length > i3) {
                    j3 = 1;
                    if (ohdVarArr[i3].b != j6) {
                    }
                    i = i3;
                    z3 = false;
                    i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            ohdVarArr = ohdVarArr;
                            j2 = j4;
                            break;
                        }
                        if (b()) {
                            return;
                        }
                        ohdVar = ohdVarArr[i];
                        objPoll = null;
                        while (!b()) {
                            rcwVar = ohdVar.g;
                            if (rcwVar == null) {
                                ohdVarArr = ohdVarArr;
                                j2 = j4;
                            } else {
                                j2 = j4;
                                while (jAddAndGet != j2) {
                                    try {
                                        objPoll = rcwVar.poll();
                                        if (objPoll == null) {
                                            break;
                                        }
                                        xhxVar.g(objPoll);
                                        if (b()) {
                                            return;
                                        }
                                        jAddAndGet -= j3;
                                        j4 += j3;
                                    } catch (Throwable th) {
                                        hvo.K(th);
                                        zjx.cancel(ohdVar);
                                        jza.a(this.h, th);
                                        this.l.cancel();
                                        if (b()) {
                                            return;
                                        }
                                        h(ohdVar);
                                        i2++;
                                        ohdVarArr = ohdVarArr;
                                        z3 = z;
                                    }
                                }
                                if (j4 != j2) {
                                    if (z5) {
                                        jAddAndGet = Long.MAX_VALUE;
                                    } else {
                                        jAddAndGet = this.k.addAndGet(-j4);
                                    }
                                    ohdVar.b(j4);
                                } else {
                                    ohdVarArr = ohdVarArr;
                                }
                                if (jAddAndGet == j2 && objPoll != null) {
                                    ohdVarArr = ohdVarArr;
                                    j4 = j2;
                                }
                            }
                            z4 = ohdVar.f;
                            rcw rcwVar2 = ohdVar.g;
                            if (z4 && (rcwVar2 == null || rcwVar2.isEmpty())) {
                                h(ohdVar);
                                if (b()) {
                                    return;
                                }
                                j += j3;
                                z3 = z;
                            }
                            if (jAddAndGet == j2) {
                                break;
                            }
                            i++;
                            if (i == length) {
                                i = 0;
                            }
                            i2++;
                            ohdVarArr = ohdVarArr;
                            j4 = j2;
                        }
                        return;
                    }
                    z2 = z3;
                    this.o = i;
                    this.n = ohdVarArr[i].b;
                } else {
                    j3 = 1;
                }
                if (length <= i3) {
                    i3 = 0;
                }
                for (int i4 = 0; i4 < length && ohdVarArr[i3].b != j6; i4++) {
                    i3++;
                    if (i3 == length) {
                        i3 = 0;
                    }
                }
                this.o = i3;
                this.n = ohdVarArr[i3].b;
                i = i3;
                z3 = false;
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                        ohdVarArr = ohdVarArr;
                        j2 = j4;
                        break;
                    }
                    if (b()) {
                        return;
                    }
                    ohdVar = ohdVarArr[i];
                    objPoll = null;
                    while (!b()) {
                        rcwVar = ohdVar.g;
                        if (rcwVar == null) {
                            ohdVarArr = ohdVarArr;
                            j2 = j4;
                        } else {
                            j2 = j4;
                            while (jAddAndGet != j2) {
                                objPoll = rcwVar.poll();
                                if (objPoll == null) {
                                    break;
                                    break;
                                }
                                xhxVar.g(objPoll);
                                if (b()) {
                                    return;
                                }
                                jAddAndGet -= j3;
                                j4 += j3;
                            }
                            if (j4 != j2) {
                                if (z5) {
                                    jAddAndGet = this.k.addAndGet(-j4);
                                } else {
                                    jAddAndGet = Long.MAX_VALUE;
                                }
                                ohdVar.b(j4);
                            } else {
                                ohdVarArr = ohdVarArr;
                            }
                            if (jAddAndGet == j2) {
                            }
                        }
                        z4 = ohdVar.f;
                        rcw rcwVar3 = ohdVar.g;
                        if (z4) {
                            h(ohdVar);
                            if (b()) {
                                return;
                            }
                            j += j3;
                            z3 = z;
                        }
                        if (jAddAndGet == j2) {
                            break;
                            break;
                        }
                        i++;
                        if (i == length) {
                            i = 0;
                        }
                        i2++;
                        ohdVarArr = ohdVarArr;
                        j4 = j2;
                    }
                    return;
                }
                z2 = z3;
                this.o = i;
                this.n = ohdVarArr[i].b;
            } else {
                j2 = 0;
                z2 = false;
            }
            long j7 = j;
            if (j7 != j2 && !this.i) {
                this.l.request(j7);
            }
            if (!z2 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                return;
            }
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.l, bixVar)) {
            this.l = bixVar;
            this.b.e(this);
            if (this.i) {
                return;
            }
            int i = this.d;
            if (i == Integer.MAX_VALUE) {
                bixVar.request(Long.MAX_VALUE);
            } else {
                bixVar.request(i);
            }
        }
    }

    public final ocw f() {
        ocw tzwVar = this.f;
        if (tzwVar == null) {
            tzwVar = this.d == Integer.MAX_VALUE ? new tzw(this.e) : new szw(this.d);
            this.f = tzwVar;
        }
        return tzwVar;
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        ohd[] ohdVarArr;
        ohd[] ohdVarArr2;
        if (this.g) {
            return;
        }
        try {
            Object objApply = this.c.apply(obj);
            cn1.d0(objApply, "The mapper returned a null Publisher");
            ipr iprVar = (ipr) objApply;
            if (!(iprVar instanceof Callable)) {
                long j = this.m;
                this.m = 1 + j;
                ohd ohdVar = new ohd(this, j);
                AtomicReference atomicReference = this.j;
                do {
                    ohdVarArr = (ohd[]) atomicReference.get();
                    if (ohdVarArr == s) {
                        zjx.cancel(ohdVar);
                        return;
                    }
                    int length = ohdVarArr.length;
                    ohdVarArr2 = new ohd[length + 1];
                    System.arraycopy(ohdVarArr, 0, ohdVarArr2, 0, length);
                    ohdVarArr2[length] = ohdVar;
                } while (!phd.q(atomicReference, ohdVarArr, ohdVarArr2));
                iprVar.b(ohdVar);
                return;
            }
            try {
                Object objCall = ((Callable) iprVar).call();
                if (objCall == null) {
                    if (this.d == Integer.MAX_VALUE || this.i) {
                        return;
                    }
                    int i = this.p + 1;
                    this.p = i;
                    int i2 = this.q;
                    if (i == i2) {
                        this.p = 0;
                        this.l.request(i2);
                        return;
                    }
                    return;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    long j2 = this.k.get();
                    ocw ocwVarF = this.f;
                    if (j2 == 0 || !(ocwVarF == null || ocwVarF.isEmpty())) {
                        if (ocwVarF == null) {
                            ocwVarF = f();
                        }
                        if (!ocwVarF.offer(objCall)) {
                            onError(new IllegalStateException("Scalar queue full?!"));
                            return;
                        }
                    } else {
                        this.b.g(objCall);
                        if (j2 != Long.MAX_VALUE) {
                            this.k.decrementAndGet();
                        }
                        if (this.d != Integer.MAX_VALUE && !this.i) {
                            int i3 = this.p + 1;
                            this.p = i3;
                            int i4 = this.q;
                            if (i3 == i4) {
                                this.p = 0;
                                this.l.request(i4);
                            }
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else if (!f().offer(objCall)) {
                    onError(new IllegalStateException("Scalar queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
                d();
            } catch (Throwable th) {
                hvo.K(th);
                jza.a(this.h, th);
                c();
            }
        } catch (Throwable th2) {
            hvo.K(th2);
            this.l.cancel();
            onError(th2);
        }
    }

    public final void h(ohd ohdVar) {
        AtomicReference atomicReference;
        ohd[] ohdVarArr;
        ohd[] ohdVarArr2;
        do {
            atomicReference = this.j;
            ohdVarArr = (ohd[]) atomicReference.get();
            int length = ohdVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (ohdVarArr[i] == ohdVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                ohdVarArr2 = r;
            } else {
                ohd[] ohdVarArr3 = new ohd[length - 1];
                System.arraycopy(ohdVarArr, 0, ohdVarArr3, 0, i);
                System.arraycopy(ohdVarArr, i + 1, ohdVarArr3, i, (length - i) - 1);
                ohdVarArr2 = ohdVarArr3;
            }
        } while (!phd.q(atomicReference, ohdVarArr, ohdVarArr2));
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.g) {
            eo1.E(th);
            return;
        }
        if (!jza.a(this.h, th)) {
            eo1.E(th);
            return;
        }
        this.g = true;
        for (ohd ohdVar : (ohd[]) this.j.getAndSet(s)) {
            ohdVar.getClass();
            zjx.cancel(ohdVar);
        }
        c();
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this.k, j);
            c();
        }
    }
}
