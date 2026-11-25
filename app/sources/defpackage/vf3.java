package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vf3 extends qgn {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ vf3(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        int i = 0;
        switch (this.b) {
            case 0:
                ((vf3) this.c).b(new uf3(mznVar));
                break;
            case 1:
                wv3 wv3VarMo636clone = ((s2o) this.c).mo636clone();
                aw3 aw3Var = new aw3(wv3VarMo636clone);
                mznVar.c(aw3Var);
                if (!aw3Var.c) {
                    try {
                        Object objB = ((s2o) wv3VarMo636clone).b();
                        if (!aw3Var.c) {
                            mznVar.g(objB);
                        }
                        if (!aw3Var.c) {
                            try {
                                mznVar.a();
                                break;
                            } catch (Throwable th) {
                                th = th;
                                i = 1;
                                hvo.K(th);
                                if (i != 0) {
                                    eo1.E(th);
                                    return;
                                }
                                if (aw3Var.c) {
                                    return;
                                }
                                try {
                                    mznVar.onError(th);
                                    return;
                                } catch (Throwable th2) {
                                    hvo.K(th2);
                                    eo1.E(new CompositeException(th, th2));
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                break;
            case 2:
                ihn ihnVar = new ihn(mznVar);
                mznVar.c(ihnVar);
                try {
                    ((uin) this.c).f(ihnVar);
                } catch (Throwable th4) {
                    hvo.K(th4);
                    ihnVar.b(th4);
                    return;
                }
                break;
            case 3:
                Object[] objArr = (Object[]) this.c;
                hin hinVar = new hin(mznVar, objArr);
                mznVar.c(hinVar);
                if (!hinVar.e) {
                    int length = objArr.length;
                    while (i < length && !hinVar.f) {
                        Object obj = objArr[i];
                        mzn mznVar2 = hinVar.b;
                        if (obj == null) {
                            mznVar2.onError(new NullPointerException(d6e.h(i, "The element at index ", " is null")));
                        } else {
                            mznVar2.g(obj);
                            i++;
                        }
                        break;
                    }
                    if (!hinVar.f) {
                        hinVar.b.a();
                    }
                    break;
                }
                break;
            case 4:
                try {
                    Iterator it = ((Iterable) this.c).iterator();
                    try {
                        if (!it.hasNext()) {
                            v9a.complete(mznVar);
                        } else {
                            jin jinVar = new jin(mznVar, it);
                            mznVar.c(jinVar);
                            if (!jinVar.e) {
                                while (!jinVar.d) {
                                    try {
                                        Object next = jinVar.c.next();
                                        cn1.d0(next, "The iterator returned a null value");
                                        jinVar.b.g(next);
                                        if (jinVar.d) {
                                            break;
                                        } else {
                                            try {
                                                if (!jinVar.c.hasNext()) {
                                                    if (!jinVar.d) {
                                                        jinVar.b.a();
                                                    }
                                                    break;
                                                }
                                            } catch (Throwable th5) {
                                                hvo.K(th5);
                                                jinVar.b.onError(th5);
                                                return;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        hvo.K(th6);
                                        jinVar.b.onError(th6);
                                        return;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        hvo.K(th7);
                        v9a.error(th7, mznVar);
                        return;
                    }
                } catch (Throwable th8) {
                    hvo.K(th8);
                    v9a.error(th8, mznVar);
                    return;
                }
                break;
            case 5:
                ((ipr) this.c).b(new kin(mznVar));
                break;
            default:
                ((ddw) ((lgw) this.c)).j(new pgw(mznVar));
                break;
        }
    }
}
