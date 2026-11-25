package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xfw {
    public final j3h a;
    public final boolean b;
    public final oil c = uq50.f();
    public m7h d;
    public byte e;

    public xfw(j3h j3hVar, boolean z) {
        this.a = j3hVar;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(m7h m7hVar, yk6 yk6Var) {
        vfw vfwVar;
        oil oilVar;
        if (yk6Var instanceof vfw) {
            vfwVar = (vfw) yk6Var;
            int i = vfwVar.l;
            if ((i & Level.ALL_INT) != 0) {
                vfwVar.l = i - Level.ALL_INT;
            } else {
                vfwVar = new vfw(this, yk6Var);
            }
        } else {
            vfwVar = new vfw(this, yk6Var);
        }
        Object obj = vfwVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vfwVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            vfwVar.h = m7hVar;
            oilVar = this.c;
            vfwVar.i = oilVar;
            vfwVar.l = 1;
            if (oilVar.a(vfwVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oil oilVar2 = vfwVar.i;
            m7h m7hVar2 = vfwVar.h;
            hzg.W(obj);
            oilVar = oilVar2;
            m7hVar = m7hVar2;
        }
        try {
            if (m7hVar == this.d) {
                this.d = null;
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v0, types: [m7h] */
    /* JADX WARN: Type inference failed for: r10v1, types: [mil] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v4, types: [mil] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [m7h] */
    /* JADX WARN: Type inference failed for: r2v4, types: [m7h] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r9v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v2, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Object b(int i, m7h m7hVar, yk6 yk6Var) {
        wfw wfwVar;
        ?? r2;
        mil milVar;
        ?? r9;
        ?? r0;
        byte b;
        if (yk6Var instanceof wfw) {
            wfwVar = (wfw) yk6Var;
            int i2 = wfwVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                wfwVar.m = i2 - Level.ALL_INT;
            } else {
                wfwVar = new wfw(this, yk6Var);
            }
        } else {
            wfwVar = new wfw(this, yk6Var);
        }
        Object obj = wfwVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = wfwVar.m;
        boolean z = true;
        try {
            if (i3 == 0) {
                hzg.W(obj);
                wfwVar.i = m7hVar;
                oil oilVar = this.c;
                wfwVar.j = oilVar;
                wfwVar.h = i;
                wfwVar.m = 1;
                if (oilVar.a(wfwVar) != vo6Var) {
                    r2 = m7hVar;
                    milVar = oilVar;
                    r9 = i;
                }
                return vo6Var;
            }
            if (i3 == 1) {
                byte b2 = wfwVar.h;
                mil milVar2 = wfwVar.j;
                m7h m7hVar2 = wfwVar.i;
                hzg.W(obj);
                r2 = m7hVar2;
                r9 = b2;
                milVar = milVar2;
            } else {
                if (i3 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte b3 = wfwVar.h;
                mil milVar3 = wfwVar.j;
                m7h m7hVar3 = wfwVar.i;
                hzg.W(obj);
                r0 = m7hVar3;
                r9 = b3;
                milVar = milVar3;
            }
            r2 = r0;
            this.d = r2;
            this.e = r9;
            m7hVar = milVar;
            Boolean boolValueOf = Boolean.valueOf(z);
            m7hVar.c(null);
            return boolValueOf;
            m7h m7hVar4 = this.d;
            if (m7hVar4 == null || !m7hVar4.isActive() || (b = this.e) < r9 || (b == r9 && this.b)) {
                if (m7hVar4 != null) {
                    m7hVar4.a(new ufw(this.a));
                }
                if (m7hVar4 != null) {
                    wfwVar.i = r2;
                    wfwVar.j = milVar;
                    wfwVar.h = r9;
                    wfwVar.m = 2;
                    if (m7hVar4.w(wfwVar) != vo6Var) {
                        r0 = r2;
                        r9 = r9;
                        milVar = milVar;
                        r2 = r0;
                    }
                    return vo6Var;
                }
                this.d = r2;
                this.e = r9;
                m7hVar = milVar;
            } else {
                z = false;
                m7hVar = milVar;
            }
            Boolean boolValueOf2 = Boolean.valueOf(z);
            m7hVar.c(null);
            return boolValueOf2;
        } catch (Throwable th) {
            m7hVar.c(null);
            throw th;
        }
    }
}
