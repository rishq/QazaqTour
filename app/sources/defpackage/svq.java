package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class svq implements rvq {
    public final Object[] b;
    public int c;

    public svq(int i) {
        if (i > 0) {
            this.b = new Object[i];
        } else {
            k530.l("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // defpackage.rvq
    public boolean a(Object obj) {
        obj.getClass();
        int i = this.c;
        int i2 = 0;
        while (true) {
            Object[] objArr = this.b;
            if (i2 >= i) {
                int i3 = this.c;
                if (i3 >= objArr.length) {
                    return false;
                }
                objArr[i3] = obj;
                this.c = i3 + 1;
                return true;
            }
            if (objArr[i2] == obj) {
                k530.f("Already in the pool!");
                return false;
            }
            i2++;
        }
    }

    @Override // defpackage.rvq
    public Object acquire() {
        int i = this.c;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.b;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.c--;
        return obj;
    }

    public void b(Object obj) {
        int i = this.c;
        Object[] objArr = this.b;
        if (i < objArr.length) {
            objArr[i] = obj;
            this.c = i + 1;
        }
    }

    public svq() {
        this.b = new Object[256];
    }
}
