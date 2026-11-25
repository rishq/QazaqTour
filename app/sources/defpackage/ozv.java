package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ozv implements lzv {
    public final uqe a;
    public final ofy b;
    public final p5w c;
    public final d4w d;

    public ozv(uqe uqeVar, ofy ofyVar, p5w p5wVar, d4w d4wVar) {
        ofyVar.getClass();
        p5wVar.getClass();
        this.a = uqeVar;
        this.b = ofyVar;
        this.c = p5wVar;
        this.d = d4wVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:13:0x002b, B:31:0x0073, B:33:0x0077, B:35:0x00a4), top: B:50:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0077, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00bc, please report this as an issue */
    public final Object a(h40 h40Var, yk6 yk6Var) {
        mzv mzvVar;
        h40 h40Var2;
        Throwable th;
        ozv ozvVar;
        Object fctVar;
        Throwable thB;
        w3w w3wVar;
        if (yk6Var instanceof mzv) {
            mzvVar = (mzv) yk6Var;
            int i = mzvVar.l;
            if ((i & Level.ALL_INT) != 0) {
                mzvVar.l = i - Level.ALL_INT;
            } else {
                mzvVar = new mzv(this, yk6Var);
            }
        } else {
            mzvVar = new mzv(this, yk6Var);
        }
        Object objB = mzvVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mzvVar.l;
        c4w c4wVar = null;
        if (i2 == 0) {
            hzg.W(objB);
            mzvVar.h = h40Var;
            mzvVar.l = 1;
            objB = b(h40Var, mzvVar);
            if (objB != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ozvVar = mzvVar.i;
            h40Var2 = mzvVar.h;
            try {
                hzg.W(objB);
                w3wVar = (w3w) objB;
                if (w3wVar != null) {
                    ozvVar.getClass();
                    String str = w3wVar.getDisplayText() + "\n" + w3wVar.getPageUrl();
                    String displayText = w3wVar.getDisplayText();
                    displayText.getClass();
                    fctVar = new c4w(displayText, str);
                } else {
                    fctVar = null;
                }
                ect ectVar = gct.c;
            } catch (Throwable th2) {
                th = th2;
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            thB = gct.b(fctVar);
            if (thB == null) {
                c4wVar = (c4w) fctVar;
            } else {
                tfj.k(this.b.a(), "ShareCustomRouteLinkUseCase", "Failed while generating shareable link for route " + h40Var2, thB, null, null, 24);
            }
            if (c4wVar != null) {
                return hzv.a;
            }
            this.d.a(c4wVar, h40Var2.a);
            return jzv.a;
        }
        h40Var = mzvVar.h;
        hzg.W(objB);
        if (((Boolean) objB).booleanValue()) {
            return izv.a;
        }
        try {
            ect ectVar3 = gct.c;
            rew rewVarY = this.c.Y(h40Var.a, -1L);
            mzvVar.h = h40Var;
            mzvVar.i = this;
            mzvVar.l = 2;
            objB = p45.n(rewVarY, mzvVar);
            if (objB != vo6Var) {
                h40Var2 = h40Var;
                ozvVar = this;
                w3wVar = (w3w) objB;
                if (w3wVar != null) {
                    ozvVar.getClass();
                    String str2 = w3wVar.getDisplayText() + "\n" + w3wVar.getPageUrl();
                    String displayText2 = w3wVar.getDisplayText();
                    displayText2.getClass();
                    fctVar = new c4w(displayText2, str2);
                } else {
                    fctVar = null;
                }
                ect ectVar4 = gct.c;
                thB = gct.b(fctVar);
                if (thB == null) {
                    c4wVar = (c4w) fctVar;
                } else {
                    tfj.k(this.b.a(), "ShareCustomRouteLinkUseCase", "Failed while generating shareable link for route " + h40Var2, thB, null, null, 24);
                }
                if (c4wVar != null) {
                    return hzv.a;
                }
                this.d.a(c4wVar, h40Var2.a);
                return jzv.a;
            }
            return vo6Var;
        } catch (Throwable th3) {
            h40Var2 = h40Var;
            th = th3;
            ect ectVar5 = gct.c;
            fctVar = new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(h40 h40Var, yk6 yk6Var) {
        nzv nzvVar;
        if (yk6Var instanceof nzv) {
            nzvVar = (nzv) yk6Var;
            int i = nzvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                nzvVar.j = i - Level.ALL_INT;
            } else {
                nzvVar = new nzv(this, yk6Var);
            }
        } else {
            nzvVar = new nzv(this, yk6Var);
        }
        Object objA = nzvVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = nzvVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            nzvVar.j = 1;
            objA = this.a.a(h40Var, nzvVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        return Boolean.valueOf(Intrinsics.f((a) objA, a.Companion.getONLY_ME()));
    }
}
