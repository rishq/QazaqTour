package defpackage;

import android.util.Log;
import androidx.work.impl.WorkDatabase;
import com.qazaqtour.qazaqtour.StartActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pq5 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pq5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Throwable th;
        FileInputStream fileInputStreamOpenFileInput;
        String strC;
        byte b = this.b;
        uq5 uq5VarA = null;
        boolean z = true;
        int i = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                at5 at5Var = (at5) obj;
                synchronized (at5Var) {
                    try {
                        try {
                            fileInputStreamOpenFileInput = at5Var.a.openFileInput(at5Var.b);
                            try {
                                int iAvailable = fileInputStreamOpenFileInput.available();
                                byte[] bArr = new byte[iAvailable];
                                fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                                uq5VarA = uq5.a(new JSONObject(new String(bArr, "UTF-8")));
                                fileInputStreamOpenFileInput.close();
                            } catch (FileNotFoundException | JSONException unused) {
                                if (fileInputStreamOpenFileInput != null) {
                                    fileInputStreamOpenFileInput.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileInputStreamOpenFileInput != null) {
                                    fileInputStreamOpenFileInput.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    } catch (FileNotFoundException | JSONException unused2) {
                        fileInputStreamOpenFileInput = null;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStreamOpenFileInput = null;
                    }
                }
                return uq5VarA;
            case 1:
                xp6 xp6Var = ((aq6) obj).h;
                xp6Var.getClass();
                ko40.f();
                k930 k930Var = xp6Var.c;
                lxc lxcVar = (lxc) k930Var.d;
                String str = (String) k930Var.c;
                if (new File((File) lxcVar.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((lxc) k930Var.d).c, str).delete();
                } else {
                    String strE = xp6Var.e();
                    if (strE == null || !xp6Var.j.d(strE)) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                hn8 hn8Var = (hn8) obj;
                synchronized (hn8Var) {
                    ((z6) hn8Var.a.get()).k(System.currentTimeMillis(), ((js8) hn8Var.c.get()).a());
                    break;
                }
                return null;
            case 3:
                WorkDatabase workDatabase = ((w9g) obj).a;
                Long lD = workDatabase.A().D("next_job_scheduler_id");
                int iLongValue = lD != null ? (int) lD.longValue() : 0;
                workDatabase.A().F(new ezq(Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1), "next_job_scheduler_id"));
                if (iLongValue < 0 || iLongValue > Integer.MAX_VALUE) {
                    workDatabase.A().F(new ezq(1L, "next_job_scheduler_id"));
                } else {
                    i = iLongValue;
                }
                return Integer.valueOf(i);
            case 4:
                j4d j4dVar = (j4d) ((un8) obj).c;
                j4dVar.getClass();
                fr5 fr5Var = j4dVar.a.g;
                Pattern pattern = fr5.f;
                Pattern pattern2 = fr5.e;
                rq5 rq5Var = fr5Var.c;
                String strC2 = fr5.c(rq5Var, "map_downloads_reconciliation");
                if (strC2 == null) {
                    strC = fr5.c(fr5Var.d, "map_downloads_reconciliation");
                    if (strC == null) {
                        fr5.d("map_downloads_reconciliation", "Boolean");
                        z = false;
                    } else if (!pattern2.matcher(strC).matches()) {
                        if (!pattern.matcher(strC).matches()) {
                            fr5.d("map_downloads_reconciliation", "Boolean");
                        }
                        z = false;
                    }
                } else if (pattern2.matcher(strC2).matches()) {
                    fr5Var.a("map_downloads_reconciliation", rq5Var.c());
                } else {
                    if (pattern.matcher(strC2).matches()) {
                        fr5Var.a("map_downloads_reconciliation", rq5Var.c());
                    } else {
                        strC = fr5.c(fr5Var.d, "map_downloads_reconciliation");
                        if (strC == null) {
                            fr5.d("map_downloads_reconciliation", "Boolean");
                        } else if (!pattern2.matcher(strC).matches()) {
                            if (!pattern.matcher(strC).matches()) {
                                fr5.d("map_downloads_reconciliation", "Boolean");
                            }
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                return ((czs) obj).b("firebase");
            case 6:
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    if (!((s0k) obj2).p()) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            default:
                int i2 = StartActivity.K1;
                return (ag10) ((StartActivity) obj).D.getValue();
        }
    }
}
