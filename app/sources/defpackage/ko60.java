package defpackage;

import com.google.android.gms.measurement.internal.zzo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ko60 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ zzo c;
    public /* synthetic */ zn60 d;

    public /* synthetic */ ko60(zn60 zn60Var, zzo zzoVar, byte b) {
        this.b = b;
        this.c = zzoVar;
        this.d = zn60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                zn60 zn60Var = this.d;
                zzo zzoVar = this.c;
                ax60 ax60Var = zn60Var.b;
                ax60Var.e0();
                ax60Var.X(zzoVar);
                break;
            case 1:
                ax60 ax60Var2 = this.d.b;
                ax60Var2.e0();
                zzo zzoVar2 = this.c;
                ax60Var2.m().S1();
                ax60Var2.f0();
                cn1.x(zzoVar2);
                String str = zzoVar2.b;
                cn1.u(str);
                if (ax60Var2.T().e2(null, se40.b1)) {
                    int i = 0;
                    if (ax60Var2.T().e2(null, se40.j0)) {
                        ax60Var2.g().getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int iZ1 = ax60Var2.T().Z1(null, se40.U);
                        ax60Var2.T();
                        long jLongValue = jCurrentTimeMillis - ((Long) se40.e.a(null)).longValue();
                        while (i < iZ1 && ax60Var2.C(jLongValue, null)) {
                            i++;
                        }
                    } else {
                        ax60Var2.T();
                        long jIntValue = ((Integer) se40.l.a(null)).intValue();
                        while (i < jIntValue && ax60Var2.C(0L, str)) {
                            i++;
                        }
                    }
                    if (ax60Var2.T().e2(null, se40.k0)) {
                        ax60Var2.G();
                    }
                    break;
                }
                break;
            default:
                ax60 ax60Var3 = this.d.b;
                ax60Var3.e0();
                zzo zzoVar3 = this.c;
                ax60Var3.m().S1();
                ax60Var3.f0();
                cn1.u(zzoVar3.b);
                ax60Var3.Y(zzoVar3);
                ax60Var3.X(zzoVar3);
                break;
        }
    }

    public /* synthetic */ ko60() {
        this.b = (byte) 0;
    }
}
