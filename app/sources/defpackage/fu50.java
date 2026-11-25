package defpackage;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import io.ktor.http.ContentType;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fu50 extends ContentObserver {
    public final Context a;
    public final AudioManager b;
    public float c;
    public final s12 d;

    public fu50(Handler handler, Context context, s12 s12Var) {
        super(handler);
        this.a = context;
        this.b = (AudioManager) context.getSystemService(ContentType.Audio.TYPE);
        this.d = s12Var;
    }

    public final float a() {
        AudioManager audioManager = this.b;
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float f = 0.0f;
        if (streamMaxVolume > 0) {
            if (streamVolume <= 0) {
                return 0.0f;
            }
            f = streamVolume / streamMaxVolume;
            if (f > 1.0f) {
                return 1.0f;
            }
        }
        return f;
    }

    public final void b() {
        float f = this.c;
        s12 s12Var = this.d;
        s12Var.a = f;
        iu50 iu50Var = (iu50) s12Var.c;
        if (iu50Var == null) {
            iu50Var = iu50.c;
            s12Var.c = iu50Var;
        }
        Iterator it = Collections.unmodifiableCollection(iu50Var.b).iterator();
        while (it.hasNext()) {
            vu50 vu50Var = ((xt50) it.next()).d;
            ou50.b(vu50Var.a(), "setDeviceVolume", Float.valueOf(f), vu50Var.a);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float fA = a();
        if (fA != this.c) {
            this.c = fA;
            b();
        }
    }
}
