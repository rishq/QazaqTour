package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wpr implements nvm {
    public final wyp b;
    public final y61 c;

    public wpr(wyp wypVar, y61 y61Var) {
        this.b = wypVar;
        this.c = y61Var;
    }

    @Override // defpackage.nvm
    public final long A(int i, long j) {
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= 0.0f) {
            return 0L;
        }
        float fFloatValue = ((Number) this.b.invoke(Float.valueOf(Float.intBitsToFloat(i2)))).floatValue();
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue)) & 4294967295L);
    }

    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) <= 0.0f) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(((Number) this.b.invoke(Float.valueOf(Float.intBitsToFloat(i2)))).floatValue())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nvm
    public final Object v0(long j, yk6 yk6Var) {
        vpr vprVar;
        if (yk6Var instanceof vpr) {
            vprVar = (vpr) yk6Var;
            int i = vprVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vprVar.j = i - Level.ALL_INT;
            } else {
                vprVar = new vpr(this, yk6Var);
            }
        } else {
            vprVar = new vpr(this, yk6Var);
        }
        Object objInvoke = vprVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vprVar.j;
        if (i2 == 0) {
            hzg.W(objInvoke);
            Float f = new Float(ge20.e(j));
            vprVar.j = 1;
            objInvoke = this.c.invoke(f, vprVar);
            if (objInvoke == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objInvoke);
        }
        return new ge20(p2j.D(0.0f, ((Number) objInvoke).floatValue()));
    }
}
