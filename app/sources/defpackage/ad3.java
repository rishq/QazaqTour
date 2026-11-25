package defpackage;

import android.graphics.Bitmap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ad3 implements atk {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final Object d;

    public ad3(HashSet hashSet, boolean z, int i, boolean z2) {
        this.d = hashSet;
        this.a = z;
        this.b = i;
        this.c = z2;
    }

    @Override // defpackage.atk
    public int a() {
        return this.b;
    }

    @Override // defpackage.atk
    public boolean b() {
        return this.c;
    }

    @Override // defpackage.atk
    public boolean c() {
        return this.a;
    }

    @Override // defpackage.atk
    public Set d() {
        return (Set) this.d;
    }

    public ad3(Bitmap bitmap, int i, boolean z, boolean z2) {
        this.d = bitmap;
        this.b = i;
        this.a = z;
        this.c = z2;
    }
}
