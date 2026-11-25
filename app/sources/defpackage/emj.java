package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class emj {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public Bitmap f;

    public emj(int i, int i2, String str, String str2, String str3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final emj a(float f) {
        int i = (int) (this.a * f);
        int i2 = (int) (this.b * f);
        emj emjVar = new emj(i, i2, this.c, this.d, this.e);
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            emjVar.f = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        }
        return emjVar;
    }

    public final String b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final int e() {
        return this.a;
    }

    public final void f(Bitmap bitmap) {
        this.f = bitmap;
    }
}
