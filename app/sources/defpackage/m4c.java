package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import ch.qos.logback.classic.Level;
import com.alltrails.export.route.data.repository.cleanup.ExportRoutesCleanupWorker;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m4c {
    public final nda a;
    public final yza b;
    public final n030 c;
    public final z340 d;
    public final p4c e;
    public final ofy f;

    public m4c(nda ndaVar, yza yzaVar, n030 n030Var, z340 z340Var, mr5 mr5Var, p4c p4cVar, ofy ofyVar) {
        ndaVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = ndaVar;
        this.b = yzaVar;
        this.c = n030Var;
        this.d = z340Var;
        this.e = p4cVar;
        this.f = ofyVar;
    }

    public final File a(File file, String str) {
        String str2;
        String str3;
        try {
            ect ectVar = gct.c;
            alk alkVarB = Regex.b(new Regex("(.*)\\.(\\w+)"), str);
            int i = 1;
            if (alkVarB == null || (str2 = (String) ((ykk) alkVarB.b()).get(1)) == null) {
                str2 = "alltrails_exported_route";
            }
            if (alkVarB == null || (str3 = (String) ((ykk) alkVarB.b()).get(2)) == null) {
                str3 = "gpx";
            }
            String strReplace = new Regex("[^_\\w]").replace(new Regex("\\s").replace(str2, "_"), "_");
            String str4 = new Regex("[\\w|_]+").f(strReplace) ? strReplace : "alltrails_exported_route";
            File file2 = new File(file, str4 + "." + str3);
            while (file2.exists() && i < 1000) {
                i++;
                file2 = new File(file, str4 + " (" + i + ")." + str3);
            }
            return file2;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            Object fctVar = new fct(th);
            Throwable thB = gct.b(fctVar);
            if (thB == null) {
                return null;
            }
            tfj.h(this.f.a(), "ExportRouteRepositoryImpl", "Failed to generate filename, using default", thB, null, null, 24);
            return new File(file, "alltrails_exported_route.gpx");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        l4c l4cVar;
        m4c m4cVar;
        Object objA;
        if (yk6Var instanceof l4c) {
            l4cVar = (l4c) yk6Var;
            int i = l4cVar.j;
            if ((i & Level.ALL_INT) != 0) {
                l4cVar.j = i - Level.ALL_INT;
            } else {
                l4cVar = new l4c(this, yk6Var);
            }
        } else {
            l4cVar = new l4c(this, yk6Var);
        }
        Object obj = l4cVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l4cVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            m4cVar = this;
            ii1 ii1Var = new ii1(m4cVar, j, continuation, (byte) 8);
            mf9 mf9Var = new mf9((Object) m4cVar, continuation, (byte) 15);
            l4cVar.j = 1;
            objA = m4cVar.b.a(ii1Var, mf9Var, l4cVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
            m4cVar = this;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.h(m4cVar.f.a(), "ExportRouteRepositoryImpl", "Failed to write file", thB, null, null, 24);
            return i4c.a;
        }
        k4c k4cVar = (k4c) objA;
        oh9 oh9Var = new oh9(ExportRoutesCleanupWorker.class);
        oh9Var.j(10L);
        ((Set) oh9Var.d).add("ExportRoutesCleanupWorkerScheduler");
        HashMap map = new HashMap();
        map.put("WORKER_CLASS_KEY", "ExportRoutesCleanupWorker");
        z58 z58Var = new z58(map);
        z58.e(z58Var);
        ((t930) oh9Var.b).e = z58Var;
        o8o o8oVarB = oh9Var.b();
        p4c p4cVar = m4cVar.e;
        y830 y830Var = (y830) p4cVar.d.get();
        ((duy) p4cVar.e).getClass();
        y830Var.c(d6e.i(System.currentTimeMillis(), "clean_exported_gpx_routes-"), v1b.REPLACE, o8oVarB);
        return k4cVar;
    }

    public final k4c c(File file, String str, byte[] bArr) {
        Object fctVar;
        i4c i4cVar = i4c.a;
        ofy ofyVar = this.f;
        try {
            ect ectVar = gct.c;
            if (file != null) {
                if (!file.exists()) {
                    file.mkdirs();
                }
                File fileA = a(file, str);
                tfj.c(ofyVar.a(), "ExportRouteRepositoryImpl", "Writing to downloads directory at " + fileA.getPath(), null, 12);
                FileOutputStream fileOutputStream = new FileOutputStream(fileA);
                try {
                    fileOutputStream.write(bArr);
                    Unit unit = Unit.a;
                    fileOutputStream.close();
                    tfj.c(ofyVar.a(), "ExportRouteRepositoryImpl", "Exported file successfully to " + fileA.getPath(), null, 12);
                    URI uri = fileA.toURI();
                    uri.getClass();
                    fctVar = new j4c(uri);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(fileOutputStream, th);
                        throw th2;
                    }
                }
            } else {
                tfj.h(ofyVar.a(), "ExportRouteRepositoryImpl", "Export file directory was not available", null, null, null, 28);
                fctVar = i4cVar;
            }
        } catch (Throwable th3) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th3);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return (k4c) fctVar;
        }
        tfj.h(ofyVar.a(), "ExportRouteRepositoryImpl", "Problem exporting file to downloads directory", thB, null, null, 24);
        return i4cVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public final void d(byte[] bArr, String str, String str2) {
        Unit unit;
        ContentResolver contentResolverV = this.d.v();
        if (contentResolverV != null) {
            int i = Build.VERSION.SDK_INT;
            ofy ofyVar = this.f;
            if (i < 29) {
                tfj.c(ofyVar.a(), "ExportRouteRepositoryImpl", "Device API < 29, exporting file directly to downloads directory", null, 12);
                c(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), str, bArr);
                return;
            }
            tfj.c(ofyVar.a(), "ExportRouteRepositoryImpl", "Export file to media store", null, 12);
            str.getClass();
            str2.getClass();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
            Uri uriInsert = contentResolverV.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                tfj.c(ofyVar.a(), "ExportRouteRepositoryImpl", "ContentResolver URI was null, aborting", null, 12);
            } else {
                OutputStream outputStreamOpenOutputStream = contentResolverV.openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.write(bArr);
                        outputStreamOpenOutputStream.flush();
                        Unit unit2 = Unit.a;
                        outputStreamOpenOutputStream.close();
                        unit = Unit.a;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(outputStreamOpenOutputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    unit = null;
                }
                if (unit == null) {
                    tfj.c(ofyVar.a(), "ExportRouteRepositoryImpl", "ContentResolver URI was null, aborting", null, 12);
                }
            }
            Unit unit3 = Unit.a;
        }
    }
}
