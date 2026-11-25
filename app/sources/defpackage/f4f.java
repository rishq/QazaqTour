package defpackage;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f4f extends AsyncTask {
    public final g4f a;
    public Exception b;

    public f4f(g4f g4fVar) {
        this.a = g4fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Set set = qp6.a;
        if (!set.contains(this)) {
            try {
                boolean zContains = set.contains(this);
                this = this;
                if (!zContains) {
                    try {
                        Void[] voidArr = (Void[]) objArr;
                        boolean zContains2 = set.contains(this);
                        this = this;
                        if (!zContains2) {
                            try {
                                boolean zContains3 = set.contains(this);
                                this = this;
                                if (!zContains3) {
                                    try {
                                        voidArr.getClass();
                                        try {
                                            g4f g4fVar = this.a;
                                            String str = e4f.j;
                                            this = jq6.z(g4fVar);
                                            return this;
                                        } catch (Exception e) {
                                            this.b = e;
                                            this = this;
                                            return null;
                                        }
                                    } catch (Throwable th) {
                                        qp6.a(this, th);
                                        this = this;
                                        return null;
                                    }
                                }
                            } catch (Throwable th2) {
                                qp6.a(this, th2);
                                this = this;
                                return null;
                            }
                        }
                    } catch (Throwable th3) {
                        qp6.a(this, th3);
                        this = this;
                        return null;
                    }
                }
            } catch (Throwable th4) {
                qp6.a(this, th4);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [y8c] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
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
                List list = (List) obj;
                if (set.contains(this)) {
                    return;
                }
                try {
                    boolean zContains = set.contains(this);
                    this = this;
                    if (!zContains) {
                        try {
                            list.getClass();
                            super.onPostExecute(list);
                            Exception exc = this.b;
                            this = this;
                            if (exc != null) {
                                String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                                this = y8c.a;
                                this = this;
                            }
                        } catch (Throwable th) {
                            qp6.a(this, th);
                            this = this;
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

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        g4f g4fVar = this.a;
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (set.contains(this)) {
                return;
            }
            try {
                super.onPreExecute();
                y8c y8cVar = y8c.a;
                if (g4fVar.b == null) {
                    g4fVar.b = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
                    return;
                }
                return;
            } catch (Throwable th) {
                qp6.a(this, th);
                return;
            }
            qp6.a(this, th);
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }

    public final String toString() {
        return "{RequestAsyncTask:  connection: null, requests: " + this.a + "}";
    }
}
