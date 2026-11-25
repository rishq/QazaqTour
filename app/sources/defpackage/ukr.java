package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ukr {
    public final ArrayList a = new ArrayList();
    public final e3y b;
    public zng c;
    public zng d;
    public int e;
    public boolean f;

    public ukr(e3y e3yVar, ArrayList arrayList) {
        zng zngVar = zng.e;
        this.c = zngVar;
        this.d = zngVar;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = e3yVar.b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            zng zngVar2 = e3yVar.c;
            zng zngVar3 = e3yVar.d;
            this.c = zngVar2;
            this.d = zngVar3;
            c();
            b(e3yVar.e);
        }
        this.b = e3yVar;
    }

    public final void a(List list, boolean z) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            f05 f05Var = (f05) list.get(i);
            f05Var.getClass();
            if (true == z) {
                ukr ukrVar = f05Var.e;
                if (ukrVar != null) {
                    throw new IllegalStateException(f05Var + " (" + (i + 1) + "/" + size + ") is already controlled by " + ukrVar + " but is still added to " + this);
                }
                f05Var.e = this;
                this.a.add(f05Var);
            }
        }
    }

    public final void b(int i) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f05 f05Var = (f05) arrayList.get(size);
            if (!f05Var.g) {
                ColorDrawable colorDrawable = f05Var.f;
                if (f05Var.h != i) {
                    f05Var.h = i;
                    colorDrawable.setColor(i);
                    tkr tkrVar = f05Var.b;
                    tkrVar.e = colorDrawable;
                    zxm zxmVar = tkrVar.i;
                    if (zxmVar != null) {
                        ((View) zxmVar.d).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i;
        zng zngVarC;
        ArrayList arrayList = this.a;
        zng zngVar = zng.e;
        zng zngVarA = zngVar;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f05 f05Var = (f05) arrayList.get(size);
            zng zngVar2 = this.c;
            zng zngVar3 = this.d;
            f05Var.c = zngVar2;
            tkr tkrVar = f05Var.b;
            f05Var.d = zngVar3;
            if (!tkrVar.c.equals(zngVarA)) {
                tkrVar.c = zngVarA;
                zxm zxmVar = tkrVar.i;
                if (zxmVar != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zxmVar.c;
                    layoutParams.leftMargin = zngVarA.a;
                    layoutParams.topMargin = zngVarA.b;
                    layoutParams.rightMargin = zngVarA.c;
                    layoutParams.bottomMargin = zngVarA.d;
                    ((View) zxmVar.d).setLayoutParams(layoutParams);
                }
            }
            byte b = f05Var.a;
            if (b == 1) {
                i = f05Var.c.a;
                int i2 = f05Var.d.a;
                if (tkrVar.a != i2) {
                    tkrVar.a = i2;
                    zxm zxmVar2 = tkrVar.i;
                    if (zxmVar2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zxmVar2.c;
                        layoutParams2.width = i2;
                        ((View) zxmVar2.d).setLayoutParams(layoutParams2);
                    }
                }
                zngVarC = zng.c(i, 0, 0, 0);
            } else if (b == 2) {
                i = f05Var.c.b;
                int i3 = f05Var.d.b;
                if (tkrVar.b != i3) {
                    tkrVar.b = i3;
                    zxm zxmVar3 = tkrVar.i;
                    if (zxmVar3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) zxmVar3.c;
                        layoutParams3.height = i3;
                        ((View) zxmVar3.d).setLayoutParams(layoutParams3);
                    }
                }
                zngVarC = zng.c(0, i, 0, 0);
            } else if (b == 4) {
                i = f05Var.c.c;
                int i4 = f05Var.d.c;
                if (tkrVar.a != i4) {
                    tkrVar.a = i4;
                    zxm zxmVar4 = tkrVar.i;
                    if (zxmVar4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) zxmVar4.c;
                        layoutParams4.width = i4;
                        ((View) zxmVar4.d).setLayoutParams(layoutParams4);
                    }
                }
                zngVarC = zng.c(0, 0, i, 0);
            } else if (b != 8) {
                zngVarC = zngVar;
                i = 0;
            } else {
                i = f05Var.c.d;
                int i5 = f05Var.d.d;
                if (tkrVar.b != i5) {
                    tkrVar.b = i5;
                    zxm zxmVar5 = tkrVar.i;
                    if (zxmVar5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) zxmVar5.c;
                        layoutParams5.height = i5;
                        ((View) zxmVar5.d).setLayoutParams(layoutParams5);
                    }
                }
                zngVarC = zng.c(0, 0, 0, i);
            }
            boolean z = i > 0;
            if (tkrVar.d != z) {
                tkrVar.d = z;
                zxm zxmVar6 = tkrVar.i;
                if (zxmVar6 != null) {
                    ((View) zxmVar6.d).setVisibility(z ? 0 : 8);
                }
            }
            float f = 0.0f;
            f05Var.a(i > 0 ? 1.0f : 0.0f);
            if (i > 0) {
                f = 1.0f;
            }
            f05Var.b(f);
            zngVarA = zng.a(zngVarA, zngVarC);
        }
    }
}
