package defpackage;

import com.google.android.filament.Engine;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d0g extends n4n {
    public final float q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0g(Engine engine, cfz cfzVar, ubd ubdVar, float f) {
        super(engine);
        cfzVar.getClass();
        this.q = f;
        ubd ubdVarC = cfzVar.c();
        float f2 = ubdVar.a - ubdVarC.a;
        float f3 = ubdVar.b - ubdVarC.b;
        float f4 = ubdVar.c - ubdVarC.c;
        ubd ubdVar2 = new ubd(f2, f3, f4);
        float fSqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3) + (f2 * f2));
        ubdVar2 = fSqrt != 0.0f ? new ubd(ubdVar2.a / fSqrt, ubdVar2.b / fSqrt, ubdVar2.c / fSqrt) : ubdVar2;
        ubd ubdVarC2 = cfzVar.c();
        float cullingFar = cfzVar.B().getCullingFar();
        l4n.A(this, new ubd(ubdVarC2.a + (ubdVar2.a * cullingFar), cfzVar.c().b, ubdVarC2.c + (ubdVar2.c * cullingFar)));
    }
}
