package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.a;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import dalvik.system.DelegateLastClassLoader;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nx9 {
    public static Boolean e = null;
    public static String f = null;
    public static boolean g = false;
    public static int h = -1;
    public static Boolean i;
    public static bz60 m;
    public static j070 n;
    public final Context a;
    public static final ThreadLocal j = new ThreadLocal();
    public static final y91 k = new y91(7);
    public static final qyx l = new qyx(8);
    public static final dwx b = new dwx();
    public static final s7x c = new s7x();
    public static final zgx d = new zgx(10);

    public nx9(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (al6.o0(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + str.length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(str.length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022c A[Catch: all -> 0x0215, DynamiteModule$LoadingException -> 0x0218, RemoteException -> 0x021b, TryCatch #10 {RemoteException -> 0x021b, DynamiteModule$LoadingException -> 0x0218, all -> 0x0215, blocks: (B:89:0x0206, B:102:0x024d, B:104:0x0253, B:105:0x025c, B:106:0x0263, B:96:0x021e, B:97:0x0227, B:100:0x022c, B:101:0x023d, B:107:0x0264, B:108:0x026d, B:109:0x026e, B:110:0x0277, B:118:0x0288), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x023d A[Catch: all -> 0x0215, DynamiteModule$LoadingException -> 0x0218, RemoteException -> 0x021b, TryCatch #10 {RemoteException -> 0x021b, DynamiteModule$LoadingException -> 0x0218, all -> 0x0215, blocks: (B:89:0x0206, B:102:0x024d, B:104:0x0253, B:105:0x025c, B:106:0x0263, B:96:0x021e, B:97:0x0227, B:100:0x022c, B:101:0x023d, B:107:0x0264, B:108:0x026d, B:109:0x026e, B:110:0x0277, B:118:0x0288), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0253 A[Catch: all -> 0x0215, DynamiteModule$LoadingException -> 0x0218, RemoteException -> 0x021b, TryCatch #10 {RemoteException -> 0x021b, DynamiteModule$LoadingException -> 0x0218, all -> 0x0215, blocks: (B:89:0x0206, B:102:0x024d, B:104:0x0253, B:105:0x025c, B:106:0x0263, B:96:0x021e, B:97:0x0227, B:100:0x022c, B:101:0x023d, B:107:0x0264, B:108:0x026d, B:109:0x026e, B:110:0x0277, B:118:0x0288), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x025c A[Catch: all -> 0x0215, DynamiteModule$LoadingException -> 0x0218, RemoteException -> 0x021b, TryCatch #10 {RemoteException -> 0x021b, DynamiteModule$LoadingException -> 0x0218, all -> 0x0215, blocks: (B:89:0x0206, B:102:0x024d, B:104:0x0253, B:105:0x025c, B:106:0x0263, B:96:0x021e, B:97:0x0227, B:100:0x022c, B:101:0x023d, B:107:0x0264, B:108:0x026d, B:109:0x026e, B:110:0x0277, B:118:0x0288), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0264 A[Catch: all -> 0x0215, DynamiteModule$LoadingException -> 0x0218, RemoteException -> 0x021b, TryCatch #10 {RemoteException -> 0x021b, DynamiteModule$LoadingException -> 0x0218, all -> 0x0215, blocks: (B:89:0x0206, B:102:0x024d, B:104:0x0253, B:105:0x025c, B:106:0x0263, B:96:0x021e, B:97:0x0227, B:100:0x022c, B:101:0x023d, B:107:0x0264, B:108:0x026d, B:109:0x026e, B:110:0x0277, B:118:0x0288), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x026e A[Catch: all -> 0x0215, DynamiteModule$LoadingException -> 0x0218, RemoteException -> 0x021b, TryCatch #10 {RemoteException -> 0x021b, DynamiteModule$LoadingException -> 0x0218, all -> 0x0215, blocks: (B:89:0x0206, B:102:0x024d, B:104:0x0253, B:105:0x025c, B:106:0x0263, B:96:0x021e, B:97:0x0227, B:100:0x022c, B:101:0x023d, B:107:0x0264, B:108:0x026d, B:109:0x026e, B:110:0x0277, B:118:0x0288), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:136:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:139:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:144:0x030f A[Catch: all -> 0x00b8, TryCatch #10 {all -> 0x00b8, blocks: (B:5:0x0042, B:9:0x00b1, B:16:0x00bd, B:19:0x00c3, B:31:0x00ec, B:119:0x0289, B:120:0x0293, B:128:0x02a2, B:130:0x02ca, B:132:0x02db, B:142:0x0307, B:143:0x030e, B:123:0x0296, B:124:0x0297, B:125:0x029e, B:144:0x030f, B:145:0x032f, B:146:0x0330, B:147:0x037d), top: B:166:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00c3 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #10 {all -> 0x00b8, blocks: (B:5:0x0042, B:9:0x00b1, B:16:0x00bd, B:19:0x00c3, B:31:0x00ec, B:119:0x0289, B:120:0x0293, B:128:0x02a2, B:130:0x02ca, B:132:0x02db, B:142:0x0307, B:143:0x030e, B:123:0x0296, B:124:0x0297, B:125:0x029e, B:144:0x030f, B:145:0x032f, B:146:0x0330, B:147:0x037d), top: B:166:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00db  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7 A[Catch: all -> 0x0278, TryCatch #8 {all -> 0x0278, blocks: (B:34:0x00f1, B:36:0x00f7, B:37:0x00f9), top: B:164:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc A[Catch: all -> 0x016f, DynamiteModule$LoadingException -> 0x0174, RemoteException -> 0x0179, TRY_ENTER, TryCatch #11 {RemoteException -> 0x0179, DynamiteModule$LoadingException -> 0x0174, all -> 0x016f, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0130, B:46:0x0136, B:48:0x013e, B:50:0x0142, B:51:0x014e, B:58:0x0159, B:66:0x0193, B:68:0x019b, B:69:0x01a2, B:70:0x01a9, B:65:0x017e, B:73:0x01ac, B:74:0x01ad, B:75:0x01b4, B:76:0x01b5, B:77:0x01bc, B:80:0x01bf, B:81:0x01c0, B:83:0x01f3, B:85:0x01fa, B:87:0x0202), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[Catch: all -> 0x016f, DynamiteModule$LoadingException -> 0x0174, RemoteException -> 0x0179, TryCatch #11 {RemoteException -> 0x0179, DynamiteModule$LoadingException -> 0x0174, all -> 0x016f, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0130, B:46:0x0136, B:48:0x013e, B:50:0x0142, B:51:0x014e, B:58:0x0159, B:66:0x0193, B:68:0x019b, B:69:0x01a2, B:70:0x01a9, B:65:0x017e, B:73:0x01ac, B:74:0x01ad, B:75:0x01b4, B:76:0x01b5, B:77:0x01bc, B:80:0x01bf, B:81:0x01c0, B:83:0x01f3, B:85:0x01fa, B:87:0x0202), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0136 A[Catch: all -> 0x016f, DynamiteModule$LoadingException -> 0x0174, RemoteException -> 0x0179, TRY_ENTER, TryCatch #11 {RemoteException -> 0x0179, DynamiteModule$LoadingException -> 0x0174, all -> 0x016f, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0130, B:46:0x0136, B:48:0x013e, B:50:0x0142, B:51:0x014e, B:58:0x0159, B:66:0x0193, B:68:0x019b, B:69:0x01a2, B:70:0x01a9, B:65:0x017e, B:73:0x01ac, B:74:0x01ad, B:75:0x01b4, B:76:0x01b5, B:77:0x01bc, B:80:0x01bf, B:81:0x01c0, B:83:0x01f3, B:85:0x01fa, B:87:0x0202), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b5 A[Catch: all -> 0x016f, DynamiteModule$LoadingException -> 0x0174, RemoteException -> 0x0179, TryCatch #11 {RemoteException -> 0x0179, DynamiteModule$LoadingException -> 0x0174, all -> 0x016f, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0130, B:46:0x0136, B:48:0x013e, B:50:0x0142, B:51:0x014e, B:58:0x0159, B:66:0x0193, B:68:0x019b, B:69:0x01a2, B:70:0x01a9, B:65:0x017e, B:73:0x01ac, B:74:0x01ad, B:75:0x01b4, B:76:0x01b5, B:77:0x01bc, B:80:0x01bf, B:81:0x01c0, B:83:0x01f3, B:85:0x01fa, B:87:0x0202), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c0 A[Catch: all -> 0x016f, DynamiteModule$LoadingException -> 0x0174, RemoteException -> 0x0179, TryCatch #11 {RemoteException -> 0x0179, DynamiteModule$LoadingException -> 0x0174, all -> 0x016f, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0130, B:46:0x0136, B:48:0x013e, B:50:0x0142, B:51:0x014e, B:58:0x0159, B:66:0x0193, B:68:0x019b, B:69:0x01a2, B:70:0x01a9, B:65:0x017e, B:73:0x01ac, B:74:0x01ad, B:75:0x01b4, B:76:0x01b5, B:77:0x01bc, B:80:0x01bf, B:81:0x01c0, B:83:0x01f3, B:85:0x01fa, B:87:0x0202), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01f3 A[Catch: all -> 0x016f, DynamiteModule$LoadingException -> 0x0174, RemoteException -> 0x0179, TryCatch #11 {RemoteException -> 0x0179, DynamiteModule$LoadingException -> 0x0174, all -> 0x016f, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0130, B:46:0x0136, B:48:0x013e, B:50:0x0142, B:51:0x014e, B:58:0x0159, B:66:0x0193, B:68:0x019b, B:69:0x01a2, B:70:0x01a9, B:65:0x017e, B:73:0x01ac, B:74:0x01ad, B:75:0x01b4, B:76:0x01b5, B:77:0x01bc, B:80:0x01bf, B:81:0x01c0, B:83:0x01f3, B:85:0x01fa, B:87:0x0202), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01fa A[Catch: all -> 0x016f, DynamiteModule$LoadingException -> 0x0174, RemoteException -> 0x0179, TryCatch #11 {RemoteException -> 0x0179, DynamiteModule$LoadingException -> 0x0174, all -> 0x016f, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0130, B:46:0x0136, B:48:0x013e, B:50:0x0142, B:51:0x014e, B:58:0x0159, B:66:0x0193, B:68:0x019b, B:69:0x01a2, B:70:0x01a9, B:65:0x017e, B:73:0x01ac, B:74:0x01ad, B:75:0x01b4, B:76:0x01b5, B:77:0x01bc, B:80:0x01bf, B:81:0x01c0, B:83:0x01f3, B:85:0x01fa, B:87:0x0202), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0202 A[Catch: all -> 0x016f, DynamiteModule$LoadingException -> 0x0174, RemoteException -> 0x0179, TRY_LEAVE, TryCatch #11 {RemoteException -> 0x0179, DynamiteModule$LoadingException -> 0x0174, all -> 0x016f, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0130, B:46:0x0136, B:48:0x013e, B:50:0x0142, B:51:0x014e, B:58:0x0159, B:66:0x0193, B:68:0x019b, B:69:0x01a2, B:70:0x01a9, B:65:0x017e, B:73:0x01ac, B:74:0x01ad, B:75:0x01b4, B:76:0x01b5, B:77:0x01bc, B:80:0x01bf, B:81:0x01c0, B:83:0x01f3, B:85:0x01fa, B:87:0x0202), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x021e A[Catch: all -> 0x0215, DynamiteModule$LoadingException -> 0x0218, RemoteException -> 0x021b, TryCatch #10 {RemoteException -> 0x021b, DynamiteModule$LoadingException -> 0x0218, all -> 0x0215, blocks: (B:89:0x0206, B:102:0x024d, B:104:0x0253, B:105:0x025c, B:106:0x0263, B:96:0x021e, B:97:0x0227, B:100:0x022c, B:101:0x023d, B:107:0x0264, B:108:0x026d, B:109:0x026e, B:110:0x0277, B:118:0x0288), top: B:159:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0228  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [mx9] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static nx9 c(Context context, mx9 mx9Var, String str) throws DynamiteModule$LoadingException {
        ?? r6;
        int i2;
        nx9 nx9Var;
        Cursor cursor;
        int i3;
        ?? r7;
        Boolean bool;
        bz60 bz60VarH;
        int iD4;
        h7g h7gVarE3;
        Object objE3;
        sv60 sv60Var;
        j070 j070Var;
        sv60 sv60Var2;
        boolean z;
        h7g h7gVarE4;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new DynamiteModule$LoadingException("null application Context");
        }
        ThreadLocal threadLocal = j;
        sv60 sv60Var3 = (sv60) threadLocal.get();
        sv60 sv60Var4 = new sv60();
        threadLocal.set(sv60Var4);
        y91 y91Var = k;
        Long l2 = (Long) y91Var.get();
        long jLongValue = l2.longValue();
        try {
            y91Var.set(Long.valueOf(SystemClock.uptimeMillis()));
            lx9 lx9VarA = mx9Var.a(context, str, l);
            int i4 = lx9VarA.a;
            int i5 = lx9VarA.b;
            StringBuilder sb = new StringBuilder(str.length() + 26 + String.valueOf(i4).length() + 19 + str.length() + 1 + String.valueOf(i5).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(ServerSentEventKt.COLON);
            sb.append(i4);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(ServerSentEventKt.COLON);
            sb.append(i5);
            Log.i("DynamiteModule", sb.toString());
            int i6 = lx9VarA.c;
            if (i6 != 0) {
                if (i6 != -1) {
                    if (i6 == 1 || lx9VarA.b != 0) {
                        if (i6 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            nx9 nx9Var2 = new nx9(applicationContext);
                            if (jLongValue == 0) {
                                y91Var.remove();
                            } else {
                                y91Var.set(l2);
                            }
                            cursor2 = sv60Var4.a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(sv60Var3);
                            return nx9Var2;
                        }
                        if (i6 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i6);
                            throw new DynamiteModule$LoadingException(sb2.toString());
                        }
                        try {
                            try {
                                i3 = lx9VarA.b;
                                try {
                                    try {
                                        try {
                                            synchronized (nx9.class) {
                                                try {
                                                    if (e(context)) {
                                                        throw new DynamiteModule$LoadingException("Remote loading disabled");
                                                    }
                                                    bool = e;
                                                    if (bool != null) {
                                                        throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.");
                                                    }
                                                    if (bool.booleanValue()) {
                                                        StringBuilder sb3 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                        sb3.append("Selected remote version of ");
                                                        sb3.append(str);
                                                        sb3.append(", version >= ");
                                                        sb3.append(i3);
                                                        Log.i("DynamiteModule", sb3.toString());
                                                        synchronized (nx9.class) {
                                                            j070Var = n;
                                                        }
                                                        if (j070Var != null) {
                                                            throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.");
                                                        }
                                                        sv60Var2 = (sv60) threadLocal.get();
                                                        if (sv60Var2 != null || sv60Var2.a == null) {
                                                            throw new DynamiteModule$LoadingException("No result cursor");
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = sv60Var2.a;
                                                        new ngn(null);
                                                        synchronized (nx9.class) {
                                                            z = h >= 2;
                                                        }
                                                        if (z) {
                                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            h7gVarE4 = j070Var.a4(new ngn(applicationContext2), str, i3, new ngn(cursor3));
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            h7gVarE4 = j070Var.E3(new ngn(applicationContext2), str, i3, new ngn(cursor3));
                                                        }
                                                        Context context2 = (Context) ngn.E3(h7gVarE4);
                                                        if (context2 == null) {
                                                            throw new DynamiteModule$LoadingException("Failed to get module context");
                                                        }
                                                        nx9Var = new nx9(context2);
                                                    } else {
                                                        StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                        sb4.append("Selected remote version of ");
                                                        sb4.append(str);
                                                        sb4.append(", version >= ");
                                                        sb4.append(i3);
                                                        Log.i("DynamiteModule", sb4.toString());
                                                        bz60VarH = h(context);
                                                        if (bz60VarH != null) {
                                                            throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.");
                                                        }
                                                        iD4 = bz60VarH.d4();
                                                        if (iD4 >= 3) {
                                                            sv60Var = (sv60) threadLocal.get();
                                                            if (sv60Var != null) {
                                                                throw new DynamiteModule$LoadingException("No cached result cursor holder");
                                                            }
                                                            h7gVarE3 = bz60VarH.f4(new ngn(context), str, i3, new ngn(sv60Var.a));
                                                        } else if (iD4 == 2) {
                                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                            h7gVarE3 = bz60VarH.b4(new ngn(context), str, i3);
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            h7gVarE3 = bz60VarH.E3(new ngn(context), str, i3);
                                                        }
                                                        objE3 = ngn.E3(h7gVarE3);
                                                        if (objE3 != null) {
                                                            throw new DynamiteModule$LoadingException("Failed to load remote module.");
                                                        }
                                                        nx9Var = new nx9((Context) objE3);
                                                    }
                                                    if (jLongValue == 0) {
                                                        k.remove();
                                                    } else {
                                                        k.set(l2);
                                                    }
                                                    cursor = sv60Var4.a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    j.set(sv60Var3);
                                                    return nx9Var;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (RemoteException e2) {
                                        e = e2;
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", e);
                                    } catch (DynamiteModule$LoadingException e3) {
                                        throw e3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r7 = context;
                                        dl5.z(r7, th);
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", th);
                                    }
                                } catch (RemoteException e4) {
                                    e = e4;
                                    throw new DynamiteModule$LoadingException("Failed to load remote module.", e);
                                } catch (DynamiteModule$LoadingException e5) {
                                    throw e5;
                                } catch (Throwable th4) {
                                    th = th4;
                                    r7 = i4;
                                    dl5.z(r7, th);
                                    throw new DynamiteModule$LoadingException("Failed to load remote module.", th);
                                }
                            } catch (DynamiteModule$LoadingException e6) {
                                e = e6;
                                r6 = context;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i2 = lx9VarA.a;
                                if (i2 != 0 || mx9Var.a(r6, str, new ad2(i2, HttpConstants.CR)).c != -1) {
                                    throw new DynamiteModule$LoadingException("Remote load failed. No local fallback found.", e);
                                }
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                nx9Var = new nx9(applicationContext);
                            }
                        } catch (DynamiteModule$LoadingException e7) {
                            e = e7;
                            r6 = i4;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i2 = lx9VarA.a;
                            if (i2 != 0) {
                            }
                            throw new DynamiteModule$LoadingException("Remote load failed. No local fallback found.", e);
                        }
                    }
                } else if (lx9VarA.a != 0) {
                    i6 = -1;
                    if (i6 == 1) {
                    }
                    if (i6 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        nx9 nx9Var3 = new nx9(applicationContext);
                        if (jLongValue == 0) {
                            y91Var.remove();
                        } else {
                            y91Var.set(l2);
                        }
                        cursor2 = sv60Var4.a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(sv60Var3);
                        return nx9Var3;
                    }
                    if (i6 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i6).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i6);
                        throw new DynamiteModule$LoadingException(sb7.toString());
                    }
                    i3 = lx9VarA.b;
                    synchronized (nx9.class) {
                        if (e(context)) {
                            throw new DynamiteModule$LoadingException("Remote loading disabled");
                        }
                        bool = e;
                        if (bool != null) {
                            throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.");
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i3);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (nx9.class) {
                                j070Var = n;
                                if (j070Var != null) {
                                    throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.");
                                }
                                sv60Var2 = (sv60) threadLocal.get();
                                if (sv60Var2 != null) {
                                }
                                throw new DynamiteModule$LoadingException("No result cursor");
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i3);
                        Log.i("DynamiteModule", sb9.toString());
                        bz60VarH = h(context);
                        if (bz60VarH != null) {
                            throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.");
                        }
                        iD4 = bz60VarH.d4();
                        if (iD4 >= 3) {
                            sv60Var = (sv60) threadLocal.get();
                            if (sv60Var != null) {
                                throw new DynamiteModule$LoadingException("No cached result cursor holder");
                            }
                            h7gVarE3 = bz60VarH.f4(new ngn(context), str, i3, new ngn(sv60Var.a));
                        } else if (iD4 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            h7gVarE3 = bz60VarH.b4(new ngn(context), str, i3);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            h7gVarE3 = bz60VarH.E3(new ngn(context), str, i3);
                        }
                        objE3 = ngn.E3(h7gVarE3);
                        if (objE3 != null) {
                            throw new DynamiteModule$LoadingException("Failed to load remote module.");
                        }
                        nx9Var = new nx9((Context) objE3);
                        if (jLongValue == 0) {
                            k.remove();
                        } else {
                            k.set(l2);
                        }
                        cursor = sv60Var4.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        j.set(sv60Var3);
                        return nx9Var;
                    }
                }
            }
            int i7 = lx9VarA.a;
            int i8 = lx9VarA.b;
            StringBuilder sb10 = new StringBuilder(str.length() + 46 + String.valueOf(i7).length() + 23 + String.valueOf(i8).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i7);
            sb10.append(" and remote version is ");
            sb10.append(i8);
            sb10.append(".");
            throw new DynamiteModule$LoadingException(sb10.toString());
        } catch (Throwable th5) {
            if (jLongValue == 0) {
                k.remove();
            } else {
                k.set(l2);
            }
            Cursor cursor4 = sv60Var4.a;
            if (cursor4 != null) {
                cursor4.close();
            }
            j.set(sv60Var3);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0183  */
    /* JADX WARN: Code duplicated, block: B:112:0x019b A[Catch: all -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00f2, blocks: (B:4:0x0006, B:64:0x00e7, B:66:0x00ed, B:74:0x011b, B:104:0x0186, B:112:0x019b, B:130:0x01fa, B:131:0x01fd, B:125:0x01f1, B:72:0x00f8, B:133:0x01ff, B:5:0x0007, B:8:0x000e, B:9:0x002a, B:62:0x00e4, B:22:0x004e, B:45:0x00a3, B:48:0x00a6, B:55:0x00be, B:63:0x00e6, B:61:0x00c4), top: B:143:0x0006, inners: #3, #6 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2 A[Catch: all -> 0x003b, TryCatch #11 {all -> 0x003b, blocks: (B:10:0x002b, B:12:0x0037, B:52:0x00bb, B:17:0x0040, B:19:0x0047, B:21:0x004d, B:26:0x0054, B:28:0x0058, B:31:0x0061, B:33:0x0069, B:36:0x0070, B:43:0x009a, B:44:0x00a2, B:39:0x0077, B:41:0x007d, B:42:0x008c, B:47:0x00a5, B:50:0x00a8, B:51:0x00b2, B:18:0x0043), top: B:147:0x002b, inners: #12 }] */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (nx9.class) {
                Boolean bool = e;
                boolean z2 = true;
                Cursor cursor2 = null;
                int iA4 = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        g(classLoader);
                                    } catch (DynamiteModule$LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!e(context)) {
                                        return 0;
                                    }
                                    if (g) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(context, str, z, true);
                                                String str2 = f;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderH0 = j740.h0();
                                                    if (classLoaderH0 == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            String str3 = f;
                                                            cn1.x(str3);
                                                            classLoaderH0 = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = f;
                                                            cn1.x(str4);
                                                            classLoaderH0 = new f350(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    g(classLoaderH0);
                                                    declaredField.set(null, classLoaderH0);
                                                    e = bool2;
                                                    return iF;
                                                }
                                                return iF;
                                            } catch (DynamiteModule$LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                e = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (DynamiteModule$LoadingException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                bz60 bz60VarH = h(context);
                if (bz60VarH != null) {
                    try {
                        try {
                            int iD4 = bz60VarH.d4();
                            if (iD4 >= 3) {
                                ThreadLocal threadLocal = j;
                                sv60 sv60Var = (sv60) threadLocal.get();
                                if (sv60Var == null || (cursor = sv60Var.a) == null) {
                                    Cursor cursor3 = (Cursor) ngn.E3(bz60VarH.e4(new ngn(context), str, z, ((Long) k.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                if (i2 > 0) {
                                                    sv60 sv60Var2 = (sv60) threadLocal.get();
                                                    if (sv60Var2 == null || sv60Var2.a != null) {
                                                        z2 = false;
                                                    } else {
                                                        sv60Var2.a = cursor3;
                                                    }
                                                    cursor2 = z2 ? null : cursor3;
                                                }
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iA4 = i2;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            remoteException = e4;
                                            cursor2 = cursor3;
                                            String message2 = remoteException.getMessage();
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                            sb3.append("Failed to retrieve remote module version: ");
                                            sb3.append(message2);
                                            Log.w("DynamiteModule", sb3.toString());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iA4 = cursor.getInt(0);
                                }
                            } else if (iD4 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iA4 = bz60VarH.c4(new ngn(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iA4 = bz60VarH.a4(new ngn(context), str, z);
                            }
                        } catch (RemoteException e5) {
                            remoteException = e5;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return iA4;
            }
        } catch (Throwable th5) {
            dl5.z(context, th5);
            throw th5;
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(i)) {
            return true;
        }
        boolean z = false;
        if (i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (a.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            i = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                g = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013a A[PHI: r3
  0x013a: PHI (r3v4 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:58:0x00f1, B:83:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    public static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Exception exc;
        Throwable th;
        MatrixCursor matrixCursor;
        boolean z3;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) k.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i2 = 0; i2 < count; i2++) {
                                    if (!cursorQuery.moveToPosition(i2)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i3 = 0; i3 < columnCount; i3++) {
                                        int type = cursorQuery.getType(i3);
                                        if (type == 0) {
                                            objArr[i3] = null;
                                        } else if (type == 1) {
                                            objArr[i3] = Long.valueOf(cursorQuery.getLong(i3));
                                        } else if (type == 2) {
                                            objArr[i3] = Double.valueOf(cursorQuery.getDouble(i3));
                                        } else if (type == 3) {
                                            objArr[i3] = cursorQuery.getString(i3);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i3] = cursorQuery.getBlob(i3);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i4 = matrixCursor.getInt(0);
                            if (i4 > 0) {
                                synchronized (nx9.class) {
                                    try {
                                        f = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            h = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = matrixCursor.getInt(columnIndex2) != 0;
                                            g = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                sv60 sv60Var = (sv60) j.get();
                                if (sv60Var == null || sv60Var.a != null) {
                                    z4 = false;
                                } else {
                                    sv60Var.a = matrixCursor;
                                }
                                z5 = z3;
                                matrixCursor2 = z4 ? null : matrixCursor;
                            }
                            if (z2 && z5) {
                                throw new DynamiteModule$LoadingException("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i4;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (exc instanceof DynamiteModule$LoadingException) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new DynamiteModule$LoadingException(sb.toString(), exc);
                    } catch (Throwable th6) {
                        th = th6;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th;
                        }
                        matrixCursor2.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new DynamiteModule$LoadingException("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e3) {
            exc = e3;
        }
    }

    public static void g(ClassLoader classLoader) throws DynamiteModule$LoadingException {
        try {
            j070 j070Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                j070Var = iInterfaceQueryLocalInterface instanceof j070 ? (j070) iInterfaceQueryLocalInterface : new j070(iBinder);
            }
            n = j070Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e2);
        }
    }

    public static bz60 h(Context context) {
        bz60 bz60Var;
        synchronized (nx9.class) {
            bz60 bz60Var2 = m;
            if (bz60Var2 != null) {
                return bz60Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    bz60Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    bz60Var = iInterfaceQueryLocalInterface instanceof bz60 ? (bz60) iInterfaceQueryLocalInterface : new bz60(iBinder);
                }
                if (bz60Var != null) {
                    m = bz60Var;
                    return bz60Var;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new DynamiteModule$LoadingException("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
