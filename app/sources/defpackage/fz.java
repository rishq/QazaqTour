package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class fz {
    public final gz a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public gz h;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public fz(gz gzVar) {
        this.a = gzVar;
    }

    public final void a(az azVar, int i, w4n w4nVar) {
        long jB;
        float f = i;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f)) & 4294967295L;
        loop0: while (true) {
            jB = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                jB = b(w4nVar, jB);
                w4nVar = w4nVar.r;
                w4nVar.getClass();
                if (w4nVar.equals(this.a.D())) {
                    break loop0;
                }
            } while (!c(w4nVar).containsKey(azVar));
            float fD = d(w4nVar, azVar);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fD);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fD);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
        int iRound = Math.round(azVar instanceof g0g ? Float.intBitsToFloat((int) (jB & 4294967295L)) : Float.intBitsToFloat((int) (jB >> 32)));
        HashMap map = this.i;
        if (map.containsKey(azVar)) {
            int iIntValue = ((Number) sjk.c(azVar, map)).intValue();
            g0g g0gVar = dz.a;
            iRound = ((Number) azVar.a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(azVar, Integer.valueOf(iRound));
    }

    public long b(w4n w4nVar, long j) {
        zqo zqoVar = w4nVar.M;
        if (zqoVar != null) {
            j = ((p4f) zqoVar).j(j, false);
        }
        return szr.I(j, w4nVar.A);
    }

    public Map c(w4n w4nVar) {
        return w4nVar.Q0().a();
    }

    public int d(w4n w4nVar, az azVar) {
        return w4nVar.Z(azVar);
    }

    public final boolean e() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean f() {
        i();
        return this.h != null;
    }

    public final void g() {
        this.b = true;
        gz gzVar = this.a;
        gz gzVarD = gzVar.d();
        if (gzVarD == null) {
            return;
        }
        if (this.c) {
            gzVarD.X();
        } else if (this.e || this.d) {
            gzVarD.requestLayout();
        }
        if (this.f) {
            gzVar.X();
        }
        if (this.g) {
            gzVar.requestLayout();
        }
        gzVarD.a().g();
    }

    public final void h() {
        HashMap map = this.i;
        map.clear();
        gp gpVar = new gp(this, (byte) 2);
        gz gzVar = this.a;
        gzVar.i(gpVar);
        map.putAll(c(gzVar.D()));
        this.b = false;
    }

    public final void i() {
        fz fzVarA;
        fz fzVarA2;
        boolean zE = e();
        gz gzVar = this.a;
        if (!zE) {
            gz gzVarD = gzVar.d();
            if (gzVarD == null) {
                return;
            }
            gzVar = gzVarD.a().h;
            if (gzVar == null || !gzVar.a().e()) {
                gz gzVar2 = this.h;
                if (gzVar2 == null || gzVar2.a().e()) {
                    return;
                }
                gz gzVarD2 = gzVar2.d();
                if (gzVarD2 != null && (fzVarA2 = gzVarD2.a()) != null) {
                    fzVarA2.i();
                }
                gz gzVarD3 = gzVar2.d();
                gzVar = (gzVarD3 == null || (fzVarA = gzVarD3.a()) == null) ? null : fzVarA.h;
            }
        }
        this.h = gzVar;
    }
}
