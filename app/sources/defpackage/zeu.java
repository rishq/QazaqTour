package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zeu implements zv3 {
    public final Type b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public zeu(Type type, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.b = type;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = z6;
    }

    @Override // defpackage.zv3
    public final Type j() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[RETURN] */
    @Override // defpackage.zv3
    public final Object q(s2o s2oVar) {
        qgn vf3Var;
        qgn vf3Var2 = new vf3(s2oVar, (byte) 1);
        if (!this.c) {
            if (this.d) {
                vf3Var = new vf3(vf3Var2, (byte) 0);
            }
            if (this.e) {
                return vf3Var2.H(fz2.MISSING);
            }
            if (this.f) {
                return vf3Var2.A();
            }
            if (this.g) {
                return new dnk(vf3Var2, (byte) 1);
            }
            if (this.h) {
                return new nin(vf3Var2);
            }
            return vf3Var2;
        }
        vf3Var = new we5(vf3Var2, (byte) 4);
        vf3Var2 = vf3Var;
        if (this.e) {
            return vf3Var2.H(fz2.MISSING);
        }
        if (this.f) {
            return vf3Var2.A();
        }
        if (this.g) {
            return new dnk(vf3Var2, (byte) 1);
        }
        if (this.h) {
            return new nin(vf3Var2);
        }
        return vf3Var2;
    }
}
