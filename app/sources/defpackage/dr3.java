package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dr3 implements n78 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ dr3(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.n78
    public final Class a() {
        switch (this.b) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.c.getClass();
        }
    }

    @Override // defpackage.n78
    public final c98 b() {
        switch (this.b) {
            case 0:
                break;
        }
        return c98.LOCAL;
    }

    @Override // defpackage.n78
    public final void c() {
        byte b = this.b;
    }

    @Override // defpackage.n78
    public final void cancel() {
        byte b = this.b;
    }

    @Override // defpackage.n78
    public final void d(o5r o5rVar, m78 m78Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                try {
                    m78Var.n(hr3.a((File) obj));
                } catch (IOException e) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                    }
                    m78Var.f(e);
                    return;
                }
                break;
            default:
                m78Var.n(obj);
                break;
        }
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
