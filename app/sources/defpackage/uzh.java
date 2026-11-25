package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uzh {
    public final Object a;
    public final wzh b;
    public int d;
    public uzh e;
    public boolean f;
    public int c = -1;
    public final uhl g = b.d(null, vlf.t);

    public uzh(Object obj, wzh wzhVar) {
        this.a = obj;
        this.b = wzhVar;
    }

    public final uzh a() {
        if (this.f) {
            jmg.c("Pin should not be called on an already disposed item ");
        }
        if (this.d == 0) {
            this.b.b.add(this);
            uzh uzhVar = (uzh) ((nqw) this.g).getValue();
            if (uzhVar != null) {
                uzhVar.a();
            } else {
                uzhVar = null;
            }
            this.e = uzhVar;
        }
        this.d++;
        return this;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        if (this.d <= 0) {
            jmg.c("Release should only be called once");
        }
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.b.b.remove(this);
            uzh uzhVar = this.e;
            if (uzhVar != null) {
                uzhVar.b();
            }
            this.e = null;
        }
    }
}
