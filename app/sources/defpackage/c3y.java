package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c3y extends bi4 {
    public final HashMap e;
    public final /* synthetic */ e3y f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3y(e3y e3yVar) {
        super(0);
        this.f = e3yVar;
        this.e = new HashMap();
    }

    @Override // defpackage.bi4
    public final void f(o430 o430Var) {
        ArrayList arrayList = this.f.b;
        if ((o430Var.a.d() & 519) != 0) {
            this.e.remove(o430Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ukr ukrVar = (ukr) arrayList.get(size);
                int i = ukrVar.e;
                boolean z = i > 0;
                int i2 = i - 1;
                ukrVar.e = i2;
                if (z && i2 == 0) {
                    ukrVar.c();
                }
            }
        }
    }

    @Override // defpackage.bi4
    public final void g(o430 o430Var) {
        ArrayList arrayList = this.f.b;
        if ((o430Var.a.d() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ukr) arrayList.get(size)).e++;
            }
        }
    }

    @Override // defpackage.bi4
    public final i530 h(i530 i530Var, List list) {
        ArrayList arrayList = this.f.b;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            o430 o430Var = (o430) list.get(size);
            Integer num = (Integer) this.e.get(o430Var);
            if (num != null) {
                int iIntValue = num.intValue();
                float fA = o430Var.a.a();
                if ((iIntValue & 1) != 0) {
                    rectF.left = fA;
                }
                if ((iIntValue & 2) != 0) {
                    rectF.top = fA;
                }
                if ((iIntValue & 4) != 0) {
                    rectF.right = fA;
                }
                if ((iIntValue & 8) != 0) {
                    rectF.bottom = fA;
                }
                i |= iIntValue;
            }
        }
        zng zngVarB = zng.b(i530Var.a.i(519), i530Var.a.i(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ukr ukrVar = (ukr) arrayList.get(size2);
            zng zngVar = ukrVar.d;
            ArrayList arrayList2 = ukrVar.a;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                f05 f05Var = (f05) arrayList2.get(size3);
                byte b = f05Var.a;
                if ((b & i) != 0) {
                    tkr tkrVar = f05Var.b;
                    if (!tkrVar.d) {
                        tkrVar.d = true;
                        zxm zxmVar = tkrVar.i;
                        if (zxmVar != null) {
                            ((View) zxmVar.d).setVisibility(0);
                        }
                    }
                    if (b == 1) {
                        int i2 = zngVar.a;
                        if (i2 > 0) {
                            f05Var.b(zngVarB.a / i2);
                        }
                        f05Var.a(rectF.left);
                    } else if (b == 2) {
                        int i3 = zngVar.b;
                        if (i3 > 0) {
                            f05Var.b(zngVarB.b / i3);
                        }
                        f05Var.a(rectF.top);
                    } else if (b == 4) {
                        int i4 = zngVar.c;
                        if (i4 > 0) {
                            f05Var.b(zngVarB.c / i4);
                        }
                        f05Var.a(rectF.right);
                    } else if (b == 8) {
                        int i5 = zngVar.d;
                        if (i5 > 0) {
                            f05Var.b(zngVarB.d / i5);
                        }
                        f05Var.a(rectF.bottom);
                    }
                }
            }
        }
        return i530Var;
    }

    @Override // defpackage.bi4
    public final z930 i(o430 o430Var, z930 z930Var) {
        if ((o430Var.a.d() & 519) != 0) {
            zng zngVar = (zng) z930Var.d;
            zng zngVar2 = (zng) z930Var.c;
            int i = zngVar.a != zngVar2.a ? 1 : 0;
            if (zngVar.b != zngVar2.b) {
                i |= 2;
            }
            if (zngVar.c != zngVar2.c) {
                i |= 4;
            }
            if (zngVar.d != zngVar2.d) {
                i |= 8;
            }
            this.e.put(o430Var, Integer.valueOf(i));
        }
        return z930Var;
    }
}
