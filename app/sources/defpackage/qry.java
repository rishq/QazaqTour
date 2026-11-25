package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qry {
    public static final /* synthetic */ long b = rp.a.objectFieldOffset(qry.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public vxa[] a;

    public final void a(vxa vxaVar) {
        vxaVar.c((wxa) this);
        vxa[] vxaVarArr = this.a;
        if (vxaVarArr == null) {
            vxaVarArr = new vxa[4];
            this.a = vxaVarArr;
        } else if (b() >= vxaVarArr.length) {
            vxaVarArr = (vxa[]) Arrays.copyOf(vxaVarArr, b() * 2);
            this.a = vxaVarArr;
        }
        int iB = b();
        rp.a.putIntVolatile(this, b, iB + 1);
        vxaVarArr[iB] = vxaVar;
        vxaVar.c = iB;
        d(iB);
    }

    public final int b() {
        return rp.a.getIntVolatile(this, b);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[LOOP:0: B:9:0x003c->B:21:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[EDGE_INSN: B:24:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x003c->B:21:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007c A[EDGE_INSN: B:25:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x003c->B:21:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final vxa c(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        objArr2.getClass();
        rp.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            e(i, b());
            int i5 = (i - 1) / 2;
            if (i > 0) {
                vxa vxaVar = objArr2[i];
                vxaVar.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (vxaVar.compareTo(obj2) < 0) {
                    e(i, i5);
                    d(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= b()) {
                            break;
                        }
                        objArr = this.a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < b()) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        e(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= b()) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < b()) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    e(i, i4);
                    i = i4;
                }
            }
        }
        vxa vxaVar2 = objArr2[b()];
        vxaVar2.getClass();
        vxaVar2.c(null);
        vxaVar2.c = -1;
        objArr2[b()] = null;
        return vxaVar2;
    }

    public final void d(int i) {
        while (i > 0) {
            vxa[] vxaVarArr = this.a;
            vxaVarArr.getClass();
            int i2 = (i - 1) / 2;
            vxa vxaVar = vxaVarArr[i2];
            vxaVar.getClass();
            vxa vxaVar2 = vxaVarArr[i];
            vxaVar2.getClass();
            if (vxaVar.compareTo(vxaVar2) <= 0) {
                return;
            }
            e(i, i2);
            i = i2;
        }
    }

    public final void e(int i, int i2) {
        vxa[] vxaVarArr = this.a;
        vxaVarArr.getClass();
        vxa vxaVar = vxaVarArr[i2];
        vxaVar.getClass();
        vxa vxaVar2 = vxaVarArr[i];
        vxaVar2.getClass();
        vxaVarArr[i] = vxaVar;
        vxaVarArr[i2] = vxaVar2;
        vxaVar.c = i;
        vxaVar2.c = i2;
    }
}
