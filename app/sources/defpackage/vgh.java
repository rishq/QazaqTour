package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vgh {
    public int a = -1;
    public int b = -1;
    public String c = null;
    public byte d;
    public HashMap e;

    public void a(HashMap map) {
        throw null;
    }

    public abstract vgh b();

    public vgh c(vgh vghVar) {
        this.a = vghVar.a;
        this.b = vghVar.b;
        this.c = vghVar.c;
        this.d = vghVar.d;
        this.e = vghVar.e;
        return this;
    }

    public abstract void e(Context context, AttributeSet attributeSet);

    public void d(HashSet hashSet) {
    }

    public void f(HashMap map) {
    }
}
