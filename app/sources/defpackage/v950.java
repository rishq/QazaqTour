package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v950 implements k250, q150, a150, g150, pq30, w250 {
    public final i840 b;
    public boolean c = false;

    public v950(i840 i840Var, no50 no50Var) {
        this.b = i840Var;
        i840Var.b(2);
        if (no50Var != null) {
            i840Var.b(1101);
        }
    }

    @Override // defpackage.w250
    public final void C0(boolean z) {
        this.b.b(true != z ? 1108 : 1107);
    }

    @Override // defpackage.q150
    public final void D0() {
        this.b.b(3);
    }

    @Override // defpackage.w250
    public final void J0(boolean z) {
        this.b.b(true != z ? 1106 : 1105);
    }

    @Override // defpackage.g150
    public final synchronized void L() {
        this.b.b(6);
    }

    @Override // defpackage.w250
    public final void M0(q940 q940Var) {
        i840 i840Var = this.b;
        synchronized (i840Var) {
            if (i840Var.c) {
                try {
                    i840Var.b.f(q940Var);
                } catch (NullPointerException e) {
                    g470.A.g.h("AdMobClearcutLogger.modify", e);
                }
            }
        }
        this.b.b(1103);
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
        this.b.a(new d250(zp50Var));
    }

    @Override // defpackage.a150
    public final void b1(zze zzeVar) {
        int i = zzeVar.b;
        i840 i840Var = this.b;
        switch (i) {
            case 1:
                i840Var.b(101);
                break;
            case 2:
                i840Var.b(102);
                break;
            case 3:
                i840Var.b(5);
                break;
            case 4:
                i840Var.b(103);
                break;
            case 5:
                i840Var.b(SyslogConstants.LOG_AUDIT);
                break;
            case 6:
                i840Var.b(105);
                break;
            case 7:
                i840Var.b(106);
                break;
            default:
                i840Var.b(4);
                break;
        }
    }

    @Override // defpackage.w250
    public final void e0(q940 q940Var) {
        i840 i840Var = this.b;
        synchronized (i840Var) {
            if (i840Var.c) {
                try {
                    i840Var.b.f(q940Var);
                } catch (NullPointerException e) {
                    g470.A.g.h("AdMobClearcutLogger.modify", e);
                }
            }
        }
        this.b.b(1102);
    }

    @Override // defpackage.pq30
    public final synchronized void f0() {
        boolean z = this.c;
        i840 i840Var = this.b;
        if (z) {
            i840Var.b(8);
        } else {
            i840Var.b(7);
            this.c = true;
        }
    }

    @Override // defpackage.w250
    public final void h() {
        this.b.b(1109);
    }

    @Override // defpackage.w250
    public final void z0(q940 q940Var) {
        i840 i840Var = this.b;
        synchronized (i840Var) {
            if (i840Var.c) {
                try {
                    i840Var.b.f(q940Var);
                } catch (NullPointerException e) {
                    g470.A.g.h("AdMobClearcutLogger.modify", e);
                }
            }
        }
        this.b.b(1104);
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
    }
}
