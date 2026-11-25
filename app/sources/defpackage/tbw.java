package defpackage;

import android.database.SQLException;
import android.os.ConditionVariable;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.datasource.cache.Cache$CacheException;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tbw {
    public static final HashSet k = new HashSet();
    public final File a;
    public final m2i b;
    public final k3l c;
    public final i550 d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public boolean i;
    public Cache$CacheException j;

    public tbw(File file, m2i m2iVar, z1x z1xVar) {
        boolean zAdd;
        k3l k3lVar = new k3l(z1xVar, file);
        i550 i550Var = new i550(z1xVar);
        synchronized (tbw.class) {
            zAdd = k.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            k530.f(rr4.i(file, "Another SimpleCache instance uses the folder: "));
            throw null;
        }
        this.a = file;
        this.b = m2iVar;
        this.c = k3lVar;
        this.d = i550Var;
        this.e = new HashMap();
        this.f = new Random();
        this.g = true;
        this.h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new sbw(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void d(File file) throws Cache$CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        sm30.t("SimpleCache", str);
        throw new Cache$CacheException(str);
    }

    public static synchronized void n(File file) {
        k.remove(file.getAbsoluteFile());
    }

    public final void a(ubw ubwVar) {
        String str = ubwVar.b;
        this.c.l(str).c.add(ubwVar);
        ArrayList arrayList = (ArrayList) this.e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((m2i) arrayList.get(size)).b(this, ubwVar);
            }
        }
        this.b.b(this, ubwVar);
    }

    public final synchronized void b(String str, zk60 zk60Var) {
        ln1.F(!this.i);
        c();
        k3l k3lVar = this.c;
        su3 su3VarL = k3lVar.l(str);
        xl8 xl8Var = su3VarL.e;
        xl8 xl8VarB = xl8Var.b(zk60Var);
        su3VarL.e = xl8VarB;
        if (!xl8VarB.equals(xl8Var)) {
            ((tu3) k3lVar.g).b(su3VarL);
        }
        try {
            this.c.I();
        } catch (IOException e) {
            throw new Cache$CacheException(e);
        }
    }

    public final synchronized void c() {
        Cache$CacheException cache$CacheException = this.j;
        if (cache$CacheException != null) {
            throw cache$CacheException;
        }
    }

    public final synchronized long e(long j, long j2, String str) {
        su3 su3VarI;
        ln1.F(!this.i);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        su3VarI = this.c.i(str);
        return su3VarI != null ? su3VarI.a(j, j2) : -j2;
    }

    public final synchronized xl8 f(String str) {
        su3 su3VarI;
        ln1.F(!this.i);
        su3VarI = this.c.i(str);
        return su3VarI != null ? su3VarI.e : xl8.c;
    }

    public final void g() {
        long jAbs;
        k3l k3lVar = this.c;
        File file = this.a;
        if (!file.exists()) {
            try {
                d(file);
            } catch (Cache$CacheException e) {
                this.j = e;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            sm30.t("SimpleCache", str);
            this.j = new Cache$CacheException(str);
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                jAbs = -1;
                break;
            }
            File file2 = fileArrListFiles[i];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    jAbs = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    sm30.t("SimpleCache", "Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i++;
        }
        this.h = jAbs;
        if (jAbs == -1) {
            try {
                long jNextLong = new SecureRandom().nextLong();
                jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
                File file3 = new File(file, d6e.m(Long.toString(jAbs, 16), ".uid"));
                if (!file3.createNewFile()) {
                    k530.n(rr4.i(file3, "Failed to create UID file: "));
                    jAbs = 0;
                }
                this.h = jAbs;
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + file;
                sm30.u("SimpleCache", str2, e2);
                this.j = new Cache$CacheException(str2, e2);
                return;
            }
        }
        try {
            k3lVar.n(jAbs);
            i550 i550Var = this.d;
            if (i550Var != null) {
                i550Var.k(this.h);
                HashMap mapI = i550Var.i();
                h(file, true, fileArrListFiles, mapI);
                i550Var.x(mapI.keySet());
            } else {
                h(file, true, fileArrListFiles, null);
            }
            oc10 it = cgg.t(((HashMap) k3lVar.c).keySet()).iterator();
            while (it.hasNext()) {
                k3lVar.u((String) it.next());
            }
            try {
                k3lVar.I();
            } catch (IOException e3) {
                sm30.u("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + file;
            sm30.u("SimpleCache", str3, e4);
            this.j = new Cache$CacheException(str3, e4);
        }
    }

    public final void h(File file, boolean z, File[] fileArr, Map map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                h(file2, false, file2.listFiles(), map);
            } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                lt3 lt3Var = map != null ? (lt3) map.remove(name) : null;
                if (lt3Var != null) {
                    j = lt3Var.a;
                    j2 = lt3Var.b;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                ubw ubwVarB = ubw.b(file2, j, j2, this.c);
                if (ubwVarB != null) {
                    a(ubwVarB);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void i(ubw ubwVar) {
        ln1.F(!this.i);
        su3 su3VarI = this.c.i(ubwVar.b);
        su3VarI.getClass();
        long j = ubwVar.c;
        ArrayList arrayList = su3VarI.d;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((ru3) arrayList.get(i)).a == j) {
                arrayList.remove(i);
                this.c.u(su3VarI.b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    public final void j(ubw ubwVar) {
        String str = ubwVar.b;
        long j = ubwVar.d;
        File file = ubwVar.f;
        k3l k3lVar = this.c;
        su3 su3VarI = k3lVar.i(str);
        if (su3VarI == null || !su3VarI.c.remove(ubwVar)) {
            return;
        }
        if (file != null) {
            file.delete();
        }
        i550 i550Var = this.d;
        if (i550Var != null) {
            file.getClass();
            String name = file.getName();
            try {
                ((String) i550Var.d).getClass();
                try {
                    ((z1x) i550Var.c).getWritableDatabase().delete((String) i550Var.d, "name = ?", new String[]{name});
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            } catch (IOException unused) {
                jg3.m("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        k3lVar.u(su3VarI.b);
        ArrayList arrayList = (ArrayList) this.e.get(ubwVar.b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                m2i m2iVar = (m2i) arrayList.get(size);
                m2iVar.a.remove(ubwVar);
                m2iVar.b -= j;
            }
        }
        m2i m2iVar2 = this.b;
        m2iVar2.a.remove(ubwVar);
        m2iVar2.b -= j;
    }

    public final void k() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.c.c).values()).iterator();
        while (it.hasNext()) {
            for (ubw ubwVar : ((su3) it.next()).c) {
                File file = ubwVar.f;
                file.getClass();
                if (file.length() != ubwVar.d) {
                    arrayList.add(ubwVar);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            j((ubw) arrayList.get(i));
        }
    }

    public final synchronized ubw l(long j, long j2, String str) {
        long j3;
        ubw ubwVarB;
        ln1.F(!this.i);
        c();
        su3 su3VarI = this.c.i(str);
        if (su3VarI != null) {
            j3 = j;
            while (true) {
                ubwVarB = su3VarI.b(j3, j2);
                if (!ubwVarB.e) {
                    break;
                }
                File file = ubwVarB.f;
                file.getClass();
                if (file.length() == ubwVarB.d) {
                    break;
                }
                k();
            }
        } else {
            j3 = j;
            ubwVarB = new ubw(str, j3, j2, -9223372036854775807L, null);
        }
        if (ubwVarB.e) {
            return m(str, ubwVarB);
        }
        su3 su3VarL = this.c.l(str);
        long j4 = ubwVarB.d;
        ArrayList arrayList = su3VarL.d;
        for (int i = 0; i < arrayList.size(); i++) {
            ru3 ru3Var = (ru3) arrayList.get(i);
            long j5 = ru3Var.a;
            if (j5 <= j3) {
                long j6 = ru3Var.b;
                if (j6 == -1 || j5 + j6 > j3) {
                    return null;
                }
            } else {
                if (j4 == -1 || j3 + j4 > j5) {
                    return null;
                }
            }
        }
        arrayList.add(new ru3(j3, j4));
        return ubwVarB;
    }

    public final ubw m(String str, ubw ubwVar) {
        boolean z;
        File file;
        long j = ubwVar.d;
        File file2 = ubwVar.f;
        if (!this.g) {
            return ubwVar;
        }
        file2.getClass();
        String name = file2.getName();
        long j2 = ubwVar.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        i550 i550Var = this.d;
        if (i550Var != null) {
            try {
                i550Var.z(j2, jCurrentTimeMillis, name);
            } catch (IOException unused) {
                jCurrentTimeMillis = jCurrentTimeMillis;
                sm30.I("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        su3 su3VarI = this.c.i(str);
        su3VarI.getClass();
        TreeSet treeSet = su3VarI.c;
        ln1.F(treeSet.remove(ubwVar));
        file2.getClass();
        if (z) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileC = ubw.c(parentFile, su3VarI.a, ubwVar.c, jCurrentTimeMillis);
            if (file2.renameTo(fileC)) {
                file = fileC;
            } else {
                sm30.I("CachedContent", "Failed to rename " + file2 + " to " + fileC);
                file = file2;
            }
        } else {
            file = file2;
        }
        ln1.F(ubwVar.e);
        ubw ubwVar2 = new ubw(ubwVar.b, ubwVar.c, ubwVar.d, jCurrentTimeMillis, file);
        treeSet.add(ubwVar2);
        ArrayList arrayList = (ArrayList) this.e.get(ubwVar.b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                m2i m2iVar = (m2i) arrayList.get(size);
                m2iVar.a.remove(ubwVar);
                m2iVar.b -= j;
                m2iVar.b(this, ubwVar2);
            }
        }
        m2i m2iVar2 = this.b;
        m2iVar2.a.remove(ubwVar);
        m2iVar2.b -= j;
        m2iVar2.b(this, ubwVar2);
        return ubwVar2;
    }
}
