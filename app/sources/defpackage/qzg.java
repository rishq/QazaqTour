package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qzg implements ook, azg {
    public final /* synthetic */ azg b;
    public final huh c;

    public qzg(azg azgVar, huh huhVar) {
        this.b = azgVar;
        this.c = huhVar;
    }

    @Override // defpackage.j39
    public final int C0(long j) {
        return this.b.C0(j);
    }

    @Override // defpackage.ook
    public final nok D0(int i, int i2, Map map, Function1 function1, Function1 function2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            gmg.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new pzg(i, i2, map, function1);
    }

    @Override // defpackage.azg
    public final boolean H() {
        return this.b.H();
    }

    @Override // defpackage.j39
    public final long L0(long j) {
        return this.b.L0(j);
    }

    @Override // defpackage.j39
    public final int N(float f) {
        return this.b.N(f);
    }

    @Override // defpackage.j39
    public final float R(long j) {
        return this.b.R(j);
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b.b();
    }

    @Override // defpackage.azg
    public final huh getLayoutDirection() {
        return this.c;
    }

    @Override // defpackage.j39
    public final long o(float f) {
        return this.b.o(f);
    }

    @Override // defpackage.j39
    public final long p(long j) {
        return this.b.p(j);
    }

    @Override // defpackage.j39
    public final float p0(int i) {
        return this.b.p0(i);
    }

    @Override // defpackage.j39
    public final float q0(float f) {
        return this.b.q0(f);
    }

    @Override // defpackage.j39
    public final float t(long j) {
        return this.b.t(j);
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.b.u0();
    }

    @Override // defpackage.j39
    public final float x0(float f) {
        return this.b.x0(f);
    }

    @Override // defpackage.j39
    public final long z(float f) {
        return this.b.z(f);
    }
}
