package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kvh implements nok {
    public final /* synthetic */ nok a;
    public final /* synthetic */ pvh b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nok d;

    public kvh(nok nokVar, pvh pvhVar, int i, nok nokVar2) {
        this.b = pvhVar;
        this.c = i;
        this.d = nokVar2;
        this.a = nokVar;
    }

    @Override // defpackage.nok
    public final Map a() {
        return this.a.a();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[LOOP:0: B:5:0x0019->B:27:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[EDGE_INSN: B:31:0x0084->B:28:0x0084 BREAK  A[LOOP:0: B:5:0x0019->B:27:0x0081], SYNTHETIC] */
    @Override // defpackage.nok
    public final void b() {
        int i = this.c;
        pvh pvhVar = this.b;
        pvhVar.f = i;
        this.d.b();
        cil cilVar = pvhVar.n;
        nhl nhlVar = pvhVar.m;
        long[] jArr = nhlVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            Object obj = nhlVar.b[i6];
                            chx chxVar = (chx) nhlVar.c[i6];
                            int iK = cilVar.k(obj);
                            if (iK < 0 || iK >= pvhVar.f) {
                                if (iK >= 0) {
                                    Object obj2 = jq6.e;
                                    Object[] objArr = cilVar.b;
                                    Object obj3 = objArr[iK];
                                    objArr[iK] = obj2;
                                }
                                if (pvhVar.k.b(obj)) {
                                    chxVar.dispose();
                                }
                                nhlVar.k(i6);
                            } else {
                                i3 = i3;
                            }
                        } else {
                            i3 = i3;
                        }
                        j >>= i3;
                        i5++;
                        i3 = i3;
                    }
                    if (i4 != i3) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        pvhVar.g(pvhVar.e);
    }

    @Override // defpackage.nok
    public final Function1 c() {
        return this.a.c();
    }

    @Override // defpackage.nok
    public final int d() {
        return this.a.d();
    }

    @Override // defpackage.nok
    public final int getWidth() {
        return this.a.getWidth();
    }
}
