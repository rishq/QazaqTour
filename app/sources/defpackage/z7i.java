package defpackage;

import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z7i implements f8i {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z7i(byte b, Serializable serializable, Object obj, Object obj2) {
        this.b = b;
        this.e = obj;
        this.c = serializable;
        this.d = obj2;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        byte b = this.b;
        Object obj = this.d;
        Serializable serializable = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                y8i y8iVar = (y8i) obj2;
                els elsVar = (els) serializable;
                Function1 function1 = (Function1) obj;
                int i = a8i.a[j7iVar.ordinal()];
                if (i == 1) {
                    elsVar.b = function1.invoke(y8iVar);
                    break;
                } else if (i == 2) {
                    vx2 vx2Var = (vx2) elsVar.b;
                    if (vx2Var != null) {
                        vx2Var.a();
                    }
                    elsVar.b = null;
                    break;
                }
                break;
            case 1:
                r8i r8iVar = (r8i) obj2;
                els elsVar2 = (els) serializable;
                Function1 function2 = (Function1) obj;
                int i2 = a8i.a[j7iVar.ordinal()];
                if (i2 == 3) {
                    elsVar2.b = function2.invoke(r8iVar);
                    break;
                } else if (i2 == 4) {
                    m8i m8iVar = (m8i) elsVar2.b;
                    if (m8iVar != null) {
                        m8iVar.a();
                    }
                    elsVar2.b = null;
                    break;
                }
                break;
            default:
                mzk mzkVar = (mzk) obj2;
                k7i k7iVar = (k7i) serializable;
                g0l g0lVar = (g0l) obj;
                mzkVar.getClass();
                Runnable runnable = mzkVar.a;
                CopyOnWriteArrayList copyOnWriteArrayList = mzkVar.b;
                if (j7iVar == j7i.upTo(k7iVar)) {
                    copyOnWriteArrayList.add(g0lVar);
                    runnable.run();
                } else if (j7iVar == j7i.ON_DESTROY) {
                    mzkVar.a(g0lVar);
                } else if (j7iVar == j7i.downFrom(k7iVar)) {
                    copyOnWriteArrayList.remove(g0lVar);
                    runnable.run();
                }
                break;
        }
    }
}
