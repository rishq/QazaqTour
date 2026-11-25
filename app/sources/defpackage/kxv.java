package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kxv {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public kxv() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.b;
        float f5 = this.c;
        gxv gxvVar = new gxv(f4, f5, f4, f5);
        gxvVar.f = this.d;
        gxvVar.g = f3;
        this.g.add(new exv(gxvVar));
        this.d = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ixv) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        hxv hxvVar = new hxv();
        hxvVar.b = f;
        hxvVar.c = f2;
        this.f.add(hxvVar);
        fxv fxvVar = new fxv(hxvVar, this.b, this.c);
        float fB = fxvVar.b() + 270.0f;
        float fB2 = fxvVar.b() + 270.0f;
        a(fB);
        this.g.add(fxvVar);
        this.d = fB2;
        this.b = f;
        this.c = f2;
    }

    public final void d(float f, float f2, float f3) {
        this.a = f;
        this.b = 0.0f;
        this.c = f;
        this.d = f2;
        this.e = (f2 + f3) % 360.0f;
        this.f.clear();
        this.g.clear();
    }
}
