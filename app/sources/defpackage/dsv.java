package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dsv extends Handler {
    public boolean a;
    public long b;
    public final ArrayList c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsv(Looper looper) {
        super(looper);
        looper.getClass();
        this.c = new ArrayList();
    }

    public final void a(Messenger messenger) {
        if (this.a) {
            Object objB = a3d.c().b(yrv.class);
            objB.getClass();
            c(messenger, ((yrv) objB).b().a);
            return;
        }
        Object objB2 = a3d.c().b(jrv.class);
        objB2.getClass();
        o4d o4dVar = (o4d) ((orv) ((jrv) objB2)).c.get();
        String str = o4dVar != null ? o4dVar.a : null;
        Log.d("SessionLifecycleService", "App has not yet foregrounded. Using previously stored session: " + str);
        if (str != null) {
            c(messenger, str);
        }
    }

    public final void b() {
        Object objB = a3d.c().b(yrv.class);
        objB.getClass();
        yrv yrvVar = (yrv) objB;
        int i = yrvVar.d + 1;
        yrvVar.d = i;
        String strA = i == 0 ? yrvVar.c : yrvVar.a();
        String str = yrvVar.c;
        int i2 = yrvVar.d;
        yrvVar.a.getClass();
        yrvVar.e = new prv(System.currentTimeMillis() * 1000, strA, str, i2);
        yrvVar.b();
        StringBuilder sb = new StringBuilder("Generated new session ");
        Object objB2 = a3d.c().b(yrv.class);
        objB2.getClass();
        sb.append(((yrv) objB2).b().a);
        Log.d("SessionLifecycleService", sb.toString());
        StringBuilder sb2 = new StringBuilder("Broadcasting new session: ");
        Object objB3 = a3d.c().b(yrv.class);
        objB3.getClass();
        sb2.append(((yrv) objB3).b());
        Log.d("SessionLifecycleService", sb2.toString());
        Object objB4 = a3d.c().b(urv.class);
        objB4.getClass();
        Object objB5 = a3d.c().b(yrv.class);
        objB5.getClass();
        wrv wrvVar = (wrv) ((urv) objB4);
        Continuation continuation = null;
        ln1.f0(al6.J(wrvVar.e), null, null, new vc1(wrvVar, ((yrv) objB5).b(), continuation, (byte) 10), 3);
        for (Messenger messenger : new ArrayList(this.c)) {
            messenger.getClass();
            a(messenger);
        }
        Object objB6 = a3d.c().b(jrv.class);
        objB6.getClass();
        Object objB7 = a3d.c().b(yrv.class);
        objB7.getClass();
        String str2 = ((yrv) objB7).b().a;
        orv orvVar = (orv) ((jrv) objB6);
        str2.getClass();
        ln1.f0(al6.J(orvVar.b), null, null, new g5t((Object) orvVar, (Object) str2, continuation, (byte) 27), 3);
    }

    public final void c(Messenger messenger, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("SessionUpdateExtra", str);
            Message messageObtain = Message.obtain(null, 3, 0, 0);
            messageObtain.setData(bundle);
            messenger.send(messageObtain);
        } catch (DeadObjectException unused) {
            Log.d("SessionLifecycleService", "Removing dead client from list: " + messenger);
            this.c.remove(messenger);
        } catch (Exception e) {
            Log.w("SessionLifecycleService", "Unable to push new session to " + messenger + CoreConstants.DOT, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x011f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0129  */
    /* JADX WARN: Code duplicated, block: B:35:0x012d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0140  */
    /* JADX WARN: Code duplicated, block: B:42:0x014f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0170  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        hqv hqvVar;
        Integer num;
        long jG0;
        message.getClass();
        if (this.b > message.getWhen()) {
            Log.d("SessionLifecycleService", "Ignoring old message from " + message.getWhen() + " which is older than " + this.b + CoreConstants.DOT);
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                Log.d("SessionLifecycleService", "Activity backgrounding at " + message.getWhen());
                this.b = message.getWhen();
                return;
            }
            if (i != 4) {
                Log.w("SessionLifecycleService", "Received unexpected event from the SessionLifecycleClient: " + message);
                super.handleMessage(message);
                return;
            }
            Messenger messenger = message.replyTo;
            ArrayList arrayList = this.c;
            arrayList.add(messenger);
            Messenger messenger2 = message.replyTo;
            messenger2.getClass();
            a(messenger2);
            Log.d("SessionLifecycleService", "Client " + message.replyTo + " bound at " + message.getWhen() + ". Clients: " + arrayList.size());
            return;
        }
        Log.d("SessionLifecycleService", "Activity foregrounding at " + message.getWhen() + CoreConstants.DOT);
        if (this.a) {
            long when = message.getWhen() - this.b;
            ltv.c.getClass();
            Object objB = a3d.c().b(ltv.class);
            objB.getClass();
            ltv ltvVar = (ltv) objB;
            Bundle bundle = (Bundle) ltvVar.a.c;
            wu9 wu9Var = null;
            wu9 wu9Var2 = bundle.containsKey("firebase_sessions_sessions_restart_timeout") ? new wu9(bb20.G0(bundle.getInt("firebase_sessions_sessions_restart_timeout"), cv9.SECONDS)) : null;
            if (wu9Var2 != null) {
                jG0 = wu9Var2.b;
                if (!wu9.l(jG0) || wu9.k(jG0)) {
                    hqvVar = ltvVar.b.b().b;
                    if (hqvVar != null) {
                        Intrinsics.l("sessionConfigs");
                        throw null;
                    }
                    num = hqvVar.c;
                    if (num != null) {
                        vu9 vu9Var = wu9.c;
                        wu9Var = new wu9(bb20.G0(num.intValue(), cv9.SECONDS));
                    }
                    if (wu9Var != null) {
                        jG0 = wu9Var.b;
                        if (wu9.l(jG0) || wu9.k(jG0)) {
                            vu9 vu9Var2 = wu9.c;
                            jG0 = bb20.G0(30, cv9.MINUTES);
                        }
                    } else {
                        vu9 vu9Var3 = wu9.c;
                        jG0 = bb20.G0(30, cv9.MINUTES);
                    }
                }
            } else {
                hqvVar = ltvVar.b.b().b;
                if (hqvVar != null) {
                    Intrinsics.l("sessionConfigs");
                    throw null;
                }
                num = hqvVar.c;
                if (num != null) {
                    vu9 vu9Var4 = wu9.c;
                    wu9Var = new wu9(bb20.G0(num.intValue(), cv9.SECONDS));
                }
                if (wu9Var != null) {
                    jG0 = wu9Var.b;
                    if (wu9.l(jG0)) {
                        vu9 vu9Var5 = wu9.c;
                        jG0 = bb20.G0(30, cv9.MINUTES);
                    } else {
                        vu9 vu9Var6 = wu9.c;
                        jG0 = bb20.G0(30, cv9.MINUTES);
                    }
                } else {
                    vu9 vu9Var7 = wu9.c;
                    jG0 = bb20.G0(30, cv9.MINUTES);
                }
            }
            if (when > wu9.f(jG0)) {
                Log.d("SessionLifecycleService", "Session too long in background. Creating new session.");
                b();
            }
        } else {
            Log.d("SessionLifecycleService", "Cold start detected.");
            this.a = true;
            b();
        }
        this.b = message.getWhen();
    }
}
