package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzo;
import com.google.android.gms.measurement.internal.zzon;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.lang.ref.SoftReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sj60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Parcelable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sj60(FirebaseInstanceIdReceiver firebaseInstanceIdReceiver, Intent intent, Context context, boolean z, BroadcastReceiver.PendingResult pendingResult) {
        this.b = (byte) 0;
        this.d = intent;
        this.e = context;
        this.c = z;
        this.f = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Executor executorUnconfigurableExecutorService;
        int iA;
        switch (this.b) {
            case 0:
                Intent intent = (Intent) this.d;
                Context context = (Context) this.e;
                boolean z = this.c;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f;
                try {
                    Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
                    Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    if (intent2 == null) {
                        int iIntValue = 500;
                        if (intent.getExtras() != null) {
                            CloudMessage cloudMessage = new CloudMessage(intent);
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            synchronized (FirebaseInstanceIdReceiver.class) {
                                try {
                                    SoftReference softReference = FirebaseInstanceIdReceiver.b;
                                    executorUnconfigurableExecutorService = softReference != null ? (Executor) softReference.get() : null;
                                    if (executorUnconfigurableExecutorService == null) {
                                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new kkl("pscm-ack-executor"));
                                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                                        executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                        FirebaseInstanceIdReceiver.b = new SoftReference(executorUnconfigurableExecutorService);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                                break;
                            }
                            executorUnconfigurableExecutorService.execute(new c86(context, cloudMessage, countDownLatch));
                            try {
                                iIntValue = ((Integer) Tasks.await(new s39(context).J(intent))).intValue();
                            } catch (InterruptedException | ExecutionException e) {
                                Log.e("FirebaseMessaging", "Failed to send message to service.", e);
                            }
                            try {
                                if (!countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                                    Log.w("CloudMessagingReceiver", "Message ack timed out");
                                }
                            } catch (InterruptedException e2) {
                                Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e2.toString()));
                            }
                        }
                        iA = iIntValue;
                        break;
                    } else {
                        iA = FirebaseInstanceIdReceiver.a(intent2);
                    }
                    if (z && pendingResult != null) {
                        pendingResult.setResultCode(iA);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th2;
                }
            case 1:
                zzo zzoVar = (zzo) this.d;
                ou60 ou60Var = (ou60) this.f;
                j660 j660Var = ou60Var.f;
                if (j660Var == null) {
                    ou60Var.j().h.b("Discarding data. Failed to set user property");
                    return;
                } else {
                    ou60Var.e2(j660Var, this.c ? null : (zzon) this.e, zzoVar);
                    ou60Var.m2();
                    return;
                }
            case 2:
                zzo zzoVar2 = (zzo) this.d;
                ou60 ou60Var2 = (ou60) this.f;
                j660 j660Var2 = ou60Var2.f;
                if (j660Var2 == null) {
                    ou60Var2.j().h.b("Discarding data. Failed to send event to service");
                    return;
                } else {
                    ou60Var2.e2(j660Var2, this.c ? null : (zzbf) this.e, zzoVar2);
                    ou60Var2.m2();
                    return;
                }
            default:
                zzo zzoVar3 = (zzo) this.d;
                ou60 ou60Var3 = (ou60) this.f;
                j660 j660Var3 = ou60Var3.f;
                if (j660Var3 == null) {
                    ou60Var3.j().h.b("Discarding data. Failed to send conditional user property to service");
                    return;
                } else {
                    ou60Var3.e2(j660Var3, this.c ? null : (zzae) this.e, zzoVar3);
                    ou60Var3.m2();
                    return;
                }
        }
    }

    public /* synthetic */ sj60(ou60 ou60Var, zzo zzoVar, boolean z, AbstractSafeParcelable abstractSafeParcelable, byte b) {
        this.b = b;
        this.d = zzoVar;
        this.c = z;
        this.e = abstractSafeParcelable;
        this.f = ou60Var;
    }

    public sj60(ou60 ou60Var, zzo zzoVar, boolean z, zzae zzaeVar, zzae zzaeVar2) {
        this.b = (byte) 3;
        this.d = zzoVar;
        this.c = z;
        this.e = zzaeVar;
        this.f = ou60Var;
    }
}
