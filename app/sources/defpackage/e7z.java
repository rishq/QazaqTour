package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e7z {
    public final Context a;
    public final k2l b;
    public final g1f c;
    public final FirebaseMessaging d;
    public final ScheduledThreadPoolExecutor f;
    public final c7z h;
    public final j52 e = new j52(0);
    public boolean g = false;

    public e7z(FirebaseMessaging firebaseMessaging, k2l k2lVar, c7z c7zVar, g1f g1fVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.d = firebaseMessaging;
        this.b = k2lVar;
        this.h = c7zVar;
        this.c = g1fVar;
        this.a = context;
        this.f = scheduledThreadPoolExecutor;
    }

    public static void a(Task task) throws IOException {
        try {
            Tasks.a(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e2);
            }
            throw ((RuntimeException) cause);
        }
    }

    public final void b(String str) throws IOException {
        String strBlockingGetToken = this.d.blockingGetToken();
        g1f g1fVar = this.c;
        g1fVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/".concat(str));
        bundle.putString("delete", "1");
        a(g1fVar.a(g1fVar.c(strBlockingGetToken, "/topics/".concat(str), bundle)));
    }

    public final w470 c(x6z x6zVar) {
        ArrayDeque arrayDeque;
        c7z c7zVar = this.h;
        synchronized (c7zVar) {
            c9j c9jVar = c7zVar.a;
            String str = x6zVar.c;
            c9jVar.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains(",")) {
                synchronized (((ArrayDeque) c9jVar.d)) {
                    if (((ArrayDeque) c9jVar.d).add(str)) {
                        ((ScheduledThreadPoolExecutor) c9jVar.e).execute(new vke(c9jVar, (byte) 27));
                    }
                }
            }
        }
        hey heyVar = new hey();
        synchronized (this.e) {
            try {
                String str2 = x6zVar.c;
                if (this.e.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.e.get(str2);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.e.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(heyVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return heyVar.a;
    }

    public final synchronized void d(boolean z) {
        this.g = z;
    }

    public final void e() {
        boolean z;
        if (this.h.a() != null) {
            synchronized (this) {
                z = this.g;
            }
            if (z) {
                return;
            }
            g(0L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b3 A[Catch: IOException -> 0x0063, TryCatch #1 {IOException -> 0x0063, blocks: (B:15:0x002b, B:32:0x00b3, B:34:0x00bb, B:20:0x003d, B:22:0x0045, B:24:0x0050, B:27:0x0066, B:29:0x006e, B:31:0x00a0), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb A[Catch: IOException -> 0x0063, TRY_LEAVE, TryCatch #1 {IOException -> 0x0063, blocks: (B:15:0x002b, B:32:0x00b3, B:34:0x00bb, B:20:0x003d, B:22:0x0045, B:24:0x0050, B:27:0x0066, B:29:0x006e, B:31:0x00a0), top: B:86:0x002b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00bb, please report this as an issue */
    public final boolean f() throws IOException {
        x6z x6zVarA;
        while (true) {
            synchronized (this) {
                try {
                    x6zVarA = this.h.a();
                    if (x6zVarA == null) {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                String str = x6zVarA.b;
                String str2 = x6zVarA.a;
                int iHashCode = str.hashCode();
                if (iHashCode != 83) {
                    if (iHashCode == 85 && str.equals("U")) {
                        b(str2);
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                        }
                    } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Unknown topic operation" + x6zVarA + ".");
                    }
                } else if (str.equals("S")) {
                    g1f g1fVar = this.c;
                    String strBlockingGetToken = this.d.blockingGetToken();
                    g1fVar.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("gcm.topic", "/topics/".concat(str2));
                    a(g1fVar.a(g1fVar.c(strBlockingGetToken, "/topics/".concat(str2), bundle)));
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                    }
                } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Unknown topic operation" + x6zVarA + ".");
                }
                c7z c7zVar = this.h;
                synchronized (c7zVar) {
                    try {
                        c9j c9jVar = c7zVar.a;
                        String str3 = x6zVarA.c;
                        synchronized (((ArrayDeque) c9jVar.d)) {
                            try {
                                if (((ArrayDeque) c9jVar.d).remove(str3)) {
                                    ((ScheduledThreadPoolExecutor) c9jVar.e).execute(new vke(c9jVar, (byte) 27));
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                synchronized (this.e) {
                    try {
                        String str4 = x6zVarA.c;
                        if (this.e.containsKey(str4)) {
                            ArrayDeque arrayDeque = (ArrayDeque) this.e.get(str4);
                            hey heyVar = (hey) arrayDeque.poll();
                            if (heyVar != null) {
                                heyVar.b(null);
                            }
                            if (arrayDeque.isEmpty()) {
                                this.e.remove(str4);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (IOException e) {
                if (!"SERVICE_NOT_AVAILABLE".equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e.getMessage())) {
                    if (e.getMessage() != null) {
                        throw e;
                    }
                    Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                    return false;
                }
                Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
                return false;
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "topic sync succeeded");
        }
        return true;
    }

    public final void g(long j) {
        this.f.schedule(new g7z(this, this.a, this.b, Math.min(Math.max(30L, 2 * j), 28800L)), j, TimeUnit.SECONDS);
        d(true);
    }
}
