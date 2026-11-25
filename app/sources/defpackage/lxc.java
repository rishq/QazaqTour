package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lxc implements ng5 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public lxc(Context context) {
        String string;
        String str = ((hs2) oar.a.b(context)).a;
        this.a = str;
        File filesDir = context.getFilesDir();
        this.b = filesDir;
        if (str.isEmpty()) {
            string = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            sb.append(str.length() > 40 ? p45.a0(str) : str.replaceAll("[^a-zA-Z0-9.]", "_"));
            string = sb.toString();
        }
        File file = new File(filesDir, string);
        q(file);
        this.c = file;
        File file2 = new File(file, "open-sessions");
        q(file2);
        this.d = file2;
        File file3 = new File(file, "reports");
        q(file3);
        this.e = file3;
        File file4 = new File(file, "priority-reports");
        q(file4);
        this.f = file4;
        File file5 = new File(file, "native-reports");
        q(file5);
        this.g = file5;
    }

    public static xr2 g(xr2 xr2Var, fzq fzqVar, lxc lxcVar) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        wr2 wr2VarA = xr2Var.a();
        String strL = ((swc) fzqVar.d).l();
        if (strL != null) {
            wr2VarA.e = new ks2(strL);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        pih pihVar = (pih) ((AtomicMarkableReference) ((oh9) lxcVar.d).c).getReference();
        synchronized (pihVar) {
            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(pihVar.a));
        }
        List listO = o(mapUnmodifiableMap);
        pih pihVar2 = (pih) ((AtomicMarkableReference) ((oh9) lxcVar.e).c).getReference();
        synchronized (pihVar2) {
            mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(pihVar2.a));
        }
        List listO2 = o(mapUnmodifiableMap2);
        if (!listO.isEmpty() || !listO2.isEmpty()) {
            yr2 yr2Var = (yr2) xr2Var.c;
            wr2VarA.c = new yr2(yr2Var.a, listO, listO2, yr2Var.d, yr2Var.e, yr2Var.f, yr2Var.g);
        }
        return wr2VarA.a();
    }

    public static zq6 h(xr2 xr2Var, lxc lxcVar) {
        List listM = ((lb1) lxcVar.f).m();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i = 0; i < listM.size(); i++) {
            arrayList.add(((sut) listM.get(i)).c());
        }
        if (arrayList.isEmpty()) {
            return xr2Var;
        }
        wr2 wr2VarA = xr2Var.a();
        xi50 xi50Var = new xi50((byte) 6, z);
        xi50Var.F(arrayList);
        wr2VarA.f = xi50Var.g();
        return wr2VarA.a();
    }

    public static lxc k(Context context, x9g x9gVar, lxc lxcVar, dr5 dr5Var, fzq fzqVar, lxc lxcVar2, k930 k930Var, dr5 dr5Var2, s39 s39Var, up6 up6Var, ko40 ko40Var) {
        er6 er6Var = new er6(context, x9gVar, dr5Var, k930Var, dr5Var2);
        hr6 hr6Var = new hr6(lxcVar, dr5Var2, up6Var);
        gr6 gr6Var = ga8.b;
        br00.b(context);
        ga8 ga8Var = new ga8(new e6t(br00.a().c(new hs3(ga8.c, ga8.d)).a("FIREBASE_CRASHLYTICS_REPORT", new zaa("json"), ga8.e), dr5Var2.g(), s39Var));
        lxc lxcVar3 = new lxc();
        lxcVar3.a = er6Var;
        lxcVar3.b = hr6Var;
        lxcVar3.c = ga8Var;
        lxcVar3.d = fzqVar;
        lxcVar3.e = lxcVar2;
        lxcVar3.f = x9gVar;
        lxcVar3.g = ko40Var;
        return lxcVar3;
    }

    public static List o(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                k530.j("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                k530.j("Null value");
                return null;
            }
            arrayList.add(new mr2(str, str2));
        }
        Collections.sort(arrayList, new tp6((byte) 5));
        return Collections.unmodifiableList(arrayList);
    }

    public static synchronized void q(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean r(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                r(file2);
            }
        }
        return file.delete();
    }

    public static List s(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    @Override // defpackage.ng5
    public Cfor a(ftr ftrVar) {
        if (((Set) this.e).contains(ftrVar)) {
            return ((ng5) this.g).a(ftrVar);
        }
        bwm.o("Attempting to request an undeclared dependency Provider<Set<", ftrVar, ">>.");
        return null;
    }

    @Override // defpackage.ng5
    public Cfor b(ftr ftrVar) {
        if (((Set) this.b).contains(ftrVar)) {
            return ((ng5) this.g).b(ftrVar);
        }
        bwm.o("Attempting to request an undeclared dependency Provider<", ftrVar, ">.");
        return null;
    }

    @Override // defpackage.ng5
    public Object c(ftr ftrVar) {
        if (((Set) this.a).contains(ftrVar)) {
            return ((ng5) this.g).c(ftrVar);
        }
        bwm.o("Attempting to request an undeclared dependency ", ftrVar, ".");
        return null;
    }

    @Override // defpackage.ng5
    public Set d(ftr ftrVar) {
        if (((Set) this.d).contains(ftrVar)) {
            return ((ng5) this.g).d(ftrVar);
        }
        bwm.o("Attempting to request an undeclared dependency Set<", ftrVar, ">.");
        return null;
    }

    @Override // defpackage.ng5
    public Cfor e(Class cls) {
        return b(ftr.a(cls));
    }

    @Override // defpackage.ng5
    public abo f(ftr ftrVar) {
        if (((Set) this.c).contains(ftrVar)) {
            return ((ng5) this.g).f(ftrVar);
        }
        bwm.o("Attempting to request an undeclared dependency Deferred<", ftrVar, ">.");
        return null;
    }

    @Override // defpackage.ng5
    public Object get(Class cls) {
        if (!((Set) this.a).contains(ftr.a(cls))) {
            bwm.o("Attempting to request an undeclared dependency ", cls, ".");
            return null;
        }
        Object obj = ((ng5) this.g).get(cls);
        if (!cls.equals(jpr.class)) {
            return obj;
        }
        return new ybt((Set) this.f);
    }

    public ju2 i() {
        String strConcat = ((k2q) this.b) == null ? " registrationStatus" : "";
        if (((Long) this.e) == null) {
            strConcat = strConcat.concat(" expiresInSecs");
        }
        if (((Long) this.f) == null) {
            strConcat = strConcat.concat(" tokenCreationEpochInSecs");
        }
        if (strConcat.isEmpty()) {
            return new ju2((String) this.a, (k2q) this.b, (String) this.c, (String) this.d, ((Long) this.e).longValue(), ((Long) this.f).longValue(), (String) this.g);
        }
        k530.f("Missing required properties:".concat(strConcat));
        return null;
    }

    public void j(String str) {
        File file = new File((File) this.b, str);
        if (file.exists() && r(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public abo l(Class cls) {
        return f(ftr.a(cls));
    }

    public File m(String str) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        File file2 = new File(file, "native");
        file2.mkdirs();
        return file2;
    }

    public File n(String str, String str2) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public void p(Throwable th, Thread thread, final String str, String str2, long j, boolean z) {
        final boolean zEquals = str2.equals("crash");
        er6 er6Var = (er6) this.a;
        Context context = er6Var.a;
        int i = context.getResources().getConfiguration().orientation;
        k930 k930Var = er6Var.d;
        Stack stack = new Stack();
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            stack.push(cause);
        }
        q3y q3yVar = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            String localizedMessage = th2.getLocalizedMessage();
            String name = th2.getClass().getName();
            StackTraceElement[] stackTraceElementArrV = k930Var.v(th2.getStackTrace());
            q3y q3yVar2 = new q3y();
            q3yVar2.b = localizedMessage;
            q3yVar2.c = name;
            q3yVar2.d = stackTraceElementArrV;
            q3yVar2.e = q3yVar;
            q3yVar = q3yVar2;
        }
        wr2 wr2Var = new wr2();
        wr2Var.b = str2;
        wr2Var.a = j;
        wr2Var.g = (byte) (wr2Var.g | 1);
        sq6 sq6VarB = oar.a.b(context);
        int i2 = ((hs2) sq6VarB).c;
        Boolean boolValueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList arrayListA = oar.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) q3yVar.d;
        String name2 = thread.getName();
        if (name2 == null) {
            k530.j("Null name");
            return;
        }
        List listD = er6.d(stackTraceElementArr, 4);
        if (listD == null) {
            k530.j("Null frames");
            return;
        }
        arrayList.add(new ds2(name2, 4, listD));
        if (z) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it.next();
                Thread key = next.getKey();
                if (!key.equals(thread)) {
                    StackTraceElement[] stackTraceElementArrV2 = k930Var.v(next.getValue());
                    String name3 = key.getName();
                    if (name3 == null) {
                        k530.j("Null name");
                        return;
                    }
                    List listD2 = er6.d(stackTraceElementArrV2, 0);
                    if (listD2 == null) {
                        k530.j("Null frames");
                        return;
                    }
                    arrayList.add(new ds2(name3, 0, listD2));
                }
                it = it;
                k930Var = k930Var;
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        bs2 bs2VarC = er6.c(q3yVar, 0);
        cs2 cs2VarE = er6.e();
        List listA = er6Var.a();
        if (listA == null) {
            k530.j("Null binaries");
            return;
        }
        wr2Var.c = new yr2(new zr2(listUnmodifiableList, bs2VarC, null, cs2VarE, listA), null, null, boolValueOf, sq6VarB, arrayListA, i);
        wr2Var.d = er6Var.b(i);
        xr2 xr2VarA = wr2Var.a();
        fzq fzqVar = (fzq) this.d;
        lxc lxcVar = (lxc) this.e;
        final zq6 zq6VarH = h(g(xr2VarA, fzqVar, lxcVar), lxcVar);
        if (z) {
            ((hr6) this.b).d(zq6VarH, str, zEquals);
        } else {
            ((jr6) ((ko40) this.g).d).b(new Runnable() { // from class: etv
                @Override // java.lang.Runnable
                public final void run() {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                    }
                    ((hr6) this.b.b).d(zq6VarH, str, zEquals);
                }
            });
        }
    }

    public w470 t(String str, Executor executor) {
        hr2 hr2Var;
        hey heyVar;
        ArrayList<File> arrayListB = ((hr6) this.b).b();
        ArrayList<hr2> arrayList = new ArrayList();
        for (File file : arrayListB) {
            try {
                gr6 gr6Var = hr6.g;
                String strE = hr6.e(file);
                gr6Var.getClass();
                arrayList.add(new hr2(gr6.i(strE), file.getName(), file));
            } catch (IOException e) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (hr2 hr2Var2 : arrayList) {
            if (str == null || str.equals(hr2Var2.b)) {
                ga8 ga8Var = (ga8) this.c;
                if (hr2Var2.a.f == null || hr2Var2.a.g == null) {
                    i3d i3dVarB = ((x9g) this.f).b(true);
                    gr2 gr2Var = hr2Var2.a;
                    String str2 = i3dVarB.a;
                    fr2 fr2VarA = gr2Var.a();
                    fr2VarA.e = str2;
                    gr2 gr2VarA = fr2VarA.a();
                    String str3 = i3dVarB.b;
                    fr2 fr2VarA2 = gr2VarA.a();
                    fr2VarA2.f = str3;
                    hr2Var = new hr2(fr2VarA2.a(), hr2Var2.b, hr2Var2.c);
                } else {
                    hr2Var = hr2Var2;
                }
                boolean z = str != null;
                e6t e6tVar = ga8Var.a;
                synchronized (e6tVar.f) {
                    try {
                        heyVar = new hey();
                        if (z) {
                            ((AtomicInteger) e6tVar.i.c).getAndIncrement();
                            if (e6tVar.f.size() < e6tVar.e) {
                                hct hctVar = hct.l;
                                hctVar.l("Enqueueing report: " + hr2Var.b);
                                hctVar.l("Queue size: " + e6tVar.f.size());
                                e6tVar.g.execute(new c86(e6tVar, hr2Var, heyVar, false, (byte) 3));
                                hctVar.l("Closing task for report: " + hr2Var.b);
                                heyVar.d(hr2Var);
                            } else {
                                e6tVar.a();
                                String str4 = "Dropping report due to queue being full: " + hr2Var.b;
                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                    Log.d("FirebaseCrashlytics", str4, null);
                                }
                                ((AtomicInteger) e6tVar.i.d).getAndIncrement();
                                heyVar.d(hr2Var);
                            }
                        } else {
                            e6tVar.b(hr2Var, heyVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                arrayList2.add(heyVar.a.continueWith(executor, new qfu(this)));
            }
        }
        return Tasks.e(arrayList2);
    }

    public void u(k2q k2qVar) {
        if (k2qVar != null) {
            this.b = k2qVar;
        } else {
            k530.j("Null registrationStatus");
        }
    }

    public lxc(String str, lxc lxcVar, ko40 ko40Var) {
        this.d = new oh9(this, false);
        this.e = new oh9(this, true);
        this.f = new lb1((byte) 5);
        this.g = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new d2l(lxcVar);
        this.c = ko40Var;
    }
}
