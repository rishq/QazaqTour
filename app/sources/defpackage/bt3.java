package defpackage;

import androidx.media3.datasource.cache.Cache$CacheException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bt3 {
    public final tbw a;
    public final long b;
    public j98 c;
    public long d;
    public File e;
    public OutputStream f;
    public long g;
    public long h;
    public pdt i;

    public bt3(tbw tbwVar) {
        tbwVar.getClass();
        this.a = tbwVar;
        this.b = 5242880L;
    }

    public final void a() {
        OutputStream outputStream = this.f;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            va20.h(this.f);
            this.f = null;
            File file = this.e;
            this.e = null;
            tbw tbwVar = this.a;
            long j = this.g;
            synchronized (tbwVar) {
                boolean z = true;
                ln1.F(!tbwVar.i);
                if (file.exists()) {
                    if (j == 0) {
                        file.delete();
                        return;
                    }
                    ubw ubwVarB = ubw.b(file, j, -9223372036854775807L, tbwVar.c);
                    ubwVarB.getClass();
                    su3 su3VarI = tbwVar.c.i(ubwVarB.b);
                    su3VarI.getClass();
                    ln1.F(su3VarI.c(ubwVarB.c, ubwVarB.d));
                    long jA = wg6.a(su3VarI.e);
                    if (jA != -1) {
                        if (ubwVarB.c + ubwVarB.d > jA) {
                            z = false;
                        }
                        ln1.F(z);
                    }
                    if (tbwVar.d == null) {
                        tbwVar.a(ubwVarB);
                        tbwVar.c.I();
                        tbwVar.notifyAll();
                        return;
                    }
                    try {
                        tbwVar.d.z(ubwVarB.d, ubwVarB.g, file.getName());
                        tbwVar.a(ubwVarB);
                        try {
                            tbwVar.c.I();
                            tbwVar.notifyAll();
                            return;
                        } catch (IOException e) {
                            throw new Cache$CacheException(e);
                        }
                    } catch (IOException e2) {
                        throw new Cache$CacheException(e2);
                    }
                    throw th;
                }
            }
        } catch (Throwable th) {
            va20.h(this.f);
            this.f = null;
            File file2 = this.e;
            this.e = null;
            file2.delete();
            throw th;
        }
    }

    public final void b(j98 j98Var) {
        File fileC;
        long j = j98Var.g;
        long jMin = j == -1 ? -1L : Math.min(j - this.h, this.d);
        tbw tbwVar = this.a;
        String str = j98Var.h;
        String str2 = va20.a;
        long j2 = j98Var.f + this.h;
        synchronized (tbwVar) {
            try {
                ln1.F(!tbwVar.i);
                tbwVar.c();
                su3 su3VarI = tbwVar.c.i(str);
                su3VarI.getClass();
                ln1.F(su3VarI.c(j2, jMin));
                if (!tbwVar.a.exists()) {
                    tbw.d(tbwVar.a);
                    tbwVar.k();
                }
                m2i m2iVar = tbwVar.b;
                if (jMin != -1) {
                    m2iVar.a(tbwVar, jMin);
                } else {
                    m2iVar.getClass();
                }
                File file = new File(tbwVar.a, Integer.toString(tbwVar.f.nextInt(10)));
                if (!file.exists()) {
                    tbw.d(file);
                }
                fileC = ubw.c(file, su3VarI.a, j2, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = fileC;
        FileOutputStream fileOutputStream = new FileOutputStream(this.e);
        pdt pdtVar = this.i;
        if (pdtVar == null) {
            this.i = new pdt(fileOutputStream, 20480);
        } else {
            pdtVar.a(fileOutputStream);
        }
        this.f = this.i;
        this.g = 0L;
    }
}
