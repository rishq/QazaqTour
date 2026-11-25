package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class go8 {
    public int a;
    public boolean b;
    public int c;
    public float d;
    public Object e;

    public static int a(s0i s0iVar, boolean z) {
        return z ? ((t0i) CollectionsKt.d0(s0iVar.k)).a + 1 : ((t0i) CollectionsKt.U(s0iVar.k)).a - 1;
    }

    public static int b(pwh pwhVar, boolean z) {
        if (z) {
            qwh qwhVar = (qwh) CollectionsKt.d0(pwhVar.m);
            return (pwhVar.q == lbo.Vertical ? qwhVar.u : qwhVar.v) + 1;
        }
        qwh qwhVar2 = (qwh) CollectionsKt.U(pwhVar.m);
        return (pwhVar.q == lbo.Vertical ? qwhVar2.u : qwhVar2.v) - 1;
    }

    public void c(j3h j3hVar, float f, s0i s0iVar) {
        yzh yzhVar;
        yzh yzhVar2;
        if (!s0iVar.k.isEmpty()) {
            boolean z = f < 0.0f;
            int iA = a(s0iVar, z);
            if (iA >= 0 && iA < s0iVar.n) {
                if (iA != this.a) {
                    if (this.b != z) {
                        this.a = -1;
                        yzh yzhVar3 = (yzh) this.e;
                        if (yzhVar3 != null) {
                            yzhVar3.cancel();
                        }
                        this.e = null;
                    }
                    this.b = z;
                    this.a = iA;
                    this.e = j3h.A(j3hVar, iA);
                }
                List list = s0iVar.k;
                if (z) {
                    t0i t0iVar = (t0i) CollectionsKt.d0(list);
                    if (((t0iVar.o + t0iVar.p) + s0iVar.q) - s0iVar.m < (-f) && (yzhVar2 = (yzh) this.e) != null) {
                        yzhVar2.a();
                    }
                } else if (s0iVar.l - ((t0i) CollectionsKt.U(list)).o < f && (yzhVar = (yzh) this.e) != null) {
                    yzhVar.a();
                }
            }
        }
        this.d = f;
    }

    public void d(j3h j3hVar, s0i s0iVar) {
        int i = this.a;
        boolean z = this.b;
        if (i != -1 && !s0iVar.k.isEmpty() && i != a(s0iVar, z)) {
            this.a = -1;
            yzh yzhVar = (yzh) this.e;
            if (yzhVar != null) {
                yzhVar.cancel();
            }
            this.e = null;
        }
        int i2 = s0iVar.n;
        int i3 = this.c;
        if (i3 != -1 && this.d != 0.0f && i3 != i2 && !s0iVar.k.isEmpty()) {
            int iA = a(s0iVar, this.d < 0.0f);
            if (iA >= 0 && iA < i2) {
                this.a = iA;
                this.e = j3h.A(j3hVar, iA);
            }
        }
        this.c = i2;
    }
}
