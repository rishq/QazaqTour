package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.internal.ads.zzfnh;
import io.ktor.sse.ServerSentEventKt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class rv50 {
    public static zao a(Context context) {
        zao o3rVar;
        zao o3rVar2 = u0.b;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            try {
                File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                o3rVar = file.exists() ? new o3r(file) : o3rVar2;
            } catch (RuntimeException e) {
                Log.e("HermeticFileOverrides", "no data dir", e);
            }
            if (o3rVar.b()) {
                o3rVar2 = new o3r(c(context, (File) o3rVar.a()));
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return o3rVar2;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public static zzfnh b(Context context, int i, String str, String str2, rc2 rc2Var) {
        zzfnh zzfnhVar;
        ov50 ov50Var = new ov50(context, i, str, str2, rc2Var);
        try {
            zzfnhVar = (zzfnh) ov50Var.e.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            ov50Var.b(2009, ov50Var.h, e);
            zzfnhVar = null;
        }
        ov50Var.b(3004, ov50Var.h, null);
        if (zzfnhVar != null) {
            if (zzfnhVar.d == 7) {
                rc2.f = (byte) 3;
            } else {
                rc2.f = (byte) 2;
            }
        }
        return zzfnhVar == null ? new zzfnh() : zzfnhVar;
    }

    public static oi60 c(Context context, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                obw obwVar = new obw(0);
                HashMap map = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        Log.w("HermeticFileOverrides", "Parsed " + String.valueOf(file) + " for Android package " + context.getPackageName());
                        oi60 oi60Var = new oi60(obwVar);
                        bufferedReader.close();
                        return oi60Var;
                    }
                    String[] strArrSplit = line.split(ServerSentEventKt.SPACE, 3);
                    if (strArrSplit.length != 3) {
                        Log.e("HermeticFileOverrides", "Invalid: " + line);
                    } else {
                        String str = new String(strArrSplit[0]);
                        String strDecode = Uri.decode(new String(strArrSplit[1]));
                        String strDecode2 = (String) map.get(strArrSplit[2]);
                        if (strDecode2 == null) {
                            String str2 = new String(strArrSplit[2]);
                            strDecode2 = Uri.decode(str2);
                            if (strDecode2.length() < 1024 || strDecode2 == str2) {
                                map.put(str2, strDecode2);
                            }
                        }
                        obw obwVar2 = (obw) obwVar.get(str);
                        if (obwVar2 == null) {
                            obwVar2 = new obw(0);
                            obwVar.put(str, obwVar2);
                        }
                        obwVar2.put(strDecode, strDecode2);
                    }
                    i1f.q(e);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            i1f.q(e);
            return null;
        }
    }
}
