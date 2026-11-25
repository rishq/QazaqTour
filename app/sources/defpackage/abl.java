package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.compose.runtime.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class abl implements zal {
    public final Context b;
    public mj6 c;
    public final fqw d = b.a(1.0f);
    public y1x e;

    public abl(Context context) {
        this.b = context;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        return f.b(this, gVar);
    }

    @Override // defpackage.zal
    public final float h() {
        Continuation continuation;
        c6x c6xVar;
        if (this.e == null) {
            Context context = this.b;
            nhl nhlVar = f630.a;
            synchronized (nhlVar) {
                try {
                    Object objG = nhlVar.g(context);
                    continuation = null;
                    if (objG == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        sm3 sm3VarI = ut3.I(-1, null, null, 6);
                        objG = oo3.U(new cgu(new gya(contentResolver, uriFor, new e630(sm3VarI, Handler.createAsync(Looper.getMainLooper())), sm3VarI, context, null)), al6.N(), new t4x(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        nhlVar.l(context, objG);
                    }
                    c6xVar = (c6x) objG;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.d.h(((Number) c6xVar.getValue()).floatValue());
            mj6 mj6Var = this.c;
            if (mj6Var == null) {
                k530.f("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.e = ln1.f0(mj6Var, null, null, new w8l((Object) c6xVar, (Object) this, continuation, (byte) 4), 3);
        }
        return this.d.g();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        return f.c(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return f.d(this, coroutineContext);
    }
}
