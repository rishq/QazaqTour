package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class zzd extends uzd {
    @Override // defpackage.uzd
    public final void a(View view, Object obj) {
        ((lp00) obj).b(view);
    }

    @Override // defpackage.uzd
    public final void b(Object obj, ArrayList arrayList) {
        lp00 lp00Var = (lp00) obj;
        if (lp00Var == null) {
            return;
        }
        int i = 0;
        if (lp00Var instanceof aq00) {
            aq00 aq00Var = (aq00) lp00Var;
            int size = aq00Var.G.size();
            while (i < size) {
                b(aq00Var.Q(i), arrayList);
                i++;
            }
            return;
        }
        if (uzd.k(lp00Var.f) && uzd.k(lp00Var.g)) {
            int size2 = arrayList.size();
            while (i < size2) {
                lp00Var.b((View) arrayList.get(i));
                i++;
            }
        }
    }

    @Override // defpackage.uzd
    public final void c(Object obj) {
        ((fp00) obj).h();
    }

    @Override // defpackage.uzd
    public final void d(Object obj, om8 om8Var) {
        fp00 fp00Var = (fp00) obj;
        fp00Var.g = om8Var;
        if (!fp00Var.b) {
            fp00Var.d = (byte) 2;
        } else {
            fp00Var.i();
            fp00Var.e.a(0.0f);
        }
    }

    @Override // defpackage.uzd
    public final void e(ViewGroup viewGroup, Object obj) {
        xp00.a((lp00) obj, viewGroup);
    }

    @Override // defpackage.uzd
    public final boolean g(Object obj) {
        return obj instanceof lp00;
    }

    @Override // defpackage.uzd
    public final Object h(Object obj) {
        if (obj != null) {
            return ((lp00) obj).clone();
        }
        return null;
    }

    @Override // defpackage.uzd
    public final Object i(ViewGroup viewGroup, Object obj) {
        lp00 lp00Var = (lp00) obj;
        ArrayList arrayList = xp00.c;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut() && Build.VERSION.SDK_INT >= 34) {
            if (lp00Var.v()) {
                arrayList.add(viewGroup);
                lp00 lp00VarClone = lp00Var.clone();
                aq00 aq00Var = new aq00();
                aq00Var.P(lp00VarClone);
                xp00.e(aq00Var, viewGroup);
                viewGroup.setTag(R.id.transition_current_scene, null);
                xp00.d(aq00Var, viewGroup);
                viewGroup.invalidate();
                fp00 fp00Var = new fp00(aq00Var);
                aq00Var.A = fp00Var;
                aq00Var.a(fp00Var);
                return aq00Var.A;
            }
            k530.l("The Transition must support seeking.");
        }
        return null;
    }

    @Override // defpackage.uzd
    public final boolean l() {
        return true;
    }

    @Override // defpackage.uzd
    public final boolean m(Object obj) {
        boolean zV = ((lp00) obj).v();
        if (!zV) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zV;
    }

    @Override // defpackage.uzd
    public final Object n(Object obj, Object obj2, Object obj3) {
        lp00 lp00Var = (lp00) obj;
        lp00 lp00Var2 = (lp00) obj2;
        lp00 lp00Var3 = (lp00) obj3;
        if (lp00Var != null && lp00Var2 != null) {
            aq00 aq00Var = new aq00();
            aq00Var.P(lp00Var);
            aq00Var.P(lp00Var2);
            aq00Var.T(1);
            lp00Var = aq00Var;
        } else if (lp00Var == null) {
            lp00Var = lp00Var2 != null ? lp00Var2 : null;
        }
        if (lp00Var3 == null) {
            return lp00Var;
        }
        aq00 aq00Var2 = new aq00();
        if (lp00Var != null) {
            aq00Var2.P(lp00Var);
        }
        aq00Var2.P(lp00Var3);
        return aq00Var2;
    }

    @Override // defpackage.uzd
    public final Object o(Object obj, Object obj2) {
        aq00 aq00Var = new aq00();
        if (obj != null) {
            aq00Var.P((lp00) obj);
        }
        aq00Var.P((lp00) obj2);
        return aq00Var;
    }

    @Override // defpackage.uzd
    public final void p(Object obj, View view, ArrayList arrayList) {
        ((lp00) obj).a(new wzd(view, arrayList));
    }

    @Override // defpackage.uzd
    public final void q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((lp00) obj).a(new xzd(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // defpackage.uzd
    public final void r(Object obj, float f) {
        fp00 fp00Var = (fp00) obj;
        boolean z = fp00Var.b;
        if (z) {
            aq00 aq00Var = fp00Var.h;
            long j = aq00Var.z;
            long j2 = (long) (f * j);
            if (j2 == 0) {
                j2 = 1;
            }
            if (j2 == j) {
                j2 = j - 1;
            }
            if (fp00Var.e != null) {
                k530.f("setCurrentPlayTimeMillis() called after animation has been started");
                return;
            }
            long j3 = fp00Var.a;
            if (j2 == j3 || !z) {
                return;
            }
            if (!fp00Var.c) {
                if (j2 == 0 && j3 > 0) {
                    j2 = -1;
                } else if (j2 == j && j3 < j) {
                    j2 = j + 1;
                }
                if (j2 != j3) {
                    aq00Var.G(j2, j3);
                    fp00Var.a = j2;
                }
            }
            t040 t040Var = fp00Var.f;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            int i = (t040Var.d + 1) % 20;
            t040Var.d = i;
            ((long[]) t040Var.c)[i] = jCurrentAnimationTimeMillis;
            ((float[]) t040Var.e)[i] = j2;
        }
    }

    @Override // defpackage.uzd
    public final void s(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            uzd.j(rect, view);
            ((lp00) obj).I(new vzd(rect, (byte) 0));
        }
    }

    @Override // defpackage.uzd
    public final void t(Object obj, Rect rect) {
        ((lp00) obj).I(new vzd(rect, (byte) 1));
    }

    @Override // defpackage.uzd
    public final void u(Fragment fragment, Object obj, g74 g74Var, Runnable runnable) {
        v(obj, g74Var, null, runnable);
    }

    @Override // defpackage.uzd
    public final void v(Object obj, g74 g74Var, ig5 ig5Var, Runnable runnable) {
        lp00 lp00Var = (lp00) obj;
        v90 v90Var = new v90(ig5Var, lp00Var, runnable, (byte) 11);
        synchronized (g74Var) {
            while (g74Var.c) {
                try {
                    try {
                        g74Var.wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (g74Var.b != v90Var) {
                g74Var.b = v90Var;
                if (g74Var.a) {
                    v90Var.e();
                }
            }
        }
        lp00Var.a(new yzd(runnable));
    }

    @Override // defpackage.uzd
    public final void w(Object obj, View view, ArrayList arrayList) {
        aq00 aq00Var = (aq00) obj;
        ArrayList arrayList2 = aq00Var.g;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            uzd.f((View) arrayList.get(i), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(aq00Var, arrayList);
    }

    @Override // defpackage.uzd
    public final void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        aq00 aq00Var = (aq00) obj;
        if (aq00Var != null) {
            ArrayList arrayList3 = aq00Var.g;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            z(aq00Var, arrayList, arrayList2);
        }
    }

    @Override // defpackage.uzd
    public final Object y(Object obj) {
        if (obj == null) {
            return null;
        }
        aq00 aq00Var = new aq00();
        aq00Var.P((lp00) obj);
        return aq00Var;
    }

    public final void z(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        lp00 lp00Var = (lp00) obj;
        int i = 0;
        if (lp00Var instanceof aq00) {
            aq00 aq00Var = (aq00) lp00Var;
            int size = aq00Var.G.size();
            while (i < size) {
                z(aq00Var.Q(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (uzd.k(lp00Var.f)) {
            ArrayList arrayList3 = lp00Var.g;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    lp00Var.b((View) arrayList2.get(i));
                    i++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    lp00Var.D((View) arrayList.get(size3));
                }
            }
        }
    }
}
