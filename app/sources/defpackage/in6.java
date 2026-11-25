package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class in6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lly c;

    public /* synthetic */ in6(lly llyVar, byte b) {
        this.b = b;
        this.c = llyVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0124  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        zis zisVar;
        guh guhVarG;
        char c;
        float fIntBitsToFloat;
        guh guhVarG2;
        guh guhVarG3;
        guh guhVarG4;
        guh guhVarG5;
        byte b = this.b;
        lly llyVar = this.c;
        switch (b) {
            case 0:
                return new ik(llyVar, (byte) 9);
            case 1:
                llyVar.s();
                return Unit.a;
            default:
                guh guhVar = (guh) obj;
                x5i x5iVar = llyVar.d;
                if (x5iVar == null) {
                    zisVar = zis.e;
                } else {
                    if (x5iVar.t()) {
                        x5iVar = null;
                    }
                    if (x5iVar != null) {
                        e2o e2oVar = llyVar.b;
                        long j = llyVar.l().b;
                        int i = tny.c;
                        int iE = e2oVar.e((int) (j >> 32));
                        int iE2 = llyVar.b.e((int) (llyVar.l().b & 4294967295L));
                        x5i x5iVar2 = llyVar.d;
                        long jV = 0;
                        long jV2 = (x5iVar2 == null || (guhVarG5 = x5iVar2.g()) == null) ? 0L : guhVarG5.V(llyVar.j(true));
                        x5i x5iVar3 = llyVar.d;
                        if (x5iVar3 != null && (guhVarG4 = x5iVar3.g()) != null) {
                            jV = guhVarG4.V(llyVar.j(false));
                        }
                        x5i x5iVar4 = llyVar.d;
                        float fIntBitsToFloat2 = 0.0f;
                        if (x5iVar4 == null || (guhVarG3 = x5iVar4.g()) == null) {
                            c = ' ';
                            fIntBitsToFloat = 0.0f;
                        } else {
                            fny fnyVarH = x5iVar.h();
                            c = ' ';
                            fIntBitsToFloat = Float.intBitsToFloat((int) (guhVarG3.V((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fnyVarH != null ? fnyVarH.a.c(iE).b : 0.0f)) & 4294967295L)) & 4294967295L));
                        }
                        x5i x5iVar5 = llyVar.d;
                        if (x5iVar5 != null && (guhVarG2 = x5iVar5.g()) != null) {
                            fny fnyVarH2 = x5iVar.h();
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (guhVarG2.V((((long) Float.floatToRawIntBits(0.0f)) << c) | (((long) Float.floatToRawIntBits(fnyVarH2 != null ? fnyVarH2.a.c(iE2).b : 0.0f)) & 4294967295L)) & 4294967295L));
                        }
                        int i2 = (int) (jV2 >> c);
                        int i3 = (int) (jV >> c);
                        zisVar = new zis(Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), (x5iVar.q().d.b() * 25.0f) + Math.max(Float.intBitsToFloat((int) (jV2 & 4294967295L)), Float.intBitsToFloat((int) (jV & 4294967295L))));
                    } else {
                        zisVar = zis.e;
                    }
                }
                x5i x5iVar6 = llyVar.d;
                if (x5iVar6 == null || (guhVarG = x5iVar6.g()) == null) {
                    return null;
                }
                return c5q.P(zisVar, guhVarG, guhVar);
        }
    }
}
