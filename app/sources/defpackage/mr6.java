package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mr6 {
    public static final Charset d = Charset.forName("UTF-8");
    public final Context a;
    public final mll b;
    public final lxc c;

    public mr6(Context context, mll mllVar, lxc lxcVar) {
        this.a = context;
        this.b = mllVar;
        this.c = lxcVar;
    }

    public static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                    try {
                        gZIPOutputStream.write(byteArray);
                        gZIPOutputStream.finish();
                        String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream2.toByteArray());
                        gZIPOutputStream.close();
                        byteArrayOutputStream2.close();
                        return strEncodeToString;
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static File c(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    public static void g(lxc lxcVar, String str, String str2, String str3) throws Throwable {
        File file = new File(lxcVar.m(str), str3);
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), d));
            try {
                bufferedWriter2.write(str2);
                p45.t(bufferedWriter2, "Failed to close " + file);
            } catch (IOException unused) {
                bufferedWriter = bufferedWriter2;
                p45.t(bufferedWriter, "Failed to close " + file);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                p45.t(bufferedWriter, "Failed to close " + file);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final trv b(String str) {
        lxc lxcVar = this.c;
        File fileM = lxcVar.m(str);
        File file = new File(fileM, "pending");
        String str2 = "Minidump directory: " + file.getAbsolutePath();
        jr2 jr2VarA = null;
        String strA = null;
        jr2VarA = null;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        File fileC = c(file, ".dmp");
        String strConcat = "Minidump file ".concat((fileC == null || !fileC.exists()) ? "does not exist" : "exists");
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strConcat, null);
        }
        trv trvVar = new trv();
        if (fileM.exists() && file.exists()) {
            File fileC2 = c(file, ".dmp");
            if (Build.VERSION.SDK_INT >= 31) {
                List historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService(ggz.ACTIVITY)).getHistoricalProcessExitReasons(null, 0, 0);
                long jLastModified = lxcVar.n(str, "start-time").lastModified();
                ArrayList arrayList = new ArrayList();
                Iterator it = historicalProcessExitReasons.iterator();
                while (it.hasNext()) {
                    ApplicationExitInfo applicationExitInfoC = rbc.c(it.next());
                    if (applicationExitInfoC.getReason() == 5 && applicationExitInfoC.getTimestamp() >= jLastModified) {
                        arrayList.add(applicationExitInfoC);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ApplicationExitInfo applicationExitInfoC2 = rbc.c(arrayList.get(0));
                    ir2 ir2Var = new ir2();
                    ir2Var.c(applicationExitInfoC2.getImportance());
                    ir2Var.e(applicationExitInfoC2.getProcessName());
                    ir2Var.g(applicationExitInfoC2.getReason());
                    ir2Var.i(applicationExitInfoC2.getTimestamp());
                    ir2Var.d(applicationExitInfoC2.getPid());
                    ir2Var.f(applicationExitInfoC2.getPss());
                    ir2Var.h(applicationExitInfoC2.getRss());
                    try {
                        strA = a(applicationExitInfoC2.getTraceInputStream());
                    } catch (IOException unused) {
                        Log.w("FirebaseCrashlytics", "Failed to get input stream from ApplicationExitInfo", null);
                    }
                    ir2Var.j(strA);
                    jr2VarA = ir2Var.a();
                }
            }
            trvVar.a = new k930(fileC2, jr2VarA, (byte) 19);
            trvVar.b = c(fileM, ".device_info");
            trvVar.c = new File(fileM, "session.json");
            trvVar.d = new File(fileM, "app.json");
            trvVar.e = new File(fileM, "device.json");
            trvVar.f = new File(fileM, "os.json");
        }
        trv trvVar2 = new trv();
        trvVar2.a = trvVar.a;
        trvVar2.b = trvVar.b;
        trvVar2.c = trvVar.c;
        trvVar2.d = trvVar.d;
        trvVar2.e = trvVar.e;
        trvVar2.f = trvVar.f;
        return trvVar2;
    }

    public final void d(long j, String str) throws Throwable {
        HashMap map = new HashMap();
        map.put("session_id", str);
        map.put("generator", "Crashlytics Android SDK/19.2.1");
        map.put("started_at_seconds", Long.valueOf(j));
        g(this.c, str, new JSONObject(map).toString(), "session.json");
    }

    public final void e(String str, bv2 bv2Var) throws Throwable {
        String str2 = bv2Var.a;
        String str3 = bv2Var.b;
        String str4 = bv2Var.c;
        String str5 = bv2Var.d;
        int i = bv2Var.e;
        z930 z930Var = bv2Var.f;
        String str6 = (String) z930Var.o().c;
        String str7 = (String) z930Var.o().d;
        HashMap map = new HashMap();
        map.put("app_identifier", str2);
        map.put("version_code", str3);
        map.put("version_name", str4);
        map.put("install_uuid", str5);
        map.put("delivery_mechanism", Integer.valueOf(i));
        if (str6 == null) {
            str6 = "";
        }
        map.put("development_platform", str6);
        if (str7 == null) {
            str7 = "";
        }
        map.put("development_platform_version", str7);
        g(this.c, str, new JSONObject(map).toString(), "app.json");
    }

    public final void f(String str, cv2 cv2Var) throws Throwable {
        int i = cv2Var.a;
        String str2 = Build.MODEL;
        int i2 = cv2Var.b;
        long j = cv2Var.c;
        long j2 = cv2Var.d;
        boolean z = cv2Var.e;
        int i3 = cv2Var.f;
        String str3 = Build.MANUFACTURER;
        String str4 = Build.PRODUCT;
        HashMap map = new HashMap();
        map.put("arch", Integer.valueOf(i));
        map.put("build_model", str2);
        map.put("available_processors", Integer.valueOf(i2));
        map.put("total_ram", Long.valueOf(j));
        map.put("disk_space", Long.valueOf(j2));
        map.put("is_emulator", Boolean.valueOf(z));
        map.put("state", Integer.valueOf(i3));
        map.put("build_manufacturer", str3);
        map.put("build_product", str4);
        g(this.c, str, new JSONObject(map).toString(), "device.json");
    }

    public final void h(String str, dv2 dv2Var) throws Throwable {
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.VERSION.CODENAME;
        boolean z = dv2Var.a;
        HashMap map = new HashMap();
        map.put("version", str2);
        map.put("build_version", str3);
        map.put("is_rooted", Boolean.valueOf(z));
        g(this.c, str, new JSONObject(map).toString(), "os.json");
    }
}
