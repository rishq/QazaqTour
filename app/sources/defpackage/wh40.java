package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wh40 {
    public final Context b;
    public final String c;
    public final VersionInfoParcel d;
    public final is50 e;
    public vh40 f;
    public final Object a = new Object();
    public byte g = 1;

    public wh40(Context context, VersionInfoParcel versionInfoParcel, String str, is50 is50Var) {
        this.c = str;
        this.b = context.getApplicationContext();
        this.d = versionInfoParcel;
        this.e = is50Var;
    }

    public final uh40 a() {
        zvz.N("getEngine: Trying to acquire lock");
        synchronized (this.a) {
            try {
                zvz.N("getEngine: Lock acquired");
                zvz.N("refreshIfDestroyed: Trying to acquire lock");
                synchronized (this.a) {
                    try {
                        zvz.N("refreshIfDestroyed: Lock acquired");
                        vh40 vh40Var = this.f;
                        if (vh40Var != null && this.g == 0) {
                            byte b = 14;
                            vh40Var.D(new qvy(this, b), new igu(b));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                zvz.N("refreshIfDestroyed: Lock released");
                vh40 vh40Var2 = this.f;
                if (vh40Var2 != null && ((AtomicInteger) vh40Var2.b).get() != -1) {
                    byte b2 = this.g;
                    if (b2 == 0) {
                        zvz.N("getEngine (NO_UPDATE): Lock released");
                        return this.f.E();
                    }
                    if (b2 != 1) {
                        zvz.N("getEngine (UPDATING): Lock released");
                        return this.f.E();
                    }
                    this.g = (byte) 2;
                    b();
                    zvz.N("getEngine (PENDING_UPDATE): Lock released");
                    return this.f.E();
                }
                this.g = (byte) 2;
                this.f = b();
                zvz.N("getEngine (NULL or REJECTED): Lock released");
                return this.f.E();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final vh40 b() {
        ds50 ds50VarA = cs50.a(6, this.b);
        ds50VarA.e();
        vh40 vh40Var = new vh40();
        zvz.N("loadJavascriptEngine > Before UI_THREAD_EXECUTOR");
        qp40.f.execute(new d660(this, vh40Var, (byte) 22));
        zvz.N("loadNewJavascriptEngine: Promise created");
        tnt tntVar = new tnt();
        tntVar.b = vh40Var;
        tntVar.c = ds50VarA;
        tntVar.d = this;
        mxt mxtVar = new mxt();
        mxtVar.b = vh40Var;
        mxtVar.c = ds50VarA;
        mxtVar.d = this;
        vh40Var.D(tntVar, mxtVar);
        return vh40Var;
    }
}
