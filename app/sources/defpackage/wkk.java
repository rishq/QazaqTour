package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wkk {
    public final vbd a;
    public final vbd b;
    public final vbd c;
    public final vbd d;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ wkk(vbd vbdVar, vbd vbdVar2, vbd vbdVar3, vbd vbdVar4, int i) {
        float f = 1.0f;
        float f2 = 0.0f;
        this((i & 1) != 0 ? new vbd(14, f, f2, f2) : vbdVar, (i & 2) != 0 ? new vbd(13, f2, f, f2) : vbdVar2, (i & 4) != 0 ? new vbd(11, f2, f2, f) : vbdVar3, (i & 8) != 0 ? new vbd(7, f2, f2, f2) : vbdVar4);
    }

    public final vbd a(vbd vbdVar) {
        vbd vbdVar2 = this.a;
        float f = vbdVar2.a;
        float f2 = vbdVar.a;
        vbd vbdVar3 = this.b;
        float f3 = vbdVar3.a;
        float f4 = vbdVar.b;
        float f5 = (f3 * f4) + (f * f2);
        vbd vbdVar4 = this.c;
        float f6 = vbdVar4.a;
        float f7 = vbdVar.c;
        float f8 = (f6 * f7) + f5;
        vbd vbdVar5 = this.d;
        float f9 = vbdVar5.a;
        float f10 = vbdVar.d;
        return new vbd((f9 * f10) + f8, (vbdVar5.b * f10) + (vbdVar4.b * f7) + (vbdVar3.b * f4) + (vbdVar2.b * f2), (vbdVar5.c * f10) + (vbdVar4.c * f7) + (vbdVar3.c * f4) + (vbdVar2.c * f2), (vbdVar5.d * f10) + (vbdVar4.d * f7) + (vbdVar3.d * f4) + (vbdVar2.d * f2));
    }

    public final wkk b(wkk wkkVar) {
        vbd vbdVar = this.a;
        float f = vbdVar.a;
        vbd vbdVar2 = wkkVar.a;
        float f2 = vbdVar2.a;
        vbd vbdVar3 = this.b;
        float f3 = vbdVar3.a;
        float f4 = vbdVar2.b;
        vbd vbdVar4 = this.c;
        float f5 = vbdVar4.a;
        float f6 = vbdVar2.c;
        float f7 = (f5 * f6) + (f3 * f4) + (f * f2);
        vbd vbdVar5 = this.d;
        float f8 = vbdVar5.a;
        float f9 = vbdVar2.d;
        float f10 = (f8 * f9) + f7;
        float f11 = vbdVar.b;
        float f12 = f11 * f2;
        float f13 = vbdVar3.b;
        float f14 = (f13 * f4) + f12;
        float f15 = vbdVar4.b;
        float f16 = (f15 * f6) + f14;
        float f17 = vbdVar5.b;
        float f18 = (f17 * f9) + f16;
        float f19 = vbdVar.c;
        float f20 = f19 * f2;
        float f21 = vbdVar3.c;
        float f22 = (f21 * f4) + f20;
        float f23 = vbdVar4.c;
        float f24 = (f23 * f6) + f22;
        float f25 = vbdVar5.c;
        float f26 = vbdVar.d;
        float f27 = vbdVar3.d;
        float f28 = (f4 * f27) + (f2 * f26);
        float f29 = vbdVar4.d;
        float f30 = vbdVar5.d;
        vbd vbdVar6 = new vbd(f10, f18, (f25 * f9) + f24, (f30 * f9) + (f6 * f29) + f28);
        vbd vbdVar7 = wkkVar.b;
        float f31 = vbdVar7.a;
        float f32 = vbdVar7.b;
        float f33 = vbdVar7.c;
        float f34 = vbdVar7.d;
        float f35 = f33 * f29;
        float f36 = f34 * f30;
        vbd vbdVar8 = new vbd((f8 * f34) + (f5 * f33) + (f3 * f32) + (f * f31), (f17 * f34) + (f15 * f33) + (f13 * f32) + (f11 * f31), (f25 * f34) + (f23 * f33) + (f21 * f32) + (f19 * f31), f36 + f35 + (f32 * f27) + (f31 * f26));
        vbd vbdVar9 = wkkVar.c;
        float f37 = vbdVar9.a;
        float f38 = vbdVar9.b;
        float f39 = vbdVar9.c;
        float f40 = vbdVar9.d;
        float f41 = (f8 * f40) + (f5 * f39) + (f3 * f38) + (f * f37);
        float f42 = (f17 * f40) + (f15 * f39) + (f13 * f38) + (f11 * f37);
        float f43 = (f25 * f40) + (f23 * f39) + (f21 * f38) + (f19 * f37);
        float f44 = f39 * f29;
        vbd vbdVar10 = new vbd(f41, f42, f43, (f30 * f40) + f44 + (f38 * f27) + (f37 * f26));
        vbd vbdVar11 = wkkVar.d;
        float f45 = vbdVar11.a;
        float f46 = vbdVar11.b;
        float f47 = vbdVar11.c;
        float f48 = vbdVar11.d;
        float f49 = f8 * f48;
        return new wkk(vbdVar6, vbdVar8, vbdVar10, new vbd(f49 + (f5 * f47) + (f3 * f46) + (f * f45), (f17 * f48) + (f15 * f47) + (f13 * f46) + (f11 * f45), (f25 * f48) + (f23 * f47) + (f21 * f46) + (f19 * f45), (f48 * f30) + (f29 * f47) + (f27 * f46) + (f45 * f26)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wkk)) {
            return false;
        }
        wkk wkkVar = (wkk) obj;
        return Intrinsics.f(this.a, wkkVar.a) && Intrinsics.f(this.b, wkkVar.b) && Intrinsics.f(this.c, wkkVar.c) && Intrinsics.f(this.d, wkkVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |");
        vbd vbdVar = this.a;
        sb.append(vbdVar.a);
        sb.append(' ');
        vbd vbdVar2 = this.b;
        sb.append(vbdVar2.a);
        sb.append(' ');
        vbd vbdVar3 = this.c;
        sb.append(vbdVar3.a);
        sb.append(' ');
        vbd vbdVar4 = this.d;
        sb.append(vbdVar4.a);
        sb.append("|\n            |");
        sb.append(vbdVar.b);
        sb.append(' ');
        sb.append(vbdVar2.b);
        sb.append(' ');
        sb.append(vbdVar3.b);
        sb.append(' ');
        sb.append(vbdVar4.b);
        sb.append("|\n            |");
        sb.append(vbdVar.c);
        sb.append(' ');
        sb.append(vbdVar2.c);
        sb.append(' ');
        sb.append(vbdVar3.c);
        sb.append(' ');
        sb.append(vbdVar4.c);
        sb.append("|\n            |");
        sb.append(vbdVar.d);
        sb.append(' ');
        sb.append(vbdVar2.d);
        sb.append(' ');
        sb.append(vbdVar3.d);
        sb.append(' ');
        sb.append(vbdVar4.d);
        sb.append("|\n            ");
        return ndx.c(sb.toString());
    }

    public wkk(vbd vbdVar, vbd vbdVar2, vbd vbdVar3, vbd vbdVar4) {
        vbdVar.getClass();
        vbdVar2.getClass();
        vbdVar3.getClass();
        vbdVar4.getClass();
        this.a = vbdVar;
        this.b = vbdVar2;
        this.c = vbdVar3;
        this.d = vbdVar4;
    }
}
