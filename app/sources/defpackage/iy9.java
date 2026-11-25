package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iy9 extends hy9 {
    @Override // defpackage.gy9, defpackage.ey9
    public void b(f3y f3yVar, f3y f3yVar2, Window window, View view, boolean z, boolean z2) {
        f3yVar.getClass();
        f3yVar2.getClass();
        window.getClass();
        view.getClass();
        int i = 0;
        roy.n(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int iA = f3yVar.a(z);
        int iA2 = f3yVar2.a(z2);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            Iterator it = new kk20(viewGroup).iterator();
            while (true) {
                lk20 lk20Var = (lk20) it;
                if (!lk20Var.hasNext()) {
                    if (iA != 0 || iA2 != 0) {
                        List listJ = iz4.j(new f05(2, iA), new f05(1, iA2), new f05(4, iA2), new f05(8, iA2));
                        vkr vkrVar = new vkr(((ViewGroup) view).getContext(), listJ);
                        vkrVar.setTag(listJ);
                        viewGroup.addView(vkrVar);
                        break;
                    }
                    break;
                }
                Object tag = ((View) lk20Var.next()).getTag();
                if (tag instanceof List) {
                    List list = (List) tag;
                    if (list.size() == 4 && (list.get(i) instanceof f05)) {
                        for (Object obj : (Iterable) tag) {
                            if ((obj instanceof f05 ? (f05) obj : null) != null) {
                                f05 f05Var = (f05) obj;
                                byte b = f05Var.a;
                                tkr tkrVar = f05Var.b;
                                ColorDrawable colorDrawable = f05Var.f;
                                if (b == 1) {
                                    f05Var.g = true;
                                    if (f05Var.h != iA2) {
                                        f05Var.h = iA2;
                                        colorDrawable.setColor(iA2);
                                        tkrVar.e = colorDrawable;
                                        zxm zxmVar = tkrVar.i;
                                        if (zxmVar != null) {
                                            ((View) zxmVar.d).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (b == 2) {
                                    f05Var.g = true;
                                    if (f05Var.h != iA) {
                                        f05Var.h = iA;
                                        colorDrawable.setColor(iA);
                                        tkrVar.e = colorDrawable;
                                        zxm zxmVar2 = tkrVar.i;
                                        if (zxmVar2 != null) {
                                            ((View) zxmVar2.d).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (b == 4) {
                                    f05Var.g = true;
                                    if (f05Var.h != iA2) {
                                        f05Var.h = iA2;
                                        colorDrawable.setColor(iA2);
                                        tkrVar.e = colorDrawable;
                                        zxm zxmVar3 = tkrVar.i;
                                        if (zxmVar3 != null) {
                                            ((View) zxmVar3.d).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (b == 8) {
                                    f05Var.g = true;
                                    if (f05Var.h != iA2) {
                                        f05Var.h = iA2;
                                        colorDrawable.setColor(iA2);
                                        tkrVar.e = colorDrawable;
                                        zxm zxmVar4 = tkrVar.i;
                                        if (zxmVar4 != null) {
                                            ((View) zxmVar4.d).setBackground(colorDrawable);
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                }
                i = 0;
            }
        }
        window.setNavigationBarContrastEnforced(f3yVar2.c == 0);
        c6j c6jVar = new c6j(view);
        int i2 = Build.VERSION.SDK_INT;
        qpy m530Var = i2 >= 35 ? new m530(window, c6jVar) : i2 >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        m530Var.g(!z);
        m530Var.f(!z2);
    }
}
