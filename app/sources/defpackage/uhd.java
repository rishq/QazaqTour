package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class uhd extends h83 {
    public final Object[] b;
    public int c;
    public volatile boolean d;
    public final /* synthetic */ byte e;
    public final xhx f;

    public uhd(xhx xhxVar, Object[] objArr, byte b) {
        this.e = b;
        this.b = objArr;
        this.f = xhxVar;
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.d = true;
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.c = this.b.length;
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.c == this.b.length;
    }

    @Override // defpackage.rcw
    public final Object poll() {
        int i = this.c;
        Object[] objArr = this.b;
        if (i == objArr.length) {
            return null;
        }
        this.c = i + 1;
        Object obj = objArr[i];
        cn1.d0(obj, "array element is null");
        return obj;
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j) && isg.o(this, j) == 0) {
            if (j == Long.MAX_VALUE) {
                switch (this.e) {
                    case 0:
                        Object[] objArr = this.b;
                        int length = objArr.length;
                        xo5 xo5Var = (xo5) this.f;
                        int i = this.c;
                        while (true) {
                            boolean z = this.d;
                            if (i != length) {
                                if (!z) {
                                    Object obj = objArr[i];
                                    if (obj == null) {
                                        xo5Var.onError(new NullPointerException(d6e.h(i, "The element at index ", " is null")));
                                    } else {
                                        xo5Var.l(obj);
                                        i++;
                                    }
                                }
                                break;
                            } else if (!z) {
                                xo5Var.a();
                                break;
                            }
                        }
                        break;
                    default:
                        Object[] objArr2 = this.b;
                        int length2 = objArr2.length;
                        xhx xhxVar = this.f;
                        int i2 = this.c;
                        while (true) {
                            boolean z2 = this.d;
                            if (i2 != length2) {
                                if (!z2) {
                                    Object obj2 = objArr2[i2];
                                    if (obj2 == null) {
                                        xhxVar.onError(new NullPointerException(d6e.h(i2, "The element at index ", " is null")));
                                    } else {
                                        xhxVar.g(obj2);
                                        i2++;
                                    }
                                }
                                break;
                            } else if (!z2) {
                                xhxVar.a();
                                break;
                            }
                        }
                        break;
                }
            }
            switch (this.e) {
                case 0:
                    Object[] objArr3 = this.b;
                    int length3 = objArr3.length;
                    int i3 = this.c;
                    xo5 xo5Var2 = (xo5) this.f;
                    do {
                        long j2 = 0;
                        while (true) {
                            if (j2 != j && i3 != length3) {
                                if (!this.d) {
                                    Object obj3 = objArr3[i3];
                                    if (obj3 == null) {
                                        xo5Var2.onError(new NullPointerException(d6e.h(i3, "The element at index ", " is null")));
                                    } else {
                                        if (xo5Var2.l(obj3)) {
                                            j2++;
                                        }
                                        i3++;
                                    }
                                }
                                break;
                            } else if (i3 == length3) {
                                if (!this.d) {
                                    xo5Var2.a();
                                }
                                break;
                            } else {
                                j = get();
                                if (j2 == j) {
                                }
                            }
                        }
                        this.c = i3;
                        j = addAndGet(-j2);
                    } while (j != 0);
                    break;
                default:
                    Object[] objArr4 = this.b;
                    int length4 = objArr4.length;
                    int i4 = this.c;
                    xhx xhxVar2 = this.f;
                    do {
                        long j3 = 0;
                        while (true) {
                            if (j3 != j && i4 != length4) {
                                if (!this.d) {
                                    Object obj4 = objArr4[i4];
                                    if (obj4 == null) {
                                        xhxVar2.onError(new NullPointerException(d6e.h(i4, "The element at index ", " is null")));
                                    } else {
                                        xhxVar2.g(obj4);
                                        j3++;
                                        i4++;
                                    }
                                }
                                break;
                            } else if (i4 == length4) {
                                if (!this.d) {
                                    xhxVar2.a();
                                }
                                break;
                            } else {
                                j = get();
                                if (j3 == j) {
                                }
                            }
                        }
                        this.c = i4;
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
