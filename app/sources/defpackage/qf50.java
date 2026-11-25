package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.playcore_age_signals.zzp;
import com.google.android.play.agesignals.AgeSignalsException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qf50 extends mf50 {
    public final /* synthetic */ byte c = 1;
    public final /* synthetic */ hey d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf50(mx60 mx60Var, hey heyVar, hey heyVar2, qf50 qf50Var) {
        super(heyVar);
        this.d = heyVar2;
        this.e = qf50Var;
        Objects.requireNonNull(mx60Var);
        this.f = mx60Var;
    }

    @Override // defpackage.mf50
    public void a(Exception exc) {
        switch (this.c) {
            case 0:
                if (!(exc instanceof zzp)) {
                    super.a(exc);
                } else {
                    super.a(new AgeSignalsException(-5));
                }
                break;
            default:
                super.a(exc);
                break;
        }
    }

    @Override // defpackage.mf50
    public final void b() {
        switch (this.c) {
            case 0:
                hey heyVar = this.d;
                try {
                    q560 q560Var = (q560) this.f;
                    c6g c6gVar = q560Var.b.m;
                    String packageName = q560Var.a.getPackageName();
                    Bundle bundle = new Bundle();
                    bundle.putInt("playcore.version.code", 3);
                    op50 op50Var = new op50(q560Var, heyVar);
                    a6g a6gVar = (a6g) c6gVar;
                    a6gVar.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.play.agesignals.protocol.IAgeSignalsService");
                    parcelObtain.writeString(packageName);
                    int i = uq40.a;
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(op50Var);
                    try {
                        a6gVar.b.transact(1, parcelObtain, null, 1);
                        return;
                    } finally {
                        parcelObtain.recycle();
                    }
                } catch (RemoteException e) {
                    fb20 fb20Var = (fb20) this.e;
                    x860 x860Var = q560.c;
                    Object[] objArr = {fb20Var};
                    x860Var.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", x860.f(x860Var.c, "checkAgeSignals(%s)", objArr), e);
                    }
                    heyVar.c(new AgeSignalsException(-100));
                    return;
                }
            default:
                mx60 mx60Var = (mx60) this.f;
                synchronized (mx60Var.f) {
                    try {
                        hey heyVar2 = this.d;
                        mx60Var.e.add(heyVar2);
                        heyVar2.a.addOnCompleteListener(new ne20(mx60Var, heyVar2, (byte) 25));
                        if (mx60Var.k.getAndIncrement() > 0) {
                            mx60Var.b.d("Already connected to the service.", new Object[0]);
                        }
                        mx60.b(mx60Var, (qf50) this.e);
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf50(q560 q560Var, hey heyVar, hey heyVar2, fb20 fb20Var) {
        super(heyVar);
        this.d = heyVar2;
        this.e = fb20Var;
        this.f = q560Var;
    }
}
