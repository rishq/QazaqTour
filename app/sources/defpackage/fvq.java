package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fvq {
    public final int a;
    public final Function0 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final i36[] f;
    public final siv g;
    public final x42 h;

    public fvq(int i, Function0 function0) {
        this.a = i;
        this.b = function0;
        this.f = new i36[i];
        this.g = tiv.a(i);
        this.h = new x42(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(yk6 yk6Var) {
        dvq dvqVar;
        x42 x42Var = this.h;
        if (yk6Var instanceof dvq) {
            dvqVar = (dvq) yk6Var;
            int i = dvqVar.j;
            if ((i & Level.ALL_INT) != 0) {
                dvqVar.j = i - Level.ALL_INT;
            } else {
                dvqVar = new dvq(this, yk6Var);
            }
        } else {
            dvqVar = new dvq(this, yk6Var);
        }
        Object obj = dvqVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dvqVar.j;
        siv sivVar = this.g;
        if (i2 == 0) {
            hzg.W(obj);
            dvqVar.j = 1;
            if (sivVar.d(dvqVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.e) {
                    szi.a0(21, "Connection pool is closed");
                    throw null;
                }
                if (x42Var.isEmpty() && this.d < this.a) {
                    i36 i36Var = new i36((ofu) this.b.invoke());
                    i36[] i36VarArr = this.f;
                    int i3 = this.d;
                    this.d = i3 + 1;
                    i36VarArr[i3] = i36Var;
                    x42Var.addLast(i36Var);
                }
                i36 i36Var2 = (i36) x42Var.removeLast();
                reentrantLock.unlock();
                return i36Var2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            sivVar.h();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:29:0x0069, B:31:0x006d, B:35:0x0075, B:39:0x007c), top: B:44:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:29:0x0069, B:31:0x006d, B:35:0x0075, B:39:0x007c), top: B:44:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x007c A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:29:0x0069, B:31:0x006d, B:35:0x0075, B:39:0x007c), top: B:44:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0056 -> B:24:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r9, defpackage.ru5 r11, defpackage.yk6 r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof defpackage.evq
            if (r0 == 0) goto L13
            r0 = r12
            evq r0 = (defpackage.evq) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            evq r0 = new evq
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L30
            long r9 = r0.h
            els r11 = r0.j
            kotlin.jvm.functions.Function0 r2 = r0.i
            defpackage.hzg.W(r12)     // Catch: java.lang.Throwable -> L2e
            goto L58
        L2e:
            r12 = move-exception
            goto L64
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r4
        L36:
            defpackage.hzg.W(r12)
        L39:
            els r12 = new els
            r12.<init>()
            gmq r2 = new gmq     // Catch: java.lang.Throwable -> L62
            r2.<init>(r12, r8, r4, r3)     // Catch: java.lang.Throwable -> L62
            r0.i = r11     // Catch: java.lang.Throwable -> L62
            r0.j = r12     // Catch: java.lang.Throwable -> L62
            r0.h = r9     // Catch: java.lang.Throwable -> L62
            r0.m = r3     // Catch: java.lang.Throwable -> L62
            long r5 = defpackage.cn1.n0(r9)     // Catch: java.lang.Throwable -> L62
            java.lang.Object r2 = defpackage.isi.Y(r5, r2, r0)     // Catch: java.lang.Throwable -> L62
            if (r2 != r1) goto L56
            return r1
        L56:
            r2 = r11
            r11 = r12
        L58:
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r4
            goto L69
        L5d:
            r7 = r2
            r2 = r11
            r11 = r12
            r12 = r7
            goto L64
        L62:
            r2 = move-exception
            goto L5d
        L64:
            r7 = r12
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r7
        L69:
            boolean r5 = r0 instanceof kotlinx.coroutines.TimeoutCancellationException     // Catch: java.lang.Throwable -> L71
            if (r5 == 0) goto L73
            r11.invoke()     // Catch: java.lang.Throwable -> L71
            goto L7a
        L71:
            r9 = move-exception
            goto L7d
        L73:
            if (r0 != 0) goto L7c
            java.lang.Object r12 = r12.b     // Catch: java.lang.Throwable -> L71
            if (r12 == 0) goto L7a
            return r12
        L7a:
            r0 = r2
            goto L39
        L7c:
            throw r0     // Catch: java.lang.Throwable -> L71
        L7d:
            java.lang.Object r10 = r12.b
            i36 r10 = (defpackage.i36) r10
            if (r10 == 0) goto L86
            r8.e(r10)
        L86:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fvq.b(long, ru5, yk6):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (i36 i36Var : this.f) {
                if (i36Var != null) {
                    i36Var.close();
                }
            }
            Unit unit = Unit.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(StringBuilder sb) {
        x42 x42Var = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            vei veiVarB = a.b();
            int i = x42Var.d;
            for (int i2 = 0; i2 < i; i2++) {
                veiVarB.add(x42Var.get(i2));
            }
            vei veiVarA = a.a(veiVarB);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            sb.append("permits=" + this.g.g() + ", ");
            sb.append("queue=(size=" + veiVarA.d() + ")[" + CollectionsKt.b0(veiVarA, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            i36[] i36VarArr = this.f;
            int length = i36VarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                i36 i36Var = i36VarArr[i4];
                i3++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i3);
                sb2.append("] - ");
                sb2.append(i36Var != null ? i36Var.b.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (i36Var != null) {
                    i36Var.e(sb);
                }
            }
            Unit unit = Unit.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(i36 i36Var) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.addLast(i36Var);
            Unit unit = Unit.a;
            reentrantLock.unlock();
            this.g.h();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
