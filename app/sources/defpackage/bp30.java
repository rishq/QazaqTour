package defpackage;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bp30 extends q7i implements DialogInterface.OnCancelListener {
    public volatile boolean c;
    public final AtomicReference d;
    public final ap30 e;
    public final GoogleApiAvailability f;

    public bp30(g8i g8iVar, GoogleApiAvailability googleApiAvailability) {
        super(g8iVar);
        this.d = new AtomicReference(null);
        this.e = new ap30(Looper.getMainLooper(), (byte) 0);
        this.f = googleApiAvailability;
    }

    @Override // defpackage.q7i
    public final void c(int i, int i2, Intent intent) {
        AtomicReference atomicReference = this.d;
        yo30 yo30Var = (yo30) atomicReference.get();
        if (i != 1) {
            if (i == 2) {
                int iIsGooglePlayServicesAvailable = this.f.isGooglePlayServicesAvailable(a());
                if (iIsGooglePlayServicesAvailable == 0) {
                    atomicReference.set(null);
                    k();
                    return;
                } else {
                    if (yo30Var == null) {
                        return;
                    }
                    if (yo30Var.b().c == 18 && iIsGooglePlayServicesAvailable == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            atomicReference.set(null);
            k();
            return;
        } else if (i2 == 0) {
            if (yo30Var != null) {
                ConnectionResult connectionResult = new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, yo30Var.b().toString());
                int iA = yo30Var.a();
                atomicReference.set(null);
                j(connectionResult, iA);
                return;
            }
            return;
        }
        if (yo30Var != null) {
            ConnectionResult connectionResultB = yo30Var.b();
            int iA2 = yo30Var.a();
            atomicReference.set(null);
            j(connectionResultB, iA2);
        }
    }

    @Override // defpackage.q7i
    public final void d(Bundle bundle) {
        if (bundle != null) {
            this.d.set(bundle.getBoolean("resolving_error", false) ? new yo30(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // defpackage.q7i
    public final void g(Bundle bundle) {
        yo30 yo30Var = (yo30) this.d.get();
        if (yo30Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", yo30Var.a());
        bundle.putInt("failed_status", yo30Var.b().c);
        bundle.putParcelable("failed_resolution", yo30Var.b().d);
    }

    @Override // defpackage.q7i
    public void h() {
        this.c = true;
    }

    @Override // defpackage.q7i
    public void i() {
        this.c = false;
    }

    public abstract void j(ConnectionResult connectionResult, int i);

    public abstract void k();

    public final void l(ConnectionResult connectionResult, int i) {
        yo30 yo30Var = new yo30(connectionResult, i);
        if (n830.m(this.d, yo30Var)) {
            this.e.post(new a6e(this, yo30Var, false, (byte) 15));
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ConnectionResult connectionResult = new ConnectionResult(13, null, null);
        AtomicReference atomicReference = this.d;
        yo30 yo30Var = (yo30) atomicReference.get();
        int iA = yo30Var == null ? -1 : yo30Var.a();
        atomicReference.set(null);
        j(connectionResult, iA);
    }
}
