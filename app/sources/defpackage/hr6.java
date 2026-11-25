package defpackage;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hr6 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final gr6 g = new gr6();
    public static final tp6 h = new tp6((byte) 1);
    public static final sp6 i = new sp6((byte) 2);
    public final AtomicInteger a = new AtomicInteger(0);
    public final lxc b;
    public final dr5 c;
    public final up6 d;

    public hr6(lxc lxcVar, dr5 dr5Var, up6 up6Var) {
        this.b = lxcVar;
        this.c = dr5Var;
        this.d = up6Var;
    }

    public static void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String e(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void f(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        lxc lxcVar = this.b;
        arrayList.addAll(lxc.s(((File) lxcVar.f).listFiles()));
        arrayList.addAll(lxc.s(((File) lxcVar.g).listFiles()));
        tp6 tp6Var = h;
        Collections.sort(arrayList, tp6Var);
        List listS = lxc.s(((File) lxcVar.e).listFiles());
        Collections.sort(listS, tp6Var);
        arrayList.addAll(listS);
        return arrayList;
    }

    public final NavigableSet c() {
        return new TreeSet(lxc.s(((File) this.b.d).list())).descendingSet();
    }

    public final void d(zq6 zq6Var, String str, boolean z) {
        lxc lxcVar = this.b;
        int i2 = this.c.g().a.a;
        g.getClass();
        try {
            f(lxcVar.n(str, d6e.B("event", String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement())), z ? "_" : "")), gr6.a.e(zq6Var));
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        sp6 sp6Var = new sp6((byte) 3);
        File file = new File((File) lxcVar.d, str);
        file.mkdirs();
        List<File> listS = lxc.s(file.listFiles(sp6Var));
        Collections.sort(listS, new tp6((byte) 2));
        int size = listS.size();
        for (File file2 : listS) {
            if (size <= i2) {
                return;
            }
            lxc.r(file2);
            size--;
        }
    }
}
