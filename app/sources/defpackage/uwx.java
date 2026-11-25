package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputResetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uwx extends n7l implements wsq, j39, vsq {
    public long A;
    public Object p;
    public Object q;
    public Object[] r;
    public Function2 s;
    public PointerInputEventHandler t;
    public y1x u;
    public msq v = owx.a;
    public final cil w;
    public final cil x;
    public final cil y;
    public msq z;

    public uwx(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.p = obj;
        this.q = obj2;
        this.r = objArr;
        this.t = pointerInputEventHandler;
        cil cilVar = new cil(new swx[16]);
        this.w = cilVar;
        this.x = cilVar;
        this.y = new cil(new swx[16]);
        this.A = 0L;
    }

    @Override // defpackage.vsq
    public final void M0() {
        e1();
    }

    @Override // defpackage.n7l
    public final void V0() {
        e1();
    }

    @Override // defpackage.j39
    public final float b() {
        return ln1.y0(this).z.b();
    }

    public final Object c1(Function2 function2, Continuation continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        swx swxVar = new swx(this, d74Var);
        synchronized (this.x) {
            this.w.c(swxVar);
            bgu bguVar = new bgu(ozg.b(ozg.a(function2, swxVar, swxVar)), vo6.COROUTINE_SUSPENDED);
            ect ectVar = gct.c;
            bguVar.resumeWith(Unit.a);
        }
        d74Var.i(new y31(swxVar, (byte) 19));
        return d74Var.o();
    }

    @Override // defpackage.wt8
    public final void d() {
        e1();
    }

    public final void d1(msq msqVar, nsq nsqVar) {
        d74 d74Var;
        d74 d74Var2;
        synchronized (this.x) {
            cil cilVar = this.y;
            cilVar.d(cilVar.d, this.w);
        }
        try {
            int i = twx.a[nsqVar.ordinal()];
            if (i == 1 || i == 2) {
                cil cilVar2 = this.y;
                Object[] objArr = cilVar2.b;
                int i2 = cilVar2.d;
                for (int i3 = 0; i3 < i2; i3++) {
                    swx swxVar = (swx) objArr[i3];
                    if (nsqVar == swxVar.e && (d74Var = swxVar.d) != null) {
                        swxVar.d = null;
                        ect ectVar = gct.c;
                        d74Var.resumeWith(msqVar);
                    }
                }
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                cil cilVar3 = this.y;
                int i4 = cilVar3.d - 1;
                Object[] objArr2 = cilVar3.b;
                if (i4 < objArr2.length) {
                    while (i4 >= 0) {
                        swx swxVar2 = (swx) objArr2[i4];
                        if (nsqVar == swxVar2.e && (d74Var2 = swxVar2.d) != null) {
                            swxVar2.d = null;
                            ect ectVar2 = gct.c;
                            d74Var2.resumeWith(msqVar);
                        }
                        i4--;
                    }
                }
            }
            this.y.i();
        } catch (Throwable th) {
            this.y.i();
            throw th;
        }
    }

    public final void e1() {
        y1x y1xVar = this.u;
        if (y1xVar != null) {
            y1xVar.u(new PointerInputResetException());
            this.u = null;
        }
    }

    @Override // defpackage.vsq
    public final void m0() {
        msq msqVar = this.z;
        if (msqVar == null) {
            return;
        }
        List list = msqVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ssq) list.get(i)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ssq ssqVar = (ssq) list.get(i2);
                    long j = ssqVar.a;
                    long j2 = ssqVar.c;
                    long j3 = ssqVar.b;
                    float f = ssqVar.e;
                    boolean z = ssqVar.d;
                    arrayList.add(new ssq(j, j3, j2, false, f, j3, j2, z, z, ssqVar.i, 0L, 1.0f, 0L));
                }
                msq msqVar2 = new msq(arrayList, null);
                this.v = msqVar2;
                d1(msqVar2, nsq.Initial);
                d1(msqVar2, nsq.Main);
                d1(msqVar2, nsq.Final);
                this.z = null;
                return;
            }
        }
    }

    @Override // defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        this.A = j;
        if (nsqVar == nsq.Initial) {
            this.v = msqVar;
        }
        Continuation continuation = null;
        if (this.u == null) {
            this.u = ln1.f0(Q0(), null, yo6.UNDISPATCHED, new uwf(this, continuation, (byte) 3), 1);
        }
        d1(msqVar, nsqVar);
        List list = msqVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!a930.u((ssq) list.get(i))) {
                this.z = msqVar;
            }
        }
        msqVar = null;
        this.z = msqVar;
    }

    @Override // defpackage.j39
    public final float u0() {
        return ln1.y0(this).z.u0();
    }
}
