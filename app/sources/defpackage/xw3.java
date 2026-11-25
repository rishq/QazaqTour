package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xw3 implements Runnable {
    public final /* synthetic */ byte b;
    public final int c;
    public final Object d;

    public /* synthetic */ xw3(gr60 gr60Var, int i, boolean z) {
        this.b = (byte) 9;
        this.d = gr60Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m240 m240VarB;
        switch (this.b) {
            case 0:
                swf swfVar = (swf) this.d;
                int i = this.c;
                isg isgVar = (isg) swfVar.c;
                if (isgVar != null) {
                    isgVar.Q(i);
                }
                break;
            case 1:
                ((MaterialCalendar) this.d).j.p0(this.c);
                break;
            case 2:
                ((SystemForegroundService) this.d).f.cancel(this.c);
                break;
            case 3:
                ((RecyclerView) this.d).p0(this.c);
                break;
            case 4:
                ((hn30) this.d).b(this.c);
                break;
            case 5:
                int i2 = this.c;
                k440 k440Var = (k440) this.d;
                if (i2 > 0) {
                    try {
                        Thread.sleep(i2 * 1000);
                        break;
                    } catch (InterruptedException unused) {
                    }
                }
                try {
                    PackageInfo packageInfo = k440Var.a.getPackageManager().getPackageInfo(k440Var.a.getPackageName(), 0);
                    Context context = k440Var.a;
                    m240VarB = nv50.b(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
                } catch (Throwable unused2) {
                    m240VarB = null;
                }
                ((k440) this.d).h = m240VarB;
                if (this.c < 4) {
                    if (m240VarB == null || !m240VarB.f0() || m240VarB.r0().equals("0000000000000000000000000000000000000000000000000000000000000000") || !m240VarB.g0() || !m240VarB.q0().D() || m240VarB.q0().z() == -2) {
                        k440 k440Var2 = (k440) this.d;
                        int i3 = this.c + 1;
                        if (k440Var2.l) {
                            Future<?> futureSubmit = k440Var2.b.submit(new xw3((Object) k440Var2, i3, (byte) 5));
                            if (i3 == 0) {
                                k440Var2.i = futureSubmit;
                            }
                            break;
                        }
                    }
                }
                break;
            case 6:
                gb40 gb40Var = (gb40) this.d;
                int i4 = this.c;
                pa50 pa50Var = gb40Var.e;
                if (pa50Var != null) {
                    f000 f000VarA = pa50Var.a();
                    f000VarA.B("action", "cct_nav");
                    f000VarA.B("cct_navs", String.valueOf(i4));
                    f000VarA.Q();
                }
                break;
            case 7:
                eq40 eq40Var = (eq40) this.d;
                int i5 = this.c;
                iq40 iq40Var = eq40Var.q;
                if (iq40Var != null) {
                    iq40Var.onWindowVisibilityChanged(i5);
                }
                break;
            case 8:
                vr40 vr40Var = (vr40) this.d;
                int i6 = this.c;
                iq40 iq40Var2 = vr40Var.g;
                if (iq40Var2 != null) {
                    iq40Var2.onWindowVisibilityChanged(i6);
                }
                break;
            default:
                gr60 gr60Var = (gr60) this.d;
                byte b = ((gm60) gr60Var.b[this.c].e).c;
                ow60 ow60Var = gr60Var.u;
                ow60Var.i(ow60Var.l(), 1033, new l060((byte) 10));
                break;
        }
    }

    public /* synthetic */ xw3(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    public xw3(int i, km20 km20Var) {
        this.b = (byte) 3;
        this.c = i;
        this.d = km20Var;
    }
}
