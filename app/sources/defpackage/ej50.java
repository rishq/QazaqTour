package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.ads.internal.client.zze;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ej50 extends l540 implements ek40 {
    public static final /* synthetic */ int f = 0;
    public final sp40 b;
    public final JSONObject c;
    public final long d;
    public boolean e;

    public ej50(String str, ck40 ck40Var, sp40 sp40Var, long j) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
        JSONObject jSONObject = new JSONObject();
        this.c = jSONObject;
        this.e = false;
        this.b = sp40Var;
        this.d = j;
        try {
            jSONObject.put("adapter_version", ck40Var.d().toString());
            jSONObject.put("sdk_version", ck40Var.f().toString());
            jSONObject.put("name", str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
        }
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            String string = parcel.readString();
            m540.b(parcel);
            synchronized (this) {
                if (!this.e) {
                    if (string == null) {
                        synchronized (this) {
                            b4(2, "Adapter returned null signals");
                        }
                    } else {
                        try {
                            this.c.put("signals", string);
                            qa40 qa40Var = xa40.A1;
                            qb40 qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                JSONObject jSONObject = this.c;
                                g470.A.getClass();
                                jSONObject.put("latency", SystemClock.elapsedRealtime() - this.d);
                            }
                            if (((Boolean) qb40Var.c.a(xa40.z1)).booleanValue()) {
                                this.c.put("signal_error_code", 0);
                            }
                        } catch (JSONException unused) {
                        }
                        this.b.a(this.c);
                        this.e = true;
                    }
                }
            }
        } else if (i == 2) {
            String string2 = parcel.readString();
            m540.b(parcel);
            synchronized (this) {
                b4(2, string2);
            }
        } else {
            if (i != 3) {
                return false;
            }
            zze zzeVar = (zze) m540.a(parcel, zze.CREATOR);
            m540.b(parcel);
            synchronized (this) {
                b4(2, zzeVar.c);
            }
        }
        parcel2.writeNoException();
        return true;
    }

    public final synchronized void b4(int i, String str) {
        try {
            if (this.e) {
                return;
            }
            try {
                this.c.put("signal_error", str);
                qa40 qa40Var = xa40.A1;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    JSONObject jSONObject = this.c;
                    g470.A.getClass();
                    jSONObject.put("latency", SystemClock.elapsedRealtime() - this.d);
                }
                if (((Boolean) qb40Var.c.a(xa40.z1)).booleanValue()) {
                    this.c.put("signal_error_code", i);
                }
            } catch (JSONException unused) {
            }
            this.b.a(this.c);
            this.e = true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
