package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bc4 implements xnx {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public zb4 d;
    public long e;
    public long f;
    public long g;

    public bc4() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new zb4(1));
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            f84 f84Var = new f84(this, (byte) 1);
            ac4 ac4Var = new ac4();
            ac4Var.i = f84Var;
            arrayDeque.add(ac4Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // defpackage.xnx
    public final void a(long j) {
        this.e = j;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    @Override // defpackage.yh8
    public final void c(znx znxVar) {
        ln1.w(znxVar == this.d);
        zb4 zb4Var = (zb4) znxVar;
        if (zb4Var.e(4)) {
            long j = this.f;
            this.f = 1 + j;
            zb4Var.l = j;
            this.c.add(zb4Var);
        } else {
            long j2 = zb4Var.h;
            if (j2 != Long.MIN_VALUE) {
                long j3 = this.g;
                if (j3 == -9223372036854775807L || j2 >= j3) {
                    long j4 = this.f;
                    this.f = 1 + j4;
                    zb4Var.l = j4;
                    this.c.add(zb4Var);
                } else {
                    zb4Var.g();
                    this.a.add(zb4Var);
                }
            } else {
                long j5 = this.f;
                this.f = 1 + j5;
                zb4Var.l = j5;
                this.c.add(zb4Var);
            }
        }
        this.d = null;
    }

    @Override // defpackage.yh8
    public final void d(long j) {
        this.g = j;
    }

    @Override // defpackage.yh8
    public final Object e() {
        ln1.F(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        zb4 zb4Var = (zb4) arrayDeque.pollFirst();
        this.d = zb4Var;
        return zb4Var;
    }

    public abstract cc4 f();

    @Override // defpackage.yh8
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            boolean zIsEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.a;
            if (zIsEmpty) {
                break;
            }
            zb4 zb4Var = (zb4) arrayDeque2.poll();
            String str = va20.a;
            zb4Var.g();
            arrayDeque.add(zb4Var);
        }
        zb4 zb4Var2 = this.d;
        if (zb4Var2 != null) {
            zb4Var2.g();
            arrayDeque.add(zb4Var2);
            this.d = null;
        }
    }

    public abstract void g(zb4 zb4Var);

    @Override // defpackage.yh8
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ac4 b() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            zb4 zb4Var = (zb4) arrayDeque2.peek();
            String str = va20.a;
            if (zb4Var.h > this.e) {
                return null;
            }
            zb4 zb4Var2 = (zb4) arrayDeque2.poll();
            boolean zE = zb4Var2.e(4);
            ArrayDeque arrayDeque3 = this.a;
            if (zE) {
                ac4 ac4Var = (ac4) arrayDeque.pollFirst();
                ac4Var.b(4);
                zb4Var2.g();
                arrayDeque3.add(zb4Var2);
                return ac4Var;
            }
            g(zb4Var2);
            if (i()) {
                cc4 cc4VarF = f();
                ac4 ac4Var2 = (ac4) arrayDeque.pollFirst();
                long j = zb4Var2.h;
                ac4Var2.d = j;
                ac4Var2.f = cc4VarF;
                ac4Var2.g = j;
                zb4Var2.g();
                arrayDeque3.add(zb4Var2);
                return ac4Var2;
            }
            zb4Var2.g();
            arrayDeque3.add(zb4Var2);
        }
    }

    public abstract boolean i();

    @Override // defpackage.yh8
    public void release() {
    }
}
