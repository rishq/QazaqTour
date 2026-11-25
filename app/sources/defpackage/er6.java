package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class er6 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final x9g b;
    public final dr5 c;
    public final k930 d;
    public final dr5 e;

    static {
        HashMap map = new HashMap();
        f = map;
        rr4.z(5, map, "armeabi", 6, "armeabi-v7a");
        rr4.z(9, map, "arm64-v8a", 0, "x86");
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/19.2.1";
    }

    public er6(Context context, x9g x9gVar, dr5 dr5Var, k930 k930Var, dr5 dr5Var2) {
        this.a = context;
        this.b = x9gVar;
        this.c = dr5Var;
        this.d = k930Var;
        this.e = dr5Var2;
    }

    public static bs2 c(q3y q3yVar, int i) {
        String str = (String) q3yVar.c;
        String str2 = (String) q3yVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) q3yVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        q3y q3yVar2 = (q3y) q3yVar.e;
        if (i >= 8) {
            q3y q3yVar3 = q3yVar2;
            while (q3yVar3 != null) {
                q3yVar3 = (q3y) q3yVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List listD = d(stackTraceElementArr, 4);
        if (listD == null) {
            k530.j("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        bs2 bs2VarC = (q3yVar2 == null || i3 != 0) ? null : c(q3yVar2, i + 1);
        if (b == 1) {
            return new bs2(str, str2, listD, bs2VarC, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            es2 es2Var = new es2();
            es2Var.e = i;
            es2Var.f = (byte) (es2Var.f | 4);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            es2Var.a = jMax;
            byte b = (byte) (es2Var.f | 1);
            es2Var.b = str;
            es2Var.c = fileName;
            es2Var.d = lineNumber;
            es2Var.f = (byte) (b | 2);
            arrayList.add(es2Var.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static cs2 e() {
        return new cs2("0", "0", 0L);
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        dr5 dr5Var = this.c;
        String str = (String) dr5Var.e;
        if (str == null) {
            k530.j("Null name");
            return null;
        }
        String str2 = (String) dr5Var.b;
        if (b == 3) {
            return Collections.singletonList(new as2(0L, 0L, str, str2));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    public final js2 b(int i) {
        boolean z;
        Float fValueOf;
        int i2;
        long j;
        Context context = this.a;
        boolean z2 = false;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                z = intExtra != -1 && (intExtra == 2 || intExtra == 5);
                try {
                    int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                    int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                    if (intExtra2 != -1 && intExtra3 != -1) {
                        fValueOf = Float.valueOf(intExtra2 / intExtra3);
                    }
                } catch (IllegalStateException e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
                }
                Double dValueOf = fValueOf != null ? Double.valueOf(fValueOf.doubleValue()) : null;
                if (z || fValueOf == null) {
                    i2 = 1;
                } else {
                    i2 = ((double) fValueOf.floatValue()) < 0.99d ? 2 : 3;
                }
                if (!p45.S() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long jS = p45.s(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService(ggz.ACTIVITY)).getMemoryInfo(memoryInfo);
                j = jS - memoryInfo.availMem;
                if (j <= 0) {
                    j = 0;
                }
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                long blockSize = statFs.getBlockSize();
                long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
                is2 is2Var = new is2();
                is2Var.a = dValueOf;
                is2Var.b = i2;
                byte b = (byte) (is2Var.g | 1);
                is2Var.c = z2;
                is2Var.d = i;
                is2Var.e = j;
                is2Var.f = blockCount;
                is2Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return is2Var.a();
            }
            z = false;
        } catch (IllegalStateException e2) {
            e = e2;
            z = false;
        }
        fValueOf = null;
        if (fValueOf != null) {
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = 1;
        }
        if (!p45.S()) {
            z2 = true;
        }
        long jS2 = p45.s(context);
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(ggz.ACTIVITY)).getMemoryInfo(memoryInfo2);
        j = jS2 - memoryInfo2.availMem;
        if (j <= 0) {
            j = 0;
        }
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize2 = statFs2.getBlockSize();
        long blockCount2 = (((long) statFs2.getBlockCount()) * blockSize2) - (blockSize2 * ((long) statFs2.getAvailableBlocks()));
        is2 is2Var2 = new is2();
        is2Var2.a = dValueOf;
        is2Var2.b = i2;
        byte b2 = (byte) (is2Var2.g | 1);
        is2Var2.c = z2;
        is2Var2.d = i;
        is2Var2.e = j;
        is2Var2.f = blockCount2;
        is2Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
        return is2Var2.a();
    }
}
