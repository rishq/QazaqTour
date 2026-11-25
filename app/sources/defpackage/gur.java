package defpackage;

import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gur implements swc {
    public static final Charset d = Charset.forName("UTF-8");
    public final File b;
    public fur c;

    public gur(File file) {
        this.b = file;
    }

    @Override // defpackage.swc
    public final void a() {
        p45.t(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    public final void b() {
        File file = this.b;
        if (this.c == null) {
            try {
                this.c = new fur(file);
            } catch (IOException e) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
            }
        }
    }

    @Override // defpackage.swc
    public final String l() {
        byte[] bArrN = n();
        if (bArrN != null) {
            return new String(bArrN, d);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @Override // defpackage.swc
    public final byte[] n() {
        ih3 ih3Var;
        if (this.b.exists()) {
            b();
            fur furVar = this.c;
            if (furVar == null) {
                ih3Var = null;
            } else {
                int[] iArr = {0};
                byte[] bArr = new byte[furVar.m()];
                try {
                    this.c.c(new z930(bArr, iArr, (byte) 17));
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e);
                }
                ih3Var = new ih3(iArr[0], bArr);
            }
        } else {
            ih3Var = null;
        }
        if (ih3Var == null) {
            return null;
        }
        int i = ih3Var.b;
        byte[] bArr2 = new byte[i];
        System.arraycopy((byte[]) ih3Var.c, 0, bArr2, 0, i);
        return bArr2;
    }

    @Override // defpackage.swc
    public final void s() {
        a();
        this.b.delete();
    }

    @Override // defpackage.swc
    public final void z(long j, String str) {
        b();
        if (this.c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > 16384) {
                str = "...".concat(str.substring(str.length() - 16384));
            }
            this.c.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", ServerSentEventKt.SPACE).replaceAll("\n", ServerSentEventKt.SPACE)).getBytes(d));
            while (!this.c.e() && this.c.m() > 65536) {
                this.c.h();
            }
        } catch (IOException e) {
            Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e);
        }
    }
}
