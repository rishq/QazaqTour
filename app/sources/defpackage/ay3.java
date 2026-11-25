package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ay3 {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;

    public ay3(byte b) {
        switch (b) {
            case 2:
                this.e = new Object();
                this.c = "";
                this.d = "";
                this.a = false;
                this.b = false;
                this.f = "";
                break;
            default:
                this.c = new LinkedHashMap();
                this.d = new LinkedHashMap();
                this.e = new LinkedHashMap();
                this.f = new x42();
                this.g = new x42();
                break;
        }
    }

    public static void e(Context context, String str, boolean z, boolean z2) {
        if (context instanceof Activity) {
            m170.l.post(new j540(context, str, z, z2));
        } else {
            zvz.V("Can not create dialog without Activity Context");
        }
    }

    public static final String j(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put("User-Agent", g470.A.c.x(context, str2));
        new qi40(context);
        ag40 ag40VarA = qi40.a(0, str, map, null);
        try {
            return (String) ag40VarA.b.get(((Integer) qb40.d.c.a(xa40.G4)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            zvz.U("Interrupted while retrieving a response from: ".concat(String.valueOf(str)), e);
            ag40VarA.cancel(true);
            return null;
        } catch (TimeoutException e2) {
            zvz.U("Timeout while retrieving a response from: ".concat(String.valueOf(str)), e2);
            ag40VarA.cancel(true);
            return null;
        } catch (Exception e3) {
            zvz.U("Error retrieving a response from: ".concat(String.valueOf(str)), e3);
            return null;
        }
    }

    public void a(Context context) {
        ec50 ec50Var;
        if (!((Boolean) qb40.d.c.a(xa40.R8)).booleanValue() || (ec50Var = (ec50) this.g) == null) {
            return;
        }
        ec50Var.d(new d440(this, context), dc50.zzd);
    }

    public void b(Context context, String str, String str2) {
        m170 m170Var = g470.A.c;
        m170.q(context, k(context, (String) qb40.d.c.a(xa40.C4), str, str2));
    }

    public void c(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = k(context, (String) qb40.d.c.a(xa40.F4), str3, str).buildUpon();
        builderBuildUpon.appendQueryParameter("debugData", str2);
        m170 m170Var = g470.A.c;
        new xn40(context, str, builderBuildUpon.build().toString(), null).B1();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:4:0x0003, B:6:0x0017, B:8:0x0028, B:11:0x002e, B:13:0x0034, B:16:0x0039, B:17:0x003d, B:19:0x0043, B:22:0x0049), top: B:26:0x0003 }] */
    public void d(boolean z) {
        synchronized (this.e) {
            try {
                this.b = z;
                if (((Boolean) qb40.d.c.a(xa40.R8)).booleanValue()) {
                    g470.A.g.d().r(z);
                    ec50 ec50Var = (ec50) this.g;
                    if (ec50Var != null) {
                        if (ec50Var.u) {
                            if (z) {
                                if (ec50Var.s) {
                                    ec50Var.n();
                                }
                            }
                        } else if (z) {
                            ec50Var.i();
                            if (ec50Var.s) {
                                ec50Var.n();
                            }
                        }
                        if (!ec50Var.g()) {
                            ec50Var.m();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(Context context, String str, String str2) {
        qa40 qa40Var = xa40.E4;
        qb40 qb40Var = qb40.d;
        String strJ = j(context, k(context, (String) qb40Var.c.a(qa40Var), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strJ)) {
            zvz.R("Not linked for debug signals.");
            return false;
        }
        try {
            boolean zEquals = "1".equals(new JSONObject(strJ.trim()).optString("debug_mode"));
            d(zEquals);
            if (((Boolean) qb40Var.c.a(xa40.R8)).booleanValue()) {
                mp60 mp60VarD = g470.A.g.d();
                if (true != zEquals) {
                    str = "";
                }
                mp60VarD.q(str);
            }
            return zEquals;
        } catch (JSONException e) {
            zvz.X("Fail to get debug mode response json.", e);
            return false;
        }
    }

    public boolean g() {
        boolean z;
        synchronized (this.e) {
            z = this.b;
        }
        return z;
    }

    public boolean h() {
        boolean z;
        synchronized (this.e) {
            z = this.a;
        }
        return z;
    }

    public boolean i(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || !h()) {
            return false;
        }
        zvz.R("Sending troubleshooting signals to the server.");
        c(context, str, str2, str3);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006d A[Catch: all -> 0x0034, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0015, B:7:0x001b, B:12:0x003d, B:14:0x0045, B:16:0x0056, B:19:0x0068, B:11:0x0036, B:20:0x006d, B:21:0x0071), top: B:26:0x000b, inners: #1, #2 }] */
    public Uri k(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        synchronized (this.e) {
            if (TextUtils.isEmpty((String) this.c)) {
                m170 m170Var = g470.A.c;
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput("debug_signals_id.txt");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    kf60.x(fileInputStreamOpenFileInput, byteArrayOutputStream, true);
                    str5 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (IOException unused) {
                    zvz.R("Error reading from internal storage.");
                    str5 = "";
                }
                this.c = str5;
                if (TextUtils.isEmpty(str5)) {
                    m170 m170Var2 = g470.A.c;
                    String string = UUID.randomUUID().toString();
                    this.c = string;
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        fileOutputStreamOpenFileOutput.write(string.getBytes("UTF-8"));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e) {
                        zvz.U("Error writing to file in internal storage.", e);
                    }
                    str4 = (String) this.c;
                } else {
                    str4 = (String) this.c;
                }
            } else {
                str4 = (String) this.c;
            }
            throw th;
        }
        builderBuildUpon.appendQueryParameter("linkedDeviceId", str4);
        builderBuildUpon.appendQueryParameter("adSlotPath", str2);
        builderBuildUpon.appendQueryParameter("afmaVersion", str3);
        return builderBuildUpon.build();
    }

    public ay3(ky3 ky3Var, dmv dmvVar) {
        this.a = false;
        this.b = false;
        this.e = new Object();
        this.f = new c04((byte) 0);
        this.c = ky3Var;
        this.d = dmvVar;
    }
}
