package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j35 extends pjs {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.pjs
    public void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((yyd) obj).b(true);
                break;
            case 2:
                cvm cvmVar = (cvm) obj;
                cvmVar.e = cvmVar.c.getItemCount();
                m45 m45Var = cvmVar.d;
                ((zm5) m45Var.b).notifyDataSetChanged();
                m45Var.b();
                break;
            case 3:
                ((j5y) obj).b();
                break;
        }
    }

    @Override // defpackage.pjs
    public void b(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                a();
                break;
            case 2:
                cvm cvmVar = (cvm) obj;
                m45 m45Var = cvmVar.d;
                ((zm5) m45Var.b).notifyItemRangeChanged(i + m45Var.c(cvmVar), i2, null);
                break;
            case 3:
                ((j5y) obj).b();
                break;
        }
    }

    @Override // defpackage.pjs
    public void c(int i, int i2, Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                a();
                break;
            case 2:
                cvm cvmVar = (cvm) obj2;
                m45 m45Var = cvmVar.d;
                ((zm5) m45Var.b).notifyItemRangeChanged(i + m45Var.c(cvmVar), i2, obj);
                break;
            case 3:
                ((j5y) obj2).b();
                break;
            default:
                super.c(i, i2, obj);
                break;
        }
    }

    @Override // defpackage.pjs
    public final void d(int i, int i2) {
        h35 h35Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                k35 k35Var = (k35) obj;
                i35 i35Var = k35Var.f;
                if (i35Var != null) {
                    String str = i35Var.b;
                    ArrayList arrayList = k35Var.b;
                    int iG = yg8.G(arrayList);
                    int i3 = 0;
                    while (true) {
                        if (i3 < iG) {
                            ub3 ub3VarF = yg8.F(i3, arrayList);
                            ub3VarF.getClass();
                            if ((ub3VarF instanceof a25) && jys.m554equalsimpl0(((a25) ub3VarF).e.a.m626getIdDKY8Xjw(), str)) {
                                h35Var = new h35((r2j.H(k35Var) - yg8.G(arrayList)) + i3);
                            } else {
                                i3++;
                            }
                        } else {
                            h35Var = null;
                        }
                    }
                    if (h35Var != null) {
                        i35Var.c.invoke(h35Var);
                        k35Var.f = null;
                    }
                }
                break;
            case 1:
                a();
                break;
            case 2:
                cvm cvmVar = (cvm) obj;
                cvmVar.e += i2;
                m45 m45Var = cvmVar.d;
                ((zm5) m45Var.b).notifyItemRangeInserted(i + m45Var.c(cvmVar), i2);
                if (cvmVar.e > 0 && cvmVar.c.getStateRestorationPolicy() == njs.PREVENT_WHEN_EMPTY) {
                    m45Var.b();
                    break;
                }
                break;
            default:
                ((j5y) obj).b();
                break;
        }
    }

    @Override // defpackage.pjs
    public void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                a();
                break;
            case 2:
                cvm cvmVar = (cvm) obj;
                m45 m45Var = cvmVar.d;
                int iC = m45Var.c(cvmVar);
                ((zm5) m45Var.b).notifyItemMoved(i + iC, i2 + iC);
                break;
            case 3:
                ((j5y) obj).b();
                break;
        }
    }

    @Override // defpackage.pjs
    public void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                a();
                break;
            case 2:
                cvm cvmVar = (cvm) obj;
                cvmVar.e -= i2;
                m45 m45Var = cvmVar.d;
                ((zm5) m45Var.b).notifyItemRangeRemoved(i + m45Var.c(cvmVar), i2);
                if (cvmVar.e < 1 && cvmVar.c.getStateRestorationPolicy() == njs.PREVENT_WHEN_EMPTY) {
                    m45Var.b();
                    break;
                }
                break;
            case 3:
                ((j5y) obj).b();
                break;
        }
    }

    @Override // defpackage.pjs
    public void g() {
        switch (this.a) {
            case 2:
                ((cvm) this.b).d.b();
                break;
        }
    }
}
