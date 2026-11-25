package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pg3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pg3(wrw wrwVar, long j, long j2, vbh vbhVar) {
        this.b = (byte) 0;
        this.e = wrwVar;
        this.c = j;
        this.d = j2;
        this.f = vbhVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        List list;
        switch (this.b) {
            case 0:
                yl3 yl3Var = (yl3) this.e;
                long j2 = this.c;
                long j3 = this.d;
                vbh vbhVar = (vbh) this.f;
                dvh dvhVar = (dvh) obj;
                dvhVar.a();
                yr9.K(dvhVar, yl3Var, j2, j3, 0.0f, vbhVar, SyslogConstants.LOG_AUDIT);
                return Unit.a;
            case 1:
                to6 to6Var = (to6) this.e;
                yl4 yl4Var = (yl4) this.f;
                long j4 = this.c;
                long j5 = this.d;
                long jLongValue = ((Long) obj).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (to6Var) {
                    yl4Var.d = new sl4(jCurrentTimeMillis, jLongValue);
                    if (yl4Var.e == null) {
                        yl4Var.e = ln1.i(to6Var, null, new ul4(yl4Var, j4, j5, jCurrentTimeMillis, null), 3);
                    }
                    break;
                }
                return Unit.a;
            default:
                tfg tfgVar = (tfg) this.e;
                zb30 zb30Var = (zb30) this.f;
                long j6 = this.c;
                long j7 = this.d;
                jt3 jt3Var = (jt3) obj;
                jt3Var.getClass();
                long jE = jt3Var.b.e();
                List<a1a> list2 = tfgVar.b;
                if (list2.size() < 2) {
                    list = y9a.b;
                    j = 4294967295L;
                } else {
                    float f = ((a1a) CollectionsKt.U(tfgVar)).a;
                    float f2 = ((a1a) CollectionsKt.d0(tfgVar)).a - f;
                    if (f2 < Float.MIN_VALUE) {
                        f2 = Float.MIN_VALUE;
                    }
                    j = 4294967295L;
                    int i = zb30Var.b;
                    int i2 = zb30Var.a;
                    float f3 = i - i2;
                    float f4 = f3 >= Float.MIN_VALUE ? f3 : Float.MIN_VALUE;
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                    for (a1a a1aVar : list2) {
                        float f5 = f4;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32)) * ((a1aVar.a - f) / f2);
                        long j8 = jE;
                        int i3 = (int) (j8 & 4294967295L);
                        arrayList.add(new z1o((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) - (Float.intBitsToFloat(i3) * ((a1aVar.b - i2) / f5)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
                        f4 = f5;
                        jE = j8;
                    }
                    list = arrayList;
                }
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jt3Var.b.e() & j));
                v71 v71VarA = z71.a();
                z1o z1oVar = (z1o) CollectionsKt.firstOrNull(list);
                if (z1oVar != null) {
                    long j9 = z1oVar.a;
                    v71VarA.g(Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (j9 & j)));
                    int i4 = iz4.i(list);
                    int i5 = 0;
                    while (i5 < i4) {
                        int i6 = i5 - 1;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        long j10 = ((z1o) list.get(i6)).a;
                        long j11 = ((z1o) list.get(i5)).a;
                        int i7 = i5 + 1;
                        long j12 = j6;
                        long j13 = ((z1o) list.get(i7)).a;
                        int i8 = i5 + 2;
                        int size = list.size() - 1;
                        if (i8 > size) {
                            i8 = size;
                        }
                        long j14 = ((z1o) list.get(i8)).a;
                        long jI = z1o.i(j11, z1o.c(z1o.h(j13, j10), 6.0f));
                        long jH = z1o.h(j13, z1o.c(z1o.h(j14, j11), 6.0f));
                        v71VarA.a.cubicTo(Float.intBitsToFloat((int) (jI >> 32)), ixr.c(Float.intBitsToFloat((int) (jI & j)), 0.0f, fIntBitsToFloat2), Float.intBitsToFloat((int) (jH >> 32)), ixr.c(Float.intBitsToFloat((int) (jH & j)), 0.0f, fIntBitsToFloat2), Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & j)));
                        i5 = i7;
                        j6 = j12;
                        j7 = j7;
                    }
                }
                return jt3Var.a(new w1a(v71VarA, j6, new tdx(jt3Var.b() * 5.0f, 0.0f, 1, 1, null, 18), j7, new tdx(jt3Var.b() * 3.0f, 0.0f, 1, 1, null, 18), (byte) 0));
        }
    }

    public /* synthetic */ pg3(Object obj, Object obj2, long j, long j2, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = j;
        this.d = j2;
    }
}
