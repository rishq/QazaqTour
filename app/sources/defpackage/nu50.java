package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.io.FileWalkDirection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nu50 implements iyo, zv30 {
    public static final nu50 c = new nu50();
    public Context b;

    public nu50(Context context, byte b) {
        switch (b) {
            case 2:
                context.getClass();
                this.b = context;
                break;
            case 3:
            case 4:
            default:
                context.getClass();
                this.b = context;
                break;
            case 5:
                context.getClass();
                this.b = context;
                break;
            case 6:
                cn1.y(context, "Context can not be null");
                this.b = context;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0073, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(androidx.media3.common.a r5) {
        /*
            java.lang.String r0 = r5.p
            r1 = 0
            if (r0 == 0) goto L7f
            boolean r0 = defpackage.b4l.k(r0)
            if (r0 != 0) goto Ld
            goto L7f
        Ld:
            java.lang.String r5 = r5.p
            java.lang.String r0 = defpackage.va20.a
            r5.getClass()
            int r0 = r5.hashCode()
            r2 = 4
            r3 = 1
            r4 = -1
            switch(r0) {
                case -1487656890: goto L61;
                case -1487464693: goto L56;
                case -1487464690: goto L4b;
                case -1487394660: goto L40;
                case -1487018032: goto L35;
                case -879272239: goto L2a;
                case -879258763: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L6b
        L1f:
            java.lang.String r0 = "image/png"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L28
            goto L6b
        L28:
            r4 = 6
            goto L6b
        L2a:
            java.lang.String r0 = "image/bmp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L33
            goto L6b
        L33:
            r4 = 5
            goto L6b
        L35:
            java.lang.String r0 = "image/webp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L3e
            goto L6b
        L3e:
            r4 = r2
            goto L6b
        L40:
            java.lang.String r0 = "image/jpeg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L49
            goto L6b
        L49:
            r4 = 3
            goto L6b
        L4b:
            java.lang.String r0 = "image/heif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L54
            goto L6b
        L54:
            r4 = 2
            goto L6b
        L56:
            java.lang.String r0 = "image/heic"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L5f
            goto L6b
        L5f:
            r4 = r3
            goto L6b
        L61:
            java.lang.String r0 = "image/avif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L6a
            goto L6b
        L6a:
            r4 = r1
        L6b:
            switch(r4) {
                case 0: goto L6f;
                case 1: goto L75;
                case 2: goto L75;
                case 3: goto L75;
                case 4: goto L75;
                case 5: goto L75;
                case 6: goto L75;
                default: goto L6e;
            }
        L6e:
            goto L7a
        L6f:
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r5 < r0) goto L7a
        L75:
            int r5 = defpackage.f63.b(r2, r1, r1, r1)
            return r5
        L7a:
            int r5 = defpackage.f63.b(r3, r1, r1, r1)
            return r5
        L7f:
            int r5 = defpackage.f63.b(r1, r1, r1, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu50.c(androidx.media3.common.a):int");
    }

    public static qik d(File file, String str) {
        File file2;
        txc txcVar = new txc(ayc.f(file, FileWalkDirection.TOP_DOWN));
        long length = 0;
        int i = 0;
        while (true) {
            long j = length;
            do {
                if (!txcVar.hasNext()) {
                    String absolutePath = file.getAbsolutePath();
                    absolutePath.getClass();
                    return new qik(j, str, absolutePath, i);
                }
                file2 = (File) txcVar.next();
            } while (!file2.isFile());
            length = file2.length() + j;
            i++;
        }
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        myo myoVar = (myo) obj;
        myoVar.getClass();
        return new cg20(this.b, myoVar.b);
    }

    public vei a() {
        Object fctVar;
        Context context = this.b;
        List<Pair> listJ = iz4.j(new Pair("files", context.getFilesDir()), new Pair("cache", context.getCacheDir()), new Pair("no_backup", context.getNoBackupFilesDir()), new Pair("data", context.getDataDir()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        vei veiVarB = a.b();
        for (Pair pair : listJ) {
            String str = (String) pair.b;
            File file = new File((File) pair.c, ".mapbox");
            if (!file.isDirectory()) {
                file = null;
            }
            if (file != null) {
                try {
                    ect ectVar = gct.c;
                    fctVar = file.getCanonicalPath();
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                String absolutePath = file.getAbsolutePath();
                if (fctVar instanceof fct) {
                    fctVar = absolutePath;
                }
                fctVar.getClass();
                if (linkedHashSet.add((String) fctVar)) {
                    File[] fileArrListFiles = file.listFiles();
                    List<File> listP = fileArrListFiles != null ? w52.P(fileArrListFiles, new lff((byte) 23)) : null;
                    if (listP == null) {
                        listP = y9a.b;
                    }
                    if (listP.isEmpty()) {
                        veiVarB.add(d(file, str + "/.mapbox"));
                    } else {
                        for (File file2 : listP) {
                            file2.getClass();
                            veiVarB.add(d(file2, str + "/.mapbox/" + file2.getName()));
                        }
                    }
                }
            }
        }
        return a.a(veiVarB);
    }

    @Override // defpackage.zv30
    public Object b() {
        File file = new File(new File(this.b.getFilesDir(), "wearos_assets"), "streamtmp");
        file.mkdirs();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
        return file;
    }

    public boolean e(Intent intent) {
        cn1.y(intent, "Intent can not be null");
        return !this.b.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        myo myoVar = (myo) obj;
        myoVar.getClass();
        cg20 cg20Var = u7fVar instanceof cg20 ? (cg20) u7fVar : null;
        if (cg20Var != null) {
            Context context = this.b;
            int i = myoVar.b;
            context.getClass();
            cg20Var.e = context.getResources().getDimension(i);
        }
        return Unit.a;
    }

    public /* synthetic */ nu50(Context context, short s) {
        this.b = context;
    }
}
