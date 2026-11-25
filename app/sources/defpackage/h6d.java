package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h6d {
    public final SparseBooleanArray a;
    public boolean b;

    public h6d(byte b) {
        switch (b) {
            case 1:
                this.a = new SparseBooleanArray();
                break;
            default:
                this.a = new SparseBooleanArray();
                break;
        }
    }

    public void a(int i) {
        ln1.F(!this.b);
        this.a.append(i, true);
    }

    public i6d b() {
        ln1.F(!this.b);
        this.b = true;
        return new i6d(this.a);
    }

    public void c(int i) {
        i150.f(!this.b);
        this.a.append(i, true);
    }

    public d470 d() {
        i150.f(!this.b);
        this.b = true;
        return new d470(this.a);
    }
}
