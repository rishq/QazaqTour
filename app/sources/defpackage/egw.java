package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class egw implements fgv {
    public final boolean a;
    public final int b;
    public final int c;
    public final lfv d;
    public final bev e;

    public egw(boolean z, int i, int i2, lfv lfvVar, bev bevVar) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = lfvVar;
        this.e = bevVar;
    }

    @Override // defpackage.fgv
    public final boolean a() {
        return this.a;
    }

    @Override // defpackage.fgv
    public final bev b() {
        return this.e;
    }

    @Override // defpackage.fgv
    public final bev c() {
        return this.e;
    }

    @Override // defpackage.fgv
    public final int d() {
        return this.c;
    }

    @Override // defpackage.fgv
    public final fz6 e() {
        int i = this.b;
        int i2 = this.c;
        if (i < i2) {
            return fz6.NOT_CROSSED;
        }
        return i > i2 ? fz6.CROSSED : this.e.b();
    }

    @Override // defpackage.fgv
    public final lfv g() {
        return this.d;
    }

    @Override // defpackage.fgv
    public final int getSize() {
        return 1;
    }

    @Override // defpackage.fgv
    public final bev h() {
        return this.e;
    }

    @Override // defpackage.fgv
    public final bev i() {
        return this.e;
    }

    @Override // defpackage.fgv
    public final int j() {
        return this.b;
    }

    @Override // defpackage.fgv
    public final boolean k(fgv fgvVar) {
        if (this.d == null || fgvVar == null || !(fgvVar instanceof egw)) {
            return true;
        }
        egw egwVar = (egw) fgvVar;
        if (this.b != egwVar.b || this.c != egwVar.c || this.a != egwVar.a) {
            return true;
        }
        bev bevVar = egwVar.e;
        bev bevVar2 = this.e;
        return (bevVar2.a == bevVar.a && bevVar2.c == bevVar.c && bevVar2.d == bevVar.d) ? false : true;
    }

    @Override // defpackage.fgv
    public final qgl l(lfv lfvVar) {
        boolean z = lfvVar.c;
        kfv kfvVar = lfvVar.b;
        kfv kfvVar2 = lfvVar.a;
        if ((!z && kfvVar2.b > kfvVar.b) || (z && kfvVar2.b <= kfvVar.b)) {
            lfvVar = lfv.a(lfvVar, null, null, !z, 3);
        }
        long j = this.e.a;
        qgl qglVar = ajj.a;
        qgl qglVar2 = new qgl();
        qglVar2.h(j, lfvVar);
        return qglVar2;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.a + ", crossed=" + e() + ", info=\n\t" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.fgv
    public final void f(Function1 function1) {
    }
}
