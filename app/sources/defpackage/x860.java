package defpackage;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x860 implements thy, c660 {
    public static final x860 d;
    public static final x860 e;
    public static final x860 f;
    public final /* synthetic */ byte b;
    public final String c;

    static {
        byte b = 0;
        boolean z = false;
        d = new x860(b, "TINK", z);
        e = new x860(b, "CRUNCHY", z);
        f = new x860(b, "NO_PREFIX", z);
    }

    public x860(String str, byte b) {
        this.b = b;
        switch (b) {
            case 4:
                this.c = fbu.e(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat(str);
                break;
            case 5:
            default:
                this.c = new JSONObject(str).optString("countryCode");
                break;
            case 6:
                this.c = fbu.e(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat(str);
                break;
        }
    }

    public static String f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e2) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e2);
                str2 = u.j(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return d6e.B(str, " : ", str2);
    }

    public static String g(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e2) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e2);
                str2 = u.j(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return d6e.B(str, " : ", str2);
    }

    @Override // defpackage.thy
    public String G() {
        return thy.H(this.c);
    }

    public void a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", g(this.c, str, objArr));
        }
    }

    public void b(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", g(this.c, str, objArr), remoteException);
        }
    }

    public void d(String str, Object... objArr) {
        byte b = this.b;
        String str2 = this.c;
        switch (b) {
            case 4:
                if (Log.isLoggable("PlayCore", 4)) {
                    Log.i("PlayCore", f(str2, str, objArr));
                }
                break;
            default:
                if (Log.isLoggable("PlayCore", 4)) {
                    Log.i("PlayCore", g(str2, str, objArr));
                }
                break;
        }
    }

    public void e(String str, Object... objArr) {
        byte b = this.b;
        String str2 = this.c;
        switch (b) {
            case 4:
                if (Log.isLoggable("PlayCore", 5)) {
                    Log.w("PlayCore", f(str2, str, objArr));
                }
                break;
            default:
                if (Log.isLoggable("PlayCore", 5)) {
                    Log.w("PlayCore", g(str2, str, objArr));
                }
                break;
        }
    }

    @Override // defpackage.thy
    public String getName() {
        return "TrailCardTitle";
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        g470.A.g.g(this.c, th);
    }

    public String toString() {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
            case 5:
                return str;
            default:
                return super.toString();
        }
    }

    @Override // defpackage.c660
    public void c(Object obj) {
    }

    public /* synthetic */ x860(byte b, String str, boolean z) {
        this.b = b;
        this.c = str;
    }

    public x860(s550 s550Var) {
        String strC;
        this.b = (byte) 5;
        try {
            strC = s550Var.c();
        } catch (RemoteException e2) {
            zvz.U("", e2);
            strC = null;
        }
        this.c = strC;
    }
}
