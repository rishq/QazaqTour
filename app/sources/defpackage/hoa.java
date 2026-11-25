package defpackage;

import android.graphics.Bitmap;
import ch.qos.logback.classic.Level;
import coil.memory.MemoryCache$Key;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hoa implements ovg {
    public final u1s a;
    public final g3y b;
    public final c6j c;
    public final c6j d;

    public hoa(u1s u1sVar, g3y g3yVar, c6j c6jVar) {
        this.a = u1sVar;
        this.b = g3yVar;
        this.c = c6jVar;
        this.d = new c6j(u1sVar, c6jVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // defpackage.ovg
    public final Object a(x1s x1sVar, Continuation continuation) throws Throwable {
        foa foaVar;
        hoa hoaVar = this;
        x1s x1sVar2 = x1sVar;
        c6j c6jVar = hoaVar.d;
        if (continuation instanceof foa) {
            foaVar = (foa) continuation;
            int i = foaVar.l;
            if ((i & Level.ALL_INT) != 0) {
                foaVar.l = i - Level.ALL_INT;
            } else {
                foaVar = new foa(hoaVar, (yk6) continuation);
            }
        } else {
            foaVar = new foa(hoaVar, (yk6) continuation);
        }
        foa foaVar2 = foaVar;
        Object obj = foaVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = foaVar2.l;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                rcg rcgVar = x1sVar2.d;
                Object obj2 = rcgVar.b;
                dhw dhwVar = x1sVar2.e;
                Bitmap.Config[] configArr = i.a;
                lxa lxaVar = x1sVar2.f;
                dbo dboVarA = hoaVar.c.A(rcgVar, dhwVar);
                xtu xtuVar = dboVarA.e;
                List list = hoaVar.a.k.b;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    try {
                        Pair pair = (Pair) list.get(i3);
                        wq3 wq3Var = (wq3) pair.b;
                        if (((Class) pair.c).isAssignableFrom(obj2.getClass())) {
                            wq3Var.getClass();
                            Object objA = wq3Var.a(obj2, dboVarA);
                            if (objA != null) {
                                obj2 = objA;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        hoaVar = this;
                    }
                }
                MemoryCache$Key memoryCache$KeyY = c6jVar.y(rcgVar, obj2, dboVarA, lxaVar);
                fyk fykVarQ = memoryCache$KeyY != null ? c6jVar.q(rcgVar, memoryCache$KeyY, dhwVar, xtuVar) : null;
                if (fykVarQ != null) {
                    return c6j.z(x1sVar2, rcgVar, memoryCache$KeyY, fykVarQ);
                }
                io6 io6Var = rcgVar.s;
                hoaVar = this;
                doa doaVar = new doa(hoaVar, rcgVar, obj2, dboVarA, lxaVar, memoryCache$KeyY, x1sVar2, (Continuation) null);
                foaVar2.h = hoaVar;
                foaVar2.i = x1sVar2;
                foaVar2.l = 1;
                Object objK0 = ln1.K0(io6Var, doaVar, foaVar2);
                return objK0 == vo6Var ? vo6Var : objK0;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x1s x1sVar3 = foaVar2.i;
            hoa hoaVar2 = foaVar2.h;
            try {
                hzg.W(obj);
                return obj;
            } catch (Throwable th3) {
                th = th3;
                x1sVar2 = x1sVar3;
                hoaVar = hoaVar2;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        c6j c6jVar2 = hoaVar.c;
        return c6j.e(x1sVar2.d, th);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e A[LOOP:0: B:16:0x0056->B:20:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009a -> B:26:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.htw r9, defpackage.yg5 r10, defpackage.rcg r11, java.lang.Object r12, defpackage.dbo r13, defpackage.lxa r14, defpackage.yk6 r15) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.b(htw, yg5, rcg, java.lang.Object, dbo, lxa, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0145  */
    /* JADX WARN: Code duplicated, block: B:51:0x0148  */
    /* JADX WARN: Code duplicated, block: B:53:0x014b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x018c, code lost:
    
        if (r1 == r7) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.rcg r25, java.lang.Object r26, defpackage.dbo r27, defpackage.lxa r28, defpackage.yk6 r29) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.c(rcg, java.lang.Object, dbo, lxa, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0069  */
    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c1 -> B:29:0x00c8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(defpackage.yg5 r18, defpackage.rcg r19, java.lang.Object r20, defpackage.dbo r21, defpackage.lxa r22, defpackage.yk6 r23) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.d(yg5, rcg, java.lang.Object, dbo, lxa, yk6):java.lang.Object");
    }
}
