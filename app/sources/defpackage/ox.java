package defpackage;

import android.content.DialogInterface;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceScreen;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ox extends Handler {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox(CoroutineContext coroutineContext) {
        super(Looper.getMainLooper());
        this.a = (byte) 4;
        coroutineContext.getClass();
        this.b = coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x01eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        l82 l82Var;
        ArrayDeque arrayDeque;
        String string;
        ?? r5 = 0;
        c170Var = null;
        c170Var = null;
        c170Var = null;
        c170 c170Var = null;
        r5 = 0;
        r5 = 0;
        r5 = 0;
        r5 = 0;
        r5 = 0;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.b).get(), message.what);
                    return;
                } else {
                    if (i != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            case 1:
                m82 m82Var = (m82) this.b;
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 == 2) {
                        l82Var = (l82) message.obj;
                        int i3 = l82Var.a;
                        MediaCodec.CryptoInfo cryptoInfo = l82Var.c;
                        long j = l82Var.d;
                        int i4 = l82Var.e;
                        try {
                            if (Build.VERSION.SDK_INT < 31) {
                                synchronized (m82.i) {
                                    m82Var.b.queueSecureInputBuffer(i3, 0, cryptoInfo, j, i4);
                                }
                            } else {
                                m82Var.b.queueSecureInputBuffer(i3, 0, cryptoInfo, j, i4);
                            }
                            break;
                        } catch (RuntimeException e) {
                            AtomicReference atomicReference = m82Var.e;
                            while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                            }
                        }
                    } else if (i2 == 3) {
                        m82Var.f.c();
                    } else if (i2 != 4) {
                        AtomicReference atomicReference2 = m82Var.e;
                        IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i2));
                        while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                        }
                    } else {
                        try {
                            m82Var.b.setParameters((Bundle) message.obj);
                            break;
                        } catch (RuntimeException e2) {
                            AtomicReference atomicReference3 = m82Var.e;
                            while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                            }
                        }
                    }
                    if (r5 != 0) {
                        arrayDeque = m82.h;
                        synchronized (arrayDeque) {
                            arrayDeque.add(r5);
                            break;
                        }
                        return;
                    }
                    return;
                }
                l82Var = (l82) message.obj;
                try {
                    m82Var.b.queueInputBuffer(l82Var.a, 0, l82Var.b, l82Var.d, l82Var.e);
                    break;
                } catch (RuntimeException e3) {
                    AtomicReference atomicReference4 = m82Var.e;
                    while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                    }
                }
                r5 = l82Var;
                if (r5 != 0) {
                    arrayDeque = m82.h;
                    synchronized (arrayDeque) {
                        arrayDeque.add(r5);
                        return;
                    }
                }
                return;
            case 2:
                Set set = qp6.a;
                if (set.contains(this)) {
                    return;
                }
                try {
                    if (set.contains(this)) {
                        return;
                    }
                    try {
                        message.getClass();
                        sfq sfqVar = (sfq) this.b;
                        if (message.what == sfqVar.h) {
                            Bundle data = message.getData();
                            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                                sfqVar.a(null);
                            } else {
                                sfqVar.a(data);
                            }
                            try {
                                sfqVar.b.unbindService(sfqVar);
                                return;
                            } catch (IllegalArgumentException unused) {
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        qp6.a(this, th);
                        return;
                    }
                } catch (Throwable th2) {
                    qp6.a(this, th2);
                    return;
                }
            case 3:
                if (message.what != 1) {
                    return;
                }
                PreferenceFragmentCompat preferenceFragmentCompat = (PreferenceFragmentCompat) this.b;
                PreferenceScreen preferenceScreen = (PreferenceScreen) preferenceFragmentCompat.c.g;
                if (preferenceScreen != null) {
                    preferenceFragmentCompat.d.setAdapter(new szq(preferenceScreen));
                    preferenceScreen.j();
                    return;
                }
                return;
            case 4:
                message.getClass();
                if (message.what != 3) {
                    Log.w("SessionLifecycleClient", "Received unexpected event from the SessionLifecycleService: " + message);
                    super.handleMessage(message);
                    return;
                }
                Bundle data2 = message.getData();
                if (data2 == null || (string = data2.getString("SessionUpdateExtra")) == null) {
                    string = "";
                }
                Log.d("SessionLifecycleClient", "Session update received: ".concat(string));
                ln1.f0(al6.J((CoroutineContext) this.b), null, null, new egt(string, r5, (byte) 17), 3);
                return;
            default:
                d170 d170Var = (d170) this.b;
                int i5 = message.what;
                if (i5 != 1) {
                    if (i5 == 2) {
                        c170Var = (c170) message.obj;
                        int i6 = c170Var.a;
                        MediaCodec.CryptoInfo cryptoInfo2 = c170Var.c;
                        long j2 = c170Var.d;
                        byte b = c170Var.e;
                        try {
                            synchronized (d170.h) {
                                try {
                                    d170Var.a.queueSecureInputBuffer(i6, 0, cryptoInfo2, j2, b);
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        } catch (RuntimeException e4) {
                            yp40.c(d170Var.d, e4);
                        }
                    } else if (i5 == 3) {
                        d170Var.e.i();
                    } else if (i5 != 4) {
                        yp40.c(d170Var.d, new IllegalStateException(String.valueOf(i5)));
                    } else {
                        try {
                            d170Var.a.setParameters((Bundle) message.obj);
                        } catch (RuntimeException e5) {
                            yp40.c(d170Var.d, e5);
                        }
                    }
                    break;
                } else {
                    c170Var = (c170) message.obj;
                    try {
                        d170Var.a.queueInputBuffer(c170Var.a, 0, c170Var.b, c170Var.d, c170Var.e);
                    } catch (RuntimeException e6) {
                        yp40.c(d170Var.d, e6);
                    }
                    break;
                }
                if (c170Var != null) {
                    ArrayDeque arrayDeque2 = d170.g;
                    synchronized (arrayDeque2) {
                        arrayDeque2.add(c170Var);
                        break;
                    }
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ox() {
        this.a = (byte) 0;
    }

    public ox(sfq sfqVar) {
        this.a = (byte) 2;
        this.b = sfqVar;
    }
}
