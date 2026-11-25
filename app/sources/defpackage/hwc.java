package defpackage;

import android.os.AsyncTask;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hwc extends AsyncTask {
    public final String a;
    public final File b;
    public final gwc c;

    public hwc(String str, File file, gwc gwcVar) {
        str.getClass();
        this.a = str;
        this.b = file;
        this.c = gwcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Boolean] */
    public final Boolean a(String... strArr) {
        Set set = qp6.a;
        if (!set.contains(this)) {
            try {
                if (!set.contains(this)) {
                    try {
                        strArr.getClass();
                        try {
                            URL url = new URL(this.a);
                            int contentLength = ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection())).getContentLength();
                            DataInputStream dataInputStream = new DataInputStream(FirebasePerfUrlConnection.openStream(url));
                            byte[] bArr = new byte[contentLength];
                            dataInputStream.readFully(bArr);
                            dataInputStream.close();
                            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.b));
                            dataOutputStream.write(bArr);
                            dataOutputStream.flush();
                            dataOutputStream.close();
                            this = Boolean.TRUE;
                            return this;
                        } catch (Exception unused) {
                            return Boolean.FALSE;
                        }
                    } catch (Throwable th) {
                        qp6.a(this, th);
                    }
                }
            } catch (Throwable th2) {
                qp6.a(this, th2);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Boolean, java.lang.Object] */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Set set = qp6.a;
        if (!set.contains(this)) {
            try {
                if (!set.contains(this)) {
                    try {
                        this = a((String[]) objArr);
                        return this;
                    } catch (Throwable th) {
                        qp6.a(this, th);
                        return null;
                    }
                }
            } catch (Throwable th2) {
                qp6.a(this, th2);
                return null;
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (set.contains(this)) {
                return;
            }
            try {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (set.contains(this)) {
                    return;
                }
                try {
                    if (!set.contains(this) && zBooleanValue) {
                        try {
                            this.c.b(this.b);
                        } catch (Throwable th) {
                            qp6.a(this, th);
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    qp6.a(this, th2);
                    return;
                }
            } catch (Throwable th3) {
                qp6.a(this, th3);
                return;
            }
            qp6.a(this, th);
        } catch (Throwable th4) {
            qp6.a(this, th4);
        }
    }
}
