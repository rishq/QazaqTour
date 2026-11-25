package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class whd extends h83 {
    public Iterator b;
    public volatile boolean c;
    public boolean d;
    public final /* synthetic */ byte e;
    public final xhx f;

    public whd(xhx xhxVar, Iterator it, byte b) {
        this.e = b;
        this.b = it;
        this.f = xhxVar;
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.c = true;
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.b = null;
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        Iterator it = this.b;
        return it == null || !it.hasNext();
    }

    @Override // defpackage.rcw
    public final Object poll() {
        Iterator it = this.b;
        if (it == null) {
            return null;
        }
        if (!this.d) {
            this.d = true;
        } else if (!it.hasNext()) {
            return null;
        }
        Object next = this.b.next();
        cn1.d0(next, "Iterator.next() returned a null value");
        return next;
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j) && isg.o(this, j) == 0) {
            if (j == Long.MAX_VALUE) {
                switch (this.e) {
                    case 0:
                        Iterator it = this.b;
                        xo5 xo5Var = (xo5) this.f;
                        while (!this.c) {
                            try {
                                Object next = it.next();
                                if (this.c) {
                                    break;
                                } else if (next == null) {
                                    xo5Var.onError(new NullPointerException("Iterator.next() returned a null value"));
                                    break;
                                } else {
                                    xo5Var.l(next);
                                    if (this.c) {
                                        break;
                                    } else {
                                        try {
                                            if (!it.hasNext()) {
                                                if (!this.c) {
                                                    xo5Var.a();
                                                }
                                                break;
                                            }
                                        } catch (Throwable th) {
                                            hvo.K(th);
                                            xo5Var.onError(th);
                                            return;
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                hvo.K(th2);
                                xo5Var.onError(th2);
                            }
                        }
                        break;
                    default:
                        Iterator it2 = this.b;
                        xhx xhxVar = this.f;
                        while (!this.c) {
                            try {
                                Object next2 = it2.next();
                                if (this.c) {
                                    break;
                                } else if (next2 == null) {
                                    xhxVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                    break;
                                } else {
                                    xhxVar.g(next2);
                                    if (this.c) {
                                        break;
                                    } else {
                                        try {
                                            if (!it2.hasNext()) {
                                                if (!this.c) {
                                                    xhxVar.a();
                                                }
                                                break;
                                            }
                                        } catch (Throwable th3) {
                                            hvo.K(th3);
                                            xhxVar.onError(th3);
                                            return;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                hvo.K(th4);
                                xhxVar.onError(th4);
                                return;
                            }
                        }
                        break;
                }
            }
            switch (this.e) {
                case 0:
                    Iterator it3 = this.b;
                    xo5 xo5Var2 = (xo5) this.f;
                    do {
                        long j2 = 0;
                        while (true) {
                            if (j2 == j) {
                                j = get();
                                if (j2 == j) {
                                }
                            } else if (this.c) {
                                break;
                            } else {
                                try {
                                    Object next3 = it3.next();
                                    if (this.c) {
                                        break;
                                    } else if (next3 == null) {
                                        xo5Var2.onError(new NullPointerException("Iterator.next() returned a null value"));
                                        break;
                                    } else {
                                        boolean zL = xo5Var2.l(next3);
                                        if (this.c) {
                                            break;
                                        } else {
                                            try {
                                                if (!it3.hasNext()) {
                                                    if (!this.c) {
                                                        xo5Var2.a();
                                                    }
                                                    break;
                                                } else if (zL) {
                                                    j2++;
                                                }
                                            } catch (Throwable th5) {
                                                hvo.K(th5);
                                                xo5Var2.onError(th5);
                                                return;
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    hvo.K(th6);
                                    xo5Var2.onError(th6);
                                    return;
                                }
                            }
                        }
                        j = addAndGet(-j2);
                    } while (j != 0);
                    break;
                default:
                    Iterator it4 = this.b;
                    xhx xhxVar2 = this.f;
                    do {
                        long j3 = 0;
                        while (true) {
                            if (j3 != j) {
                                if (!this.c) {
                                    try {
                                        Object next4 = it4.next();
                                        if (!this.c) {
                                            if (next4 == null) {
                                                xhxVar2.onError(new NullPointerException("Iterator.next() returned a null value"));
                                            } else {
                                                xhxVar2.g(next4);
                                                if (!this.c) {
                                                    try {
                                                        if (it4.hasNext()) {
                                                            j3++;
                                                        } else if (!this.c) {
                                                            xhxVar2.a();
                                                        }
                                                    } catch (Throwable th7) {
                                                        hvo.K(th7);
                                                        xhxVar2.onError(th7);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        hvo.K(th8);
                                        xhxVar2.onError(th8);
                                        return;
                                    }
                                }
                                break;
                            } else {
                                j = get();
                                if (j3 == j) {
                                }
                            }
                        }
                        j = addAndGet(-j3);
                    } while (j != 0);
                    break;
            }
        }
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        return 1;
    }
}
