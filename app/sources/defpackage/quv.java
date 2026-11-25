package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class quv extends vud {
    public final Object e;
    public final sbg f;
    public Rect g;
    public final int h;
    public final int i;

    public quv(icg icgVar, Size size, sbg sbgVar) {
        super(icgVar);
        this.e = new Object();
        if (size == null) {
            this.h = this.c.getWidth();
            this.i = this.c.d();
        } else {
            this.h = size.getWidth();
            this.i = size.getHeight();
        }
        this.f = sbgVar;
    }

    @Override // defpackage.vud, defpackage.icg
    public final sbg S0() {
        return this.f;
    }

    @Override // defpackage.vud, defpackage.icg
    public final int d() {
        return this.i;
    }

    @Override // defpackage.vud, defpackage.icg
    public final int getWidth() {
        return this.h;
    }

    @Override // defpackage.vud, defpackage.icg
    public final Rect w0() {
        synchronized (this.e) {
            try {
                if (this.g == null) {
                    return new Rect(0, 0, this.h, this.i);
                }
                return new Rect(this.g);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
