package defpackage;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x21 extends dw2 implements dmd {
    public final ymg b;
    public final fiv c;
    public final a41 d;
    public final bjs e;
    public final String f;
    public final Rect g = new Rect();
    public final AutofillId h;
    public final kgl i;
    public boolean j;

    public x21(ymg ymgVar, fiv fivVar, a41 a41Var, bjs bjsVar, String str) {
        this.b = ymgVar;
        this.c = fivVar;
        this.d = a41Var;
        this.e = bjsVar;
        this.f = str;
        a41Var.setImportantForAutofill(1);
        AutofillId autofillId = a41Var.getAutofillId();
        if (autofillId == null) {
            throw u.y("Required value was null.");
        }
        this.h = autofillId;
        this.i = new kgl();
    }

    @Override // defpackage.dmd
    public final void a(gnd gndVar, gnd gndVar2) {
        bvh bvhVarY0;
        whv whvVarY;
        bvh bvhVarY1;
        whv whvVarY2;
        if (gndVar != null && (bvhVarY1 = ln1.y0(gndVar)) != null && (whvVarY2 = bvhVarY1.y()) != null) {
            nhl nhlVar = whvVarY2.b;
            if (nhlVar.b(vhv.g) || nhlVar.b(vhv.h)) {
                ((AutofillManager) this.b.c).notifyViewExited(this.d, bvhVarY1.c);
            }
        }
        if (gndVar2 == null || (bvhVarY0 = ln1.y0(gndVar2)) == null || (whvVarY = bvhVarY0.y()) == null) {
            return;
        }
        nhl nhlVar2 = whvVarY.b;
        if (nhlVar2.b(vhv.g) || nhlVar2.b(vhv.h)) {
            int i = bvhVarY0.c;
            this.e.b.v(i, new v21(this, i));
        }
    }

    public final void b(bvh bvhVar) {
        if (this.i.f(bvhVar.c)) {
            this.b.q(this.d, bvhVar.c, false);
        }
    }

    public final void c() {
        kgl kglVar = this.i;
        if (kglVar.d == 0 && this.j) {
            ((AutofillManager) this.b.c).commit();
            this.j = false;
        }
        if (kglVar.d != 0) {
            this.j = true;
        }
    }

    public final void d(bvh bvhVar) {
        if (this.i.f(bvhVar.c)) {
            this.b.q(this.d, bvhVar.c, false);
        }
    }

    public final void e(bvh bvhVar) {
        whv whvVarY = bvhVar.y();
        if (whvVarY == null || !whvVarY.b.b(hiv.r)) {
            return;
        }
        this.i.a(bvhVar.c);
        this.b.q(this.d, bvhVar.c, true);
    }

    public final void f(int i, bvh bvhVar) {
        kgl kglVar = this.i;
        boolean zF = kglVar.f(i);
        a41 a41Var = this.d;
        ymg ymgVar = this.b;
        if (zF) {
            ymgVar.q(a41Var, i, false);
        }
        whv whvVarY = bvhVar.y();
        if (whvVarY == null || !whvVarY.b.b(hiv.r)) {
            return;
        }
        kglVar.a(bvhVar.c);
        ymgVar.q(a41Var, bvhVar.c, true);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final void g(bvh bvhVar, whv whvVar) {
        String str;
        String str2;
        bxy bxyVar;
        bxy bxyVar2;
        x51 x51Var;
        Boolean bool;
        ymg ymgVar = this.b;
        AutofillManager autofillManager = (AutofillManager) ymgVar.c;
        whv whvVarY = bvhVar.y();
        int i = bvhVar.c;
        x51 x51Var2 = null;
        if (whvVar != null) {
            Object objG = whvVar.b.g(hiv.F);
            if (objG == null) {
                objG = null;
            }
            vf1 vf1Var = (vf1) objG;
            if (vf1Var != null) {
                str = vf1Var.c;
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (whvVarY != null) {
            Object objG2 = whvVarY.b.g(hiv.F);
            if (objG2 == null) {
                objG2 = null;
            }
            vf1 vf1Var2 = (vf1) objG2;
            if (vf1Var2 != null) {
                str2 = vf1Var2.c;
            } else {
                str2 = null;
            }
        } else {
            str2 = null;
        }
        boolean z = false;
        a41 a41Var = this.d;
        if (str != str2) {
            if (str == null) {
                ymgVar.q(a41Var, i, true);
            } else if (str2 == null) {
                ymgVar.q(a41Var, i, false);
            } else if (Intrinsics.f((y41) eo1.y(whvVarY, hiv.s), ss4.g)) {
                autofillManager.notifyValueChanged(a41Var, i, AutofillValue.forText(cb60.t(str2)));
            }
        }
        if (whvVar != null) {
            Object objG3 = whvVar.b.g(hiv.K);
            if (objG3 == null) {
                objG3 = null;
            }
            bxyVar = (bxy) objG3;
        } else {
            bxyVar = null;
        }
        if (whvVarY != null) {
            Object objG4 = whvVarY.b.g(hiv.K);
            if (objG4 == null) {
                objG4 = null;
            }
            bxyVar2 = (bxy) objG4;
        } else {
            bxyVar2 = null;
        }
        if (bxyVar != bxyVar2) {
            if (bxyVar == null) {
                ymgVar.q(a41Var, i, true);
            } else if (bxyVar2 == null) {
                ymgVar.q(a41Var, i, false);
            } else if (Intrinsics.f((y41) eo1.y(whvVarY, hiv.s), ss4.h)) {
                int i2 = u21.a[bxyVar2.ordinal()];
                if (i2 != 1) {
                    bool = i2 != 2 ? null : Boolean.FALSE;
                } else {
                    bool = Boolean.TRUE;
                }
                if (bool != null) {
                    autofillManager.notifyValueChanged(a41Var, i, AutofillValue.forToggle(bool.booleanValue()));
                }
            }
        }
        if (whvVar != null) {
            Object objG5 = whvVar.b.g(hiv.t);
            if (objG5 == null) {
                objG5 = null;
            }
            x51Var = (x51) objG5;
        } else {
            x51Var = null;
        }
        if (whvVarY != null) {
            Object objG6 = whvVarY.b.g(hiv.t);
            x51Var2 = (x51) (objG6 != null ? objG6 : null);
        }
        if (!Intrinsics.f(x51Var, x51Var2)) {
            if (x51Var == null) {
                ymgVar.q(a41Var, i, true);
            } else if (x51Var2 == null) {
                ymgVar.q(a41Var, i, false);
            } else {
                autofillManager.notifyValueChanged(a41Var, i, x51Var2.a);
            }
        }
        boolean z2 = whvVar != null && whvVar.b.b(hiv.r);
        if (whvVarY != null && whvVarY.b.b(hiv.r)) {
            z = true;
        }
        if (z2 != z) {
            kgl kglVar = this.i;
            if (z) {
                kglVar.a(i);
            } else {
                kglVar.f(i);
            }
        }
    }

    public final void h(SparseArray sparseArray) {
        whv whvVarY;
        Function1 function1;
        Function1 function2;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
            bvh bvhVar = (bvh) this.c.c.b(iKeyAt);
            if (bvhVar != null && (whvVarY = bvhVar.y()) != null) {
                nhl nhlVar = whvVarY.b;
                Object objG = nhlVar.g(vhv.g);
                if (objG == null) {
                    objG = null;
                }
                j7 j7Var = (j7) objG;
                if (j7Var != null && (function2 = (Function1) j7Var.b) != null) {
                }
                Object objG2 = nhlVar.g(vhv.h);
                j7 j7Var2 = (j7) (objG2 != null ? objG2 : null);
                if (j7Var2 != null && (function1 = (Function1) j7Var2.b) != null) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    public final void i(ViewStructure viewStructure) {
        bvh bvhVar = this.c.a;
        AutofillId autofillId = this.h;
        String str = this.f;
        bjs bjsVar = this.e;
        x9j.Z(viewStructure, bvhVar, autofillId, str, bjsVar);
        Object[] objArr = kgn.a;
        ygl yglVar = new ygl(2);
        yglVar.a(bvhVar);
        yglVar.a(viewStructure);
        while (yglVar.k()) {
            Object objM = yglVar.m(yglVar.b - 1);
            objM.getClass();
            ViewStructure viewStructure2 = (ViewStructure) objM;
            Object objM2 = yglVar.m(yglVar.b - 1);
            objM2.getClass();
            List listO = ((bvh) objM2).o();
            int size = listO.size();
            for (int i = 0; i < size; i++) {
                bvh bvhVar2 = (bvh) ((ail) listO).get(i);
                if (!bvhVar2.R && bvhVar2.I() && bvhVar2.J()) {
                    whv whvVarY = bvhVar2.y();
                    if (whvVarY != null) {
                        nhl nhlVar = whvVarY.b;
                        if (nhlVar.b(vhv.g) || nhlVar.b(vhv.h) || nhlVar.b(hiv.r) || nhlVar.b(hiv.s)) {
                            ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                            x9j.Z(viewStructureNewChild, bvhVar2, autofillId, str, bjsVar);
                            yglVar.a(bvhVar2);
                            yglVar.a(viewStructureNewChild);
                        } else {
                            yglVar.a(bvhVar2);
                            yglVar.a(viewStructure2);
                        }
                    } else {
                        yglVar.a(bvhVar2);
                        yglVar.a(viewStructure2);
                    }
                }
            }
        }
    }

    public final void j(bvh bvhVar) {
        this.e.b.v(bvhVar.c, new w21(this, bvhVar));
    }
}
