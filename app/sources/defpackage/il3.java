package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class il3 {
    public final cil a;

    public il3(byte b) {
        switch (b) {
            case 1:
                this.a = new cil(new pyh[16]);
                break;
            default:
                this.a = new cil(new nb6[16]);
                break;
        }
    }

    public void a(CancellationException cancellationException) {
        cil cilVar = this.a;
        int i = cilVar.d;
        c74[] c74VarArr = new c74[i];
        for (int i2 = 0; i2 < i; i2++) {
            c74VarArr[i2] = ((nb6) cilVar.b[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            c74VarArr[i3].cancel(cancellationException);
        }
        if (cilVar.d == 0) {
            return;
        }
        jmg.c("uncancelled requests present");
    }

    public void b() {
        cil cilVar = this.a;
        IntRange intRangeL = ixr.l(0, cilVar.d);
        int i = intRangeL.b;
        int i2 = intRangeL.c;
        if (i <= i2) {
            while (true) {
                d74 d74Var = ((nb6) cilVar.b[i]).b;
                Unit unit = Unit.a;
                ect ectVar = gct.c;
                d74Var.resumeWith(unit);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        cilVar.i();
    }
}
