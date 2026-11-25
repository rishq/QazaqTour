package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class sfq implements ServiceConnection {
    public final Context b;
    public final ox c;
    public rfq d;
    public boolean e;
    public Messenger f;
    public final int g;
    public final int h;
    public final String i;
    public final int j;
    public final String k;

    public sfq(Context context, int i, int i2, int i3, String str, String str2) {
        str.getClass();
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext != null ? applicationContext : context;
        this.g = i;
        this.h = i2;
        this.i = str;
        this.j = i3;
        this.k = str2;
        this.c = new ox(this);
    }

    public final void a(Bundle bundle) {
        if (this.e) {
            this.e = false;
            rfq rfqVar = this.d;
            if (rfqVar == null) {
                return;
            }
            rfqVar.a(bundle);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:20:0x0031 A[Catch: all -> 0x0046, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:20:0x0031, B:23:0x003c, B:14:0x0028, B:11:0x0018), top: B:29:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:20:0x0031, B:23:0x003c, B:14:0x0028, B:11:0x0018), top: B:29:0x0001, inners: #1 }] */
    public final boolean c() {
        int i;
        Intent intentD;
        synchronized (this) {
            boolean z = false;
            if (this.e) {
                return false;
            }
            dml dmlVar = dml.a;
            int i2 = this.j;
            if (qp6.a.contains(dml.class)) {
                i = 0;
                if (i == -1) {
                    return false;
                }
                dml dmlVar2 = dml.a;
                intentD = dml.d(this.b);
                if (intentD == null) {
                    z = true;
                    this.e = true;
                    this.b.bindService(intentD, this, 1);
                }
                return z;
            }
            try {
                i = dml.a.g(dml.b, new int[]{i2}).c;
            } catch (Throwable th) {
                qp6.a(dml.class, th);
                i = 0;
            }
            if (i == -1) {
                return false;
            }
            dml dmlVar3 = dml.a;
            intentD = dml.d(this.b);
            if (intentD == null) {
                z = true;
                this.e = true;
                this.b.bindService(intentD, this, 1);
            }
            return z;
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClass();
        iBinder.getClass();
        this.f = new Messenger(iBinder);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.i);
        String str = this.k;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        b(bundle);
        Message messageObtain = Message.obtain((Handler) null, this.g);
        messageObtain.arg1 = this.j;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.c);
        try {
            Messenger messenger = this.f;
            if (messenger == null) {
                return;
            }
            messenger.send(messageObtain);
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
        this.f = null;
        try {
            this.b.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }

    public void b(Bundle bundle) {
    }
}
