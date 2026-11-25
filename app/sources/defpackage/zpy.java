package defpackage;

import android.os.Build;
import android.os.PowerManager;
import android.os.Trace;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zpy extends e98 {
    public final vy2 i;
    public final qw j;
    public sfy k;

    public zpy(qtg qtgVar) {
        super(qtgVar, new t040(new ekx((byte) 27)), "thermal_state_data_source");
        this.i = qtgVar.n.a(da30.f);
        this.j = new qw(qtgVar, (byte) 22);
    }

    public static final void g(final zpy zpyVar) {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-thermal-service-registration");
        }
        try {
            PowerManager powerManager = (PowerManager) zpyVar.j.invoke();
            if (powerManager != null) {
                powerManager.addThermalStatusListener(new k2b(zpyVar, (byte) 1), new PowerManager.OnThermalStatusChangedListener() { // from class: ypy
                    @Override // android.os.PowerManager.OnThermalStatusChangedListener
                    public final void onThermalStatusChanged(int i) {
                        zpy zpyVar2 = this.a;
                        Integer numValueOf = Integer.valueOf(i);
                        long jD = zpyVar2.d.d();
                        sfy sfyVar = zpyVar2.k;
                        if (sfyVar != null) {
                            baj.e0(sfyVar, Long.valueOf(jD), 2);
                        }
                        hvo.r(zpyVar2, null, new x32((Object) zpyVar2, (Object) numValueOf, jD, (byte) 19), 3);
                    }
                });
            }
            Unit unit = Unit.a;
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    @Override // defpackage.e98
    public final void f() {
        this.i.a.submit(new ovx(this, (byte) 5)).getClass();
    }
}
