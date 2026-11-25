package defpackage;

import android.os.Environment;
import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i840 {
    public final wgw a;
    public final ja40 b;
    public final boolean c;

    public i840(wgw wgwVar) {
        this.b = ka40.K();
        this.a = wgwVar;
        this.c = ((Boolean) qb40.d.c.a(xa40.O4)).booleanValue();
    }

    public final synchronized void a(h840 h840Var) {
        if (this.c) {
            try {
                h840Var.b(this.b);
            } catch (NullPointerException e) {
                g470.A.g.h("AdMobClearcutLogger.modify", e);
            }
        }
    }

    public final synchronized void b(int i) {
        if (this.c) {
            if (((Boolean) qb40.d.c.a(xa40.P4)).booleanValue()) {
                d(i);
            } else {
                e(i);
            }
        }
    }

    public final synchronized String c(int i) {
        StringBuilder sb;
        String strA = ((ka40) this.b.c).A();
        g470.A.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strEncodeToString = Base64.encodeToString(((ka40) this.b.c()).c(), 3);
        sb = new StringBuilder("id=");
        sb.append(strA);
        sb.append(",timestamp=");
        sb.append(jElapsedRealtime);
        sb.append(",event=");
        sb.append(i - 1);
        sb.append(",data=");
        sb.append(strEncodeToString);
        sb.append("\n");
        return sb.toString();
    }

    public final synchronized void d(int i) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(new File(externalStorageDirectory, "clearcut_events.txt").getPath()), true);
            try {
                fileOutputStream.write(c(i).getBytes());
            } catch (IOException unused) {
                zvz.N("Could not write Clearcut to file.");
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                    zvz.N("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused3) {
            zvz.N("Could not find file for Clearcut");
        }
    }

    public final synchronized void e(int i) {
        ja40 ja40Var = this.b;
        ja40Var.d();
        ((ka40) ja40Var.c).E();
        ArrayList arrayListY = m170.y();
        ja40Var.d();
        ((ka40) ja40Var.c).z(arrayListY);
        byte[] bArrC = ((ka40) this.b.c()).c();
        wgw wgwVar = this.a;
        t040 t040Var = new t040(wgwVar, bArrC);
        int i2 = i - 1;
        t040Var.d = i2;
        synchronized (t040Var) {
            ((ExecutorService) wgwVar.e).execute(new o340(t040Var, (byte) 6));
        }
        zvz.N("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i2, 10))));
    }

    public i840() {
        this.b = ka40.K();
        this.c = false;
        this.a = new wgw((byte) 15);
    }
}
