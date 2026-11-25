package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kk60 {
    public boolean a;
    public long b;
    public int c;
    public Object d;
    public Object e;

    public kk60(uj60 uj60Var, String str, long j) {
        this.e = uj60Var;
        cn1.u(str);
        this.d = str;
        this.c = (int) j;
    }

    public long a() {
        if (!this.a) {
            this.a = true;
            this.b = ((uj60) this.e).c2().getLong((String) this.d, this.c);
        }
        return this.b;
    }

    public void b(long j) {
        SharedPreferences.Editor editorEdit = ((uj60) this.e).c2().edit();
        editorEdit.putLong((String) this.d, j);
        editorEdit.apply();
        this.b = j;
    }
}
