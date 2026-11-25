package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jqs extends cgg {
    public static final Object[] j;
    public static final jqs k;
    public final transient Object[] e;
    public final transient int f;
    public final transient Object[] g;
    public final transient int h;
    public final transient int i;

    static {
        Object[] objArr = new Object[0];
        j = objArr;
        k = new jqs(0, 0, 0, objArr, objArr);
    }

    public jqs(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.e = objArr;
        this.f = i;
        this.g = objArr2;
        this.h = i2;
        this.i = i3;
    }

    @Override // defpackage.jfg, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.g;
            if (objArr.length != 0) {
                int iU = hzg.U(obj);
                while (true) {
                    int i = iU & this.h;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iU = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.jfg
    public final int f(int i, Object[] objArr) {
        Object[] objArr2 = this.e;
        int i2 = this.i;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.cgg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f;
    }

    @Override // defpackage.jfg
    public final Object[] k() {
        return this.e;
    }

    @Override // defpackage.jfg
    public final int l() {
        return this.i;
    }

    @Override // defpackage.jfg
    public final int n() {
        return 0;
    }

    @Override // defpackage.jfg
    public final boolean p() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final oc10 iterator() {
        return d().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.i;
    }

    @Override // defpackage.cgg
    public final sfg u() {
        return sfg.r(this.i, this.e);
    }

    @Override // defpackage.cgg, defpackage.jfg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
