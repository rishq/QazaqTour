package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.StrictMode;
import android.text.TextUtils;
import androidx.media3.common.a;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.ktor.http.ContentType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FileWalkDirection;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hn3 implements fpk, iyo, c060 {
    public final /* synthetic */ byte b;
    public final Context c;

    public /* synthetic */ hn3(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        jcn jcnVar = (jcn) obj;
        jcnVar.getClass();
        return new cg20(this.c, jcnVar.b);
    }

    public dty a() {
        Object objInvoke;
        Context context = this.c;
        xo00 xo00VarO = zlv.o(CollectionsKt.J(iz4.j(context.getFilesDir(), context.getNoBackupFilesDir(), context.getCacheDir(), context.getDataDir())), new fmy((byte) 7));
        Iterator it = xo00VarO.a.iterator();
        do {
            if (!it.hasNext()) {
                objInvoke = null;
                break;
            }
            objInvoke = xo00VarO.b.invoke(it.next());
        } while (!((File) objInvoke).isDirectory());
        File file = (File) objInvoke;
        if (file == null) {
            return dty.d;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList<File> arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                arrayList.add(file2);
            }
        }
        int iA = rjk.a(jz4.q(10, arrayList));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (File file3 : arrayList) {
            file3.getClass();
            String name = file3.getName();
            name.getClass();
            String strY = StringsKt.Y(DateTokenConverter.CONVERTER_KEY, name);
            if (!StringsKt.M(strY, CoreConstants.DOT)) {
                strY = file3.getName();
                strY.getClass();
            }
            txc txcVar = new txc(ayc.f(file3, FileWalkDirection.TOP_DOWN));
            long length = 0;
            int i = 0;
            while (txcVar.hasNext()) {
                File file4 = (File) txcVar.next();
                if (file4.isFile()) {
                    i++;
                    length = file4.length() + length;
                }
            }
            String absolutePath = file3.getAbsolutePath();
            absolutePath.getClass();
            linkedHashMap.put(strY, new cty(i, length, absolutePath));
        }
        return new dty(file.getAbsolutePath(), linkedHashMap, true);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6 A[Catch: all -> 0x0080, TRY_ENTER, TryCatch #0 {all -> 0x0080, blocks: (B:26:0x0067, B:27:0x006b, B:32:0x0078, B:38:0x0085, B:41:0x0091, B:42:0x009b, B:44:0x00a1, B:46:0x00b1, B:48:0x00c8, B:53:0x00d6, B:55:0x00da, B:57:0x00ea, B:59:0x0101, B:62:0x010a, B:74:0x0161, B:81:0x0171, B:83:0x0189, B:85:0x018d, B:86:0x0190, B:88:0x0194, B:90:0x01b4, B:92:0x01c0, B:93:0x01c3, B:94:0x01c4, B:65:0x011b, B:67:0x0129, B:69:0x0131, B:71:0x0151, B:72:0x0154, B:76:0x0165, B:77:0x0168, B:70:0x0135), top: B:105:0x0067, outer: #1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00da A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:26:0x0067, B:27:0x006b, B:32:0x0078, B:38:0x0085, B:41:0x0091, B:42:0x009b, B:44:0x00a1, B:46:0x00b1, B:48:0x00c8, B:53:0x00d6, B:55:0x00da, B:57:0x00ea, B:59:0x0101, B:62:0x010a, B:74:0x0161, B:81:0x0171, B:83:0x0189, B:85:0x018d, B:86:0x0190, B:88:0x0194, B:90:0x01b4, B:92:0x01c0, B:93:0x01c3, B:94:0x01c4, B:65:0x011b, B:67:0x0129, B:69:0x0131, B:71:0x0151, B:72:0x0154, B:76:0x0165, B:77:0x0168, B:70:0x0135), top: B:105:0x0067, outer: #1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010a A[Catch: all -> 0x0080, TRY_ENTER, TryCatch #0 {all -> 0x0080, blocks: (B:26:0x0067, B:27:0x006b, B:32:0x0078, B:38:0x0085, B:41:0x0091, B:42:0x009b, B:44:0x00a1, B:46:0x00b1, B:48:0x00c8, B:53:0x00d6, B:55:0x00da, B:57:0x00ea, B:59:0x0101, B:62:0x010a, B:74:0x0161, B:81:0x0171, B:83:0x0189, B:85:0x018d, B:86:0x0190, B:88:0x0194, B:90:0x01b4, B:92:0x01c0, B:93:0x01c3, B:94:0x01c4, B:65:0x011b, B:67:0x0129, B:69:0x0131, B:71:0x0151, B:72:0x0154, B:76:0x0165, B:77:0x0168, B:70:0x0135), top: B:105:0x0067, outer: #1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x011a  */
    /* JADX WARN: Code duplicated, block: B:65:0x011b A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:26:0x0067, B:27:0x006b, B:32:0x0078, B:38:0x0085, B:41:0x0091, B:42:0x009b, B:44:0x00a1, B:46:0x00b1, B:48:0x00c8, B:53:0x00d6, B:55:0x00da, B:57:0x00ea, B:59:0x0101, B:62:0x010a, B:74:0x0161, B:81:0x0171, B:83:0x0189, B:85:0x018d, B:86:0x0190, B:88:0x0194, B:90:0x01b4, B:92:0x01c0, B:93:0x01c3, B:94:0x01c4, B:65:0x011b, B:67:0x0129, B:69:0x0131, B:71:0x0151, B:72:0x0154, B:76:0x0165, B:77:0x0168, B:70:0x0135), top: B:105:0x0067, outer: #1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0129 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:26:0x0067, B:27:0x006b, B:32:0x0078, B:38:0x0085, B:41:0x0091, B:42:0x009b, B:44:0x00a1, B:46:0x00b1, B:48:0x00c8, B:53:0x00d6, B:55:0x00da, B:57:0x00ea, B:59:0x0101, B:62:0x010a, B:74:0x0161, B:81:0x0171, B:83:0x0189, B:85:0x018d, B:86:0x0190, B:88:0x0194, B:90:0x01b4, B:92:0x01c0, B:93:0x01c3, B:94:0x01c4, B:65:0x011b, B:67:0x0129, B:69:0x0131, B:71:0x0151, B:72:0x0154, B:76:0x0165, B:77:0x0168, B:70:0x0135), top: B:105:0x0067, outer: #1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x016b A[Catch: all -> 0x0030, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0030, blocks: (B:11:0x0029, B:13:0x002d, B:17:0x0033, B:19:0x0038, B:20:0x003a, B:22:0x004c, B:23:0x0050, B:24:0x0052, B:49:0x00cc, B:50:0x00d0, B:51:0x00d3, B:60:0x0105, B:79:0x016b, B:95:0x01c6, B:96:0x01cd, B:98:0x01cf, B:99:0x01d6, B:26:0x0067, B:27:0x006b, B:32:0x0078, B:38:0x0085, B:41:0x0091, B:42:0x009b, B:44:0x00a1, B:46:0x00b1, B:48:0x00c8, B:53:0x00d6, B:55:0x00da, B:57:0x00ea, B:59:0x0101, B:62:0x010a, B:74:0x0161, B:81:0x0171, B:83:0x0189, B:85:0x018d, B:86:0x0190, B:88:0x0194, B:90:0x01b4, B:92:0x01c0, B:93:0x01c3, B:94:0x01c4, B:65:0x011b, B:67:0x0129, B:69:0x0131, B:71:0x0151, B:72:0x0154, B:76:0x0165, B:77:0x0168, B:70:0x0135), top: B:106:0x0029, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0171 A[Catch: all -> 0x0080, TRY_ENTER, TryCatch #0 {all -> 0x0080, blocks: (B:26:0x0067, B:27:0x006b, B:32:0x0078, B:38:0x0085, B:41:0x0091, B:42:0x009b, B:44:0x00a1, B:46:0x00b1, B:48:0x00c8, B:53:0x00d6, B:55:0x00da, B:57:0x00ea, B:59:0x0101, B:62:0x010a, B:74:0x0161, B:81:0x0171, B:83:0x0189, B:85:0x018d, B:86:0x0190, B:88:0x0194, B:90:0x01b4, B:92:0x01c0, B:93:0x01c3, B:94:0x01c4, B:65:0x011b, B:67:0x0129, B:69:0x0131, B:71:0x0151, B:72:0x0154, B:76:0x0165, B:77:0x0168, B:70:0x0135), top: B:105:0x0067, outer: #1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0189 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:26:0x0067, B:27:0x006b, B:32:0x0078, B:38:0x0085, B:41:0x0091, B:42:0x009b, B:44:0x00a1, B:46:0x00b1, B:48:0x00c8, B:53:0x00d6, B:55:0x00da, B:57:0x00ea, B:59:0x0101, B:62:0x010a, B:74:0x0161, B:81:0x0171, B:83:0x0189, B:85:0x018d, B:86:0x0190, B:88:0x0194, B:90:0x01b4, B:92:0x01c0, B:93:0x01c3, B:94:0x01c4, B:65:0x011b, B:67:0x0129, B:69:0x0131, B:71:0x0151, B:72:0x0154, B:76:0x0165, B:77:0x0168, B:70:0x0135), top: B:105:0x0067, outer: #1, inners: #3 }] */
    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        Context applicationContext;
        SharedPreferences sharedPreferencesD;
        SharedPreferences sharedPreferences;
        StrictMode.ThreadPolicy threadPolicy;
        String string;
        SharedPreferences sharedPreferences2;
        StrictMode.ThreadPolicy threadPolicy2;
        SharedPreferences sharedPreferences3;
        ConditionVariable conditionVariable;
        nb40 nb40Var;
        switch (this.b) {
            case 6:
                qa40 qa40Var = xa40.a;
                wa40 wa40Var = qb40.d.c;
                Context applicationContext2 = this.c;
                if (!wa40Var.c) {
                    synchronized (wa40Var.a) {
                        try {
                            if (!wa40Var.c) {
                                if (!wa40Var.d) {
                                    wa40Var.d = true;
                                }
                                wa40Var.i = TextUtils.equals(applicationContext2.getPackageName(), "com.google.android.gms");
                                if (applicationContext2.getApplicationContext() != null) {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                }
                                wa40Var.g = applicationContext2;
                                try {
                                    wa40Var.f = va30.a(applicationContext2).b(128, wa40Var.g.getPackageName()).metaData;
                                    break;
                                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                                }
                                try {
                                    Context context = wa40Var.g;
                                    AtomicBoolean atomicBoolean = p1f.a;
                                    try {
                                        applicationContext = context.createPackageContext("com.google.android.gms", 3);
                                    } catch (PackageManager.NameNotFoundException unused2) {
                                        applicationContext = null;
                                    }
                                    if (applicationContext != null || context == null || (applicationContext = context.getApplicationContext()) != null) {
                                        context = applicationContext;
                                    }
                                    if (context != null) {
                                        ypu ypuVar = qb40.d.b;
                                        sharedPreferencesD = ypu.d(context);
                                    } else {
                                        sharedPreferencesD = null;
                                    }
                                    if (sharedPreferencesD != null) {
                                        uc40.a.set(new va40(sharedPreferencesD));
                                    }
                                    if (!wa40Var.i) {
                                        nb40 nb40Var2 = wb40.d;
                                        if (((Long) nb40Var2.e()).longValue() > 0 && wgj.Z(wa40Var.g, "crash_without_write") >= ((Long) nb40Var2.e()).longValue()) {
                                            wa40Var.j = true;
                                            wa40Var.c = true;
                                            wa40Var.d = false;
                                            conditionVariable = wa40Var.b;
                                        } else if (wa40Var.i) {
                                            Context context2 = wa40Var.g;
                                            if (!((Boolean) cc40.g.e()).booleanValue()) {
                                                if (((Boolean) cc40.h.e()).booleanValue()) {
                                                    threadPolicy = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                    string = sharedPreferences.getString("app_settings_json", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy);
                                                    if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                    }
                                                }
                                                if (context == null) {
                                                    wa40Var.d = false;
                                                    conditionVariable = wa40Var.b;
                                                } else {
                                                    ypu ypuVar2 = qb40.d.b;
                                                    wa40Var.e = ypu.d(context);
                                                    if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                    }
                                                    sharedPreferences2 = wa40Var.e;
                                                    if (sharedPreferences2 != null) {
                                                        threadPolicy2 = StrictMode.getThreadPolicy();
                                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                        String string2 = sharedPreferences2.getString("flag_configuration", "{}");
                                                        StrictMode.setThreadPolicy(threadPolicy2);
                                                        wa40Var.h = new JSONObject(string2);
                                                    }
                                                    wa40Var.c = true;
                                                    wa40Var.d = false;
                                                    wa40Var.b.open();
                                                }
                                            }
                                            context = wa40Var.g;
                                            if (context == null) {
                                                wa40Var.d = false;
                                                conditionVariable = wa40Var.b;
                                            } else {
                                                ypu ypuVar3 = qb40.d.b;
                                                wa40Var.e = ypu.d(context);
                                                if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                    sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                }
                                                sharedPreferences2 = wa40Var.e;
                                                if (sharedPreferences2 != null) {
                                                    threadPolicy2 = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                    String string3 = sharedPreferences2.getString("flag_configuration", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                    wa40Var.h = new JSONObject(string3);
                                                }
                                                wa40Var.c = true;
                                                wa40Var.d = false;
                                                wa40Var.b.open();
                                            }
                                        } else {
                                            nb40Var = wb40.f;
                                            if (((Long) nb40Var.e()).longValue() > 0 || wgj.Z(wa40Var.g, "init_without_write") < ((Long) nb40Var.e()).longValue()) {
                                                Context context3 = wa40Var.g;
                                                if (!((Boolean) cc40.g.e()).booleanValue()) {
                                                    if (((Boolean) cc40.h.e()).booleanValue() && (sharedPreferences = context3.getSharedPreferences("admob", 0)) != null) {
                                                        threadPolicy = StrictMode.getThreadPolicy();
                                                        try {
                                                            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                            string = sharedPreferences.getString("app_settings_json", "{}");
                                                            StrictMode.setThreadPolicy(threadPolicy);
                                                            try {
                                                                if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                                }
                                                            } catch (JSONException unused3) {
                                                            }
                                                        } catch (Throwable th) {
                                                            StrictMode.setThreadPolicy(threadPolicy);
                                                            throw th;
                                                        }
                                                    }
                                                    if (context == null) {
                                                        wa40Var.d = false;
                                                        conditionVariable = wa40Var.b;
                                                    } else {
                                                        ypu ypuVar4 = qb40.d.b;
                                                        wa40Var.e = ypu.d(context);
                                                        if (!((Boolean) cc40.a.e()).booleanValue() && (sharedPreferences3 = wa40Var.e) != null) {
                                                            sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                        }
                                                        sharedPreferences2 = wa40Var.e;
                                                        if (sharedPreferences2 != null) {
                                                            try {
                                                                threadPolicy2 = StrictMode.getThreadPolicy();
                                                                try {
                                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                                    String string4 = sharedPreferences2.getString("flag_configuration", "{}");
                                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                                    wa40Var.h = new JSONObject(string4);
                                                                } catch (Throwable th2) {
                                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                                    throw th2;
                                                                }
                                                            } catch (JSONException unused4) {
                                                            }
                                                        }
                                                        wa40Var.c = true;
                                                        wa40Var.d = false;
                                                        wa40Var.b.open();
                                                    }
                                                }
                                                context = wa40Var.g;
                                                if (context == null) {
                                                    wa40Var.d = false;
                                                    conditionVariable = wa40Var.b;
                                                } else {
                                                    ypu ypuVar5 = qb40.d.b;
                                                    wa40Var.e = ypu.d(context);
                                                    if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                    }
                                                    sharedPreferences2 = wa40Var.e;
                                                    if (sharedPreferences2 != null) {
                                                        threadPolicy2 = StrictMode.getThreadPolicy();
                                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                        String string5 = sharedPreferences2.getString("flag_configuration", "{}");
                                                        StrictMode.setThreadPolicy(threadPolicy2);
                                                        wa40Var.h = new JSONObject(string5);
                                                    }
                                                    wa40Var.c = true;
                                                    wa40Var.d = false;
                                                    wa40Var.b.open();
                                                }
                                            } else {
                                                wa40Var.j = true;
                                                wa40Var.c = true;
                                                wa40Var.d = false;
                                                conditionVariable = wa40Var.b;
                                            }
                                        }
                                        conditionVariable.open();
                                    } else if (wa40Var.i) {
                                        nb40Var = wb40.f;
                                        if (((Long) nb40Var.e()).longValue() > 0) {
                                            Context context4 = wa40Var.g;
                                            if (!((Boolean) cc40.g.e()).booleanValue()) {
                                                if (((Boolean) cc40.h.e()).booleanValue()) {
                                                    threadPolicy = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                    string = sharedPreferences.getString("app_settings_json", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy);
                                                    if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                    }
                                                }
                                                if (context == null) {
                                                    wa40Var.d = false;
                                                    conditionVariable = wa40Var.b;
                                                    conditionVariable.open();
                                                } else {
                                                    ypu ypuVar6 = qb40.d.b;
                                                    wa40Var.e = ypu.d(context);
                                                    if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                    }
                                                    sharedPreferences2 = wa40Var.e;
                                                    if (sharedPreferences2 != null) {
                                                        threadPolicy2 = StrictMode.getThreadPolicy();
                                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                        String string6 = sharedPreferences2.getString("flag_configuration", "{}");
                                                        StrictMode.setThreadPolicy(threadPolicy2);
                                                        wa40Var.h = new JSONObject(string6);
                                                    }
                                                    wa40Var.c = true;
                                                    wa40Var.d = false;
                                                    wa40Var.b.open();
                                                }
                                            }
                                            context = wa40Var.g;
                                            if (context == null) {
                                                wa40Var.d = false;
                                                conditionVariable = wa40Var.b;
                                                conditionVariable.open();
                                            } else {
                                                ypu ypuVar7 = qb40.d.b;
                                                wa40Var.e = ypu.d(context);
                                                if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                    sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                }
                                                sharedPreferences2 = wa40Var.e;
                                                if (sharedPreferences2 != null) {
                                                    threadPolicy2 = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                    String string7 = sharedPreferences2.getString("flag_configuration", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                    wa40Var.h = new JSONObject(string7);
                                                }
                                                wa40Var.c = true;
                                                wa40Var.d = false;
                                                wa40Var.b.open();
                                            }
                                        } else {
                                            Context context5 = wa40Var.g;
                                            if (!((Boolean) cc40.g.e()).booleanValue()) {
                                                if (((Boolean) cc40.h.e()).booleanValue()) {
                                                    threadPolicy = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                    string = sharedPreferences.getString("app_settings_json", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy);
                                                    if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                    }
                                                }
                                                if (context == null) {
                                                    wa40Var.d = false;
                                                    conditionVariable = wa40Var.b;
                                                    conditionVariable.open();
                                                } else {
                                                    ypu ypuVar8 = qb40.d.b;
                                                    wa40Var.e = ypu.d(context);
                                                    if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                    }
                                                    sharedPreferences2 = wa40Var.e;
                                                    if (sharedPreferences2 != null) {
                                                        threadPolicy2 = StrictMode.getThreadPolicy();
                                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                        String string8 = sharedPreferences2.getString("flag_configuration", "{}");
                                                        StrictMode.setThreadPolicy(threadPolicy2);
                                                        wa40Var.h = new JSONObject(string8);
                                                    }
                                                    wa40Var.c = true;
                                                    wa40Var.d = false;
                                                    wa40Var.b.open();
                                                }
                                            }
                                            context = wa40Var.g;
                                            if (context == null) {
                                                wa40Var.d = false;
                                                conditionVariable = wa40Var.b;
                                                conditionVariable.open();
                                            } else {
                                                ypu ypuVar9 = qb40.d.b;
                                                wa40Var.e = ypu.d(context);
                                                if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                    sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                }
                                                sharedPreferences2 = wa40Var.e;
                                                if (sharedPreferences2 != null) {
                                                    threadPolicy2 = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                    String string9 = sharedPreferences2.getString("flag_configuration", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                    wa40Var.h = new JSONObject(string9);
                                                }
                                                wa40Var.c = true;
                                                wa40Var.d = false;
                                                wa40Var.b.open();
                                            }
                                        }
                                    } else {
                                        Context context6 = wa40Var.g;
                                        if (!((Boolean) cc40.g.e()).booleanValue()) {
                                            if (((Boolean) cc40.h.e()).booleanValue()) {
                                                threadPolicy = StrictMode.getThreadPolicy();
                                                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                string = sharedPreferences.getString("app_settings_json", "{}");
                                                StrictMode.setThreadPolicy(threadPolicy);
                                                if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                }
                                            }
                                            if (context == null) {
                                                wa40Var.d = false;
                                                conditionVariable = wa40Var.b;
                                                conditionVariable.open();
                                            } else {
                                                ypu ypuVar10 = qb40.d.b;
                                                wa40Var.e = ypu.d(context);
                                                if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                    sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                                }
                                                sharedPreferences2 = wa40Var.e;
                                                if (sharedPreferences2 != null) {
                                                    threadPolicy2 = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                    String string10 = sharedPreferences2.getString("flag_configuration", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                    wa40Var.h = new JSONObject(string10);
                                                }
                                                wa40Var.c = true;
                                                wa40Var.d = false;
                                                wa40Var.b.open();
                                            }
                                        }
                                        context = wa40Var.g;
                                        if (context == null) {
                                            wa40Var.d = false;
                                            conditionVariable = wa40Var.b;
                                            conditionVariable.open();
                                        } else {
                                            ypu ypuVar11 = qb40.d.b;
                                            wa40Var.e = ypu.d(context);
                                            if (!((Boolean) cc40.a.e()).booleanValue()) {
                                                sharedPreferences3.registerOnSharedPreferenceChangeListener(wa40Var);
                                            }
                                            sharedPreferences2 = wa40Var.e;
                                            if (sharedPreferences2 != null) {
                                                threadPolicy2 = StrictMode.getThreadPolicy();
                                                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                String string11 = sharedPreferences2.getString("flag_configuration", "{}");
                                                StrictMode.setThreadPolicy(threadPolicy2);
                                                wa40Var.h = new JSONObject(string11);
                                            }
                                            wa40Var.c = true;
                                            wa40Var.d = false;
                                            wa40Var.b.open();
                                        }
                                    }
                                } catch (Throwable th3) {
                                    wa40Var.d = false;
                                    wa40Var.b.open();
                                    throw th3;
                                }
                                break;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return null;
            default:
                AudioManager audioManager = (AudioManager) this.c.getApplicationContext().getSystemService(ContentType.Audio.TYPE);
                audioManager.getClass();
                return audioManager;
        }
    }

    @Override // defpackage.fpk
    public gpk f(sb60 sb60Var) {
        Context context;
        if (Build.VERSION.SDK_INT < 31 && ((context = this.c) == null || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new sju((byte) 4).f(sb60Var);
        }
        int iH = b4l.h(((a) sb60Var.e).p);
        sm30.y("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(va20.H(iH)));
        wgw wgwVar = new wgw(new j82(iH, (byte) 0), new j82(iH, (byte) 1));
        wgwVar.c = true;
        return wgwVar.f(sb60Var);
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        ((jcn) obj).getClass();
        return Unit.a;
    }
}
